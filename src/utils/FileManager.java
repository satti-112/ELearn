package utils;

import java.io.*;
import java.util.*;

/**
 * Utility class for file operations - serialization and deserialization
 */
public class FileManager {
    
    private static final String DATA_PATH = "data/";
    
    static {
        File dir = new File(DATA_PATH);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
    
    /**
     * Save an object to a file
     */
    public static void saveObject(String fileName, Object object) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(DATA_PATH + fileName))) {
            oos.writeObject(object);
            System.out.println("✓ Data saved successfully: " + fileName);
        } catch (IOException e) {
            System.err.println("✗ Error saving data: " + e.getMessage());
        }
    }
    
    /**
     * Load an object from a file
     */
    public static Object loadObject(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(DATA_PATH + fileName))) {
            return ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + fileName + " (creating new data)");
            return null;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Save a list to a file
     */
    public static void saveList(String fileName, List<?> list) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(DATA_PATH + fileName))) {
            oos.writeObject(list);
        } catch (IOException e) {
            System.err.println("Error saving list: " + e.getMessage());
        }
    }
    
    /**
     * Load a list from a file
     */
    @SuppressWarnings("unchecked")
    public static <T> List<T> loadList(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(DATA_PATH + fileName))) {
            return (List<T>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading list: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Save a map to a file
     */
    public static void saveMap(String fileName, Map<?, ?> map) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(DATA_PATH + fileName))) {
            oos.writeObject(map);
        } catch (IOException e) {
            System.err.println("Error saving map: " + e.getMessage());
        }
    }
    
    /**
     * Load a map from a file
     */
    @SuppressWarnings("unchecked")
    public static <K, V> Map<K, V> loadMap(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(DATA_PATH + fileName))) {
            return (Map<K, V>) ois.readObject();
        } catch (FileNotFoundException e) {
            return new HashMap<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading map: " + e.getMessage());
            return new HashMap<>();
        }
    }
    
    /**
     * Check if file exists
     */
    public static boolean fileExists(String fileName) {
        return new File(DATA_PATH + fileName).exists();
    }
    
    /**
     * Delete a file
     */
    public static boolean deleteFile(String fileName) {
        return new File(DATA_PATH + fileName).delete();
    }
}
