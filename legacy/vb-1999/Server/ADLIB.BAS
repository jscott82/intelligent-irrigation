Attribute VB_Name = "Adlib"
'
'COPYRIGHT (C) 1997 ADAC Corporation
'All Rights Reserved
'
'FILENAME:  adlib.bas
'CREATED:   09/11/97
'AUTHOR:    SOR
'
'DESCRIPTION: ADLIB Function Library, "AdlVb32.dll" declarations
'             for Microsoft VisualBasic 5.0
'
'
' DATE      BY   Ver.   REVISION
' ----      --   ----   --------
' 09/11/97  SOR  1.00   CREATION
'
'
'
' Common ADLIB argument types and their equivalent declaration in Visual Basic
'
'  If ADLIB the argument is:       Declare it as:
'       ERRNUM                      As Long
'       LHLD                        As Long
'       HBRDINST                    As Long
'       DEVICEID                    As Long
'       DRVDEVICEID                 As Long
'       BRDID                       As Long
'       STATUS                      As Long
'       DEVSTATUS                   As Long
'       BOARDHWID                   As Double
'       BOARDHWVER                  As Double
'       DRIVERVER                   As Double
'
'       CHANLIST                    As Struct
'       EXPPANELLIST                As Struct
'       EXPPANELGAINLIST            As Struct
'       CJLIST                      As Struct
'       CLOCK                       As Struct
'       TRIGGER                     As Struct
'       BURST                       As Struct
'       GATE                        As Struct
'       DATABUFFSTATUS              As Struct

'
'
'
' Avaliable Device Types
'
Global Const ADL_ADC = "ADC"
Global Const ADL_DAC = "DAC"
Global Const ADL_DIN = "DIN"
Global Const ADL_DOT = "DOT"
Global Const ADL_COUNTER = "COUNTER"

'
'
' Common Flags
'
Global Const NON_ARB = 0
Global Const ARB = 1

Global Const NOT_SUPPORTED = -1
Global Const SUPPORTED = 1

Global Const DISABLED = 0
Global Const ENABLED = 1

Global Const NONE = 0

Global Const NO = 0
Global Const YES = 1

Global Const COMPLETED = 1
Global Const IMMEDIATE = 2

'
' Device Status Flags
'
Global Const DEVICE_NOTBUSY = 0
Global Const DEVICE_BUSY = 1
Global Const DEVICE_UNINITIALIZED = 0
Global Const DEVICE_INITIALIZED = 1

'
' Channel Status Flags
'
Global Const NON_SEQUENTIAL_CHANNELS = 0
Global Const SEQUENTIAL_CHANNELS = 1

'
' Gain Status Flags
'
Global Const NON_ARB_GAINS = NON_ARB
Global Const ARB_GAINS = ARB
  
'
' CJ Status Flags
'
Global Const NON_ARB_CJ = NON_ARB
Global Const ARB_CJ = ARB

'
'  Error Function Control Flags
'
Global Const DISALLOW_REINIT = 0
Global Const ALLOW_REINIT = 1
Global Const DISALLOW_RELEASE = 0
Global Const ALLOW_RELEASE = 1

'
'   Sampling Rate Unit Flags
'
Global Const AL_HERTZ = 1
Global Const AL_TICS = 2

'
'   Data Unit Flags
'
Global Const AL_VOLTS = 1
Global Const AL_RAWDATA = 2
Global Const AL_CURRENT = 4

'
'   Port Resoulution Flags
'
Global Const AL_8BIT = "8"
Global Const AL_16BIT = "16"

'
'   GATE MODES
'
Global Const AL_AND = &H1&
Global Const AL_OR = &H2&
Global Const AL_NOR = &H4&
Global Const AL_NAND = &H8&

'
' Data Transfer methods Flags
'
Global Const AL_DTM_SOFTWARE = "software"
Global Const AL_DTM_DMA = "dma"
Global Const AL_DTM_IRQ = "interrupt"
Global Const AL_DTM_C40PORT = "c40port"

