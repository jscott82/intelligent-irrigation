VERSION 5.00
Object = "{831FDD16-0C5C-11D2-A9FC-0000F8754DA1}#2.0#0"; "MSCOMCTL.OCX"
Begin VB.Form frmIrrigationOptions 
   Caption         =   "ICS Irrigation Options"
   ClientHeight    =   5025
   ClientLeft      =   165
   ClientTop       =   735
   ClientWidth     =   8655
   Icon            =   "frmIrrigationOptions.frx":0000
   LinkTopic       =   "Form1"
   ScaleHeight     =   5025
   ScaleWidth      =   8655
   StartUpPosition =   3  'Windows Default
   Begin VB.Timer timerRefreshSensors 
      Interval        =   2000
      Left            =   2040
      Top             =   1560
   End
   Begin VB.Frame Frame3 
      Caption         =   "Current Status"
      Height          =   495
      Left            =   360
      TabIndex        =   28
      Top             =   2520
      Width           =   2895
      Begin VB.Shape StatusBar 
         BackColor       =   &H00000000&
         BackStyle       =   1  'Opaque
         BorderColor     =   &H00000000&
         BorderStyle     =   0  'Transparent
         Height          =   135
         Left            =   120
         Top             =   240
         Width           =   2655
      End
   End
   Begin VB.Frame Frame4 
      Caption         =   "Zone Setup"
      Height          =   1455
      Left            =   360
      TabIndex        =   21
      Top             =   3240
      Width           =   2895
      Begin VB.CheckBox Check1 
         Height          =   255
         Left            =   2160
         TabIndex        =   27
         Top             =   240
         Width           =   615
      End
      Begin VB.TextBox Text4 
         Height          =   285
         Left            =   2160
         TabIndex        =   23
         Top             =   960
         Width           =   495
      End
      Begin VB.TextBox Text3 
         Height          =   285
         Left            =   2160
         TabIndex        =   22
         Top             =   600
         Width           =   495
      End
      Begin VB.Label Label4 
         Alignment       =   1  'Right Justify
         Caption         =   "Enable :"
         Height          =   255
         Left            =   960
         TabIndex        =   26
         Top             =   240
         Width           =   1095
      End
      Begin VB.Label Label7 
         Alignment       =   1  'Right Justify
         Caption         =   "Delivery rate (in/hr) :"
         Height          =   255
         Left            =   360
         TabIndex        =   25
         Top             =   960
         Width           =   1695
      End
      Begin VB.Label Label6 
         Alignment       =   1  'Right Justify
         Caption         =   "Output contact :"
         Height          =   255
         Left            =   360
         TabIndex        =   24
         Top             =   600
         Width           =   1695
      End
   End
   Begin VB.Frame Frame2 
      Caption         =   "Watering rules"
      Height          =   2055
      Left            =   3360
      TabIndex        =   10
      Top             =   2640
      Width           =   4815
      Begin VB.CheckBox Check2 
         Caption         =   "Check2"
         Height          =   255
         Left            =   3720
         TabIndex        =   31
         Top             =   840
         Width           =   255
      End
      Begin VB.TextBox Text1 
         Height          =   285
         Left            =   2640
         TabIndex        =   29
         Top             =   840
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   16
         Left            =   2640
         TabIndex        =   16
         Top             =   1560
         Width           =   975
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   16
         Left            =   3720
         TabIndex        =   15
         Top             =   1560
         Width           =   255
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   16
         Left            =   2640
         TabIndex        =   14
         Top             =   480
         Width           =   975
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   16
         Left            =   3720
         TabIndex        =   13
         Top             =   1200
         Width           =   255
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   16
         Left            =   2640
         TabIndex        =   12
         Top             =   1200
         Width           =   975
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   16
         Left            =   3720
         TabIndex        =   11
         Top             =   480
         Width           =   255
      End
      Begin VB.Label Label5 
         Alignment       =   1  'Right Justify
         Caption         =   "Desired ground moisture level"
         Height          =   255
         Left            =   240
         TabIndex        =   30
         Top             =   840
         Width           =   2295
      End
      Begin VB.Label lblDefault 
         Caption         =   "Use Default"
         Height          =   255
         Left            =   3600
         TabIndex        =   20
         Top             =   240
         Width           =   855
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         Caption         =   "Weekly Delivery Goal (In)"
         Height          =   255
         Index           =   4
         Left            =   360
         TabIndex        =   19
         Top             =   480
         Width           =   2175
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         Caption         =   "Max Continious Delivery (In)"
         Height          =   255
         Index           =   3
         Left            =   360
         TabIndex        =   18
         Top             =   1560
         Width           =   2175
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         Caption         =   "# of Waterings / Week"
         Height          =   255
         Index           =   5
         Left            =   600
         TabIndex        =   17
         Top             =   1200
         Width           =   1935
      End
   End
   Begin VB.CommandButton cmdAddZone 
      Caption         =   "Add Zone"
      Height          =   255
      Left            =   120
      TabIndex        =   9
      Top             =   1560
      Width           =   1095
   End
   Begin VB.Frame Frame1 
      Appearance      =   0  'Flat
      BackColor       =   &H00FFFFFF&
      ForeColor       =   &H80000008&
      Height          =   1215
      Left            =   5400
      TabIndex        =   1
      Top             =   120
      Width           =   3015
      Begin VB.TextBox txtTemp 
         CausesValidation=   0   'False
         Height          =   285
         Left            =   1920
         TabIndex        =   7
         Top             =   840
         Width           =   855
      End
      Begin VB.TextBox txtRainChance 
         CausesValidation=   0   'False
         Height          =   285
         Left            =   1920
         TabIndex        =   6
         Top             =   600
         Width           =   855
      End
      Begin VB.TextBox txtMoistureLevel 
         CausesValidation=   0   'False
         Height          =   285
         Left            =   1920
         TabIndex        =   3
         Top             =   360
         Width           =   855
      End
      Begin VB.Label Label3 
         Alignment       =   1  'Right Justify
         BackColor       =   &H00FFFFFF&
         Caption         =   "Outdoor Temp"
         Height          =   255
         Left            =   240
         TabIndex        =   5
         Top             =   840
         Width           =   1575
      End
      Begin VB.Label Label2 
         Alignment       =   1  'Right Justify
         BackColor       =   &H00FFFFFF&
         Caption         =   "Next Expected Rain"
         Height          =   255
         Left            =   240
         TabIndex        =   4
         Top             =   600
         Width           =   1575
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         BackColor       =   &H00FFFFFF&
         Caption         =   "Soil moisture level"
         Height          =   255
         Index           =   0
         Left            =   360
         TabIndex        =   2
         Top             =   360
         Width           =   1455
      End
   End
   Begin MSComctlLib.TabStrip TabStrip1 
      Height          =   3015
      Left            =   120
      TabIndex        =   0
      Top             =   1920
      Width           =   8415
      _ExtentX        =   14843
      _ExtentY        =   5318
      MultiRow        =   -1  'True
      TabStyle        =   1
      _Version        =   393216
      BeginProperty Tabs {1EFB6598-857C-11D1-B16A-00C0F0283628} 
         NumTabs         =   1
         BeginProperty Tab1 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Defaults"
            ImageVarType    =   2
         EndProperty
      EndProperty
      BeginProperty Font {0BE35203-8F91-11CE-9DE3-00AA004BB851} 
         Name            =   "Arial"
         Size            =   8.25
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
   End
   Begin VB.PictureBox Picture1 
      BackColor       =   &H00FFFFFF&
      Height          =   1455
      Left            =   120
      Picture         =   "frmIrrigationOptions.frx":0442
      ScaleHeight     =   1395
      ScaleWidth      =   8355
      TabIndex        =   8
      Top             =   0
      Width           =   8415
   End
   Begin VB.Menu File 
      Caption         =   "File"
      Begin VB.Menu Exit 
         Caption         =   "Exit"
         Shortcut        =   ^X
      End
   End
