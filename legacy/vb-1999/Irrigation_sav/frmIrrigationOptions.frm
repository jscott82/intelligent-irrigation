VERSION 5.00
Object = "{248DD890-BB45-11CF-9ABC-0080C7E7B78D}#1.0#0"; "MSWINSCK.OCX"
Object = "{831FDD16-0C5C-11D2-A9FC-0000F8754DA1}#2.0#0"; "MSCOMCTL.OCX"
Begin VB.Form frmIrrigationOptions 
   BorderStyle     =   3  'Fixed Dialog
   Caption         =   "Irrigation Master"
   ClientHeight    =   6315
   ClientLeft      =   2565
   ClientTop       =   1500
   ClientWidth     =   12060
   Icon            =   "frmIrrigationOptions.frx":0000
   KeyPreview      =   -1  'True
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   6315
   ScaleWidth      =   12060
   ShowInTaskbar   =   0   'False
   StartUpPosition =   2  'CenterScreen
   Begin VB.Timer Timer1 
      Interval        =   3000
      Left            =   4920
      Top             =   120
   End
   Begin VB.Frame frame1 
      Height          =   615
      Left            =   360
      TabIndex        =   93
      Top             =   1920
      Width           =   5415
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   16
         Left            =   840
         TabIndex        =   119
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   15
         Left            =   840
         TabIndex        =   118
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   14
         Left            =   840
         TabIndex        =   117
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   13
         Left            =   840
         TabIndex        =   116
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   12
         Left            =   840
         TabIndex        =   115
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   11
         Left            =   840
         TabIndex        =   114
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   10
         Left            =   840
         TabIndex        =   113
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   9
         Left            =   840
         TabIndex        =   112
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   8
         Left            =   840
         TabIndex        =   102
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   6
         Left            =   840
         TabIndex        =   101
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   5
         Left            =   840
         TabIndex        =   100
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   4
         Left            =   840
         TabIndex        =   99
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   3
         Left            =   840
         TabIndex        =   98
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   2
         Left            =   840
         TabIndex        =   97
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   7
         Left            =   840
         TabIndex        =   96
         Top             =   240
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkEnabled 
         Height          =   255
         Index           =   1
         Left            =   840
         TabIndex        =   95
         Top             =   240
         Width           =   255
      End
      Begin VB.Label Label2 
         Caption         =   "Enabled"
         Height          =   255
         Left            =   120
         TabIndex        =   94
         Top             =   240
         Width           =   855
      End
   End
   Begin VB.TextBox txtPCP 
      Height          =   285
      Left            =   2760
      TabIndex        =   92
      Top             =   360
      Width           =   615
   End
   Begin VB.TextBox txtTCP_Port 
      Height          =   285
      Left            =   1080
      TabIndex        =   90
      Top             =   5760
      Width           =   495
   End
   Begin VB.TextBox txtStartTime 
      BeginProperty DataFormat 
         Type            =   1
         Format          =   "HH:mm"
         HaveTrueFalseNull=   0
         FirstDayOfWeek  =   0
         FirstWeekOfYear =   0
         LCID            =   1033
         SubFormatType   =   4
      EndProperty
      Height          =   285
      Left            =   1080
      TabIndex        =   87
      Top             =   5400
      Width           =   1095
   End
   Begin VB.CommandButton cmdReset 
      Cancel          =   -1  'True
      Caption         =   "Reset"
      Height          =   375
      Left            =   3600
      TabIndex        =   84
      Top             =   5400
      Width           =   1095
   End
   Begin VB.Frame frameOptions 
      Height          =   2655
      Left            =   480
      TabIndex        =   9
      Top             =   2520
      Width           =   5415
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   16
         Left            =   3480
         TabIndex        =   191
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   15
         Left            =   3480
         TabIndex        =   190
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   14
         Left            =   3480
         TabIndex        =   189
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   13
         Left            =   3480
         TabIndex        =   188
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   12
         Left            =   3480
         TabIndex        =   187
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   11
         Left            =   3480
         TabIndex        =   186
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   10
         Left            =   3480
         TabIndex        =   185
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   9
         Left            =   3480
         TabIndex        =   184
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   16
         Left            =   2400
         TabIndex        =   183
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   15
         Left            =   2400
         TabIndex        =   182
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   14
         Left            =   2400
         TabIndex        =   181
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   13
         Left            =   2400
         TabIndex        =   180
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   12
         Left            =   2400
         TabIndex        =   179
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   11
         Left            =   2400
         TabIndex        =   178
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   10
         Left            =   2400
         TabIndex        =   177
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   9
         Left            =   2400
         TabIndex        =   176
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   16
         Left            =   3480
         TabIndex        =   175
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   15
         Left            =   3480
         TabIndex        =   174
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   14
         Left            =   3480
         TabIndex        =   173
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   13
         Left            =   3480
         TabIndex        =   172
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   12
         Left            =   3480
         TabIndex        =   171
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   11
         Left            =   3480
         TabIndex        =   170
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   10
         Left            =   3480
         TabIndex        =   169
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   9
         Left            =   3480
         TabIndex        =   168
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   16
         Left            =   2400
         TabIndex        =   167
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   15
         Left            =   2400
         TabIndex        =   166
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   14
         Left            =   2400
         TabIndex        =   165
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   13
         Left            =   2400
         TabIndex        =   164
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   12
         Left            =   2400
         TabIndex        =   163
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   11
         Left            =   2400
         TabIndex        =   162
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   10
         Left            =   2400
         TabIndex        =   161
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   9
         Left            =   2400
         TabIndex        =   160
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   16
         Left            =   3480
         TabIndex        =   159
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   15
         Left            =   3480
         TabIndex        =   158
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   14
         Left            =   3480
         TabIndex        =   157
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   13
         Left            =   3480
         TabIndex        =   156
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   12
         Left            =   3480
         TabIndex        =   155
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   11
         Left            =   3480
         TabIndex        =   154
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   10
         Left            =   3480
         TabIndex        =   153
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   9
         Left            =   3480
         TabIndex        =   152
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   16
         Left            =   2400
         TabIndex        =   151
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   15
         Left            =   2400
         TabIndex        =   150
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   14
         Left            =   2400
         TabIndex        =   149
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   13
         Left            =   2400
         TabIndex        =   148
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   12
         Left            =   2400
         TabIndex        =   147
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   11
         Left            =   2400
         TabIndex        =   146
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   10
         Left            =   2400
         TabIndex        =   145
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   9
         Left            =   2400
         TabIndex        =   144
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   16
         Left            =   3480
         TabIndex        =   143
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   15
         Left            =   3480
         TabIndex        =   142
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   14
         Left            =   3480
         TabIndex        =   141
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   13
         Left            =   3480
         TabIndex        =   140
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   12
         Left            =   3480
         TabIndex        =   139
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   11
         Left            =   3480
         TabIndex        =   138
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   10
         Left            =   3480
         TabIndex        =   137
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   9
         Left            =   3480
         TabIndex        =   136
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   16
         Left            =   2400
         TabIndex        =   135
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   15
         Left            =   2400
         TabIndex        =   134
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   14
         Left            =   2400
         TabIndex        =   133
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   13
         Left            =   2400
         TabIndex        =   132
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   12
         Left            =   2400
         TabIndex        =   131
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   11
         Left            =   2400
         TabIndex        =   130
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   10
         Left            =   2400
         TabIndex        =   129
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   9
         Left            =   2400
         TabIndex        =   128
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   16
         Left            =   240
         TabIndex        =   127
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   15
         Left            =   240
         TabIndex        =   126
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   14
         Left            =   240
         TabIndex        =   125
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   13
         Left            =   240
         TabIndex        =   124
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   12
         Left            =   240
         TabIndex        =   123
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   11
         Left            =   240
         TabIndex        =   122
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   10
         Left            =   240
         TabIndex        =   121
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   9
         Left            =   240
         TabIndex        =   120
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   8
         Left            =   3480
         TabIndex        =   83
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   7
         Left            =   3480
         TabIndex        =   82
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   6
         Left            =   3480
         TabIndex        =   81
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   5
         Left            =   3480
         TabIndex        =   80
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   4
         Left            =   3480
         TabIndex        =   79
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   3
         Left            =   3480
         TabIndex        =   78
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   8
         Left            =   3480
         TabIndex        =   77
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   7
         Left            =   3480
         TabIndex        =   76
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   6
         Left            =   3480
         TabIndex        =   75
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   5
         Left            =   3480
         TabIndex        =   74
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   4
         Left            =   3480
         TabIndex        =   73
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   3
         Left            =   3480
         TabIndex        =   72
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   3
         Left            =   3480
         TabIndex        =   71
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   8
         Left            =   3480
         TabIndex        =   70
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   7
         Left            =   3480
         TabIndex        =   69
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   6
         Left            =   3480
         TabIndex        =   68
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   5
         Left            =   3480
         TabIndex        =   67
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   4
         Left            =   3480
         TabIndex        =   66
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Height          =   255
         Index           =   8
         Left            =   3480
         TabIndex        =   65
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   7
         Left            =   3480
         TabIndex        =   64
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   6
         Left            =   3480
         TabIndex        =   63
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   5
         Left            =   3480
         TabIndex        =   62
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   4
         Left            =   3480
         TabIndex        =   61
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   3
         Left            =   3480
         TabIndex        =   60
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkContDelivery_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   2
         Left            =   3480
         TabIndex        =   59
         Top             =   2040
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkWeekGoal_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   2
         Left            =   3480
         TabIndex        =   58
         Top             =   1680
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkwkInterval_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   2
         Left            =   3480
         TabIndex        =   57
         Top             =   1320
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.CheckBox chkDeliveryRate_Copy 
         Caption         =   "Check1"
         Height          =   255
         Index           =   2
         Left            =   3480
         TabIndex        =   55
         Top             =   960
         Visible         =   0   'False
         Width           =   255
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   8
         Left            =   2400
         TabIndex        =   54
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   7
         Left            =   2400
         TabIndex        =   53
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   6
         Left            =   2400
         TabIndex        =   52
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   5
         Left            =   2400
         TabIndex        =   51
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   4
         Left            =   2400
         TabIndex        =   50
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   3
         Left            =   2400
         TabIndex        =   49
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   2
         Left            =   2400
         TabIndex        =   48
         Top             =   2040
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   8
         Left            =   2400
         TabIndex        =   47
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   7
         Left            =   2400
         TabIndex        =   46
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   6
         Left            =   2400
         TabIndex        =   45
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   5
         Left            =   2400
         TabIndex        =   44
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   4
         Left            =   2400
         TabIndex        =   43
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   3
         Left            =   2400
         TabIndex        =   42
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   2
         Left            =   2400
         TabIndex        =   41
         Top             =   1680
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   8
         Left            =   2400
         TabIndex        =   40
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   7
         Left            =   2400
         TabIndex        =   39
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   6
         Left            =   2400
         TabIndex        =   38
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   5
         Left            =   2400
         TabIndex        =   37
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   3
         Left            =   2400
         TabIndex        =   36
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   4
         Left            =   2400
         TabIndex        =   35
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   2
         Left            =   2400
         TabIndex        =   34
         Top             =   1320
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   8
         Left            =   2400
         TabIndex        =   33
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   7
         Left            =   2400
         TabIndex        =   32
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   6
         Left            =   2400
         TabIndex        =   31
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   5
         Left            =   2400
         TabIndex        =   30
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   4
         Left            =   2400
         TabIndex        =   29
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   3
         Left            =   2400
         TabIndex        =   28
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   2
         Left            =   2400
         TabIndex        =   27
         Top             =   960
         Visible         =   0   'False
         Width           =   975
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   7
         Left            =   240
         TabIndex        =   26
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   8
         Left            =   240
         TabIndex        =   25
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   6
         Left            =   240
         TabIndex        =   24
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   5
         Left            =   240
         TabIndex        =   23
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   4
         Left            =   240
         TabIndex        =   22
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   3
         Left            =   240
         TabIndex        =   21
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   2
         Left            =   240
         TabIndex        =   20
         Top             =   480
         Visible         =   0   'False
         Width           =   3135
      End
      Begin VB.TextBox txtDesc 
         Height          =   285
         Index           =   1
         Left            =   240
         TabIndex        =   19
         Top             =   480
         Width           =   3135
      End
      Begin VB.TextBox txtContDelivery_In 
         Height          =   285
         Index           =   1
         Left            =   2400
         TabIndex        =   16
         Top             =   2040
         Width           =   975
      End
      Begin VB.TextBox txtWeekGoal_in 
         Height          =   285
         Index           =   1
         Left            =   2400
         TabIndex        =   15
         Top             =   1680
         Width           =   975
      End
      Begin VB.TextBox txtwkInterval_int 
         Height          =   285
         Index           =   1
         Left            =   2400
         TabIndex        =   14
         Top             =   1320
         Width           =   975
      End
      Begin VB.TextBox txtDeliveryRate_Inhr 
         Height          =   285
         Index           =   1
         Left            =   2400
         TabIndex        =   11
         Top             =   960
         Width           =   975
      End
      Begin VB.Label lblDefault 
         Caption         =   "Default"
         Height          =   255
         Left            =   3480
         TabIndex        =   56
         Top             =   720
         Width           =   615
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         Caption         =   "Weekly Delivery Goal (In)"
         Height          =   255
         Index           =   4
         Left            =   480
         TabIndex        =   18
         Top             =   1680
         Width           =   1815
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         Caption         =   "Max Continious Delivery (In)"
         Height          =   255
         Index           =   3
         Left            =   120
         TabIndex        =   17
         Top             =   2040
         Width           =   2175
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         Caption         =   "Delivery Rate (In/Hr)"
         Height          =   255
         Index           =   2
         Left            =   480
         TabIndex        =   13
         Top             =   960
         Width           =   1815
      End
      Begin VB.Label Label1 
         Alignment       =   1  'Right Justify
         Caption         =   "# of Waterings / Week"
         Height          =   255
         Index           =   1
         Left            =   360
         TabIndex        =   12
         Top             =   1320
         Width           =   1935
      End
      Begin VB.Label Label1 
         Caption         =   "Description"
         Height          =   255
         Index           =   0
         Left            =   120
         TabIndex        =   10
         Top             =   240
         Width           =   975
      End
   End
   Begin VB.PictureBox picOptions 
      BorderStyle     =   0  'None
      Height          =   3780
      Index           =   3
      Left            =   -20000
      ScaleHeight     =   3780
      ScaleWidth      =   5685
      TabIndex        =   5
      TabStop         =   0   'False
      Top             =   1560
      Width           =   5685
      Begin VB.Frame fraSample4 
         Caption         =   "Sample 4"
         Height          =   1785
         Left            =   2100
         TabIndex        =   8
         Top             =   840
         Width           =   2055
      End
   End
   Begin VB.PictureBox picOptions 
      BorderStyle     =   0  'None
      Height          =   3780
      Index           =   2
      Left            =   -20000
      ScaleHeight     =   3780
      ScaleWidth      =   5685
      TabIndex        =   4
      TabStop         =   0   'False
      Top             =   1560
      Width           =   5685
      Begin VB.Frame fraSample3 
         Caption         =   "Sample 3"
         Height          =   1785
         Left            =   1545
         TabIndex        =   7
         Top             =   675
         Width           =   2055
      End
   End
   Begin VB.PictureBox picOptions 
      BorderStyle     =   0  'None
      Height          =   3780
      Index           =   1
      Left            =   -20000
      ScaleHeight     =   3780
      ScaleWidth      =   5685
      TabIndex        =   3
      TabStop         =   0   'False
      Top             =   1560
      Width           =   5685
      Begin VB.Frame fraSample2 
         Caption         =   "Sample 2"
         Height          =   1785
         Left            =   645
         TabIndex        =   6
         Top             =   300
         Width           =   2055
      End
   End
   Begin VB.CommandButton cmdApply 
      Caption         =   "Apply"
      Height          =   375
      Left            =   4800
      TabIndex        =   2
      Top             =   5400
      Width           =   1095
   End
   Begin VB.CommandButton cmdClose 
      Caption         =   "Close"
      Height          =   375
      Left            =   2400
      TabIndex        =   1
      Top             =   5400
      Width           =   1095
   End
   Begin MSComctlLib.TabStrip tbsOptions 
      Height          =   3975
      Left            =   120
      TabIndex        =   0
      Top             =   1320
      Width           =   11895
      _ExtentX        =   20981
      _ExtentY        =   7011
      MultiRow        =   -1  'True
      TabFixedWidth   =   882
      TabMinWidth     =   882
      _Version        =   393216
      BeginProperty Tabs {1EFB6598-857C-11D1-B16A-00C0F0283628} 
         NumTabs         =   16
         BeginProperty Tab1 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone1"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab2 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone2"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab3 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 3"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab4 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 4"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab5 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 5"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab6 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 6"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab7 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 7"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab8 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 8"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab9 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 9"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab10 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 10"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab11 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 11"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab12 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 12"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab13 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 13"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab14 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 14"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab15 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 15"
            ImageVarType    =   2
         EndProperty
         BeginProperty Tab16 {1EFB659A-857C-11D1-B16A-00C0F0283628} 
            Caption         =   "Zone 16"
            ImageVarType    =   2
         EndProperty
      EndProperty
      BeginProperty Font {0BE35203-8F91-11CE-9DE3-00AA004BB851} 
         Name            =   "MS Sans Serif"
         Size            =   8.25
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
   End
   Begin MSWinsockLib.Winsock Winsock1 
      Left            =   5520
      Top             =   120
      _ExtentX        =   741
      _ExtentY        =   741
      _Version        =   393216
   End
   Begin VB.Frame Frame2 
      Caption         =   "Current Status"
      Height          =   615
      Left            =   120
      TabIndex        =   103
      Top             =   600
      Width           =   11895
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   16
         Left            =   11040
         TabIndex        =   199
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   15
         Left            =   10320
         TabIndex        =   198
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   14
         Left            =   9600
         TabIndex        =   197
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   13
         Left            =   8760
         TabIndex        =   196
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   12
         Left            =   7920
         TabIndex        =   195
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   11
         Left            =   7200
         TabIndex        =   194
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   10
         Left            =   6360
         TabIndex        =   193
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   9
         Left            =   5640
         TabIndex        =   192
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   8
         Left            =   5040
         TabIndex        =   111
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   7
         Left            =   4320
         TabIndex        =   110
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   6
         Left            =   3600
         TabIndex        =   109
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   5
         Left            =   3000
         TabIndex        =   108
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   4
         Left            =   2280
         TabIndex        =   107
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   3
         Left            =   1680
         TabIndex        =   106
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   2
         Left            =   960
         TabIndex        =   105
         Top             =   360
         Width           =   255
      End
      Begin VB.CheckBox chkStatus 
         Caption         =   "Check1"
         Height          =   195
         Index           =   1
         Left            =   240
         TabIndex        =   104
         Top             =   360
         Width           =   255
      End
   End
   Begin VB.Label lblPCP 
      Alignment       =   1  'Right Justify
      Caption         =   "Chance of Rain Today"
      BeginProperty Font 
         Name            =   "MS Sans Serif"
         Size            =   8.25
         Charset         =   0
         Weight          =   700
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   255
      Left            =   480
      TabIndex        =   91
      Top             =   360
      Width           =   2175
   End
   Begin VB.Label lblPort 
      Alignment       =   1  'Right Justify
      Caption         =   "TCP Port"
      Height          =   255
      Left            =   240
      TabIndex        =   89
      Top             =   5760
      Width           =   735
   End
   Begin VB.Label lblStartTime 
      Alignment       =   1  'Right Justify
      Caption         =   "Start Time"
      Height          =   255
      Left            =   120
      TabIndex        =   88
      Top             =   5400
      Width           =   855
   End
   Begin VB.Label NextEventStatus 
      Height          =   255
      Left            =   2760
      TabIndex        =   86
      Top             =   120
      Width           =   1935
   End
   Begin VB.Label lblNextEvent 
      Alignment       =   1  'Right Justify
      Caption         =   "Next Event"
      BeginProperty Font 
         Name            =   "MS Sans Serif"
         Size            =   8.25
         Charset         =   0
         Weight          =   700
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   255
      Left            =   480
      TabIndex        =   85
      Top             =   120
      Width           =   2175
   End
