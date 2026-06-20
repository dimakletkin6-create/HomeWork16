import java.util.*;
import java.io.*;

public class MainBook {
    public static void main(String[] args) {

        TreeSet<Book> bookStore = new TreeSet<>();

        String home = System.getProperty("user.home");


        String folderPath = home + File.separator + "books";

        String fileName = "bookStore.txt";

        File fld = new File(folderPath);
        fld.mkdirs();

        fillBooksSet(bookStore);
        saveBooksToFile(bookStore, folderPath, fileName);
        readBooksFromFile(bookStore, folderPath, fileName);
        printBookStore(bookStore);


    }

    public static void readBooksFromFile(TreeSet<Book> bookStore, String folderPath, String fileName) {
        String filePath = folderPath + File.separator + fileName;

        try {
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);
            String line = br.readLine();

            while (line != null) {
                String[] arr = line.split(";");

                String title = arr[0];
                String author = arr[1];
                int pages = Integer.parseInt(arr[2]);

                double price = Double.parseDouble(arr[3]);

                Book book = new Book(title, author, pages, price);

                bookStore.add(book);

                line = br.readLine();

            }
            br.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

    public static void printBookStore(TreeSet<Book> bookStore) {
        for (Book book : bookStore) {
            System.out.println(book);
        }
    }

    public static void saveBooksToFile(TreeSet<Book> bookStore, String folderPath, String fileName) {
        String filePath = folderPath + File.separator + fileName;
        try {
            FileWriter fw = new FileWriter(filePath);

            for (Book book : bookStore) {
                fw.write(book.toString() + "\n");
            }
            fw.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }

    public static void fillBooksSet(TreeSet<Book> bookStore) {
        InputStreamReader is = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(is);
        try {
            while (true) {
                System.out.println("Enter title --> ");
                String title = br.readLine();

                System.out.println("Enter author --> ");
                String author = br.readLine();

                System.out.println("Enter pages --> ");
                String str = br.readLine();
                int pages = Integer.parseInt(str);

                System.out.println("Enter price --> ");
                str = br.readLine();
                double price = Double.parseDouble(str);

                Book book = new Book(title, author, pages, price);

                bookStore.add(book);

                String answer;

                while (true) {
                    System.out.println("Add one more book? \nYes/no --> ");

                    answer = br.readLine();

                    if (answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("no")) {
                        break;
                    }

                    System.out.println("Please enter only yes or no!");
                }

                if (answer.equalsIgnoreCase("no")) {
                    break;
                }

            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }


}