'
' Notification Method Flags
'
Global Const AL_CHECK_BUFFER = "check_buffer"
Global Const AL_POSTMESSAGE = "post_message"

'
' Cycle Mode Flags
'
Global Const AL_SINGLE_CYCLE = "single_cycle"
Global Const AL_CONTINUOUS_CYCLE = "continuous_cycle"

'
'
'  Avaliable List types and limits
'
Global Const STRING_LIST = 1
Global Const ARRAY_LIST = 2

Global Const MAX_OPTIONS_NAME_STR = 80

Global Const MAX_CHANLIST_STRLEN = 640
Global Const MAX_CHANGAINLIST_STRLEN = 640
Global Const MAX_CJLIST_STRLEN = 640
Global Const MAX_EXPPANELLIST_STRLEN = 640
Global Const MAX_EXPPANELLIST_GAIN_STRLEN = 640

Global Const MAX_CHANLIST_ARRAYLEN = 256
Global Const MAX_CHANGAINLIST_ARRAYLEN = 256
Global Const MAX_CJLIST_ARRAYLEN = 256
Global Const MAX_EXPPANELLIST_ARRAYLEN = 256
Global Const MAX_EXPPANELLIST_GAIN_ARRAYLEN = 256


'
' API Structures
'
'
Type CHANLIST
    lType As Long               ' 0 = Not Defined
                                ' 1 = Use string list
                                ' 2 = Use array of longs
                                   
    achChannelList As String * MAX_CHANLIST_STRLEN

    lNumElements As Long
    alChannelList(MAX_CHANLIST_ARRAYLEN) As Long
End Type


Type EXPPANELLIST
    lType As Long               ' 0 = Not Defined
                                ' 1 = Use string list
                                ' 2 = Use array of longs
                                   
    achPanelList As String * MAX_EXPPANELLIST_STRLEN

    lNumElements As Long
    alPanelList(MAX_EXPPANELLIST_ARRAYLEN) As Long
End Type


Type EXPPANELGAINLIST
    lType As Long               ' 0 = Not Defined
                                ' 1 = Use string list
                                ' 2 = Use array of longs
                                   
    achPanelGainList As String * MAX_EXPPANELLIST_GAIN_STRLEN

    lNumElements As Long
    alPanelGainList(MAX_EXPPANELLIST_GAIN_ARRAYLEN) As Long
End Type



 
' temperature units enumeration for Thermocouple
'
Global Const VOLTS = 0             ' return volts
Global Const Deg_C = 1             ' Celsius    degree
Global Const Deg_F = 2             ' Fahrenheit degree
Global Const Deg_K = 3             ' Kelvin     degree
Global Const Deg_R = 4             ' Rankine    degree
'
' thermocouple types enumeration
'
Global Const BNBS = 0
Global Const KNBS = 1
Global Const SNBS = 2
Global Const TNBS = 3
Global Const JNBS = 4
Global Const RNBS = 5
Global Const ENBS = 6
Global Const NNBS = 7
Global Const JDIN = 8
Global Const TDIN = 9
Global Const CHOS = 10             ' Hoskins Wo-5% Re vs Wo-26% Re

Type CJLIST
    lType As Long               ' 0 = Not Defined
                                ' 1 = Use string list
                                ' 2 = Use array of longs
                                   
    achCjList As String * MAX_CJLIST_STRLEN

    lNumElements As Long
    alCjList(MAX_CJLIST_ARRAYLEN) As Long
End Type
   

Type CLOCK
    achClkSrcName As String * MAX_OPTIONS_NAME_STR
        lClkSourceId As Long

        achClkSrcSignalName As String * MAX_OPTIONS_NAME_STR
        lClkSrcSignalId  As Long

        lClkRateUnits  As Long
        dClkRate As Double
