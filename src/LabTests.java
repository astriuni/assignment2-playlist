public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        System.out.println("--- Normal cases ---");
        Artist artist = new Artist("Ashbury Heights", "electronic", 2005);
        Song first = new Song("First", artist, 185);
        Song second = new Song("Second", artist, 200);
        Playlist playlist = new Playlist("Test", 5);

        check("duration of 185 is 3:05", first.duration().equals("3:05"));
        check("add returns true", playlist.add(first) && playlist.add(second));
        check("totalSeconds is 385", playlist.totalSeconds() == 385);

        first.play();
        first.play();
        first.like();
        check("likeRate is 0.5", first.likeRate() == 0.5);
        check("mostPlayed is first", playlist.mostPlayed() == first);

        System.out.println("\n--- Boundary cases ---");
        check("year 1900 is kept", new Artist("A", "pop", 1900).getDebutYear() == 1900);
        check("3600 seconds is kept", new Song("S", artist, 3600).getSeconds() == 3600);
        check("3601 seconds becomes 0", new Song("S", artist, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1", new Playlist("P", 0).getCapacity() == 1);
        check("capacity 101 becomes 100", new Playlist("P", 101).getCapacity() == 100);

        System.out.println("\n--- Invalid cases ---");
        check("blank name", new Artist("  ", "pop", 2000).getName().equals("Unknown artist"));
        check("null title", new Song(null, artist, 100).getTitle().equals("Untitled"));
        check("add null is false", !playlist.add(null));
        check("duplicate is false", !playlist.add(first));
        check("remove(-1) is null", playlist.remove(-1) == null);
        check("moveUp(0) is false", !playlist.moveUp(0));
        check("like without new play is false", !second.like());

        System.out.println("\n--- Copy check ---");
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", playlist.get(0) == first);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
