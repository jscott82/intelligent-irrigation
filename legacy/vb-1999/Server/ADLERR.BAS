Attribute VB_Name = "Adlerr"
' COPYRIGHT (C) 1997 ADAC Corporation
' All Rights Reserved
'
' FILENAME:  adlerr.bas
' CREATED:   07/29/96  13:20:48
' AUTHOR:    SOR
'
' DESCRIPTION:  ADLIB Core error codes
'
'
' DATE      BY   Ver.   REVISION
' ----      --   ----   --------
' 02/12/97  SOR  1.30   Added SetFilterType, SetHandhake and SetPortResolution error codes.
'                       Added ErrOnTriggerOverrun support errors.
'
'
'
'    ERROR CODES
'
'
' *********** MEMORY ***********
Global Const ALERR_MEMORY_LOW = -100           ' memory allocation failed
Global Const ALERR_DMA_MEMORY_LOW = -101       ' DMA memory allocation failed
                                               ' increase ADACDMABUFFERSIZE in
                                               ' system.ini file.

' *********** GENERIC ***********
Global Const ALERR_ARRAY_PTR = -200            ' Invalid array pointer passed to function
Global Const ALERR_STRING_PTR = -201           ' Invalid string pointer passed to function
Global Const ALERR_MAXSTRING = -202            ' Input string size exceeds MAX length
Global Const ALERR_MAXARRAY = -203             ' Input array size exceeds MAX length
Global Const ALERR_INVALID_STRINGLIST = -204   ' Input string format invalid
Global Const ALERR_DESTINATION_STRLEN = -205   ' Input parameter destination string length is
                                               '  less than the source string length
Global Const ALERR_MINARRAY = -206             ' Input array size exceeds MIN length

' *********** BOARD STRUCTURE ***********
Global Const ALERR_BOARD_STRUCT_PTR = -300     '  Invalid BOARD struct pointer.
Global Const ALERR_BOARD_ID = -301             '  No BOARD struct for the specified
                                                                                                '   Board ID exist.
Global Const ALERR_BOARD_CAPSFILE_STRPTR = -302   '  The BOARD struct CAP's file pointer
                                                                                                '  is invalid.
Global Const ALERR_BOARD_NOBOARDS = -303          '  No board configurations found in .con file
Global Const ALERR_BOARD_MAX_ADCCAPS = -304       '  Max. ADC caps structures have been allocated
Global Const ALERR_BOARD_MAX_DACCAPS = -305       '  Max. DAC caps structures have been allocated
Global Const ALERR_BOARD_MAX_DINCAPS = -306       '  Max. DIN caps structures have been allocated
Global Const ALERR_BOARD_MAX_DOTCAPS = -307       '  Max. DOT caps structures have been allocated
Global Const ALERR_BOARD_MAX_CTRCAPS = -308       '  Max. CTR caps structures have been allocated
Global Const ALERR_BOARD_MAXSTRING = -309         '  The specified BOARD string exceeds max. length

' *********** LOGICAL DEVICE HANDLES ***********
Global Const ALERR_LHLD = -400                    '  The LHLD specified does not exist
Global Const ALERR_LHLD_MAX = -401                '  The maximum LHLD have already been allocated

' *********** LDS STRUCTURE ***********
Global Const ALERR_LDS_STRUCT_PTR = -500          '  Invalid LDS struct pointer.
Global Const ALERR_INTERNAL_LDS_TYPE = -501       '  Unknown Logical Device Subsystem type.
Global Const ALERR_LDS_MAXSTRING = -502           '  The LDS type string specified in a call
                                                  '   to adlib exceeds the maximum allowed length.
Global Const ALERR_LDS_MAXALLOCATED = -503        '  The maximum LDS have been allocated.
Global Const ALERR_LDS_NOCAPS = -504              '  No CAPS found.
Global Const ALERR_LDS_NOCAPSADC = -505           '  No CAPSADC found.
Global Const ALERR_LDS_NOCAPSDAC = -506           '  No CAPSDAC found.
Global Const ALERR_LDS_NOCAPSDIN = -507           '  No CAPSDIN found.
Global Const ALERR_LDS_NOCAPSDOT = -508           '  No CAPSDOT found.
Global Const ALERR_LDS_NOCAPSCTR = -509           '  No CAPSDOT found.



' *********** CAPS STRUCTURE ***********
Global Const ALERR_CAPS_TYPE = -600               '  Unknown Capabilities Subsystem type.
Global Const ALERR_CAPS_STRUCT_PTR = -601         '  Invalid CAPS struct pointer.
Global Const ALERR_CAPSADC_STRUCT_PTR = -602      '  Invalid CAPSADC struct pointer.
Global Const ALERR_CAPSDAC_STRUCT_PTR = -603      '  Invalid CAPSCTRIO struct pointer.
Global Const ALERR_CAPSDIGIO_STRUCT_PTR = -604    '  Invalid CAPSDIGIO struct pointer.
Global Const ALERR_CAPSCTRIO_STRUCT_PTR = -605    '  Invalid CAPSDIGIO struct pointer.

' *********** ENVIRONMENT STRUCTURE ***********
Global Const ALERR_ENV_STRUCT_PTR = -700          '  Invalid ENV struct pointer.
Global Const ALERR_ENV_LOADED = -701              '  The Environment is already loaded.
Global Const ALERR_ENV_NOTLOADED = -702           '  The Environment is NOT loaded.
Global Const ALERR_ENV_MAXSTRING = -703           '  The specified Environment is to long.

' *********** OPTIONS STRUCTURE ***********
Global Const ALERR_OPTION_STRUCT_PTR = -800       '  Invalid OPTIONS struct pointer.
Global Const ALERR_OPTION_STRPTR = -801           '  Invalid option string pointer.
Global Const ALERR_OPTION_STRING = -802           '  Invalid option string format.
Global Const ALERR_OPTION_NAME_STRPTR = -803      '  Invalid option string name pointer.
Global Const ALERR_OPTION_NAME_STRING = -804      '  Invalid option string name.
Global Const ALERR_OPTION_ID_STRING = -805        '  Invalid option string ID.
Global Const ALERR_OPTION_CONFIG_TYPE = -806      '  Invalid option string configuration type.
Global Const ALERR_OPTION_MAXSTRING = -807        '  The option string exceeds the maximum
                                                                                                '   allowed length.


' *********** FILE I/O ***********
Global Const ALERR_FILE_FOUND = -900    '  The specified file can not be found.