End
Attribute VB_Name = "frmIrrigationOptions"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
Option Explicit
Private NextEvent As Date, PortActive As Boolean
Private StartTime As Date, Tcp_Port As Integer
Private ZoneEnabled(32) As Boolean, Desc(32) As String
Private inDeliveryRate(32) As Single, WeeklyInterval(32) As Single, inWeeklyGoal(32) As Single, MaxDelivery(32) As Single
Private DeliveryRate_Default(32) As Boolean, WeeklyInterval_Default(32) As Boolean, WeeklyGoal_Default(32) As Boolean, MaxDelivery_Default(32) As Boolean, MaxDelivery_Delay(32) As Integer
Private DataLastCollected As Date, DriverDir As String, DatabaseFileName As String
Private Cancel As Boolean
Const TestRun = False

Private Sub chkContDelivery_Copy_Click(Index As Integer)
  txtContDelivery_In(Index).ENABLED = Not CBool(chkContDelivery_Copy(Index).Value)
End Sub

Private Sub chkDeliveryRate_Copy_Click(Index As Integer)
  txtDeliveryRate_Inhr(Index).ENABLED = Not CBool(chkDeliveryRate_Copy(Index))
End Sub

Private Sub chkEnabled_Click(Index As Integer)
  frameOptions.Visible = CBool(chkEnabled(Index))
