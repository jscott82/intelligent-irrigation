VERSION 5.00
Object = "{248DD890-BB45-11CF-9ABC-0080C7E7B78D}#1.0#0"; "MSWINSCK.OCX"
Begin VB.Form Main 
   Caption         =   "Intelligent Irrigation"
   ClientHeight    =   6120
   ClientLeft      =   60
   ClientTop       =   345
   ClientWidth     =   5160
   Icon            =   "Main.frx":0000
   LinkTopic       =   "Form1"
   ScaleHeight     =   6120
   ScaleWidth      =   5160
   StartUpPosition =   3  'Windows Default
   Begin VB.TextBox txtStatus 
      Height          =   5775
      Left            =   840
      MultiLine       =   -1  'True
      ScrollBars      =   2  'Vertical
      TabIndex        =   0
      Text            =   "Main.frx":0442
      Top             =   120
      Width           =   3975
   End
   Begin MSWinsockLib.Winsock tcpServer 
      Left            =   480
      Top             =   5520
      _ExtentX        =   741
      _ExtentY        =   741
      _Version        =   393216
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   16
      Left            =   240
      Shape           =   3  'Circle
      Top             =   5520
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   15
      Left            =   240
      Shape           =   3  'Circle
      Top             =   5160
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   14
      Left            =   240
      Shape           =   3  'Circle
      Top             =   4800
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   13
      Left            =   240
      Shape           =   3  'Circle
      Top             =   4440
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   12
      Left            =   240
      Shape           =   3  'Circle
      Top             =   4080
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   11
      Left            =   240
      Shape           =   3  'Circle
      Top             =   3720
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   10
      Left            =   240
      Shape           =   3  'Circle
      Top             =   3360
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   9
      Left            =   240
      Shape           =   3  'Circle
      Top             =   3000
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   8
      Left            =   240
      Shape           =   3  'Circle
      Top             =   2640
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   7
      Left            =   240
      Shape           =   3  'Circle
      Top             =   2280
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   6
      Left            =   240
      Shape           =   3  'Circle
      Top             =   1920
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   5
      Left            =   240
      Shape           =   3  'Circle
      Top             =   1560
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   4
      Left            =   240
      Shape           =   3  'Circle
      Top             =   1200
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   3
      Left            =   240
      Shape           =   3  'Circle
      Top             =   840
      Width           =   255
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   2
      Left            =   240
      Shape           =   3  'Circle
      Top             =   480
      Width           =   255
   End
   Begin VB.Shape Shape1 
      Height          =   5775
      Left            =   120
      Top             =   120
      Width           =   495
   End
   Begin VB.Shape indicator 
      BorderStyle     =   0  'Transparent
      FillColor       =   &H00808080&
      FillStyle       =   0  'Solid
      Height          =   375
      Index           =   1
      Left            =   240
      Shape           =   3  'Circle
      Top             =   120
      Width           =   255
   End
End
Attribute VB_Name = "Main"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False

Private Sub Form_Load()
    ' Set the LocalPort property to an integer.
    ' Then invoke the Listen method.
    tcpServer.LocalPort = 9999
    tcpServer.Listen
End Sub

Private Sub tcpServer_ConnectionRequest _
(ByVal requestID As Long)
    If tcpServer.State <> sckClosed Then tcpServer.Close
    tcpServer.Accept requestID
End Sub


Private Sub tcpServer_DataArrival(ByVal bytesTotal As Long)
    Dim strData As String
    tcpServer.GetData strData
    txtStatus = txtStatus & Chr(13) & strData
End Sub

