public class Labtests {
    private static int passed = 0;
    private static int failed = 0;
    private static void check(boolean condition, String message) {
        if (condition) {
            System.out.println("[OK] " + message);
            passed++;
        } else {
            System.out.println("[FAIL] " + message);
            failed++;
        }
    }
    public static void main(String[] args) {
        System.out.println("=== NORMAL TESTS ===");
        Artist artist = new Artist("TV Girl", "indie pop", 2010);
        check(artist.isActiveIn(2020),
                "Artist is active");
        Song song = new Song("Lovers Rock", artist, 213);
        song.play();
        song.play();
        song.like();
        check(song.getPlays() == 2 && song.likeRate() == 0.5,
                "Play and like work");
        Playlist playlist = new Playlist("My Playlist", 5);
        playlist.add(song);
        check(playlist.getCount() == 1 && playlist.get(0) == song,
                "Song added successfully");
        System.out.println("\n=== BOUNDARY TESTS ===");
        Artist oldArtist = new Artist("Artist", "rock", 1900);
        check(oldArtist.getDebutYear() == 1900,
                "Minimum debut year");
        Song longSong = new Song("Long Song", artist, 3600);
        check(longSong.duration().equals("60:00"),
                "Maximum song duration");
        Playlist small = new Playlist("Small", 0);
        check(small.getCapacity() == 1,
                "Minimum playlist capacity");
        System.out.println("\n=== INVALID TESTS ===");
        Artist invalidArtist = new Artist(null, null, 1800);
        check(invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getDebutYear() == 0,
                "Invalid artist");
        Song invalidSong = new Song("", null, -10);
        check(invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getSeconds() == 0,
                "Invalid song");
        check(!playlist.add(song),
                "Duplicate song rejected");
        System.out.println("\n=== ARRAY COPY TEST ===");
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check(playlist.get(0) == song,
                "Original playlist is unchanged");
        System.out.println("\n=== TEST RESULTS ===");
        System.out.println(passed + " passed, " + failed + " failed");
    }
}