End Sub

Private Sub chkStatus_Click(Index As Integer)
  UpdatePort Index, chkStatus(Index).Value
End Sub

Private Sub chkWeekGoal_Copy_Click(Index As Integer)
  txtWeekGoal_in(Index).ENABLED = Not CBool(chkWeekGoal_Copy(Index))
End Sub

Private Sub chkwkInterval_Copy_Click(Index As Integer)
  txtwkInterval_int(Index).ENABLED = Not CBool(chkwkInterval_Copy(Index))
End Sub

Private Sub cmdApply_Click()
  Dim i As Integer
  Cancel = True
  For i = 1 To tbsOptions.Tabs.Count
    SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "Enabled", CStr(chkEnabled(i))
    SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "Description", txtDesc(i)
    SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "DeliveryRate", txtDeliveryRate_Inhr(i)
    SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyInterval", txtwkInterval_int(i)
    SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyGoal", txtWeekGoal_in(i)
    SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "ContDelivery", txtContDelivery_In(i)
    
    If i > 1 Then
      SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "DeliveryRate_Default", CStr(chkDeliveryRate_Copy(i))
      SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyInterval_Default", CStr(chkwkInterval_Copy(i))
      SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyGoal_Default", CStr(chkWeekGoal_Copy(i))
      SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "ContDelivery_Default", CStr(chkContDelivery_Copy(i))
    End If
  Next

  SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\", "StartTime", txtStartTime
  SaveSettingString HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\", "TCP_Port", txtTCP_Port
  NextEvent = Now()
  Cancel = False
