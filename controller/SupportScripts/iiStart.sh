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
echo "Waiting 10 sec for system to stabilize"
sleep 10

DEVICE_TREE_NAME=BB-ICS-II
SAMPLE_PIN_ADDRESS=8a4

# ------------------------------------------------------
#setup the environment so it can run as service

cd /apps/ii

if [ -z "$JAVA_HOME" ]; then
        echo "[JAVA_HOME] is not set, applying default values."
        export JAVA_HOME=/apps/jdk1.8.0_91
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
        SLOTS=/sys/devices/bone_capemgr.8/slots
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

# Ensure our device tree is installed.
DEVICE_TREE_INSTALLED=`grep "$DEVICE_TREE_NAME" "$SLOTS"`
if [ "$DEVICE_TREE_INSTALLED" == "" ]; then
        echo "Initializing the device tree for [$DEVICE_TREE_NAME]."
        echo "$DEVICE_TREE_NAME" > "$SLOTS"
        sleep 10
fi

# TODO !!
#Ensure device tree for analog is loaded
#echo BB-ADC > "$SLOTS"

#Confirm the device tree is loaded
DEVICE_TREE_INSTALLED=`grep "$DEVICE_TREE_NAME" "$SLOTS"`
DEVICE_TREE_LOAD_STATE=${DEVICE_TREE_INSTALLED:11:1}
if [ ! "$DEVICE_TREE_LOAD_STATE" == "L" ]; then
       echo "!! ERROR - Device tree is not loaded."
       exit 1
fi

#Check at least one pin to make sure its in the correct state
PIN_STATUS=`grep $SAMPLE_PIN_ADDRESS $PINS`
PIN_FLAGS=${PIN_STATUS:18:8}
if [ ! "$PIN_FLAGS" == "00000007" ]; then
       echo "!! ERROR - Pin 0x8a4(Master) is not in the correct state."
       exit 1
fi

# Clear the weatherlist to work around a bug
cp /apps/ii/data/weatherList_blank.xml /apps/ii/data/weatherList.xml
cp /apps/ii/data/taskList_blank.xml /apps/ii/data/taskList.xml

# Startup python frequency counter for flow sensor
./freqCount.py &

#Call the default tomcat start script
export CATALINA_OPTS=-Duser.timezone\=America/New_York
$CATALINA_HOME/bin/startup.sh

