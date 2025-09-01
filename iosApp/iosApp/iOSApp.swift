import SwiftUI
import FirebaseCore
import FirebaseCrashlytics
import FirebaseAnalytics

@main
struct iOSApp: App {
    init() {
        FirebaseApp.configure()
    }
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
