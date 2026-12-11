# Portfolio Showcase App

**By Oliver Head**

## Demo Video

VIDEO LINK GOES HERE

## About

An Android portfolio app built in Java with the Navigation Drawer Activity template. The drawer moves between four fragments:

- **Home**: About Me page with my headshot, a robotics photo, a short bio, my tech skills, and my hobbies
- **Mad Libs**: my Mad Libs project, refactored from an Activity into a Fragment
- **Sci-Fi Name Generator**: my Sci-Fi Name Generator, refactored from an Activity into a Fragment
- **Guess the Number**: guess a number from 1 to 100 with 10 strikes. A win scores 50 points plus 5 for each strike left. A trophy shows when you win and a red X shows when you lose.

The 3-dot menu opens a **Credits** page with my name, how to play Guess the Number, and a list of sources.

## Styling

- Dark theme with the same colors and fonts as my website, [olivermhead.com](https://olivermhead.com)
- Custom colors in `colors.xml`
- Custom fonts in `res/font` (Inter and Space Grotesk)
- Rounded gradient shape drawables for every Button and EditText
- Custom app icon and navigation drawer header

## Bonus Features

- **High score (SharedPreferences):** the Guess the Number high score is saved and stays after the app is closed.
- **Credits WebView:** the source links open inside the app in a WebView, not in the phone's browser.

## Built With

- Java and Android Studio
- Navigation Component and View Binding
- Inter and Space Grotesk fonts (Google Fonts)
