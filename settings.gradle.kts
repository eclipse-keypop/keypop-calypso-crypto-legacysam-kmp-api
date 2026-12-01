// `pluginManagement` comes first, as Gradle documents for the settings file: the block governs how
// the plugins of the build script are resolved, so nothing may precede it.
pluginManagement {
  repositories {
    gradlePluginPortal()
    mavenCentral()
  }
}

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    // mavenLocal() carries the usual caveats -- no checksums, and a stale artifact silently
    // shadows the published one -- but it is how a change is tested across the Keypop modules
    // before being published. This module reads the Reader and Calypso Card APIs from there when
    // they are being changed alongside.
    mavenLocal()
    mavenCentral()
    // The Reader and Calypso Card APIs are consumed as snapshots until their first release.
    maven {
      name = "centralSnapshots"
      url = uri("https://central.sonatype.com/repository/maven-snapshots/")
      mavenContent { snapshotsOnly() }
    }
  }
}

rootProject.name = "keypop-calypso-crypto-legacysam-kmp-api"
