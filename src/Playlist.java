public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist (String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "New playlist" : name;
        if (capacity < 1) {
            capacity = 1;
        }
        else if (capacity > 100) {
            capacity = 100;
        }
        songs = new Song[capacity];
    }

    public String getName() { return name; }
    public int getCount() { return count;}
    public int getCapacity() { return songs.length; }

    public boolean add (Song s) {
        if (s == null || count == getCapacity()) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (s == songs[i]) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }

    public Song get(int index) {
        if (index >= 0 && index < count) {
            return songs[index];
        }
        return null;
    }

    public Song remove(int index) {
        if (index >= 0 && index < count) {
            Song removed = songs[index];
            for (int i = index; i < count - 1; i++) {
                songs[i] = songs[i+1];
            }
            songs[count - 1] = null;
            count--;
            return removed;
        }
        return null;
    }

    public boolean moveUp(int index) {
        if (index >= 1 && index <= count - 1) {
            Song temp = songs[index];
            songs[index] = songs[index - 1];
            songs[index - 1] = temp;
            return true;
        }
        return false;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += songs[i].getSeconds();
        }
        return total;
    }

    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }
        Song max = songs[0];
        for (int i = 0; i < count; i++) {
            if (songs[i].getPlays() > max.getPlays()) {
                max = songs[i];
            }
        }
        return max;
    }

    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        return copy;
    }

    @Override
    public String toString() {
        return String.format("Name: %s ---- Songs: %d / %d ---- Total time: %d:%02d", name, count, getCapacity(), totalSeconds()/60, totalSeconds()%60);
    }

    public void printReport() {
        System.out.println(toString());
        for (int i = 0; i < count; i++) {
            System.out.println(String.format("%d. %s", i + 1, songs[i].toString()));
        }
    }
}
