/*
 * Copyright (C) 2012 Texas Instruments Incorporated - http://www.ti.com/
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Purpose License Version 2 as
 * published by the Free Software Foundation
 *
 * Original from: github.com/jadonk/validation-scripts/blob/master/test-capemgr/
 *
 * Modified by ICS/Jeff Scott
 * Support for Intelligent Irrigation Control Cape
 * 8/1/2016 Added PRU0 Support
 */

/dts-v1/;
/plugin/;

/ {
        compatible = "ti,beaglebone", "ti,beaglebone-black";
        part-number = "BB-ICS-II";
        version = "00A0";

        exclusive-use =
        /* the pin header uses */
        "P8.46",
        "P8.45",
        "P8.44",
        "P8.43",
        "P8.42",
        "P8.41",
        "P8.40",
        "P8.39",
        "P8.38",
        "P8.37",
        "P8.36",
        "P8.35",
        "P8.34",
        "P8.33",
        "P8.32",
        "P8.31",
        "P8.30",
        "P8.29",
        "P8.28",
        "P8.27",
        "P8.26",
        "P8.19",
        "P8.18",
        "P8.17",
        "P8.16",
        "P8.15",
        "P8.14",
        "P8.13",
        "P8.12",
        "P8.11",
        "P8.10",
        "P8.09",
        "P8.08",
        "P8.07",

        /* the hardware IP uses */
        "gpio2_07",
        "gpio2_06",
        "gpio2_09",
        "gpio2_08",
        "gpio2_11",
        "gpio2_10",
        "gpio2_13",
        "gpio2_12",
        "gpio2_15",
        "gpio2_14",
        "gpio2_16",
        "gpio0_08",
        "gpio2_17",
        "gpio0_09",
        "gpio0_11",
        "gpio0_10",
        "gpio2_25",
        "gpio2_23",
        "gpio2_24",
        "gpio2_22",
        "gpio1_29",
        "gpio0_22",
        "gpio2_01",
        "gpio0_27",
        "gpio1_14",
        "gpio1_15",
        "gpio0_26",
        "gpio0_23",
        "gpio1_12",
        "gpio1_13",
        "gpio2_04",
        "gpio2_05",
        "gpio2_03",
        "gpio2_02",
        "pru0",
        "pruss";

        fragment@0 {
                target = <&am33xx_pinmux>;
                __overlay__ {
                        ii_standard_pins: stdpins {
                                pinctrl-single,pins = <
                                0x0a4 0x07 /* P8_46 - zone_24| MODE 7*/
                                0x0a0 0x07 /* P8_45 - zone_23| MODE 7*/
                                0x0ac 0x07 /* P8_44 - zone_22| MODE 7*/
                                0x0a8 0x07 /* P8_43 - zone_21| MODE 7*/
                                0x0b4 0x07 /* P8_42 - zone_20| MODE 7*/
                                0x0b0 0x07 /* P8_41 - zone_19| MODE 7*/
                                0x0bc 0x07 /* P8_40 - zone_18| MODE 7*/
                                0x0b8 0x07 /* P8_39 - zone_17| MODE 7*/
                                0x0c4 0x07 /* P8_38 - zone_16| MODE 7*/
                                0x0c0 0x07 /* P8_37 - zone_15| MODE 7*/
                                0x0c8 0x07 /* P8_36 - zone_14| MODE 7*/
                                0x0d0 0x07 /* P8_35 - zone_13| MODE 7*/
                                0x0cc 0x07 /* P8_34 - zone_12| MODE 7*/
                                0x0d4 0x07 /* P8_33 - zone_11| MODE 7*/
                                0x0dc 0x07 /* P8_32 - zone_10| MODE 7*/
                                0x0d8 0x07 /* P8_31 - zone_9| MODE 7*/
                                0x0ec 0x07 /* P8_30 - zone_8| MODE 7*/
                                0x0e4 0x07 /* P8_29 - zone_7| MODE 7*/
                                0x0e8 0x07 /* P8_28 - zone_6| MODE 7*/
                                0x0e0 0x07 /* P8_27 - zone_5| MODE 7*/
                                0x07c 0x07 /* P8_26 - zone_4| MODE 7*/
                                0x020 0x07 /* P8_19 - zone_3| MODE 7*/
                                0x08c 0x07 /* P8_18 - zone_2| MODE 7*/
                                0x02c 0x07 /* P8_17 - zone_1| MODE 7*/
                                0x03c 0x07 /* P8_15 - lcd_db7| MODE 7*/
                                0x028 0x07 /* P8_14 - lcd_db6| MODE 7*/
                                0x024 0x07 /* P8_13 - lcd_db5| MODE 7*/
                                0x030 0x07 /* P8_12 - lcd_db4| MODE 7*/
                                0x034 0x06 /* ******* P8_11 - lcd_ce| MODE 7*/
                                0x098 0x07 /* P8_10 - lcd_rs| MODE 7*/
                                0x09c 0x07 /* P8_09 - tbd| MODE 7*/
                                0x094 0x07 /* P8_08 - tbd| MODE 7*/
                                0x090 0x07 /* P8_07 - tbd| MODE 7*/
                                0x038 0x26 /* P8_16 - Test Output */
                                >;
                        };

                        ii_pru_pins: prupins {
                                pinctrl-single,pins = <
                                0x038 0x07 /* P8_16 - Test Output */
                                >;
                        };
                };
        };

        fragment@1 {
                target = <&ocp>;
                __overlay__ {
                        cape-universal {
                                status = "okay";
                                pinctrl-names = "default";
                                compatible = "bone-pinmux-helper";
                                pinctrl-0 = <&ii_standard_pins>;
                        };
                };
        };

        fragment@2{
                target = <&pruss>;
                __overlay__{
                        status = "okay";
                        pinctrl-names = "default";
                };
        };

};