' *********** INI FILE  ***********
Global Const ALERR_INI_FILEEXIST = -1000                 '  The INFO file (.INI) can not be found.
Global Const ALERR_INI_PATH_STRPTR = -1001               '  Invalid .INI string pointer.
Global Const ALERR_INI_SECTION_STRPTR = -1002            '  Invalid .INI [SECTION] string  pointer.
Global Const ALERR_INI_ENTRY_STRPTR = -1003              '  Invalid .INI ENTRY string  pointer.
Global Const ALERR_INI_SECTION_UNKNOWN = -1004           '  Unknown .INI [SECTION].
Global Const ALERR_INI_BOARDID_RANGE = -1005             '  Invalid .INI BoardId setting.
Global Const ALERR_INI_DTM_STRING = -1006                '  Invalid .INI DataTransMethod setting.
Global Const ALERR_INI_CM_STRING = -1007                 '  Invalid .INI CycleMode setting.
Global Const ALERR_INI_DMAMODE_STRING = -1008            '  Invalid .INI DmaMode setting.
Global Const ALERR_INI_DMACHAN_STRING = -1009            '  Invalid .INI DmaChan setting.
Global Const ALERR_INI_IRQMODE_STRING = -1010            '  Invalid .INI IrqMode setting.
Global Const ALERR_INI_IRQLEVEL_STRING = -1011           '  Invalid .INI IrqLevel setting.
Global Const ALERR_INI_ARBREINIT_STRING = -1012          '  Invalid .INI ArbReinit setting.
Global Const ALERR_INI_LOGERRORS_STRING = -1013          '  Invalid .INI LogErrors setting.
Global Const ALERR_INI_ERRONBUFFOVERRUN_STRING = -1014   '  Invalid .INI ErrorOnBufferOverrun setting.
Global Const ALERR_INI_ERRONRELRUNNING_STRING = -1015    '  Invalid .INI ErrorOnReleaseRunning setting.
Global Const ALERR_INI_BUFFERSIZE_LOW = -1016            '  Invalid .INI BufferSize setting.
Global Const ALERR_INI_NUMBUFFER_LOW = -1017             '  Invalid .INI NumBuffers setting.
Global Const ALERR_INI_BUFFERNOTIFYMETHOD_STRING = -1018 '  Invalid .INI BufferNotificationMethod setting
Global Const ALERR_INI_AUTOINITBUFFERS_STRING = -1019    '  Invalid .INI AutoInitBuffers setting
Global Const ALERR_INI_ERRONTRIGGEROVERRUN_STRING = -1020 '  Invalid .INI ErrOnTriggerOverrun setting

'  ADC
Global Const ALERR_INI_MINSTARTCHAN_STRING = -1100       '  Invalid .INI MinStartChan setting.
Global Const ALERR_INI_MAXENDCHAN_STRING = -1101         '  Invalid .INI MaxEndChan setting.
Global Const ALERR_INI_SIGNALPATH_STRING = -1102         '  Invalid .INI SignalPath setting.
Global Const ALERR_INI_INPUTCONFIG_STRING = -1103        '  Invalid .INI InputConfig setting.
Global Const ALERR_INI_CLKMODE_STRING = -1104            '  Invalid .INI ClkMode setting.
Global Const ALERR_INI_CLKSOURCE_STRING = -1105          '  Invalid .INI ClkSource setting.
Global Const ALERR_INI_CLKSOURCESIGNAL_STRING = -1106    '  Invalid .INI ClkSourceSignal setting.
Global Const ALERR_INI_CLKRATE_STRING = -1107            '  Invalid .INI ClkRate setting.
Global Const ALERR_INI_CLKRATE_RANGE = -1108             '  Invalid .INI MinClkRate or MaxClkRate setting.
Global Const ALERR_INI_CLKRATEUNITS_STRING = -1109       '  Invalid .INI ClkRateUnits setting.
Global Const ALERR_INI_BURSTLENGTH_STRING = -1110        '  Invalid .INI BurstLength setting.
Global Const ALERR_INI_BURSTLENGTH_RANGE = -1111         '  Invalid .INI MinBurstLength or MaxBurstLength setting.
Global Const ALERR_INI_BURSTRATE_STRING = -1112          '  Invalid .INI BurstRate setting.
Global Const ALERR_INI_BURSTRATE_RANGE = -1113           '  Invalid .INI MinBurstRate or MaxBurstRate setting.
Global Const ALERR_INI_BURSTRATEUNITS_STRING = -1114     '  Invalid .INI BurstRateUnits setting.
Global Const ALERR_INI_TRIGMODE_STRING = -1115           '  Invalid .INI TrigMode setting.
Global Const ALERR_INI_TRIGSRC_STRING = -1116            '  Invalid .INI TrigSource setting.
Global Const ALERR_INI_TRIGSRCSIGNAL_STRING = -1117      '  Invalid .INI TrigSourceSignal setting.
Global Const ALERR_INI_TRIGRATE_STRING = -1118           '  Invalid .INI TrigRate setting.
Global Const ALERR_INI_TRIGRATE_RANGE = -1119            '  Invalid .INI MinTrigRate or MaxTrigRate setting.
Global Const ALERR_INI_TRIGRATEUNITS_STRING = -1120      '  Invalid .INI TrigRateUnits setting.
Global Const ALERR_INI_DATACODE_STRING = -1121           '  Invalid .INI DataCode setting.
Global Const ALERR_INI_DATAOFFSET_STRING = -1122         '  Invalid .INI DataOffset setting.
Global Const ALERR_INI_DATASPAN_STRING = -1123           '  Invalid .INI DataSpan setting.
Global Const ALERR_INI_DATARANGE_STRING = -1124          '  Invalid .INI DataRange setting.
Global Const ALERR_INI_OUTPUTCONFIG_STRING = -1125       '  Invalid .INI OutputConfig setting.
Global Const ALERR_INI_EXPPANEL_STRING = -1126           '  Invalid .INI ExpansionPanel n setting.
Global Const ALERR_INI_POSTSAMPLECOUNT_STRING = -1127    '  Invalid .INI PostSampleCounts setting.
Global Const ALERR_INI_POSTSAMPLECOUNT_RANGE = -1128     '  Invalid .INI MinPostSampleCounts or MaxPostSampleCounts setting.
Global Const ALERR_INI_GATESRC_STRING = -1129            '  Invalid .INI GateSource setting.
Global Const ALERR_INI_GATESRCLEVEL_STRING = -1130       '  Invalid .INI GateSourceLevel setting.
Global Const ALERR_INI_BURSTMODE_STRING = -1131          '  Invalid .INI BurstMode setting.
Global Const ALERR_INI_FILTERTYPE_STRING = -1132         '  Invalid .INI FilterType setting.
Global Const ALERR_INI_FILTERFREQ_STRING = -1133         '  Invalid .INI Filter freq. setting.
Global Const ALERR_INI_FILTERFREQ_RANGE = -1134          '  Invalid .INI Filter range.
Global Const ALERR_INI_HANDSHAKE_STRING = -1135          '  Invalid .INI HandShake setting.
Global Const ALERR_INI_PORTRESOLUTION_STRING = -1136     '  Invalid .INI PortResolution setting.
Global Const ALERR_INI_PORTMASK_STRING = -1137           '  Invalid .INI PortMask setting.
Global Const ALERR_INI_PORTMASK_RANGE = -1138            '  Invalid .INI PortMask range.

