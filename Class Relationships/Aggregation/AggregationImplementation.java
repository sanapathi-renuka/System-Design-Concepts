import java.util.*;

// Music Streaming Application Example - Playlist - Song Relationship
class Song {
    private int songId;
    private String title;
    private String artist;
    private int duration;

    public Song(int songId, String title,
                String artist, int duration) {
        this.songId = songId;
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }
}

class Playlist {
    private int playlistId;
    private String name;
    private List<Song> songs;

    public Playlist(int playlistId, String name) {
        this.playlistId = playlistId;
        this.name = name;
        this.songs = new ArrayList<>();
    }

    // Add an existing Song object
    public void addSong(Song song) {
        songs.add(song);
    }

    // Remove the relationship
    public void removeSong(Song song) {
        songs.remove(song);
    }

    public List<Song> getSongs() {
        return Collections.unmodifiableList(songs);
    }

    public void displaySongs() {
        System.out.println("Playlist: " + name);

        for (Song song : songs) {
            System.out.println(song.getTitle());
        }
    }
}

public class AggregationImplementation {
    public static void main(String[] args) {

        // Songs exist independently
        Song song1 = new Song(
            1, "Run Faster", "Artist A", 240
        );

        Song song2 = new Song(
            2, "Perfect", "Artist B", 220
        );

        // Create playlists
        Playlist workout =
            new Playlist(101, "Workout");

        Playlist favorites =
            new Playlist(102, "Favorites");

        // Add existing songs
        workout.addSong(song1);
        workout.addSong(song2);

        favorites.addSong(song1);

        workout.displaySongs();
        System.out.println();
        favorites.displaySongs();
        System.out.println();

        // Remove song from Workout
        workout.removeSong(song1);

        System.out.println("After removal:");

        workout.displaySongs();
        System.out.println();
        favorites.displaySongs();
    }
}

/*
OUTPUT:
-------
Playlist: Workout
Run Faster
Perfect

Playlist: Favorites
Run Faster

After removal:
Playlist: Workout
Perfect

Playlist: Favorites
Run Faster
*/