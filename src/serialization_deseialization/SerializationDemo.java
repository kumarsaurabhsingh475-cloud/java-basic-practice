package serialization_deseialization;

import java.io.*;

public class SerializationDemo {

    public static void main(String[] args) {

        // Step 2: Create an object
        Note myNote = new Note("Saurabh", "Learn Angular step by step");

        // Step 3: Serialize the object
        try {
            FileOutputStream fos = new FileOutputStream("note.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(myNote);
            oos.close();
            fos.close();
            System.out.println("Note object serialized successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }


        // Step 4: Deserialize the object
        try {
            FileInputStream fis = new FileInputStream("note.txt");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Note savedNote = (Note) ois.readObject();
            ois.close();
            fis.close();

            System.out.println("Note object deserialized successfully.");
            savedNote.printNote(); // Print to console
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

}
