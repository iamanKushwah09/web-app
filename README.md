# Domain WebView App

Ye ek simple Android app hai:
- Pehli baar khulne par ek screen aati hai jaha aap **domain daal sakte hain** (e.g. `example.com` ya `https://example.com`)
- "Save aur Load Karein" dabate hi wo domain **save** ho jata hai aur webview mein khul jata hai
- App band karke dobara kholne par **wahi saved domain automatically load** hoga
- Domain change karna ho to top-right menu (⋮) mein **"Change Domain"** option se naya domain daal sakte hain

## Build kaise karein

1. **Android Studio** open karein (download: https://developer.android.com/studio)
2. `File > Open` se ye poora `DomainWebViewApp` folder select karein
3. Gradle sync hone dein (pehli baar thoda time lagega, internet chahiye)
4. Top mein **Run ▶** button dabayein — ye emulator ya connected phone par app install kar dega

## APK banane ke liye (install-ready file)

1. Menu se: `Build > Generate Signed Bundle / APK`
2. **APK** select karein > Next
3. Agar pehli baar hai to **"Create new..."** dabakar ek naya **keystore** banayein
   - Ek password set karein aur ise **safe rakhein** — future updates ke liye same keystore chahiye
4. `release` build type select karke Finish dabayein
5. APK yaha milega:
   `app/build/outputs/apk/release/app-release.apk`
6. Ye `.apk` file kisi bhi Android phone mein bhej kar install kar sakte hain
   (phone mein "Install from unknown sources" allow karna padega)

## Files ka structure
```
DomainWebViewApp/
├── app/
│   ├── build.gradle
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/domainwebview/MainActivity.kt   <- Main logic yahan hai
│       └── res/
│           ├── layout/activity_main.xml   <- UI (domain entry + webview)
│           ├── menu/main_menu.xml         <- "Change Domain" option
│           ├── values/strings.xml
│           └── mipmap-*/ic_launcher.png   <- App icon
├── build.gradle
└── settings.gradle
```

## Customize karna ho to
- **App ka naam** badalna: `res/values/strings.xml` mein `app_name` change karein
- **App icon** badalna: `res/mipmap-*` folders mein apni PNG images se replace kar dein
- **Package name** badalna: `applicationId` (app/build.gradle) aur folder structure + `AndroidManifest.xml` ka package match hona chahiye