End Sub

Private Sub cmdClose_Click()
Unload Me
End Sub

Private Sub cmdReset_Click()
  Cancel = True
  GetAllSettings
End Sub

Private Sub Form_KeyDown(KeyCode As Integer, Shift As Integer)
    Dim i As Integer
    'handle ctrl+tab to move to the next tab
    If Shift = vbCtrlMask And KeyCode = vbKeyTab Then
        i = tbsOptions.SelectedItem.Index
        If i = tbsOptions.Tabs.Count Then
            'last tab so we need to wrap to tab 1
            Set tbsOptions.SelectedItem = tbsOptions.Tabs(1)
        Else
            'increment the tab
            Set tbsOptions.SelectedItem = tbsOptions.Tabs(i + 1)
        End If
    End If
End Sub

Private Sub Form_Load()
  Dim i As Integer, tmp As String, errnum&, BoardNum&
  NextEvent = Now()
  
  ' Read Registry Variables
  GetAllSettings
  
  ' Update Form Display
  For i = 1 To tbsOptions.Tabs.Count
    chkEnabled(i) = ZoneEnabled(i) * -1
    txtDesc(i) = Desc(i)
    txtDeliveryRate_Inhr(i) = inDeliveryRate(i)
    txtwkInterval_int(i) = WeeklyInterval(i)
    txtWeekGoal_in(i) = inWeeklyGoal(i)
    txtContDelivery_In(i) = MaxDelivery(i)
    If i > 1 Then
      chkDeliveryRate_Copy(i) = DeliveryRate_Default(i) * -1
      chkwkInterval_Copy(i) = WeeklyInterval_Default(i) * -1
      chkWeekGoal_Copy(i) = WeeklyGoal_Default(i) * -1
      chkContDelivery_Copy(i) = MaxDelivery_Default(i) * -1
    End If
  Next
  txtStartTime = StartTime
  txtTCP_Port = Tcp_Port
  
  'Setup Default Form
  frameOptions.Visible = CBool(chkEnabled(tbsOptions.SelectedItem.Index).Value)
  For i = 2 To Me.tbsOptions.Tabs.Count
    txtContDelivery_In(i).ENABLED = Not CBool(chkContDelivery_Copy(i).Value)
    txtDeliveryRate_Inhr(i).ENABLED = Not CBool(chkContDelivery_Copy(i).Value)
    txtWeekGoal_in(i).ENABLED = Not CBool(chkContDelivery_Copy(i).Value)
    txtwkInterval_int(i).ENABLED = Not CBool(chkwkInterval_Copy(i).Value)
  Next
  'center the form
  Me.Move (Screen.Width - Me.Width) / 2, (Screen.Height - Me.Height) / 2
  
  
   'Initialize I/O Hardware
  If TestRun Then GoTo TestRun
    ChDrive Mid(DriverDir, 1, 2)
    ChDir DriverDir
    errnum& = AL_LoadEnvironment(DriverDir & "\adlwinnt.con")
    If errnum& < 0 And errnum& <> ALERR_ENV_LOADED Then
      MsgBox "load Failed - " & errnum&
    End If
   
    lhldDot2& = AL_AllocateDevice("DOT2", BoardNum&)
    If lhldDot2& < 0 Then
      MsgBox "Allocate Failed 2 - " & errnum&
    End If
       
    lhldDot3& = AL_AllocateDevice("DOT3", BoardNum&)
    If lhldDot3& < 0 Then
      MsgBox "Allocate Failed 3"
    End If
       
    errnum& = AL_InitDevice(lhldDot2&)
    If errnum& < 0 Then
      MsgBox "Init 2 Failed - " & errnum&
    End If
    
    errnum& = AL_InitDevice(lhldDot3&)
    If errnum& < 0 Then
      MsgBox "Init 3 Failed - " & errnum&
    End If

