import java.util.Scanner;

public class DataRunner {
    public static void main(String[] args) {

        // Text files for data set
        String artistFile = "artist.txt";       // contains artist names
        String streamsFile = "streams.txt";     // contains numbers WITHOUT commas
        String titleFile = "title.txt";         // contains song titles
        String popularityFile = "popularity.txt"; // contains numbers WITHOUT commas

        // Creating UserStory object to run
        UserStory s = new UserStory(artistFile, streamsFile, titleFile, popularityFile);

        // Start program
        s.startProgram();
    }
}
