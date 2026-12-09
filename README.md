# Intelligent Irrigation

by Intelligent Control Systems ("ii"). Started in 1999 and developed with an eye to
making it a commercial product.

Home irrigation controller. Runs on a BeagleBone Black with a custom backplane:
zone valves, a flow sensor read by the PRU, a current sensor and an LCD.
Weather-driven: pulls the NOAA NDFD forecast, computes evapotranspiration
(ETo) and adjusts run times per zone.

## Layout
| Folder | What |
|---|---|
| `controller/` | Java web app (runs in Tomcat). Scheduler, task/zone managers, weather + ETo, mail alerts, LCD. Web UI in `WebContent/`. |
| `pru/` | PRU pulse-width/flow counter (`.p` assembly + C loader and JNI test) |
| `device-tree/` | `BB-ICS-II2-00A0` overlay for the backplane pins |
| `deploy/` | Start/stop scripts, mail template, live config, zone/schedule/job data, and `reset/` defaults |
| `legacy/vb-1999/` | The original version: Visual Basic 6, 1999-2001, on a PC with an ADAC 5532 I/O card |

## Config
`deploy/ControllerConfig.properties` is the live config from the controller, kept for
reference. Its mail credentials are retired (that Gmail account no longer exists).

## History
- 1999-2001: VB6 version (Irrigation Master, Server, Remote)
- 2001-2011: VB versions 2-6 (not kept)
- 2014: rebuilt in Java on BeagleBone
- 2016-2019: PRU flow sensing, ETo, web UI; last build 2019-09-24
- Still in service in 2026

Binaries, OS images, datasheets and old snapshots live in OneDrive under
`MyProjects/intelligent-irrigation`, not in git.

Originally built in Eclipse; the Eclipse project files were removed in 2026
(they are still in the git history).