' *********** CAPABILITIES FILE ***********
Global Const ALERR_CAPS_FILEEXIST = -2000                '  The Capabilities (.CAP) can not be found.
Global Const ALERR_CAPS_MFG_STRING = -2001               '  Invalid .CAP manufacture setting.
Global Const ALERR_CAPS_MODEL_STRING = -2002             '  Invalid .CAP model setting.
 ' BOARD
Global Const ALERR_CAPS_IOBASEADDRSEL_STRING = -2100     '  Invalid .CAP IoBaseAddrSelect setting.
Global Const ALERR_CAPS_MINIOBASEARRR_STRING = -2101     '  Invalid .CAP MinIoBaseAssress setting.
Global Const ALERR_CAPS_MAXIOBASEARRR_STRING = -2102     '  Invalid .CAP MaxIoBaseAssress setting.
 '  DRIVER
Global Const ALERR_CAPS_DRIVERVERSION_STRING = -2200     '  Invalid .CAP DriverVersion setting.
Global Const ALERR_CAPS_DRIVERNAME_STRING = -2201        '  Invalid .CAP DriverName setting.
Global Const ALERR_CAPS_BOARDVERSION_STRING = -2202      '  Invalid .CAP BoardVersionSupport setting.
Global Const ALERR_CAPS_BOARDIDSUPPORT_STRING = -2203    '  Invalid .CAP BoardVersionId setting.
Global Const ALERR_CAPS_VERSION_STRING = -2204           '  Invalid .CAP Version setting.

'  COMMON DEVICE SETTINGS
Global Const ALERR_CAPS_IRQSHAREABLE_STRING = -2300        '  Invalid .CAP IrqShareable setting.
Global Const ALERR_CAPS_DTM_STRING = -2301                 '  Invalid .CAP DataTransMethod setting.
Global Const ALERR_CAPS_DTM_ENTRY = -2302                  '  .CAP DataTransMethod entry does not exist.
Global Const ALERR_CAPS_CM_STRING = -2303                  '  Invalid .CAP CycleMode setting.
Global Const ALERR_CAPS_CM_ENTRY = -2304                   '  .CAP CycleMode entry does not exist.
Global Const ALERR_CAPS_BUFFERNOTIFYMETHOD_STRING = -2305  '  Invalid .CAP BufferNotificationMethod setting
'Global Const ALERR_CAPS_BUFFERNOTIFYMETHOD_ENTRY = -2306
Global Const ALERR_CAPS_DMAMODE_STRING = -2307             '  Invalid .CAP DmaMode setting.
Global Const ALERR_CAPS_DMACHAN_STRING = -2308             '  Invalid .CAP DmaChan setting.
Global Const ALERR_CAPS_IRQMODE_STRING = -2309             '  Invalid .CAP IrqMode setting.
Global Const ALERR_CAPS_IRQLEVEL_STRING = -2310            '  Invalid .CAP IrqLevel setting.
Global Const ALERR_CAPS_BUFFERSUPPORT_STRING = -2211       '  Invalid .CAP BoardVersionId setting.
Global Const ALERR_CAPS_MINBUFFERS_STRING = -2312          '  Invalid .CAP MinStartChan setting.
Global Const ALERR_CAPS_MAXBUFFERS_STRING = -2313          '  Invalid .CAP MaxEndChan setting.
Global Const ALERR_CAPS_MINBUFFERSIZE_STRING = -2314       '  Invalid .CAP Min buffer size setting.
Global Const ALERR_CAPS_MAXBUFFERSIZE_STRING = -2315       '  Invalid .CAP Max buffer size setting.

