# Playlist

## What the program does

This program is the core of a simple music app. It has artists, songs and playlists. A song belongs to one artist and counts its plays and likes. A playlist keeps songs in a fixed order, and the same song can be in several playlists. You can add, remove, move and play songs and find the most played one.

![Class diagram](docs/classes.png)

## How to compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

![Main output 1](docs/screenshots/assgn-2-main-1.png)
![Main output 2](docs/screenshots/assgn-2-main-2.png)
![Tests 1](docs/screenshots/assgn-2-tests1.png)
![Tests 2](docs/screenshots/assgn-2-tests2.png)

## Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**

getArtist() can return the object itself because an Artist cannot be changed: its fields are private and final, and there are no setters. In the case of songs, final only means that the array itself cannot be replaced. Its elements can still be changed, so getSongs() has to return a copy for safety.

**Why is the link between Playlist and Song an aggregation?**

The link is an aggregation because a Song can exist without a Playlist, even though it can be a part of one.

**One bug I met and how I fixed it**

The duration() method showed the time in the wrong format. I calculated the seconds as seconds - m, which subtracts the number of minutes instead of taking what is left after full minutes. I fixed it by using the remainder of dividing seconds by 60 (seconds % 60).

## AI use

I used Claude. It explained the tasks, checked my Artist, Song and Playlist code for bugs and gave hints how to fix them. AI code completion in the IDE was turned off.