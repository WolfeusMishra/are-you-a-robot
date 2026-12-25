# Are You A Robot?

**Free to use · Proprietary software.** You may use the app and its authorized releases at no charge. All rights to the original code and project materials are reserved. See the [license](LICENSE).

## [▶ Play now in your browser](https://wolfeusmishra.github.io/are-you-a-robot/)

**[Download Android APK](https://github.com/WolfeusMishra/are-you-a-robot/releases/latest/download/Are-You-A-Robot.apk)** · **[Download offline web ZIP](https://github.com/WolfeusMishra/are-you-a-robot/releases/latest/download/Are-You-A-Robot-Web.zip)**

For offline play, unzip the web download and double-click **index.html**.

A decision game by Wolfeus LakeHouse. Choose between two options and compare your verdict with prerecorded ChatGPT, Claude and Gemini answers. Each agreement earns a point. Your score is the share of individual votes that matched your choices.



## Playing
Open index.html directly or install the signed APK on Android 8 or later with a current Android System WebView. Use opposite seats to play side by side. Each pack contains ten rounds of ten cases. Choices and scores stay in this browser or app. The first pack is bundled and works offline.

## Panel
Pack 1 was recorded on 15 December 2026. See panel.json for model labels, batch details, prompts and exact reasons. The signed-out ChatGPT interface did not name its model. Answers can change, and some explanations are terse. This is an independent entertainment project. Agreement does not measure intelligence or determine whether a player is human.

## Publishing the next 100 cases
Copy the format of pack-1.json to pack-2.json. Increment number, set date to YYYY-MM-DD and replace deck, icons and panel in matching order. Each deck row contains title, dilemma, option A and option B. Use 30 grounded, 40 unusual and 30 absurd cases. Use plain text without angle brackets or ampersands. Include three recorded votes per case in ChatGPT, Claude, Gemini order. Keep IDs 1 through 100 within each pack. Run node validate.cjs pack-2.json before publishing.

Upload the new file to main, then increment latest in packs.json. Never replace an existing pack. Installed clients check GitHub on launch and via Check for updates. GitHub caching may delay visibility. Downloaded packs are stored in IndexedDB. Pick a pack in the menu to play it. Clearing site data removes progress and downloaded packs. Content updates do not require another APK. App code changes require a new signed APK and web release.

## Android build
Use JDK 17, Android platform 35, build tools 35.0.0 and zip. Export JAVA_HOME, ANDROID_JAR, BUILD_TOOLS, KEYSTORE and PASSFILE as absolute paths. Use a private PKCS12 keystore and matching password file outside this repository. Run bash build.sh. Increase versionCode for each new binary release and keep the same signing key for upgrades. Forks should change the package name and GitHub URLs.