'  ADC
Global Const ALERR_CAPS_GAIN_STRING = -2351               '  Invalid .CAP GAIN string format
Global Const ALERR_CAPS_MINSTARTCHAN_STRING = -2352       '  Invalid .CAP MinStartChan setting.
Global Const ALERR_CAPS_MAXENDCHAN_STRING = -2353         '  Invalid .CAP MaxEndChan setting.
Global Const ALERR_CAPS_ARBCHAN_STRING = -2354            '  Invalid .CAP ArbChan setting.
Global Const ALERR_CAPS_ARBGAIN_STRING = -2355            '  Invalid .CAP ArbGain setting.
Global Const ALERR_CAPS_CLKMODE_STRING = -2356            '  Invalid .CAP ClkMode setting.
Global Const ALERR_CAPS_CLKSOURCE_STRING = -2357          '  Invalid .CAP ClkSource setting.
Global Const ALERR_CAPS_CLKSOURCESIGNAL_STRING = -2358    '  Invalid .CAP ClkSourceSignal setting.
Global Const ALERR_CAPS_MINCLKRATE_STRING = -2359         '  Invalid .CAP MinClkRate setting.
Global Const ALERR_CAPS_MAXCLKRATE_STRING = -2360         '  Invalid .CAP MaxClkRate setting.
Global Const ALERR_CAPS_MINBURSTLENGTH_STRING = -2361     '  Invalid .CAP MinBurstLength setting.
Global Const ALERR_CAPS_MAXBURSTLENGTH_STRING = -2362     '  Invalid .CAP MaxBurstLength setting.
Global Const ALERR_CAPS_MINBURSTRATE_STRING = -2363       '  Invalid .CAP MinBurstRate setting.
Global Const ALERR_CAPS_MAXBURSTRATE_STRING = -2364       '  Invalid .CAP MaxBurstRate setting.
Global Const ALERR_CAPS_TRIGMODE_STRING = -2365           '  Invalid .CAP TrigMode setting.
Global Const ALERR_CAPS_TRIGSRC_STRING = -2366            '  Invalid .CAP TrigSource setting.
Global Const ALERR_CAPS_TRIGSRCSIGNAL_STRING = -2367      '  Invalid .CAP TrigSourceSignal setting.
Global Const ALERR_CAPS_MINTRIGRATE_STRING = -2368        '  Invalid .CAP MinTrigRate setting.
Global Const ALERR_CAPS_MAXTRIGRATE_STRING = -2369        '  Invalid .CAP MaxTrigRate setting.
Global Const ALERR_CAPS_CJ_STRING = -2370                 '  Invalid .CAP CJ setting.
Global Const ALERR_CAPS_ARBCJ_STRING = -2371              '  Invalid .CAP ArbCj setting.
Global Const ALERR_CAPS_DATACODE_STRING = -2372           '  Invalid .CAP DataCode setting.
Global Const ALERR_CAPS_DATAOFFSET_STRING = -2373         '  Invalid .CAP DataOffset setting.
Global Const ALERR_CAPS_DATASPAN_STRING = -2374           '  Invalid .CAP DataSpan setting.
Global Const ALERR_CAPS_FIFOSIZE_STRING = -2375           '  Invalid .CAP FifoSize setting.
Global Const ALERR_CAPS_DATARANGE_STRING = -2376          '  Invalid .CAP DataRange setting.
Global Const ALERR_CAPS_OUTPUTCONFIG_STRING = -2377       '  Invalid .CAP OutputConfig setting.
Global Const ALERR_CAPS_MAXEXPPANELS_STRING = -2378       '  Invalid .CAP MaxNumExpPanels setting.
Global Const ALERR_CAPS_EXPPANEL_STRING = -2379           '  Invalid .CAP ExpPanel setting.
Global Const ALERR_CAPS_MAXEXPPANELS_MAX = -2380          '  Invalid .CAP MaxNumExpPanels to High.
Global Const ALERR_CAPS_BYTEPERSMPL_STRING = -2385        '  Invalid .CAP BytesPerSample setting.
Global Const ALERR_CAPS_MINPOSTSAMPLE_STRING = -2385      '  Invalid .CAP MinPostSamples setting.
Global Const ALERR_CAPS_MAXPOSTSAMPLE_STRING = -2383      '  Invalid .CAP MaxPostSamples setting.
Global Const ALERR_CAPS_GATESRC_STRING = -2384            '  Invalid .CAP GateSource setting.
Global Const ALERR_CAPS_GATESRCLEVEL_STRING = -2385       '  Invalid .CAP GateSourceLevel setting.
Global Const ALERR_CAPS_BURSTMODE_STRING = -2386          '  Invalid .CAP BurstMode setting.
Global Const ALERR_CAPS_SIGNALPATH_STRING = -2387         '  Invalid .CAP SignalPath setting.
Global Const ALERR_CAPS_INPUTCONFIG_STRING = -2388        '  Invalid .CAP InputConfig setting.
Global Const ALERR_CAPS_DATAMASK_STRING = -2389           '  Invalid .CAP DataMask setting.
Global Const ALERR_CAPS_FILTERTYPE_STRING = -2390         '  Invalid .CAP FilterType setting.
Global Const ALERR_CAPS_MINFILTERFREQ_STRING = -2391      '  Invalid .CAP MinFilterFreeq setting.
Global Const ALERR_CAPS_MAXFILTERFREQ_STRING = -2392      '  Invalid .CAP MaxFilterFreeq setting.
Global Const ALERR_CAPS_HANDSHAKE_STRING = -2393          '  Invalid .CAP HandShake setting.
Global Const ALERR_CAPS_PORTRESOLUTION_STRING = -2394     '  Invalid .CAP PortResolution setting.
Global Const ALERR_CAPS_MINPORTMASK_STRING = -2395        '  Invalid .CAP MinPortMask setting.
Global Const ALERR_CAPS_MAXPORTMASK_STRING = -2396        '  Invalid .CAP MaxPortMask setting.

' *********** CONFIGURATION FILE ***********
Global Const ALERR_CON_FILEEXIST = -3000                  '  The Configuration (.CON) can not be found.
Global Const ALERR_CON_FILE_MAXSTRING = -3001             '  The (.CON) file string exceeds the
                                                          '  maximum allowed length.
Global Const ALERR_CON_FILE_STRPTR = -3002                '  Invalid .CON file string pointer.
Global Const ALERR_CON_BOARDSECTION_STRPTR = -3003        '  Invalid .CON board section pointer.
Global Const ALERR_CON_BOARDSECTION_STRING = -3004        '  Invalid .CON board section string
Global Const ALERR_CON_BOARDID_SAME = -3005               '  Invalid .CON BoardId setting.
Global Const ALERR_CON_BOARDID_RANGE = -3006              '  Invalid .CON BoardId setting.
Global Const ALERR_CON_IOBASEADDR_STRING = -3007          '  Invalid .CON IoBaseAddr setting.
Global Const ALERR_CON_BOARDCAPSFILE_STRING = -3008       '  Invalid .CON capabilities file setting.
Global Const ALERR_CON_DRVPATH_STRING = -3009             '  Invalid .CON driver Path setting.
Global Const ALERR_CON_SYSTEMDRV_STRING = -3010           '  Invalid .CON system driver name setting.

' *********** DEVICE SUBSYSTEMS CHANNELS ***********
Global Const ALERR_CHANLIST_LISTTYPE = -4000              '  Invalid Channel list struct list lType,
                                                          '   is it an Array or String list.
Global Const ALERR_CHANLIST_STRPTR = -4001                '  Invalid Channel list string pointer.
Global Const ALERR_CHANLIST_STRING = -4002                '  Invalid Channel list string.
Global Const ALERR_CHANLIST_MAXSTRLEN = -4003             '  Invalid Channel list string length.
Global Const ALERR_CHANLIST_ARRAYPTR = -4004              '  Invalid Channel list array pointer.
Global Const ALERR_CHANLIST_ARRAY_LENTHPTR = -4005        '  Invalid Channel list array length pointer.
Global Const ALERR_CHANLIST_MAXARRAYLEN = -4006           '  Invalid Channel list array length.
Global Const ALERR_CHANLIST_MINCHAN = -4007               '  Invalid Channel in list
Global Const ALERR_CHANLIST_MAXCHAN = -4008               '  Invalid Channel in list
Global Const ALERR_CHANLIST_NONSEQ = -4009                '  Non-sequential Channels are not supported.

Global Const ALERR_GLOBALGAIN_STRPTR = -4010              '  Invalid Global Gain string pointer.
Global Const ALERR_GLOBALGAIN_GAIN = -4011                '  Invalid Gain type.

Global Const ALERR_CHANGAINLIST_LISTTYPE = -4050          '  Invalid Channel list struct list lType,
                                                          '   is it an Array or String list.
