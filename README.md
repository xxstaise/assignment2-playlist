# Assignment 2 - Playlist

**Student:** Mansur Konyrov  
**Group:** IT-2607  
**Course:** Object-Oriented Programming

## 1. Project Description

This program is a simple music playlist system written in Java.
It allows users to create artists, songs and playlists.
Users can play songs, add likes, remove songs and change their order.
The program also shows how different playlists can share the same song.
This project demonstrates encapsulation, association and aggregation.

### UML Class Diagram

![Class Diagram](docs/classes.png)

## 2. How to Compile and Run

### Requirements

- Java 17 or newer

### Compile

```bash
javac -d out src/*.java
```

### Run Main

```bash
java -cp out Main
```

### Run Tests

```bash
java -cp out LabTests
```

### Main Output

![Main Output 1](docs/screenshots/Main1.png)

![Main Output 2](docs/screenshots/Main2.png)

### Test Results

The program includes 10 tests:

- 3 normal tests
- 3 boundary tests
- 3 invalid tests
- 1 array copy test

All 10 tests passed.

![Test Results](docs/screenshots/tests.png)

## 3. Questions and Answers

### Why can getArtist() return the object itself, while getSongs() must return a new array?

The Artist class is immutable because all its fields are final
and it has no setters. This means its data cannot be changed
after creation.

The songs array can be modified, so getSongs() returns a copy
to protect the original playlist.

### Why is the relationship between Playlist and Song an aggregation?

A song can exist without a playlist.
The same song can also be added to different playlists.
Removing a song from one playlist does not delete the song itself.

### Bug and Solution

I had difficulties understanding how LabTests works,
especially the check() method and how to write test cases.
I watched YouTube tutorials and used AI to understand
the logic better. After that, I was able to run the tests
and understand the results.

## 4. AI Use

I used ChatGPT to understand the basics of Java and some concepts
that were difficult for me, such as array copying and testing.
I ran the program and checked the test results in IntelliJ IDEA.