TestRun:
End Sub



Private Sub Form_Unload(Cancel As Integer)
 Dim Ret As Long
 If Not TestRun Then
   Ret = AL_ReleaseEnvironment()
 End If
End Sub

Private Sub tbsOptions_Click()
    Dim isCurrentTab As Boolean
    Dim i As Integer
    frameOptions.Visible = CBool(chkEnabled(tbsOptions.SelectedItem.Index).Value)
    For i = 1 To tbsOptions.Tabs.Count
      isCurrentTab = Not CBool(tbsOptions.SelectedItem.Index - i)
      chkEnabled(i).Visible = isCurrentTab
      txtDesc(i).Visible = isCurrentTab
      txtContDelivery_In(i).Visible = isCurrentTab
      txtDeliveryRate_Inhr(i).Visible = isCurrentTab
      txtWeekGoal_in(i).Visible = isCurrentTab
      txtwkInterval_int(i).Visible = isCurrentTab
      
      If i > 1 Then
        chkContDelivery_Copy(i).Visible = isCurrentTab
        chkDeliveryRate_Copy(i).Visible = isCurrentTab
        chkWeekGoal_Copy(i).Visible = isCurrentTab
        chkwkInterval_Copy(i).Visible = isCurrentTab
      End If
      
    Next
    If tbsOptions.SelectedItem.Index > 1 Then
      lblDefault.Visible = True
    Else
      lblDefault.Visible = False
    End If
