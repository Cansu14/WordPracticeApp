import SwiftUI
import Shared

@main
struct iOSApp: App {
    var body: some Scene {
        WindowGroup {
            ContentView()
                .onOpenURL { url in
                    HandleAuthDeepLinkKt.handleWordPracticeAuthUrl(url: url)
                }
        }
    }
}
