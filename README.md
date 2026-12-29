# Campus Lost & Found — PMAS Arid Agriculture University

An Android application developed in **Java and XML** for Android Application Development (Assignments 2 & 3 + Advanced Extensions).

## Application Purpose
Campus Lost & Found allows university students to report lost belongings, report found belongings, browse reported items, manage their own reports, and securely authenticate via a local SQLite database.

## Design System & Theme
- **Primary Forest Green**: `#174D36`
- **Warm Cream Background**: `#FFF9E9`
- **Muted Gold Accent**: `#D6AE55`
- **Dark Charcoal Text**: `#26352C`

## Implemented Features & Screens
1. **Splash Screen (`MainActivity.java`)**: Checks local session (`SharedPreferences`) and routes to Dashboard or Welcome.
2. **Welcome Screen (`WelcomeActivity.java`)**: Branding and entry to Login and Account Creation.
3. **Login Screen (`LoginActivity.java`)**: Strict SQLite-based authentication rejecting unregistered emails or incorrect passwords.
4. **Registration Screen (`SignupActivity.java`)**: Secure user sign up with comprehensive validation.
5. **Forgot & Reset Password Screens**: Email existence verification and secure password updates in SQLite.
6. **Dashboard Screen (`DashboardActivity.java`)**: Live statistics overview bar (Open Reports, Lost, Found), module grid, and Navigation Drawer.
7. **Browse Items Screen (`LostItemsActivity.java`)**: Custom `LostItemAdapter` displaying items retrieved from SQLite with Options and Context menus.
8. **Report Item Screen (`ReportItemActivity.java`)**: Form for submitting lost or found items tied to the logged-in user.
9. **Item Details Screen (`ItemDetailsActivity.java`)**: Detailed view of individual records.
10. **My Activity Screen (`MyActivityActivity.java`)**: User-specific reports with context menu actions (Edit, Delete, Share).
11. **Tab Navigation (`TabbedItemsActivity.java`)**: TabLayout for filtering All, Lost, and Found items.
12. **Profile Screen (`ProfileActivity.java`)**: User information display and secure session logout.
13. **University Portal Mini-Browser (`WebViewActivity.java`)**: Embedded in-app browser loading the official university website (`https://www.uaar.edu.pk`) with progress bar and back navigation.

## Advanced Technical Architecture
- **Offline Support & Storage**: SQLite Database (`SQLiteOpenHelper`) and `SharedPreferences` for persistent local session and data handling without internet requirement.
- **Web Services & Postman API Testing**: Architecture designed for REST API integrations. Endpoints can be tested and simulated using Postman (e.g., verifying JSON payloads for item synchronization).
- **Embedded WebView**: Mini-browser implementation demonstrating cross-platform / PWA concepts in native Android.
- **Menus**: Options Menu, Context Menu, and Popup Menu.
- **Navigation**: Explicit Intents, Tab Navigation, and Navigation Drawer (`DrawerLayout` + `NavigationView`).
