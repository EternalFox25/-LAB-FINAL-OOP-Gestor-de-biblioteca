import java.util.ArrayList;

import enums.*;
import models.*;;

public class Main {
    public static void main(String[] args) {
        //Testing ground
        ArrayList<Book> libTestArrayList = new ArrayList<Book>();
        Book test = new Book("Nacidos de la Bruma", "Brandon Sanderson", 2006);
        Book test1 = new Book("Nacidos de la Bruma Cool 2", "Brandon Sanderson", 2008);
        Book test2 = new Book("Nacidos de la Bruma We are not finished", "Brandon Sanderson", 2016);
        Library libTest = new Library(libTestArrayList);


        libTest.addBook(test);
        libTest.addBook(test);
        libTest.addBook(test);
        libTest.addBook(test);
        libTest.addBook(test1);
        libTest.addBook(test2);
        //libTest.showAllBooks();
        libTest.removeBook("Nacidos de la Bruma");
        libTest.showAllBooks();
        //System.err.println(test.toString());
    }//end static void main
}//end Main