Global Const ALERR_CHANGAINLIST_STRPTR = -4051            '  Invalid Channel list string pointer.
Global Const ALERR_CHANGAINLIST_STRING = -4052            '  Invalid Channel list string.
Global Const ALERR_CHANGAINLIST_MAXSTRLEN = -4053         '  Invalid Channel list string length.
Global Const ALERR_CHANGAINLIST_ARRAYPTR = -4054          '  Invalid Channel list array pointer.
Global Const ALERR_CHANGAINLIST_ARRAY_LENTHPTR = -4055    '  Invalid Channel list array length pointer.
Global Const ALERR_CHANGAINLIST_MAXARRAYLEN = -4056       '  Invalid Channel list array length.
Global Const ALERR_CHANGAINLIST_MINCHAN = -4057           '  Invalid Channel in list
Global Const ALERR_CHANGAINLIST_MAXCHAN = -4058           '  Invalid Channel in list
Global Const ALERR_CHANGAINLIST_NONSEQ = -4059            '  Non= -sequential Channels are not supported.
Global Const ALERR_CHANGAINLIST_SYNTAX = -4060            '  Invalid ChanGainList syntax
Global Const ALERR_CHANGAINLIST_ARBGAINS = -4061          '  Arbitrary Gains are not supported.
Global Const ALERR_CHANGAINLIST_GAINTYPE = -4062          '  Invalid Gain type

' *********** DEVICE SUBSYSTEMS EXPANSION PANEL GAINS ***********
Global Const ALERR_EXPPANELGAINLIST_LISTTYPE = -4100         '  Invalid ExpPanelGainList structure list lType
Global Const ALERR_EXPPANELGAINLIST_STRPTR = -4101           '  Invalid ExpPanelGainList string pointer.
Global Const ALERR_EXPPANELGAINLIST_STRING = -4102           '  Invalid ExpPanelGainList string.
Global Const ALERR_EXPPANELGAINLIST_MAXSTRLEN = -4103        '  Invalid ExpPanelGainList string length.
Global Const ALERR_EXPPANELGAINLIST_GAINSETTING = -4104      '  Invalid ExpPanelGainList gain setting.
Global Const ALERR_EXPPANELGAINLIST_ARRAYPTR = -4105         '  Invalid ExpPanelGainList array pointer.
Global Const ALERR_EXPPANELGAINLIST_ARRAY_LENGTHPTR = -4106  '  Invalid ExpPanelGainList array length pointer.
Global Const ALERR_EXPPANELGAINLIST_MAXARRAYLEN = -4107      '  Invalid ExpPanelGainList array length.
Global Const ALERR_EXPPANELGAINLIST_MINCHAN = -4108          '  Invalid ExpPanelGainList channel.
Global Const ALERR_EXPPANELGAINLIST_MAXCHAN = -4109          '  Invalid ExpPanelGainList channel.
Global Const ALERR_EXPPANELGAINLIST_SYNTAX = -4110           '  Invalid ExpPanelGainList syntax.

' *********** * DEVICE SUBSYSTEMS EXPANSION PANEL ***********
Global Const ALERR_EXPPANELLIST_LISTTYPE = -4200             '  Invalid ExpPanelList structure list lType
Global Const ALERR_EXPPANELLIST_STRPTR = -4201               '  Invalid ExpPanelList string pointer.
Global Const ALERR_EXPPANELLIST_STRING = -4202               '  Invalid ExpPanelList string.
Global Const ALERR_EXPPANELLIST_MAXSTRLEN = -4203            '  Invalid ExpPanelList string length.
Global Const ALERR_EXPPANELLIST_SETTING = -4204              '  Invalid ExpPanelList gain setting.
Global Const ALERR_EXPPANELLIST_ARRAYPTR = -4205             '  Invalid ExpPanelList array pointer.
Global Const ALERR_EXPPANELLIST_ARRAY_LENGTHPTR = -4206      '  Invalid ExpPanelList array length pointer.
Global Const ALERR_EXPPANELLIST_MAXARRAYLEN = -4207          '  Invalid ExpPanelList array length.
Global Const ALERR_EXPPANELLIST_MAXPANELS = -4208            '  Invalid Number of ExpPanels specified.
Global Const ALERR_EXPPANELLIST_PANELTYPE = -4209            '  Invalid ExpPanelGainList panel type.

' *********** DEVICE SUBSYSTEMS THERMOUCOUPLES ***********
Global Const ALERR_CJLIST_LISTTYPE = -4401         '  Invalid CJ structure list lType
Global Const ALERR_CJLIST_STRPTR = -4402           '  Invalid CJ string pointer.
Global Const ALERR_CJLIST_STRING = -4403           '  Invalid CJ string.
Global Const ALERR_CJLIST_MAXSTRLEN = -4404        '  Invalid CJ string length.
Global Const ALERR_CJLIST_ARRAYPTR = -4405         '  Invalid CJ array pointer.
Global Const ALERR_CJLIST_ARRAY_LENGTHPTR = -4406  '  Invalid CJ array length pointer.
Global Const ALERR_CJLIST_MAXARRAYLEN = -4407      '  Invalid CJ array length.
Global Const ALERR_CJLIST_ARBCJ = -4408            '  Arbitrary CJs are not supported.
Global Const ALERR_CJLIST_MINCHAN = -4409          '  Invalid CJ channel specified.
Global Const ALERR_CJLIST_MAXCHAN = -4410          '  Invalid CJ channel specified.
Global Const ALERR_CJLIST_CJTYPE = -4411           '  Invalid CJ type
Global Const ALERR_CJLIST_SYNTAX = -4412           '  Invalid CJ list syntax
Global Const ALERR_GLOBALCJ_STRPTR = -4413         '  Invalid global CJ string pointer.
Global Const ALERR_GLOBALCJ_CJTYPE = -4414         '  Invalid global CJ type

' *********** TRIGGERS ***********
Global Const ALERR_TRIGGERMODE_UNSUPPORTED = -4500      '  Trigger Mode is not supported.
Global Const ALERR_TRIGGERMODE_OPTION = -4501           '  Specified trigger mode source is not supported.
Global Const ALERR_TRIGGER_RATELOW = -4502              '  Invalid trigger rate specified.
Global Const ALERR_TRIGGER_RATEHIGH = -4503             '  Invalid trigger rate specified.
Global Const ALERR_TRIGGER_MINPOSTSAMPLECOUNT = -4504   '  Invalid post sample count specified.
Global Const ALERR_TRIGGER_MAXPOSTSAMPLECOUNT = -4505   '  Invalid post sample count specified.
Global Const ALERR_TRIGGER_POSTSMPLCNT_BUFFSIZE = -4506 '  Specified Post sample counts > bufferSize.

' *********** TRIGGER SOURCES ***********
Global Const ALERR_TRIGGERSOURCE_UNSUPPORTED = -4510   '  Trigger sources is not supported.
Global Const ALERR_TRIGGERSOURCE_OPTION = -4507        '  Specified Trigger source is not supported.

