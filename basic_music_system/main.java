public class Main {

    public static void main(String[] args) {

        Artist coldplay = new Artist("Coldplay");
        Artist adele = new Artist("Adele");

        Song yellow = new Song("Yellow", coldplay, 269);
        Song clocks = new Song("Clocks", coldplay, 307);
        Song hello = new Song("Hello", adele, 295);
        Song someoneLikeYou = new Song("Someone Like You", adele, 285);

        Library library = new Library();

        library.addSong(yellow);
        library.addSong(clocks);
        library.addSong(hello);
        library.addSong(someoneLikeYou);

        User alice = new User("Alice");

        Playlist workout = alice.createPlaylist("Workout Mix");
        Playlist chill = alice.createPlaylist("Chill Vibes");

        workout.addSong(yellow);
        workout.addSong(clocks);
        workout.addSong(hello);

        chill.addSong(hello);
        chill.addSong(someoneLikeYou);

        System.out.println("Songs present in library : "
                + library.getSongCount());

        System.out.println();

        System.out.println(
                workout.getName()
                        + " -> "
                        + workout.getSongCount()
                        + " songs, Duration : "
                        + workout.getTotalDuration() + "s"
        );

        for (Song song : workout.getSongs()) {
            System.out.println(" * " + song);
        }

        System.out.println();

        System.out.println(
                chill.getName()
                        + " -> "
                        + chill.getSongCount()
                        + " songs, Duration : "
                        + chill.getTotalDuration() + "s"
        );

        for (Song song : chill.getSongs()) {
            System.out.println(" * " + song);
        }

        System.out.println();

        alice.deletePlaylist(workout);

        System.out.println("After removing playlist : "
                + workout.getName());

        System.out.println("Library song count remains : "
                + library.getSongCount());

        System.out.println("Playlist '"
                + chill.getName()
                + "' still contains "
                + chill.getSongCount()
                + " songs");

        System.out.println("'"
                + yellow.getTitle()
                + "' still exists independently.");
    }
}