End Sub

  Public Function UpdatePort(ByVal Line As Integer, ByVal NewState As Boolean) As Boolean
   Dim Request As Boolean, OutputPort As Integer, DataMask As Integer, portdata As String
   Dim errnum&
   OutputPort = Fix((Line - 1) / 8)
   DataMask = 2 ^ (Line - (OutputPort * 8) - 1)
   Select Case NewState
     Case 1
       portdata = &HFF
     Case 0
       portdata = &H0
     Case Else
       Exit Function
    End Select
      
    If TestRun Then
      errnum& = 0
    Else
      If OutputPort = 0 Then
        errnum& = AL_DigOutput(lhldDot2&, 1, portdata, DataMask)
      Else
        errnum& = AL_DigOutput(lhldDot3&, 1, portdata, DataMask)
      End If
    End If
    If errnum& > -1 Then
      UpdatePort = True
    End If
    Close
    chkStatus(Line) = -1 * CInt(NewState)
End Function

Private Sub Timer1_Timer()
Dim Port As Integer
Dim Interval As Single, InchesPerInterval As Single
Dim TotalDelivered As Single, DeliveryTime As Single
Dim PortStarted As Date, PortStopped As Date, Ret As Integer, InchesToDeliver As Single
Dim StartDate As Date, tmpNextEvent
Dim DBS As Database, rst As Recordset