' *********** TRIGGER SIGNALS ***********
Global Const ALERR_TRIGGERSOURCESIGNAL_UNSUPPORTED = -4508   '  Triggering is not supported.
Global Const ALERR_TRIGGERSOURCESIGNAL_OPTION = -4509        '  Specified trigger signal source is not supported.

' *********** CLOCKING ***********
Global Const ALERR_CLOCKING_UNSUPPORTED = -4600        '  Clocking is not supported.
Global Const ALERR_CLOCKING_OPTION = -4601             '  Specified Clock option is not supported.
Global Const ALERR_CLOCKING_RATELOW = -4602            '  Invalid clock rate specified.
Global Const ALERR_CLOCKING_RATEHIGH = -4603           '  Invalid clock rate specified.

' *********** CLOCK SIGNALS ***********
Global Const ALERR_CLOCKSIGNAL_UNSUPPORTED = -4604     '  Clocking is not supported.
Global Const ALERR_CLOCKSIGNAL_OPTION = -4605          '  Specified Clock option is not supported.

' *********** DATA CODE ***********
Global Const ALERR_DATACODE_UNSUPPORTED = -4700        ' Data Coding is not supported.
Global Const ALERR_DATACODE = -4701                    '  Specified Data Code option is not valid.

' *********** DATA OFFSET ***********
Global Const ALERR_DATAOFFSET_UNSUPPORTED = -4800      '  Data Offset is not supported.
Global Const ALERR_DATAOFFSET = -4801                  '  Specified Data Offset option is not valid.

' *********** DMA ***********
Global Const ALERR_DMA_MODES_UNSUPPORTED = -4900       '  DMA Modes are not supported.
Global Const ALERR_DMA_MODE = -4901                    '  Specified DMA Modes option is not valid.
Global Const ALERR_DMA_CHANS_UNSUPPORTED = -4902       '  DMA Channels are not supported.
Global Const ALERR_DMA_CHAN = -4903                    '  Specified DMA Channel option is not valid.
Global Const ALERR_DMA_INUSE = -4904                   '  Specified DMA Channel is already in use.
Global Const ALERR_SETDMASTATUS_FLAG = -4905           '  The status flag specified is unknown.

' *********** INTERRUPTS ***********
Global Const ALERR_IRQ_LEVELS_UNSUPPORTED = -5000      '  IRQ Levels are not supported.
Global Const ALERR_IRQ_LEVEL = -5001                   '  Specified IRQ Level option is not valid.
Global Const ALERR_IRQ_INUSE = -5002                   '  Specified IRQ Level is already in use.
Global Const ALERR_SETIRQSTATUS_FLAG = -5003           '  The status flag specified is unknown.
Global Const ALERR_SETIRQSTATUS_OWNER = -5004          '  Invalid IRQ owner setting status flags

' *********** SIGNAL PATHS ***********
Global Const ALERR_SIGNALPATH_UNSUPPORTED = -5100      '  Signal Paths are not supported.
Global Const ALERR_SIGNALPATH = -5101                  '  Specified Signal Path option is not valid.


' *********** DATA TRANSFER METHOD ***********
Global Const ALERR_DTM_UNSUPPORTED = -5200      '  DTM Methods are not supported.
Global Const ALERR_DTM = -5201                  '  Specified DTM Method option is not valid.
 
 
' *********** CYCLE MODE ***********
Global Const ALERR_CM_UNSUPPORTED = -5300       '  CM Methods are not supported.
Global Const ALERR_CM = -5301                   '  Specified CM option is not valid.
Global Const ALERR_CM_NUMBUFFERS = -5302        '  Selected CM option is not valid
                                                '  with the number of buffers specified.
                                                '  i.e. continuous with 1 buffer
                                        
' *********** DATA SPAN ***********
Global Const ALERR_DATASPAN_UNSUPPORTED = -5400        '  Data Span is not supported.
Global Const ALERR_DATASPAN = -5401                    '  Specified Data Span option is not valid.

' *********** DATA RANGE ***********
Global Const ALERR_DATARANGE_UNSUPPORTED = -5500       '  Data Range is not supported.
Global Const ALERR_DATARANGE = -5501                   '  Specified Data Range option is not valid.


' *********** INPUT CONFIG ***********
Global Const ALERR_INPUTCONFIG_UNSUPPORTED = -5600     '  Signal Paths are not supported.
Global Const ALERR_INPUTCONFIG = -5601                 '  Specified Signal Path option is not valid.

' *********** OUTPUT CONFIG ***********
Global Const ALERR_OUTPUTCONFIG_UNSUPPORTED = -5700    '  Signal Paths are not supported.
Global Const ALERR_OUTPUTCONFIG = -5701                '  Specified Signal Path option is not valid.


' *********** BUFFER NOTIFICATION METHOD ***********
Global Const ALERR_SETBUFFDONEHANDLER_UNSUPPORTED = -5800       '  Buffer Notification Methods are not supported.
Global Const ALERR_SETBUFFDONEHANDLER_METHOD = -5801            '  Specified buffer Notification Method option is not valid.
Global Const ALERR_SETBUFFDONEHANDLERMSG_UNSUPPORTED = -5802    '  Buffer PostMessage Notification are not supported.
Global Const ALERR_SETBUFFDONEHANDLERFUNC_UNSUPPORTED = -5803   '  Buffer CallBack Notification's are not supported.

' *********** START DEVICE ***********
Global Const ALERR_DEVICE_BUSY = -5900                 '  The device is already running.
Global Const ALERR_DEVICE_UNINITIALIZED = -5901        '  The device requires initialization
                                                       '  before a StartDevice command.
                                                                                           
'*********** DATA BUFFER CONTROL ERRORS ***********
Global Const ALERR_BUFFER_HANDLER = -6000              '  Invalid handler specified
Global Const ALERR_BUFFER_SIZE = -6001                 '  Invalid buffer size specified
Global Const ALERR_BUFFER_NUMBEROF = -6002             '  Invalid number of buffers specified
Global Const ALERR_BUFFER_TYPE = -6003                 '  Invalid buffer type specified
Global Const ALERR_BUFFER_NOTIFY_METHOD = -6004        '  Invalid buffer notification method specified
Global Const ALERR_BUFFER_NOTSUPPORTED = -6005         '  Buffer(s) are not supported on this LHLD
Global Const ALERR_BUFFER_POINTER = -6006              '  Buffer pointer equal to NULL
Global Const ALERR_BUFFER_ERROR = -6007                '  An error condition occurred in the
                                                       '   previous buffer making the next
                                                       '   buffer unavailable.
Global Const ALERR_DONEBUFFER_NOTREADY = -6008         '  The next buffer has not completed
Global Const ALERR_BUFFER_STARTPOINT = -6009           '  The specified buffer StartPoint position number is
                                                       '   out of range for the available buffer size.
