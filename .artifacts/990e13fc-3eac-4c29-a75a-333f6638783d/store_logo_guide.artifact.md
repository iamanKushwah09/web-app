# Store Logo Setup Guide (Step-by-Step)

Ab aapke project mein **Admin** aur **Store** dono alag-alag flavors ban gaye hain. Store Selectionfootwear ke liye alag logo lagane ke liye ye steps follow karein:

### Step 1: Switch to "Store" Flavor
Pehle Android Studio ko batayein ki aap "Store" version par kaam kar rahe hain:
1. Android Studio ke niche-left edge par **Build Variants** tab dekhein aur uspar click karein.
2. Usme `app` ke samne wale dropdown mein `storeDebug` select karein.

### Step 2: Open "Image Asset Studio"
1. Left side mein **Project** panel mein jayein.
2. Is folder par Right-click karein: `app > src > store`. (Agar `res` folder nahi hai, to `store` folder par right-click karein).
3. **New** > **Image Asset** select karein.

### Step 3: Configure Store Logo
Window mein ye settings karein:
- **Icon Type**: Launcher Icons (Adaptive and Legacy)
- **Name**: `ic_launcher`
- **Foreground Layer tab**:
    - **Path**: Apna Store wala logo select karein.
    - **Resize**: Slider se logo ko circle ke andar fit karein.
- **Background Layer tab**:
    - **Color**: White (`#FFFFFF`) ya apne logo ka background color.

### Step 4: Confirm Location (IMPORTANT)
Jab aap **Next** click karenge, to "Res Directory" check karein. Wo **`src/store/res`** honi chaiye.
Agar wo `src/main/res` hai, to use badal kar `src/store/res` kar dein taaki Admin wala logo change na ho.

5. Click **Finish**.

---

### Ab APK kaise banayein?
- **Admin APK ke liye**: Build Variants mein `adminDebug` select karein aur Build > Build Bundle(s) / APK(s) > Build APK(s) karein.
- **Store APK ke liye**: Build Variants mein `storeDebug` select karein aur phir se Build APK karein.

> [!TIP]
> **Don't override**: Kyunki dono ke IDs alag hain (`com.example.admin.selection` aur `com.example.store.selection`), ye dono apps aapke phone par ek saath install ho jayengi!
