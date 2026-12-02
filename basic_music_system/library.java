class Library {
    private final List<Song> songs;

    public Library() {
        songs = new ArrayList<>();
    }

    public void addSong(Song song) {
        songs.add(song);
    }

    public int getSongCount() {
        return songs.size();
    }

    public List<Song> getSongs() {
        return songs;
    }
}