Global Const ALERR_BUFFER_MAXCOUNT = -6010             '  The specified number of buffer counts exceeds the
                                                       '   available buffer size.
Global Const ALERR_BUFFER_STATUS_PTR = -6011           '  Invalid LPDATABUFFSTATUS specified
Global Const ALERR_BUFFER_NUMBER = -6012               '  Ivalid buffer number specified
Global Const ALERR_BUFFER_INTERNAL = -6013             '  Unable to locate specified buffer
                                                       
'*********** BURST MODE CONTROL ERRORS ***********
Global Const ALERR_BURSTMODE_UNSUPPORTED = -7000       '  Burst mode is not supported on this LHLD
Global Const ALERR_BURSTMODE_OPTION = -7001            '  Invalid burst mode specified
Global Const ALERR_BURST_RATELOW = -7002               '  Burst mode rate to low for this LHLD
Global Const ALERR_BURST_RATEHIGH = -7003              '  Burst mode rate to high for this LHLD
Global Const ALERR_BURST_MINLENGTH = -7004             '  Burst mode length to low for this LHLD
Global Const ALERR_BURST_MAXLENGTH = -7005             '  Burst mode length to high for this LHLD
                                                                                           
' *********** GATING ***********
Global Const ALERR_GATING_UNSUPPORTED = -8000          '  Gating is not supported.
Global Const ALERR_GATING_OPTION = -8001               '  Specified Gate option is not supported.
Global Const ALERR_SETSWGATE_UNSUPPORTED = -8002       '  SetSwGate function is not supported.
Global Const ALERR_GETSWGATE_UNSUPPORTED = -8003       '  GetSwGate function is not supported.

' *********** GATE LEVELS ***********
Global Const ALERR_GATELEVELS_UNSUPPORTED = -9000      '  Gate levels is not supported.
Global Const ALERR_GATELEVEL_OPTION = -9001            '  Specified Gate level option is not supported.

' *********** DRIVERS ***********
Global Const ALERR_DRV_NOT_LOADED = -10002                   '  The board's device driver is not loaded
Global Const ALERR_DRV_ADDR_STRUCT_PTR = -10004              '  Invalid Driver address struct pointer.

Global Const ALERR_DRV_STOPDEV_ADDR_PTR = -10005             '  Driver StopDevice function not found.
Global Const ALERR_DRV_DTM_ADDR_PTR = -10006                 '  Driver DataTransMethod function not found.
Global Const ALERR_DRV_CM_ADDR_PTR = -10007                  '  Driver CycleMode function not found.
Global Const ALERR_DRV_SETDMA_ADDR_PTR = -10008              '  Driver SetDma function not found.
Global Const ALERR_DRV_SETIRQ_ADDR_PTR = -10009              '  Driver SetIrq function not found.
Global Const ALERR_DRV_INIT_ADDR_PTR = -10010                '  Driver InitAddress function not found.
Global Const ALERR_DRV_SETCHANGAIN_ADDR_PTR = -10011         '  Driver SetChanGain function not found.
Global Const ALERR_DRV_SETCJ_ADDR_PTR = -10012               '  Driver SetCj function not found.
Global Const ALERR_DRV_SETBURSTMODE_ADDR_PTR = -10013        '  Driver SetBurstMode function not found.
Global Const ALERR_DRV_SETCLKMODE_ADDR_PTR = -10014          '  Driver SetClkMode function not found.
Global Const ALERR_DRV_SETCLKSRC_ADDR_PTR = -10015           '  Driver SetClkSrc function not found.
Global Const ALERR_DRV_SETCLKSRCSIG_ADDR_PTR = -10016        '  Driver SetClkSrcSig function not found.
Global Const ALERR_DRV_SETTRIGMODE_ADDR_PTR = -10017         '  Driver SetTrigMode function not found.
Global Const ALERR_DRV_SETTRIGSRC_ADDR_PTR = -10018          '  Driver SetTrigSrc function not found.
Global Const ALERR_DRV_SETTRIGSRCSIG_ADDR_PTR = -10019       '  Driver SetTrigSrcSig function not found.
Global Const ALERR_DRV_SETINPUT_ADDR_PTR = -10020            '  Driver SetInputConfig function not found.
Global Const ALERR_DRV_SETDATACODE_ADDR_PTR = -10021         '  Driver SetDataCode function not found.
Global Const ALERR_DRV_SETDATAOFFSET_ADDR_PTR = -10022       '  Driver SetDataOffset function not found.
Global Const ALERR_DRV_SETDATASPAN_ADDR_PTR = -10023         '  Driver SetDataSpan function not found.
Global Const ALERR_DRV_SETSIGNALPATH_ADDR_PTR = -10024       '  Driver SetSignalPath function not found.
Global Const ALERR_DRV_SETDATARANGE_ADDR_PTR = -10025        '  Driver SetDataRange function not found.
Global Const ALERR_DRV_SETOUTPUTCONFIG_ADDR_PTR = -10026     '  Driver SetOutputConfig function not found.
Global Const ALERR_DRV_SETBUFFERS_ADDR_PTR = -10027          '  Driver SetBuffers function not found.
Global Const ALERR_DRV_SETDAOUTPUT_ADDR_PTR = -10028         '  Driver SetDaOutput function not found.
Global Const ALERR_DRV_BUFFERNOTIFYMETHOD_ADDR_PTR = -10029  '  Driver SetBuffNotifyMethod function not found.
Global Const ALERR_DRV_SETPOSTSMPLCOUNTS_ADDR_PTR = -10030   '  Driver SetOutputConfig function not found.
Global Const ALERR_DRV_STARTDEV_ADDR_PTR = -10031            '  Driver StartDevice function not found.
Global Const ALERR_DRV_GETDEVSTATUS_ADDR_PTR = -10032        '  Driver GetDeviceStatus function not found.
Global Const ALERR_DRV_DIGINPUT_ADDR_PTR = -10033            '  Driver Digital Input function not found.
Global Const ALERR_DRV_DIGBITSTEST_ADDR_PTR = -10034         '  Driver Digital Bit Test function not found.
Global Const ALERR_DRV_DIGOUTPUT_ADDR_PTR = -10035           '  Driver Digital Output function not found.
Global Const ALERR_DRV_SETGATESRC_ADDR_PTR = -10036          '  Driver SetGateSrc function not found.
Global Const ALERR_DRV_SETGATESRCLEVEL_ADDR_PTR = -10037     '  Driver SetGateSrcLevel function not found.
Global Const ALERR_DRV_SETSWGATE_ADDR_PTR = -10038           '  Driver SetSWGate function not found.
Global Const ALERR_DRV_GETSWGATE_ADDR_PTR = -10039           '  Driver GetSWGate  function not found.
Global Const ALERR_DRV_BOARDHWID_ADDR_PTR = -10040           '  Driver GetBoardID function not found.
Global Const ALERR_DRV_BOARDHWVER_ADDR_PTR = -10041          '  Driver GetBoardVer function not found.
Global Const ALERR_DRV_DRIVERVER_ADDR_PTR = -10042           '  Driver GetDrvVer function not found.
Global Const ALERR_DRV_BOARDERROR_ADDR_PTR = -10043          '  Driver GetBrdError function not found.
Global Const ALERR_DRV_BUFFERMESSAGEHANDLER_ADDR_PTR = -10044  '  Driver SetBuffmessagehandler function not found.
Global Const ALERR_DRV_BUFFERCALLBACKFUNC_ADDR_PTR = -10045    '  Driver SetBuffcallbackfunc function not found.
Global Const ALERR_DRV_DEMUXDATA_ADDR_PTR = -10046           '  Driver DemuxData function not found.
Global Const ALERR_DRV_DEMUXDATASET_ADDR_PTR = -10047        ' Driver DemuxDataSet function not found.
Global Const ALERR_DRV_SETFILTERTYPE_ADDR_PTR = -10048       ' Driver SetFilterType function not found.
Global Const ALERR_DRV_SETHANDSHAKE_ADDR_PTR = -10049        ' Driver SetHandShake function not found.
Global Const ALERR_DRV_SETPORTRESOLUTION_ADDR_PTR = -10050   ' Driver SetPortResolution function not found.
Global Const ALERR_DRV_SETERRONTRIGOVERRUN_ADDR_PTR = -10051 ' Driver SetErrorOnTriggerOverrun function not found.
Global Const ALERR_DRV_SETPORTCONTROL_ADDR_PTR = -10052      ' Driver SetPortControl function not found.


