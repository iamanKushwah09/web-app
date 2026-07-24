# Implementation Plan - Multi-App Product Flavors

The goal is to create two separate apps ("Admin Selectionfootwear" and "Store Selectionfootwear") from the same code. They will have unique IDs so they don't override each other on the phone.

## Proposed Changes

### [Build System]

#### [MODIFY] [build.gradle](file:///C:/Users/Shivani%20Sharma/Desktop/DomainWebViewApp/app/build.gradle)
- Enable `buildConfig` support.
- Define `flavorDimensions "app_type"`.
- Create two flavors:
    - `admin`: ID `com.example.admin.selection`, URL `https://admin.selectionfootwear.com/`
    - `store`: ID `com.example.store.selection`, URL `https://selectionfootwear.com`

### [Logic]

#### [MODIFY] [MainActivity.kt](file:///C:/Users/Shivani%20Sharma/Desktop/DomainWebViewApp/app/src/main/java/com/example/domainwebview/MainActivity.kt)
- Replace the hardcoded `FIXED_URL` with `BuildConfig.SITE_URL`. This allows the app to load different websites based on which version is being built.

### [Resources & Branding]

#### [MOVE] Resource Directories
- Create flavor-specific directories:
    - `src/admin/res/`
    - `src/store/res/`
- Move the Admin-specific `strings.xml` and icons to `src/admin/res/`.
- Create new Store-specific `strings.xml` and icons in `src/store/res/`.

## User Review Required

> [!IMPORTANT]
> **Build Variants**: To switch between building the Admin app and the Store app, you must use the **"Build Variants"** tab in Android Studio (usually found on the bottom-left edge).
>
> **Separate Icons**: Since you want different logos, you will now have two separate `res` folders. I will set up the structure, and you can put the different logos in their respective `mipmap` folders.

## Self-Help Guide (Educational)

I will create a separate document explaining how **Product Flavors** work so you can add 10 or 20 more apps in the future by yourself.

## Verification Plan

### Automated Tests
- Build both APKs using:
    - `./gradlew assembleAdminDebug`
    - `./gradlew assembleStoreDebug`

### Manual Verification
1. Install **Admin** app.
2. Install **Store** app.
3. Verify both icons appear separately on the phone and open their respective websites.
