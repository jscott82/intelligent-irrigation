Attribute VB_Name = "GLOBALS"
Global lhldDin0&, lhldDin1&, lhldDin2&, lhldDin3&  ' ADLIB Digital Input device handles
Global lhldDot0&, lhldDot1&, lhldDot2&, lhldDot3&  ' ADLIB Digital Output device handles

Global lpDataBuffStat As DATABUFFSTATUS
Global DataBuff(8) As Integer
Global Const WM_USER = &H400
Global Const WM_DIN0_BUFFERMESSAGE = WM_USER + 100
Global Const WM_DIN1_BUFFERMESSAGE = WM_USER + 101
Global Const WM_DOT2_BUFFERMESSAGE = WM_USER + 102
Global Const WM_DOT3_BUFFERMESSAGE = WM_USER + 103

Global Const TestRun = False
