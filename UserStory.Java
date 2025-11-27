import java.util.Scanner;

public class UserStory {

  /*
* 1D arrays for files
*/
  private String[] artist;
  private String[] title;
  private int[] streams;
  private int[] popularity;

  private String[] SongNames = { "MILLION DOLLAR BABY", "Not Like Us", "i like the way you kiss me", "Flowers", "Houdini",
    "Lovin On Me", "Beautiful Things", "Gata Only", "Danza Kuduro - Cover",
    "BAND4BAND (feat. Lil Baby)", "I Had Some Help (feat. Morgan Wallen)", "The Door",
    "LUNCH", "Like That", "bathroom floor", "LALA", "Fortnight (feat. Post Malone)",
    "greedy", "BLUE", "As It Was"
  };

  private String[] ArtistNames = {
    "Tommy Richman", "Kendrick Lamar", "Artemas", "Miley Cyrus", "Eminem", "Jack Harlow",
    "Benson Boone", "FloyyMenor", "MUSIC LAB JPN", "Central Cee", "Post Malone",
    "Teddy Swims", "Billie Eilish", "Future", "Kids With Buns", "Myke Towers",
    "Taylor Swift", "Tate McRae", "Billie Eilish", "Harry Styles"
  };

/*
* Constructor method
* 
*/
  public UserStory(String artistFile, String streamsFile, String titleFile, String popularityFile) {
    this.artist = FileReader.toStringArray(artistFile);
    this.streams = FileReader.toIntArray(streamsFile);
    this.title = FileReader.toStringArray(titleFile);
    this.popularity = FileReader.toIntArray(popularityFile);
}

 /*
*ToString method
*/
  public String toString() {
    String result = "Example Artist:\n";
    for (int i = 0; i < artist.length; i++) {
      result += "Artist: " + artist[i] + " - Streams: " + streams[i] + "\n";
    }
    return result;
  }

/*
* Start program method 
*/
  public void startProgram() {
    Scanner input = new Scanner(System.in);
    boolean running = true;

    while (running) {
      System.out.print("Choose 1 or 2 \n >");
      String choice = input.nextLine();

      if (choice.equals("1")) {
        start();
        running = shouldContinue();
      } else if (choice.equals("2")) {
        begin();
        running = shouldContinue();
      } else {
        System.out.println("That's not a choice, try again!");
      }
    }
  }

/*
* method to continue the program
*/
  public boolean shouldContinue() {
    Scanner input = new Scanner(System.in);
    while (true) {
      System.out.println("Would you like to continue? (yes or no)");
      System.out.print("> ");
      String choice = input.nextLine();

      if (choice.equals("yes")) return true;
      if (choice.equals("no")) return false;
      System.out.println("That's not a choice, try again!");
    }
  }

/*
* Scanner method to find song steams for a specific songs
*/
  public void start() {
    Scanner input = new Scanner(System.in);

    System.out.println("Choose song to find their streams:");
    for (String s : SongNames) {
      System.out.println("- " + s);
    }

    System.out.print("> ");
    String choice = input.nextLine();

    boolean found = false;
    for (String s : SongNames) {
      if (choice.equals(s)) {
        found = true;
      }
    }

    if (found) {
      System.out.println(numStreams(choice));
    } else {
      System.out.println("That's not a choice, try again!");
    }
  }

 //method to find the streams using the data provided
  public String numStreams(String songName) {
    int max = -1;
    String result = "";

    for (int i = 0; i < title.length; i++) {

      if (title[i].equals(songName)) {
        if (streams[i] > max) {
          max = streams[i];
          result = songName + " has " + max + " Million streams.";
        }
      }
    }

    return result;
  }

/*
* Scanner method to find song popularity for a specific artist
*/
  public void begin() {
    Scanner input = new Scanner(System.in);

    System.out.println("Name an artist to find their song popularity:");
    for (String a : ArtistNames) {
      System.out.println("- " + a);
    }

    System.out.print("> ");
    String choice = input.nextLine();

    boolean found = false;
    for (String a : ArtistNames) {
      if (choice.equals(a)) {
        found = true;
      }
    }

    if (found) {
      System.out.println(numPopularity(choice));
    } else {
      System.out.println("That's not a choice, try again!");
    }
  }

 //method to find the popularity using the data provided
  public String numPopularity(String artistName) {
    int max = -1;
    String topSong = "";

    for (int i = 0; i < artist.length; i++) {

      if (artist[i].equals(artistName)) {
        if (popularity[i] > max) {
          max = popularity[i];
          topSong = title[i];
        }
      }
    }

    return artistName + "'s most popular song is " + topSong +
           " with " + max + " popularity.";
  }
}