End Type


Type TRIGGER
    achTrigModeName As String * MAX_OPTIONS_NAME_STR
        lTrigModeId As Long

    achTrigSrcName As String * MAX_OPTIONS_NAME_STR
        lTrigSrcId As Long
  
    achTrigSrcSignalName As String * MAX_OPTIONS_NAME_STR
        lTrigSrcSignalId As Long

        lTrigRateUnits As Long
        dTrigRate As Double
   
        lPostSampleCount As Long
End Type


Type BURST
        achBurstModeName As String * MAX_OPTIONS_NAME_STR
        lBurstModeId As Long
  
        lBurstRateUnits As Long
        dBurstRate As Double

        lBurstSamples As Long
End Type


Type GATE
        achGateSourceName As String * MAX_OPTIONS_NAME_STR
        lGateSourceId As Long

        lGateLevel As Long
End Type


Type FILTER
        achFilterTypeName As String * MAX_OPTIONS_NAME_STR
        lFilterTypeId As Long
  
        dFilterFreq As Double

End Type


Type A5600PORT
  
        lDebounce As Long                  'DISABLED, ENABLED
        'Special digital input control for the 5600 series
        lPortModeSpecification As Long     'DISABLED, AND, OR
        lPatternLatch As Long              'DISABLED, ENABLED
        lDataPathPolarity As Long          'DataPathPolarity allows each bit for PortA to be individualy inverted.
                                        'If the associated bit is set "1", data read from that bit on PortA will
                                        'be inverted. For detailed definitions see the 5600 manuals
                                        'ADVANCED PROGRAMMING TECHNIQUES. When the PortResolution=16,
                                        'PatternPolarity, PatternTransition and PatternMask are set in WORDs (0xFFFF).

        lSpecialIoControl As Long       'The SpecialIoControl is used for BIT CATCHER operation mode.
                                        'If the port is configured for InputConfig=BIT_CATCHER and the associated
                                        'bit is set "1", the port will return "0" for that bit until a "1" occurs
                                        'at the input. The port will then read back a "1" even if the "1" goes away.
                                        'When ADLIB reads the port, each bit enabled and in the "1" will automatically
                                        'be reset and ready for the next input transition.
                                        'For detailed definitions see the 5600 manuals ADVANCED PROGRAMMING TECHNIQUES.
                                        'When the PortResolution=16, PatternPolarity, PatternTransition and PatternMask
                                        'are set in WORDs (0xFFFF).

        
        lPatternPolarity As Long        'The PatternPolarity, PatternTransition and PatternMask define the match condition
        lPatternTransition As Long      'for the PatternModeSpec AND / OR modes.
        lPatternMask As Long            'For detailed definitions see the 5600 manuals ADVANCED PROGRAMMING TECHNIQUES.
                                        'When the PortResolution=16, PatternPolarity, PatternTransition and PatternMask
                                        'are set in WORDs (0xFFFF).

        lIgnoreIpError As Long          'Ignore subsequent match conditions
        lTimeConstant As Long           'Debounce TimeConstant = period(usec) / 2(usec)
                                        '                              1000us / 2us = 500
                                        'Valid 2 to 65535, a TimeConstant of 0=65536, whole numbers only
End Type


Type Port
        achPortResName As String * MAX_OPTIONS_NAME_STR
        lPortResId As Long

        lPortMask As Long
        
        PortControl As A5600PORT
        
End Type


'
' Data Buffer Structure
'
' Buffer Initialization
Global Const INIT_ALL_BUFFERS = -1

' Data Buffer types
Global Const POLLED_BUFFER = 1
Global Const DMA_BUFFER = 2
Global Const INTERRUPT_BUFFER = 3

' Buffer Done Flag
Global Const BUFFER_IDLE = 0
Global Const BUFFER_DONE = 1
Global Const BUFFER_INUSE = 2