Const Numports = 8
Dim PreviousDelivery As Single, PCP As Integer

  If DateDiff("s", NextEvent, Now()) > 0 Then
    GetAllSettings
    Set DBS = OpenDatabase(DatabaseFileName)
    NextEvent = DateAdd("yyyy", 1, Now())
    For Port = 1 To Numports
      If Cancel Then Port = Numports
      
      If Not ZoneEnabled(Port) Then GoTo Skip
      ' 1st calculate number of days in interval and begining date
      If WeeklyInterval(Port) <= 0 Then GoTo Skip
      Interval = Int(7 / WeeklyInterval(Port))
      StartDate = DateValue(DateAdd("d", -1 * Interval, Now()))

      'How much water should be delivered in that number of days
      InchesPerInterval = inWeeklyGoal(Port) / WeeklyInterval(Port)
      
      'Look back over the past interval, has this already been met
      Set rst = DBS.OpenRecordset("SELECT Sum([Value]) AS SumOfValue From tblLog WHERE ([Date] Between #" & StartDate & "# And #" & Now() & "#) AND ([EventID]=0) AND ([ScopeID]=0 or [ScopeID]=" & Port & ");")
      If IsNull(rst!SumOfValue) Then
        TotalDelivered = 0
      Else
        TotalDelivered = rst!SumOfValue
      End If
      
      'Look forward, will we get rain in the next half interval
      Set rst = DBS.OpenRecordset("SELECT Max([Value]) AS MaxOfValue From tblLog WHERE [Date] Between #" & Now() & "# And #" & DateAdd("d", Int(Interval / 2), Now()) & "# AND [EventID]=1 AND ([ScopeID]=0 or [ScopeID]=" & Port & ");")
      If IsNull(rst!MaxOfValue) Then
        PCP = 0
      Else
        PCP = Int(rst!MaxOfValue)
      End If
      
      'Now we know how much of a deficit to make up for For this Port
      InchesToDeliver = (InchesPerInterval - TotalDelivered)
      If PCP > 80 Then
        InchesToDeliver = 0
      End If
      
      If InchesToDeliver < MaxDelivery(Port) Then
        DeliveryTime = Int(InchesToDeliver / (inDeliveryRate(Port) / 3600))
        tmpNextEvent = DateAdd("d", Interval, DateValue(Now()) & " " & StartTime)
      Else
        DeliveryTime = Int(MaxDelivery(Port) / (inDeliveryRate(Port) / 3600))
        tmpNextEvent = DateAdd("n", Int(DeliveryTime / 60) + MaxDelivery_Delay(Port), Now())
      End If
      
      'Start Watering
      If DeliveryTime > 10 Then
        PortStarted = Now()
        If UpdatePort(Port, True) Then
          Do Until DateDiff("s", PortStarted, Now()) > DeliveryTime Or Cancel
            DoEvents
          Loop
        End If
        UpdatePort Port, False
        PortStopped = Now()
        Set rst = DBS.OpenRecordset("tblLog")
        With rst
          .AddNew
          !EventID = 0
          !ScopeID = Port
          !Date = Now()
          !SourceID = 1
          !Value = DateDiff("s", PortStarted, PortStopped) * (inDeliveryRate(Port) / 3600)
          .Update
        End With
      End If

      'Update Next event
      If DateDiff("n", NextEvent, tmpNextEvent) < 0 Then
        NextEvent = tmpNextEvent
      End If
