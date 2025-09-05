import java.awt.*;
import java.awt.event.ActionEvent; // represents action performed by user
import java.awt.event.ActionListener; // how to handle action performed by user
import javax.swing.*;

public class Main {
  public static void main(String args[]) {
      JFrame frame = new JFrame("Music Library");
      Screen sc = new Screen();
      frame.add(sc);
      frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      frame.setSize(800, 400);
      frame.setVisible(true);
  }
}

class Screen extends JPanel implements ActionListener {

  private MyArrayList<Song> songs = new MyArrayList<Song>();
  private JButton component;
  private JTextArea textArea;
  private JTextArea textSongs;
  private JButton component0;
  private JButton component1;
  private JButton component2;
  private JButton component3;
  private JButton component4;

  public Screen() {
    setLayout(null); // Use absolute positioning for setBounds to work
    songs.add(new Song("Radioactive", "Imagine Dragons", "Night Visions"));
    songs.add(new Song("Demons", "Imagine Dragons", "Night Visions"));
    songs.add(new Song("Cheap Thrills", "Sia", "This Is Acting"));
    songs.add(new Song("Unstoppable", "Sia", "This Is Acting"));
    songs.add(new Song("Shake It Off", "Taylor Swift", "1989"));

    String songsString = "";
    for (int i = 0; i < songs.size(); i++) {
      songsString += (songs.get(i).toString() + "\n");
    }
    textSongs = new JTextArea();
    textSongs.setFont(new Font("Arial", Font.BOLD, 20));
    textSongs.setBounds(20, 29, 250, 250);
    textSongs.setText(songsString);
    textSongs.setEditable(false); // Make it read-only if it's just for display

    textArea = new JTextArea();
    textArea.setFont(new Font("Arial", Font.BOLD, 20));
    textArea.setBounds(276, 29, 250, 250);
    textArea.setText(songsString);
    this.add(textArea);
    textSongs.setEditable(false); // Make it read-only if it's just for display

    // All buttons
    component0 = new JButton();
    component0.setFont(new Font("Arial", Font.BOLD, 20));
    component0.setHorizontalAlignment(SwingConstants.CENTER);
    component0.setBounds(497, 52, 270, 30);
    component0.setText("Sort the songs");
    this.add(component0);
    component0.addActionListener(this);

    component1 = new JButton();
    component1.setFont(new Font("Arial", Font.BOLD, 20));
    component1.setHorizontalAlignment(SwingConstants.CENTER);
    component1.setBounds(496, 107, 270, 30);
    component1.setText("Delete a song");
    this.add(component1);
    component1.addActionListener(this);

    component2 = new JButton();
    component2.setFont(new Font("Arial", Font.BOLD, 20));
    component2.setHorizontalAlignment(SwingConstants.CENTER);
    component2.setBounds(495, 157, 270, 30);
    component2.setText("Randomize the songs");
    this.add(component2);
    component2.addActionListener(this);

    component3 = new JButton();
    component3.setFont(new Font("Arial", Font.BOLD, 20));
    component3.setHorizontalAlignment(SwingConstants.CENTER);
    component3.setBounds(496, 202, 270, 60);
    component3.setText("Delete a song (by entering the song info)");
    this.add(component3);
    component3.addActionListener(this);

    component4 = new JButton();
    component4.setFont(new Font("Arial", Font.BOLD, 20));
    component4.setHorizontalAlignment(SwingConstants.CENTER);
    component4.setBounds(498, 283, 270, 60);
    component4.setText("Delete a song (by entering the song position)");
    this.add(component4);
    component4.addActionListener(this);
  }

  // Required method for ActionListener interface
  public void actionPerformed(ActionEvent e) {
    // Handle button clicks here
  }
}

class Song {
  private String name;
  private String artist;
  private String album;

  public String getName() {
    return name;
  }
  public String getArtist() {
    return artist;
  }
  public String getAlbum() {
    return album;
  }
  public Song(String name, String artist, String album) {
    this.name = name;
    this.artist = artist;
    this.album = album;
  }