' Buffer Status Flags
Global Const BUFFER_EMPTY = 1
Global Const BUFFER_INCOMPLETE = 2
Global Const BUFFER_COMPLETE = 4
Global Const BUFFER_FULL = 8

' Buffer Errors
Global Const BUFFER_STOPPED = 1
Global Const BUFFER_OVERRUN = 2
Global Const BUFFER_UNDERRUN = 4
Global Const BUFFER_NEXTBUSY = 8

' Buffer Status Selection Flags
Global Const IDLE_BUFFER = -100
Global Const DONE_BUFFER = -101
Global Const INUSE_BUFFER = -102

Type DATABUFFSTATUS
    lBufferType As Long         ' Data Buffer type.
                               
    lBufferSize As Long         ' Size of each buffer in samples.

    lBufferWrite As Long        ' Number of data samples in the buffer.
    lBufferRead As Long         ' Number of data samples obtained from the buffer.

    lTrigPoint As Long          ' App buffer position number of the trigger point.
    lTrigPointStart As Long     ' App buffer position number of the pre-trigger data.

    lDoneFlag As Long           ' Buffer complete flag
    lStatusFlags As Long        ' Current status
    lErrorFlags As Long         ' Buffer errors
  
    lBuffNum As Long            ' Buffer number ID
End Type
                        

' Environment
Declare Function AL_LoadEnvironment Lib "AdlVb32.dll" (ByVal lpConigFile As String) As Long
Declare Function AL_ReleaseEnvironment Lib "AdlVb32.dll" () As Long
Declare Function AL_SetEnvString Lib "AdlVb32.dll" (ByVal lpStr As String) As Long
Declare Function AL_GetEnvString Lib "AdlVb32.dll" (ByVal lpStr As String, ByVal lLenght As Long) As Long


' BOARD
Declare Function AL_GetBoardHardwareId Lib "AdlVb32.dll" (ByVal BRDID As Long) As Double
Declare Function AL_GetBoardHardwareVersion Lib "AdlVb32.dll" (ByVal BRDID As Long) As Double
Declare Function AL_GetBoardDriverVersion Lib "AdlVb32.dll" (ByVal BRDID As Long) As Double
Declare Function AL_SetBoardString Lib "AdlVb32.dll" (ByVal BRDID As Long, ByVal lpStr As String) As Long
Declare Function AL_GetBoardString Lib "AdlVb32.dll" (ByVal BRDID As Long, ByVal lpStr As String, ByVal lLength As Long) As Long


' LDS
Declare Function AL_AllocateDevice Lib "AdlVb32.dll" (ByVal lpType As String, ByVal BRDID As Long) As Long
Declare Function AL_ReleaseDevice Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_InitDevice Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_StartDevice Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_StopDevice Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_GetDeviceStatus Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_SetLdsString Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpStr As String) As Long
Declare Function AL_GetLdsString Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpStr As String, ByVal lLength As Long) As Long

' OPTIONS
Declare Function AL_SetSignalPath Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpPath As String) As Long
Declare Function AL_GetSignalPath Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpPath As String, ByVal lLength As Long) As Long

Declare Function AL_SetInputConfig Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpConfig As String) As Long
Declare Function AL_GetInputConfig Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpConfig As String, ByVal lLength As Long) As Long

Declare Function AL_SetOutputConfig Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpConfig As String) As Long
Declare Function AL_GetOutputConfig Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpConfig As String, ByVal lLength As Long) As Long

Declare Function AL_SetBurstMode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMode As String) As Long
Declare Function AL_SetBurstLength Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lLength As Long) As Long
Declare Function AL_SetBurstRate Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal dRate As Double, ByVal lUnits As Long) As Long
Declare Function AL_GetBurstStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpBurst As BURST) As Long

