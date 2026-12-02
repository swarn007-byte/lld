class Song{
    private String title;
    private String artist;
    private String duration;

    public Song(string title,Artist artist,int duration){
        this.title=title;
        this.artist=artist;
        this.duration=duration;
    }
    public String getTitle(){
        return title;
    }
    public String getArtist(){
        return artist;
    }
    public String getDuration(){
        return duration;
    }
    @Override
    public String toString(){
        return "Song{" +
                "title='" + title + '\'' +
                ", artist='" + artist + '\'' +
                ", duration='" + duration + '\'' +
                '}';
    }
}
