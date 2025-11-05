import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

import enums.*;
import models.*;;

public class Main {
    public static void main(String[] args) {
        /*
         * ---------
         * VARIABLES
         * ---------
         */
        Library libraryBooks = new Library(new ArrayList<Book>());
        boolean validInput = false;// is set to false so that the while loop can work
        String userInputTitle = "";
        String userInputAuthor = "";
        int userInputYear = 0;
        Scanner scan = new Scanner(System.in); // Create a Scanner object
        MenuOption choice;

        do{
            MenuOption.printMenu();
            choice = MenuOption.fromCode(Integer.parseInt(scan.nextLine()));//changes the user input into an int, so that we don't have to worry about consuming that extra \n when we use .nextLine
            validInput = false;// is reset to false so that the while loop can work
            //switch for printing enum menu
            switch (choice) {
                case ADD:
                    while (!validInput) {
                        System.err.println("Enter the name of the book");
                        try {//validates that the user enters a String
                            userInputTitle = scan.nextLine();;
                            validInput = true;//the user entered a String
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Please enter a string");
                            scan.next(); //consumes the invalid input to prevent an infinite loop
                        }//end try_catch
                    }//end while
                    validInput = false;// is reset to false so that the while loop can work
                    while (!validInput) {
                        System.err.println("Enter the author of the book");
                        try {//validates that the user enters a String
                            userInputAuthor = scan.nextLine();
                            validInput = true;//the user entered a String
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Please enter a string");
                            scan.next(); //consumes the invalid input to prevent an infinite loop
                        }//end try_catch
                    }//end while
                    validInput = false;// is reset to false so that the while loop can work
                    while (!validInput) {
                        System.err.println("Enter the year the book was published");
                        try {//validates that the user enters a String
                            userInputYear = Integer.parseInt(scan.nextLine());
                            validInput = true;//the user entered a String
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. One of the inputs was incorrect");
                            scan.next(); //consumes the invalid input to prevent an infinite loop
                        }//end try_catch
                    }//end while
                    libraryBooks.addBook(new Book(userInputTitle, userInputAuthor, userInputYear));
                    break;
                case SHOW:
                        libraryBooks.showAllBooks();
                    break;
                case SEARCH_AUTHOR:
                    while (!validInput) {
                        System.err.println("Enter the author of the book");
                        try {//validates that the user enters a String

                            userInputAuthor = scan.nextLine();
                            validInput = true;//the user entered a String
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Please enter a string");
                            scan.next(); //consumes the invalid input to prevent an infinite loop
                        }//end try_catch
                    }//end while
                    libraryBooks.searchByAuthor(userInputAuthor);
                    break;
                case DELETE_TITLE:
                    while (!validInput) {
                        System.err.println("Enter the name of the book");
                        try {//validates that the user enters a String
                            scan.next(); //consumes the previous input
                            userInputTitle = scan.nextLine();;
                            validInput = true;//the user entered a String
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. Please enter a string");
                            scan.next(); //consumes the invalid input to prevent an infinite loop
                        }//end try_catch
                    }//end while

                    libraryBooks.removeBook(userInputTitle);
                    break;
                case DELETE_YEAR:
                    while (!validInput) {
                        System.err.println("Enter the year the book was published");
                        try {//validates that the user enters a String
                            userInputYear = scan.nextInt();
                            validInput = true;//the user entered a String
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid input. One of the inputs was incorrect");
                            scan.next(); //consumes the invalid input to prevent an infinite loop
                        }//end try_catch
                    }//end while
                    libraryBooks.removeOldBooks(userInputYear);
                    break;
                case EXIT:
                    System.err.println("Have a nice day");
                    break;
            }
        }while(choice != MenuOption.EXIT);
        scan.close();
    }//end static void main
}//end Main