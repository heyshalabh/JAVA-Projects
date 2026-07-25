import java.util.Scanner;

// Simple class to store song details
class Song {
    String name;
    String artist;
    int rating;

    public Song(String n, String a, int r) {
        name = n;
        artist = a;
        rating = r;
    }
}

public class PlaylistManager {
    // Array to store up to 100 songs
    static Song[] playlist = new Song[100];
    static int count = 0; // keeps track of number of songs
    static Scanner sc = new Scanner(System.in);


    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Playlist Menu ---");
            System.out.println("1. Add Song");
            System.out.println("2. Delete Song");
            System.out.println("3. Display Playlist");
            System.out.println("4. Search Song");
            System.out.println("5. Show Top Rated Songs");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer after nextInt()

            if (choice == 1) addSong();
            else if (choice == 2) deleteSong();
            else if (choice == 3) display();
            else if (choice == 4) search();
            else if (choice == 5) showTopRated();
            else if (choice == 6) break;
            else System.out.println("Invalid!");
        }
    }

    static void addSong() {
        if (count >= 100) {
            System.out.println("Playlist is full!");
            return;
        }
        System.out.print("Name: ");
        String name = sc.nextLine();
        
        System.out.print("Artist: ");
        String artist = sc.nextLine();
        
        System.out.print("Rating (1-5): ");
        int rating = sc.nextInt();
        
        playlist[count] = new Song(name, artist, rating);
        count++; // increase our song count
        System.out.println("Song Added!");
    }

    static void deleteSong() {
        System.out.print("Name of song to delete: ");
        String name = sc.nextLine();
        
        for (int i = 0; i < count; i++) {
            if (playlist[i].name.equalsIgnoreCase(name)) {
                // Shift elements to the left to fill the gap
                for (int j = i; j < count - 1; j++) {
                    playlist[j] = playlist[j + 1];
                }
                count--;
                System.out.println("Song Deleted!");
                return; // exit function once found and deleted
            }
        }
        System.out.println("Song Not found!");
    }

    static void display() {
        if (count == 0) {
            System.out.println("Playlist is empty!");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(playlist[i].name + " | " + 
                               playlist[i].artist + " | Rating: " + 
                               playlist[i].rating);
        }
    }

    static void search() {
        System.out.print("Search by Name: ");
        String name = sc.nextLine();
        
        for (int i = 0; i < count; i++) {
            if (playlist[i].name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + playlist[i].name + 
                                   " by " + playlist[i].artist + 
                                   " [Rating: " + playlist[i].rating + "]");
                return;
            }
        }
        System.out.println("Song Not found!");
    }

    static void showTopRated() {
        // Using basic Bubble Sort algorithm
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                // Sort highest rating first
                if (playlist[j].rating < playlist[j + 1].rating) {
                    // Swap elements
                    Song temp = playlist[j];
                    playlist[j] = playlist[j + 1];
                    playlist[j + 1] = temp;
                }
            }
        }
        System.out.println("Here are your best songs:");
        display(); // Show the sorted playlist
    }
}
