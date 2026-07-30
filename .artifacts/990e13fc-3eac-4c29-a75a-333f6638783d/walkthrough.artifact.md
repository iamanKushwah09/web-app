# Walkthrough - New Store Medikart24 App Variant Created

I have created another completely independent app variant for the **Store Medikart24** website.

## Changes Made

### 1. New Build Flavor: `medikartStore`
I added a new flavor in [app/build.gradle](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/build.gradle):
- **Unique App ID:** `com.example.store.medikart24` (Prevents overriding other apps).
- **Fixed URL:** `https://medikart24.in/`

### 2. Isolated Resources
Created a dedicated resource folder for this variant at `app/src/medikartStore/res`:
- **App Name:** Set to **"Store Medikart24"** in [strings.xml](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/src/medikartStore/res/values/strings.xml).
- **Logo Folders:** Ready for you to add a unique logo for this store app.

## How to Install the Store App

1. Open the **Build Variants** window (bottom-left corner of Android Studio).
2. Change the `:app` variant to **`medikartStoreDebug`**.
3. Click the Green **Run** button.

This will install the **Store Medikart24** app on your phone without touching the "Admin Medikart24" or "Selectionfootwear" apps.

## Verification Result
- **Build Status:** Success (`assembleMedikartStoreDebug`)
- **App Identity:** Unique Package Name and App Label.
