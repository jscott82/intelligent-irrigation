import package com.intelligentControlSystems.pru;

public class test_java_calling {
        static {
                System.loadLibrary("pru_pulse_width");
        }

        public native int read();

        public static void main(String [] args) {
                System.out.println("Pulse Width:" + new pruMemoryJNI().read());
        }
}
