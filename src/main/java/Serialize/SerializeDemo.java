package Serialize;

import java.io.*;

public class SerializeDemo {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Test t1 = new Test();

        //Serialization
        FileOutputStream fos = new FileOutputStream("file.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        oos.writeObject(t1);

        //DeSerialization
        FileInputStream fis = new FileInputStream("file.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        Test t2 = (Test) ois.readObject();

        System.out.println(t1.firstName + " ...... " + t2.lastName);
    }
}