' *********** DEVICE DRIVER HANDLES ***********
Global Const ALERR_LHDRVSUBSYS = -10100          '  The LHDRVSUBSYS specified does not exist
Global Const ALERR_LHDRVSUBSYS_MAX = -10101      '  The maximum LHDRVSUBSYS have already been allocated

' *********** RUNTIME ERRORS ***********
Global Const ALERR_RELEASE_RUNNING = -10200      '  An attempt to release the LHLD was made while
                                                 '  the LHLD was running.
' *********** FILTERS ***********
Global Const ALERR_FILTERS_UNSUPPORTED = -10300  '  Filtering is not supported.
Global Const ALERR_FILTERS_OPTION = -10301       '  Specified Filter option is not supported.
Global Const ALERR_FILTERS_FREQLOW = -10302      '  Specified Filter freq. is to low for this LHLD
Global Const ALERR_FILTERS_FREQHIGH = -10303     '  Specified Filter freq. is to high for this LHLD

' *********** HANDSHAKING ***********
Global Const ALERR_HANDSHAKING_UNSUPPORTED = -10400  '  HandShaking is not supported.
Global Const ALERR_HANDSHAKE_OPTION = -10401         '  Specified HandShake option is not supported.

' *********** PORT RESOLUTION ***********
Global Const ALERR_PORTRESOLUTION_UNSUPPORTED = -10500  '  PortResolution is not supported.
Global Const ALERR_PORTRESOLUTION_OPTION = -10501       '  Specified PortResolution option is not supported.
Global Const ALERR_PORTMASK_MINMASK = -10502            '  Specified PortMask min. for this LHLD
Global Const ALERR_PORTMASK_MAXMASK = -10503            '  Specified PortMask max. for this LHLD
Global Const ALERR_PORTCONTROL_STRUCT_PTR = -10504      'Invalid Port control structure pointer.


' *********** ENVIRONMENT SPECIFIC ERROR CODES ***********

Global Const ALERR_LOADLIBRARY_ERROFFSET = -100000   '  ADLIB ERROR CODE OFFSET.

Global Const ALERR_LOADLIBRARY = -100000             '  System was out of memory, executable file
                                                     '   was corrupt, or relocation's were invalid.
Global Const ALERR_LOADLIBRARY_FILE = -100002        '  File was not found.
Global Const ALERR_LOADLIBRARY_PATH = -100003        '  Path was not found.
Global Const ALERR_LOADLIBRARY_LINK = -100005        '  Attempt was made to dynamically link to a
                                                     '   task, or there was a sharing or
                                                     '   network protection error.
Global Const ALERR_LOADLIBRARY_DATASEG = -100006     '  Library required separate data segments for
                                                     '   each task.
Global Const ALERR_LOADLIBRARY_MEM = -100008         '  There was insufficient memory to start the
                                                     '   application.
Global Const ALERR_LOADLIBRARY_VER = -100010         '  Windows version was incorrect.
Global Const ALERR_LOADLIBRARY_INV = -100011         '  Executable file was invalid. Either it was
                                                     '   not a Windows application or there was an
                                                     '   error in the .EXE image.
Global Const ALERR_LOADLIBRARY_OPSYS = -100012       '  Application was designed for a different
                                                     '   operating system.
Global Const ALERR_LOADLIBRARY_DOS40 = -100013       '  Application was designed for MSDOS 4.0.
Global Const ALERR_LOADLIBRARY_UNKNOWN = -100014     '  Type of executable file was unknown.
Global Const ALERR_LOADLIBRARY_REALMODE = -100015    '  Attempt was made to load a real mode
                                                     '   application (developed for an earlier
                                                     '   version of Windows).
Global Const ALERR_LOADLIBRARY_SECONDINST = -100016  '  Attempt was made to load a second
                                                     '   instance of an executable file containing
                                                     '   multiple data segments that were not marked
                                                     '   read only.
Global Const ALERR_LOADLIBRARY_COMPRESSED = -100019  '  Attempt was made to load a compressed
                                                     '   executable file. The file must be
                                                     '   decompressed before it can be loaded.
Global Const ALERR_LOADLIBRARY_DLLMISSING = -100020  '  Dynamic link library (DLL) file was
                                                     '   invalid. One of the DLLs required to run
                                                     '   this application was corrupt.
Global Const ALERR_LOADLIBRARY_32BITREQ = -100021    '  Application requires Microsoft Windows
                                                     '   32= bit extensions.

 


' *********** ADLIB INTERNAL ERROR CODES ***********
Global Const ALERR_INTERNAL_ISARBITRARY_PARAMETER = -200000     '  Parameter validation failed
Global Const ALERR_INTERNAL_ISNUMSEQLIST_PARAMETER = -200001    '  Parameter validation failed


