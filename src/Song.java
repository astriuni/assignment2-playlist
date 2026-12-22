public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;

    public Song (String title, Artist artist, int seconds) {
        if (title == null || title.isBlank()) {
            this.title = "Untitled";
        }
        else {
            this.title = title;
        }

        if (artist == null) {
            this.artist = new Artist(null, null, 0);
        }
        else {
            this.artist = artist;
        }

        if (seconds >= 1 && seconds <= 3600) {
            this.seconds = seconds;
        }
        else {
            this.seconds = 0;
        }
    }

    public String getTitle(){ return title;}
    public Artist getArtist(){ return artist;}
    public int getSeconds(){ return seconds;}
    public int getPlays(){ return plays;}
    public int getLikes(){ return likes;}

    public void play() {
        plays++;
    }

    public boolean like() {
        if (likes == plays) {
            return false;
        }
        likes++;
        return true;
    }

    public double likeRate() {
        return (plays != 0) ? (double) likes / plays : 0.0;
    }

    public String duration() {
        int m = seconds / 60;
        int s = seconds % 60;
        return (seconds != 0) ? String.format("%d:%02d", m, s) : "-:--";
    }

    @Override
    public String toString() {
        return String.format("Title: %s ---- Artist: %s ---- Duration: %s ---- Plays: %d ---- Likes: %d", title, artist.getName(), duration(), plays, likes);
    }
}