End
Attribute VB_Name = "frmIrrigationOptions"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
Private Sub cmdAddZone_Click()
  Dim ZoneName As String
  ZoneName = InputBox("Zone Name:", "Add New Zone", "New Zone")
  If ZoneName <> "" Then
    Me.TabStrip1.Tabs.Add , , ZoneName
  End If
End Sub

Private Sub TabStrip1_MouseUp(Button As Integer, Shift As Integer, x As Single, Y As Single)
  Dim ZoneName As String, CurrentContact As Integer, dummy As Integer
  Select Case Button
    Case Is = 2
      ZoneName = InputBox("Zone Name:", "Change Zone Label", TabStrip1.SelectedItem.Caption)
      If ZoneName <> "" Then
        TabStrip1.SelectedItem.Caption = ZoneName
      End If
    Case Is = 1
      CurrentContact = TabStrip1.SelectedItem.Index - 1
      If Shift = 1 Then
        IOFunctions.SetContact CurrentContact, Not IOFunctions.GetContact(CurrentContact)
       End If
      'UpdateControls
      If IOFunctions.GetContact(CurrentContact) = True Then
        Me.StatusBar.BackColor = &HFF&
      Else
        Me.StatusBar.BackColor = 0
      End If
    Case Else
  End Select

End Sub

Private Sub timerRefreshSensors_Timer()
  Dim ML As Integer, temp As Integer
  ML = IOFunctions.GetPort(2)
  temp = IOFunctions.GetPort(1)
  
  txtMoistureLevel = Format((ML / 255), "0.0%")
  txtTemp = Format(CStr(temp), "0.0") & Chr(176)
End Sub
