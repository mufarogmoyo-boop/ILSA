# ILSA Android Starter

This is the initial Stage 3 Android interface project for ILSA – Inclusive Learning Support Assistant.

## Current contents
- Native Android project using Kotlin and Jetpack Compose.
- Dashboard, learner registration screen prototype, screening overview, IEP and progress screens.
- GitHub Actions workflow to build a debug APK in the cloud.

## Important status
This is an early interface starter, not a finished application. The learner form does not yet save records. Login, role permissions, encrypted offline database, assessment scoring, PDF reports, resource library and full IEP/progress persistence are planned for subsequent development stages.

## Cloud build
Upload this project to a GitHub repository. The included workflow runs on pushes to `main` or can be started manually from the repository's Actions tab. On success, download the `ILSA-debug-APK` artifact from the workflow run.

The debug APK is for testing. A production release will require additional security review, testing and a private signing key.
