# AutoBode

**Work in progress.**  
AutoBode is a Java-based Bode plotter that automates frequency-response measurements by controlling a Function Generator and an Oscilloscope over SCPI. It uses **JVisa** to abstract the VISA/connection interface and actively manages oscilloscope acquisition settings during sweeps to ensure accurate voltage readings.

---

## Features
- Automates frequency sweeps with a SCPI-capable Function Generator (FG).
- Captures DUT response on a SCPI-capable Oscilloscope.
- Dynamically manages oscilloscope acquisition parameters (vertical scale, sample rate, record length, probe attenuation, averaging, etc.) to prevent clipping and maintain measurement fidelity.
- Abstracted instrument connections via **JVisa** (works with USB, LAN, or GPIB VISA backends).

> ⚠️ **This project is still a work in progress.**

---

## Requirements
- **Java 11+**
- **NI-VISA** installed
- **JVisa** available on the classpath
- SCPI-capable Function Generator and Oscilloscope accessible through NI-VISA

---

## Getting Started

### Clone the repository
```bash
git clone https://github.com/lordofpc734/AutoBode.git
cd AutoBode
