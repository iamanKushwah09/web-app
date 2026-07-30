# Implementation Plan - Create "MartBusy" App with Domain Entry Page

The user wants a new app variant named "MartBusy" that starts with a page where users can enter their domain URL.

## Proposed Changes

### 1. Update `build.gradle`
Add a new product flavor `martBusy`.

#### [MODIFY] [app/build.gradle](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/build.gradle)
- Add `martBusy` flavor.
- Set `applicationId "com.example.martbusy"`.
- Set `buildConfigField "String", "SITE_URL", "\"\""` (empty by default since the user will enter it).

### 2. Create Domain Entry Page
Create a new activity that serves as the entry point.

#### [NEW] [activity_domain_entry.xml](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/src/main/res/layout/activity_domain_entry.xml)
- A clean layout with:
    - App Logo/Icon.
    - Input field (EditText) for "Enter Domain URL".
    - "Submit" or "Enter" button.

#### [NEW] [DomainEntryActivity.kt](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/src/main/java/com/example/domainwebview/DomainEntryActivity.kt)
- Checks if a domain is already saved in `SharedPreferences`.
- If saved, automatically redirects to `MainActivity`.
- If not saved, displays the input field and saves the URL upon submission before proceeding to `MainActivity`.

### 3. Update `AndroidManifest.xml`
Change the launcher activity to `DomainEntryActivity`.

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/src/main/AndroidManifest.xml)
- Make `DomainEntryActivity` the `MAIN` and `LAUNCHER` activity.
- Set `MainActivity` as a regular activity.
- Register `DomainEntryActivity`.

### 4. Flavor Resources
#### [NEW] [strings.xml](file:///C:/Users/Shivani Sharma/Desktop/DomainWebViewApp/app/src/martBusy/res/values/strings.xml)
- Set `<string name="app_name">MartBusy</string>`.

## User Review Required

> [!IMPORTANT]
> **Domain Entry Behavior:** This new "Domain Entry" page will now appear for **all** versions of the app (Selection, Medikart, MartBusy) unless we isolate it. Since the other apps have fixed domains, I will make the entry page skip automatically if a domain is already set in `BuildConfig.SITE_URL` and nothing is saved in `SharedPreferences`.
>
> For **MartBusy**, since the `SITE_URL` will be empty, it will always ask on the first run.

## Verification Plan

### Manual Verification
1.  **MartBusy Test:**
    - Build and install `martBusyDebug`.
    - Verify it opens a "Enter Domain" page.
    - Enter a URL and verify it loads in the WebView.
    - Close and reopen; verify it skips the entry page and goes directly to the site.
2.  **Existing Apps Test:**
    - Build and install `medikartDebug`.
    - Verify it still goes directly to `admin.medikart24.in` (because it has a default `SITE_URL`).
