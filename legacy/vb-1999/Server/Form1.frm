VERSION 5.00
Object = "{248DD890-BB45-11CF-9ABC-0080C7E7B78D}#1.0#0"; "MSWINSCK.OCX"
Begin VB.Form Form1 
   Caption         =   "Form1"
   ClientHeight    =   7380
   ClientLeft      =   60
   ClientTop       =   345
   ClientWidth     =   5625
   LinkTopic       =   "Form1"
   ScaleHeight     =   7380
   ScaleWidth      =   5625
   StartUpPosition =   3  'Windows Default
   Begin VB.TextBox Text2 
      Height          =   2295
      Left            =   840
      TabIndex        =   2
      Text            =   "Text2"
      Top             =   4800
      Width           =   3255
   End
   Begin VB.CommandButton Command1 
      Caption         =   "Command1"
      Height          =   375
      Left            =   960
      TabIndex        =   1
      Top             =   2640
      Width           =   3375
   End
   Begin VB.TextBox Text1 
      Height          =   1695
      Left            =   720
      TabIndex        =   0
      Text            =   "Text1"
      Top             =   480
      Width           =   4455
   End
   Begin MSWinsockLib.Winsock Winsock1 
      Left            =   1800
      Top             =   3720
      _ExtentX        =   741
      _ExtentY        =   741
      _Version        =   393216
      RemoteHost      =   "ics-workstation"
      RemotePort      =   9999
      LocalPort       =   9999
   End
End
Attribute VB_Name = "Form1"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
Private Sub Command1_Click()
Dim x As Integer
Me.Command1.Enabled = False
Winsock1.RemoteHost = "ics-control1"
Winsock1.RemotePort = 80
Winsock1.Connect

End Sub

Private Sub Winsock1_Connect()
MsgBox "connected"

Me.Command1.Enabled = True
Winsock1.Close
End Sub

Private Sub Winsock1_Error(ByVal Number As Integer, Description As String, ByVal Scode As Long, ByVal Source As String, ByVal HelpFile As String, ByVal HelpContext As Long, CancelDisplay As Boolean)
MsgBox "error -" & Description

Me.Command1.Enabled = True
Winsock1.Close
End Sub
