#!/bin/bash
#  ----------------------------------------------------
# | Copyright (c) 2014 Integrated Control Systems      |
# |                                                    |
# | Start Script for Intelligent Irrigation Controller |
# |                                                    |
# | 12/31/13 JGS - Initial Version                     |
# | 05/21/16 JGS - Updated for Tomcat
#  ----------------------------------------------------
#
set -x
echo "Waiting 10 sec for system to stabilize"
sleep 10

DEVICE_TREE_NAME=BB-ICS-II
SAMPLE_PIN_ADDRESS=8a4

# ------------------------------------------------------
#setup the enviornment so it can run as service

cd /apps/ii

if [ -z "$JAVA_HOME" ]; then
	echo "[JAVA_HOME] is not set, applying default values."
	export JAVA_HOME=/apps/jre
fi
if [ -z "$CATALINA_HOME" ]; then
	echo "[CATALINA_HOME] is not set, applying default values."
	export CATALINA_HOME=/apps/apache-tomcat-9.0.0.M6
fi

# ------------------------------------------------------
# Setup Hardware

# Ensure pointers to $SLOTS and $PINS are set correctly
if [ -z "$SLOTS" ]; then
        echo "[SLOTS] is not set, applying default values."
        SLOTS=/sys/devices/platform/bone_capemgr/slots
fi

if [ -z "$PINS" ]; then
        echo "[PINS] is not set, applying default values."
        PINS=/sys/kernel/debug/pinctrl/44e10800.pinmux/pins
fi

if [ ! -f "$SLOTS" ]; then
	echo "!! ERROR - [SLOTS] is invalid. Exiting"
	exit 1
fi

if [ ! -f "$PINS" ]; then
	echo "!! ERROR - [PINS] is invalid. Exiting"
	exit 1
fi

# TODO !! 
#Ensure device tree for analog is loaded
#echo BB-ADC > "$SLOTS"

#Confirm the device tree is loaded
DEVICE_TREE_INSTALLED=`grep "$DEVICE_TREE_NAME" "$SLOTS"`
DEVICE_TREE_LOAD_STATE=${DEVICE_TREE_INSTALLED:8:1}
if [ ! "$DEVICE_TREE_LOAD_STATE" == "L" ]; then
       echo "!! ERROR - Device tree is not loaded."
       exit 1
fi

#Check at least one pin to make sure its in the correct state
PIN_STATUS=`grep $SAMPLE_PIN_ADDRESS $PINS`
PIN_FLAGS=${PIN_STATUS:20:8}
if [ ! "$PIN_FLAGS" == "00000007" ]; then
       echo "!! ERROR - Pin 0x8a4(Master) is not in the correct state."
       exit 1
fi
# Start the PRU Pulse Width Counter for Flow Sensor
./load_pru

rm /apps/apache-tomcat-9.0.0.M6/logs/catalina.out

#Call the default tomcat start script
export CATALINA_OPTS="-Duser.timezone\=America/New_York -Djava.endorsed.dirs=$CATALINA_HOME/endorsed -Djava.library.path=/apps/ii"
$CATALINA_HOME/bin/startup.sh

