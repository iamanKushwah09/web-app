# Implementation Plan - Create "Store Medikart24" App Variant

The user wants to create another independent app for the domain `https://medikart24.in/` with the name `Store Medikart24`. It must not override existing apps.

## Proposed Changes

### 1. Update build.gradle
Add a new product flavor `medikartStore`.

#### [MODIFY] [app/build.gradle](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/build.gradle)
- Add `medikartStore` flavor.
- Set `applicationId "com.example.store.medikart24"`.
- Set `buildConfigField "String", "SITE_URL", "\"https://medikart24.in/\""`.

### 2. Create Flavor-Specific Resources
Create the necessary folder structure and `strings.xml` for the new app name.

#### [NEW] [strings.xml](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/src/medikartStore/res/values/strings.xml)
- Define `<string name="app_name">Store Medikart24</string>`.

#### [NEW] Logo Directory Structure
- Create `app/src/medikartStore/res/drawable` and other mipmap folders to allow the user to set a separate logo.

## User Review Required

> [!IMPORTANT]
> **Unique App:** This app will have the package name `com.example.store.medikart24`. This ensures it installs as a separate app from "Admin Medikart24" and "Admin Selection".

## Verification Plan

### Automated Verification
- Run Gradle sync.
- Build the `medikartStoreDebug` variant.

### Manual Verification
- Deploy `medikartStoreDebug` to a device.
- Verify the app name is "Store Medikart24".
- Verify it loads `https://medikart24.in/`.