Declare Function AL_SetTriggerMode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMode As String) As Long
Declare Function AL_SetTriggerSource Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpSource As String) As Long
Declare Function AL_SetTrigSourceSignal Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpSignal As String) As Long
Declare Function AL_SetTriggerRate Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal dRate As Double, ByVal lUnits As Long) As Long
Declare Function AL_SetPostSampleCount Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lCount As Long) As Long
Declare Function AL_GetTriggerStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpTrig As TRIGGER) As Long

Declare Function AL_SetClockSource Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpSource As String) As Long
Declare Function AL_SetClkSourceSignal Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpSignal As String) As Long
Declare Function AL_SetClockRate Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal dRate As Double, ByVal lUnits As Long) As Long
Declare Function AL_GetClockStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpClock As CLOCK) As Long

Declare Function AL_SetGateSource Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpSource As String) As Long
Declare Function AL_SetGateLevel Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpLevel As String) As Long
Declare Function AL_GetGateStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpGate As GATE) As Long
Declare Function AL_SetSwGate Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpGate As Long) As Long
Declare Function AL_GetSwGateStatus Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long

Declare Function AL_SetChannelList Lib "AdlVb32.dll" (ByVal LHLD As Long, lpChanList As CHANLIST) As Long
Declare Function AL_GetChannelList Lib "AdlVb32.dll" (ByVal LHLD As Long, lpChanList As CHANLIST) As Long
Declare Function AL_SetMinStartChan Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lChan As Long) As Long
Declare Function AL_GetMinStartChan Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_SetMaxEndChan Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lChan As Long) As Long
Declare Function AL_GetMaxEndChan Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long

Declare Function AL_SetGainGlobal Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpGain As String) As Long

Declare Function AL_SetExpPanels Lib "AdlVb32.dll" (ByVal LHLD As Long, lpExpPanelList As EXPPANELLIST) As Long
Declare Function AL_GetExpPanelStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpExpPanelList As EXPPANELLIST) As Long
Declare Function AL_SetExpPanelGains Lib "AdlVb32.dll" (ByVal LHLD As Long, lpExpPanelGainList As EXPPANELGAINLIST) As Long
Declare Function AL_GetExpPanelGainStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpExpPanelGainList As EXPPANELGAINLIST) As Long

Declare Function AL_SetCjList Lib "AdlVb32.dll" (ByVal LHLD As Long, lpCjList As CJLIST) As Long
Declare Function AL_GetCjList Lib "AdlVb32.dll" (ByVal LHLD As Long, lpCjList As CJLIST) As Long
Declare Function AL_SetCjGlobal Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpCj As String) As Long
Declare Function AL_TcTemp Lib "AdlVb32.dll" (sVolts As Single, ByVal lLength As Long, ByVal iType As Integer, ByVal iUnits As Integer) As Long
Declare Function AL_RtdTemp Lib "AdlVb32.dll" (sVolts As Single, ByVal lLength As Long, ByVal iUnits As Integer) As Long


Declare Function AL_SetDataCode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpCode As String) As Long
Declare Function AL_GetDataCode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpCode As String, ByVal lLength As Long) As Long

Declare Function AL_SetDataOffset Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpOffs As String) As Long
Declare Function AL_GetDataOffset Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpOffs As String, ByVal lLength As Long) As Long
 
Declare Function AL_SetDataSpan Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpSpan As String) As Long
Declare Function AL_GetDataSpan Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpSpan As String, ByVal lLength As Long) As Long

Declare Function AL_SetDataRange Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpRange As String) As Long
Declare Function AL_GetDataRange Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpRange As String, ByVal lLength As Long) As Long

Declare Function AL_SetDmaMode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMode As String) As Long
Declare Function AL_GetDmaMode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMode As String, ByVal lLength As Long) As Long
Declare Function AL_SetDmaChan Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpChan As String) As Long
Declare Function AL_GetDmaChan Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpChan As String, ByVal lLength As Long) As Long
 
Declare Function AL_SetIrqLevel Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpLevel As String) As Long
Declare Function AL_GetIrqLevel Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpLevel As String, ByVal lLength As Long) As Long

