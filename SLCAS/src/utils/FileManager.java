package utils;

import java.io.*;

public class FileManager {

    public static void save(Object object, String fileName) {

        try {

            ObjectOutputStream out =
                    new ObjectOutputStream(new FileOutputStream(fileName));

            out.writeObject(object);

            out.close();

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    public static Object load(String fileName) {

        try {

            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(fileName));

            Object object = in.readObject();

            in.close();

            return object;

        } catch(Exception e) {

            return null;

        }

    }

}