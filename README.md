# iStreamApp

An Android application that allows users to register, log in, play YouTube videos, and manage a personal playlist.

## Features

- User Sign Up and Login system
- Session management for logged-in users
- Play YouTube videos using embedded WebView
- Add video links to personal playlist
- View saved playlist
- Logout functionality
- Simple and clean UI design

## Tech Stack

- Java
- Android Studio
- Room Database
- RecyclerView
- WebView
- XML Layouts

## Project Structure

- LoginActivity.java -> Handles user login
- SignUpActivity.java -> Handles new user registration
- HomeActivity.java -> Main dashboard for playing videos
- PlaylistActivity.java -> Displays saved playlist
- PlaylistAdapter.java -> Binds playlist items to RecyclerView
- AppDatabase.java -> Main Room database
- UserDao.java -> User login and registration queries
- PlaylistDao.java -> Playlist storage queries
- SessionManager.java -> Stores logged-in user session
- YoutubeUtils.java -> Extracts YouTube video IDs from links

## How It Works

1. App launches into Login screen
2. New users can create an account
3. Existing users log in securely
4. User enters YouTube link and clicks Play
5. User can save links to playlist
6. Playlist screen shows saved videos
7. Clicking a playlist item returns to Home and plays video
8. Logout clears session and returns to Login screen

## Screens Included

- Login Screen
- Sign Up Screen
- Home Screen
- Playlist Screen