  public void setName(String new_name) {
    name = new_name;
  }
  public void setArtist(String new_artist) {
    artist = new_artist;
  }
  public void setAlbum(String new_album) {
    album = new_album;
  }

  public String toString() {
    return "Name: " + name + " - Artist: " + artist + " - Album: " + album;
  }

  public boolean equals(Object o) {
    Song other = (Song) o;
    if(name.equals(other.getName()) && artist.equals(other.getArtist()) && album.equals(other.getAlbum())) {
      return true;
    }
    else {
      return false;
    }
  }

}

class MyArrayList<E> {
    // We use an Object array since Java doesn't let us create arrays of generic types directly
    private Object[] list;
    // Keep track of how many items we have and how much space is available
    private int size=0, capacity=10;

    /**
     * Start with an empty list that can hold 10 items
     */
    public MyArrayList(){
        list = new Object[capacity];
    }

    public boolean add(E e){
        // Don't add duplicates - nobody likes duplicates!
        if(Contains(e)){
            System.out.println("Already in list!");
            return false;
        }
        
        // Ran out of space? Time to make the array bigger
        if(size==capacity){
            capacity*=2;
            // Make a new, bigger array
            Object[] list2 = new Object[capacity];
            // Move everything over to the new array
            for(int i=0; i<list.length; i++){
                list2[i]=list[i];
            }
            // Switch to using the bigger array
            list=list2;
        }

        // Stick the new item at the end
        list[size] = e;
        size++;
        return true;
    }

    public void add(E e, int index){
        // Still no duplicates, even when inserting at a specific spot
        if(Contains(e)){
            System.out.println("Already in list!");
            return;
        }
        
        // Need more room? Let's expand
        if(size==capacity){
            capacity*=2;
            // Same expansion process as before
            Object[] list2 = new Object[capacity];
            for(int i=0; i<list.length; i++){
                list2[i]=list[i];
            }
            list=list2;
        }

        // Adding to the end is easy - no shuffling required
        if(index == size){
            list[index] = e;
            size++;
            return;
        }

        // Make room by scooting everything to the right
        for(int i=size; i>index; i--){
            list[i]=list[i-1];
        }

        // Now we can put the new item where it belongs
        list[index] = e;
        size++;
    }

 
    @SuppressWarnings("unchecked") // Java gets cranky about casting to generic types, but we know what we're doing
    public E remove(int index){
        // Grab what we're removing so we can return it
        E toReturn = (E)list[index];
        list[index] = null;

        // If we're removing the last item, we're done
        if(index == size){
            size--; 
            return toReturn;
        }

        // Slide everything left to fill the gap
        for(int i = index; i<size; i++){
            list[i] = list[i+1];
        }
        // Clean up the end and update our count
        list[size]=null;
        size--;
        return toReturn;
    }

    public boolean Contains(Object o){
        // Look through everything to see if we can find a match
        for(int i=0; i<size; i++){
            // Using equals() is the proper way to compare objects
            if(list[i].equals(o)){
                return true;
            }
        }
        // Nope, not here
        return false;
    }

    public boolean remove(Object o){
        // Find the item first
        for(int i=0; i<size; i++){
            if(list[i].equals(o)){
                // Found it! Use our existing remove method
                remove(i);
                return true;
            }
        }
        // Couldn't find it to remove
        return false;
    }

    public void set(int i, Object o){
        list[i]=o;
    }

    public String toString(){
        String toReturn = "";
        // Build up a string with each item on its own line
        for(int i=0; i<size; i++){
            toReturn+=list[i]+"\n";
        }
        return toReturn;
    }


    // Java complains about generic casting, but we're being careful here
    @SuppressWarnings("unchecked")
    public E get(int index){
        return (E) list[index];
    }

    public int size(){ 
        return size; 
    }
}