Declare Function AL_SetDataTransferMethod Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMethod As String) As Long
Declare Function AL_GetDataTransferMethod Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMethod As String, ByVal lLength As Long) As Long

Declare Function AL_SetCycleMode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMode As String) As Long
Declare Function AL_GetCycleMode Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMode As String, ByVal lLength As Long) As Long

Declare Function AL_SetFilterType Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpType As String) As Long
Declare Function AL_SetFilterFreq Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal dFreq As Double) As Long
Declare Function AL_GetFilterStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpFilter As FILTER) As Long

Declare Function AL_SetHandShake Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpHandShake As String) As Long
Declare Function AL_GetHandShake Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpHandShake As String, ByVal lLength As Long) As Long

Declare Function AL_SetPortResolution Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpRes As String) As Long
Declare Function AL_SetPortMask Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lMask As Long) As Long
Declare Function AL_GetPortStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpPORT As Port) As Long
Declare Function AL_SetPortStruct Lib "AdlVb32.dll" (ByVal LHLD As Long, lpPORT As Port) As Long

' DA
Declare Function AL_SetDaOutput Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal dData As Double, ByVal lUnits As Long) As Long


' DIGITAL I/O
Declare Function AL_DigInput Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lChan As Long, ByVal lMaskBits As Long) As Long
Declare Function AL_DigBitsTest Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lChan As Long, ByVal lTestBits As Long) As Long
Declare Function AL_DigOutput Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lChan As Long, ByVal lData As Long, ByVal lMaskBits As Long) As Long


' ERRORS
Declare Function AL_SetErrOnReleaseRunning Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lState As Long) As Long
Declare Function AL_GetErrOnReleaseRunning Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_SetErrOnReInitRunning Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lState As Long) As Long
Declare Function AL_GetErrOnReInitRunning Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_SetErrOnTriggerOverrun Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lState As Long) As Long
Declare Function AL_GetErrOnTriggerOverrun Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_GetBoardError Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long


' BUFFER HANDLEING
Declare Function AL_SetNumOfBuffers Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lNumBuffers As Long) As Long
Declare Function AL_GetNumOfBuffers Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_SetBufferSize Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lSize As Long) As Long
Declare Function AL_GetBufferSize Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long
Declare Function AL_ClearBufferDoneFlag Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lBuffNum As Long) As Long
Declare Function AL_SetBufferDoneHandler Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMethod As String) As Long
Declare Function AL_GetBufferDoneHandler Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lpMethod As String, ByVal lLength As Long) As Long
Declare Function AL_SetBufferDoneHandlerMsg Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal Hwnd As Long, ByVal lMsg As Integer) As Long
Declare Function AL_GetBufferDoneHandlerMsg Lib "AdlVb32.dll" (ByVal LHLD As Long, lpHwnd As Long, lpMsg As Integer) As Long
Declare Function AL_SetAutoInitBuffers Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lState As Long) As Long
Declare Function AL_GetAutoInitBuffers Lib "AdlVb32.dll" (ByVal LHLD As Long) As Long

Declare Function AL_GetBufferStatus Lib "AdlVb32.dll" (ByVal LHLD As Long, lpDataBuffStat As DATABUFFSTATUS, ByVal lBuffNum As Long) As Long
Declare Function AL_CopyBuffer Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lBuffNum As Long, DataBuff As Integer, ByVal lStartPoint As Long, ByVal lCount As Long) As Long
Declare Function AL_SetBuffer Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lBuffNum As Long, DataBuff As Integer, ByVal lStartPoint As Long, ByVal lCount As Long) As Long
   
' DATA FORMATTING FUNCTIONS
Declare Function AL_DemuxDataSet Lib "AdlVb32.dll" (ByVal LHLD As Long, ByVal lBuffNum As Long, sEngUnits As Single, ByVal lStartPoint As Long, ByVal lCount As Long) As Long


