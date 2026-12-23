public class Main {
    public static void main(String[] args) {
        System.out.println("--- Artists and songs ---");
        Artist ashbury = new Artist("Ashbury Heights", "electronic", 2005);
        Artist ibuki = new Artist("Ibuki Mioda", "rock", 2010);

        Song scars = new Song("Scars of a Lighthouse", ashbury, 226);
        Song beauty = new Song("Unbearable Beauty", ashbury, 217);
        Song ruslana = new Song("Ruslana", ibuki, 240);
        Song tuesday = new Song("CU Next Tuesday", ibuki, 150);

        System.out.println(ashbury);
        System.out.println(ibuki);
        System.out.println(scars);
        System.out.println(beauty);
        System.out.println(ruslana);
        System.out.println(tuesday);

        System.out.println("\n--- Invalid data ---");
        System.out.println(new Artist("  ", null, 1800));
        System.out.println(new Song(null, null, -5));

        System.out.println("\n--- Playlists ---");
        Playlist bits = new Playlist("For Bits And Giggles", 10);
        Playlist favorite = new Playlist("Favorite", 5);

        bits.add(scars);
        bits.add(beauty);
        bits.add(ruslana);
        favorite.add(scars);
        favorite.add(tuesday);

        bits.playAll();
        bits.playAll();
        favorite.playAll();

        scars.like();
        scars.like();
        beauty.like();

        bits.printReport();
        favorite.printReport();

        System.out.println("\n--- Shared song ---");
        System.out.println("Plays via first playlist: " + bits.get(0).getPlays());
        System.out.println("Plays via second playlist: " + favorite.get(0).getPlays());

        System.out.println("\n--- moveUp ---");
        System.out.println("Moved: " + bits.moveUp(2));
        bits.printReport();

        System.out.println("\n--- remove ---");
        Song removed = bits.remove(0);
        System.out.println("Removed: " + removed.getTitle());
        bits.printReport();

        System.out.println("\n--- mostPlayed ---");
        System.out.println(favorite.mostPlayed());

        System.out.println("\n--- getSongs returns a copy ---");
        Song[] copy = bits.getSongs();
        copy[0] = null;
        System.out.println("First song in copy: " + copy[0]);
        System.out.println("First song in playlist: " + bits.get(0));
    }
}