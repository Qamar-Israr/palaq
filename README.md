# Palaq 👁️

A tiny, ambient blink-reminder companion for your desktop.

## What is Palaq?

Palaq is a small animated eye that sits quietly in a corner of your screen and blinks periodically. It's designed to gently remind you to blink while you work, study, or code — without interrupting your focus with popups, alarms, or notifications.

Staring at screens for long periods reduces how often we naturally blink, which can lead to dry, irritated eyes. Instead of forcing breaks or nagging you with alerts, Palaq works as a passive visual cue — when you notice the eye blink, it naturally reminds you to blink too.

## Features

- Small, transparent, always-on-top floating eye
- Randomized, natural-feeling blink intervals
- Fully draggable — reposition anywhere on your screen
- Customizable iris color and opacity
- 4 preset corner positions (or freely drag)
- No webcam, no face tracking, no eye tracking — 100% privacy-friendly
- Right-click menu for all settings (no visible buttons on the eye itself)
- Light/Dark themed setup screens

## Privacy

Palaq does **not** use your camera, does **not** track your face or eyes, and does **not** collect or send any data anywhere. It runs entirely locally on your machine.

## How It Works

1. **Welcome screen** — a short introduction and instructions on how to use the app
2. **Setup screen** — choose your iris color and where the eye should sit on your screen
3. **The eye** — a small animated eye appears and blinks quietly. Right-click it anytime to change color, opacity, position, pause it, or exit.

## Tech Stack

- Java 21
- JavaFX 21
- Maven

## Running the Project

You don't need to install anything special — just open the project in an IDE that supports Java and Maven, such as **IntelliJ IDEA** or **Eclipse**, and run it from there.

1. Clone or download this repository
2. Open the project folder in IntelliJ IDEA (or Eclipse, or any Java IDE of your choice)
3. Let the IDE download the required dependencies automatically (via Maven)
4. Run the `HelloApplication` class (this is the main entry point of the app)

That's it — the Welcome screen should appear.
## Screenshots

<img width="1590" height="856" alt="Screenshot 2026-12-30 134525" src="https://github.com/user-attachments/assets/46217224-5a0c-45f3-8f00-f7f6a0387967" />

<img width="1521" height="847" alt="Screenshot 2026-12-30 134950" src="https://github.com/user-attachments/assets/28116187-bba6-4e2b-b3fd-adea43ef399c" />

<img width="1903" height="833" alt="Screenshot 2026-12-30 135207" src="https://github.com/user-attachments/assets/17bcb764-ad1f-4a61-8dd5-b76441cb6dd5" />


## Project Structure

- `HelloApplication` — main entry point, handles screen navigation
- `WelcomeController` — logic for the welcome/onboarding screen
- `SetupController` — logic for the iris color and position setup screen
- `EyeScreenBuilder` — builds the floating animated eye
- `eyeController` — handles the blink animation and drag behavior
- `RightClickMenu` — builds and manages the right-click settings menu
- `welcome.fxml`, `setup.fxml` — UI layouts for the first two screens
- `light-theme.css`, `dark-theme.css` — stylesheets for theme support

## Why "Palaq"?

The name blends "Palak" (पलक), the Hindi word for eyelid, with a personal touch from the creator's name.

## Motivation

This project started from a simple observation: long hours of coding and studying on screens were causing eye dryness and irritation. Existing screen-time apps typically tell you to stop working — Palaq takes a different approach, encouraging a healthier blinking habit without asking you to interrupt what you're doing.

## License

Feel free to use, modify, and learn from this project.