Skip:
    Next
    NextEventStatus.Caption = NextEvent
  End If

End Sub

Private Sub txtStartTime_LostFocus()
  If IsDate(txtStartTime) Then
    txtStartTime = TimeValue(txtStartTime)
  Else
    MsgBox "Invalid time", vbExclamation, "Entry Error"
    txtStartTime.SetFocus
  End If
End Sub
Private Sub GetAllSettings()
  Dim i As Integer, tmp As String
  For i = 1 To tbsOptions.Tabs.Count
    ZoneEnabled(i) = CBool(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "Enabled", "-1"))
    Desc(i) = GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "Description")
    inDeliveryRate(i) = Val(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "DeliveryRate", "0"))
    WeeklyInterval(i) = Val(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyInterval", "0"))
    inWeeklyGoal(i) = Val(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyGoal", "0"))
    MaxDelivery(i) = Val(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "ContDelivery", "0"))
    DeliveryRate_Default(i) = CBool(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "DeliveryRate_Default", "-1"))
    WeeklyInterval_Default(i) = CBool(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyInterval_Default", "-1"))
    WeeklyGoal_Default(i) = CBool(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "WeeklyGoal_Default", "-1"))
    MaxDelivery_Default(i) = CBool(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "ContDelivery_Default", "-1"))
    MaxDelivery_Delay(i) = CInt(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\Zone" & CStr(i) & "\", "ContDelivery_Delay", "30"))
  'Set defaulted values to appropriate setting
  If DeliveryRate_Default(i) Then
    inDeliveryRate(i) = inDeliveryRate(1)
  End If
  If WeeklyInterval_Default(i) Then
    WeeklyInterval(i) = WeeklyInterval(1)
  End If
  If WeeklyGoal_Default(i) Then
    inWeeklyGoal(i) = inWeeklyGoal(1)
  End If
  If MaxDelivery_Default(i) Then
    MaxDelivery(i) = MaxDelivery(1)
  End If
  Next
  
  Tcp_Port = Val(GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\", "TCP_Port", "1100"))
  DriverDir = GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\", "DriverDir", ".")
  DatabaseFileName = GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\", "DatabaseFileName", "History.MDB")
  tmp = GetSettingString(HKEY_LOCAL_MACHINE, "SOFTWARE\ICS\IrrigationMaster\", "StartTime")
  If IsDate(tmp) Then
    StartTime = CDate(tmp)
  Else
    StartTime = "00:00:00"
  End If
End Sub
