package models;

//imports
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Library {
    /*
     * ---------
     * ATTRIBUTES 
     * ---------
     */
    
    private  List<Book> BookList = new ArrayList<Book>();

    /*
     * -------
     * CONSTRUCTOR
     * -------
     */
    public Library(ArrayList<Book> BookList){
        this.BookList = BookList;
    }

    /*
     * -------
     * METHODS
     * -------
     */
    
     //Adds a book to the array
    public void addBook(Book book){//if possible make it so that the user can choose how many of the book to add
        BookList.add(book);
        System.err.println("added "+ book.getTitle());
    }//end addBook

    //deletes a book it takes into consideration all the 
    public void removeBook(String title){
        int counter = 0;
        int booksToKeep = 0;
        List <Book> removeBookList = new ArrayList<Book>(); //array that will save all the books we want to delete
        Scanner scan = new Scanner(System.in);
        boolean validInput1 = false;// is set to false so that the while loop can work
        boolean validInput2 = false;// is set to false so that the while loop can work
        int userInput = 0;
        //first we will analyze if the book is present more than once.
        for (Book book : BookList) {//for each that will tell how many times the book is in the array
            if (title.equals(book.getTitle())) {//if the string is the same as the title of one of the books in the array
            removeBookList.add(book);
            counter++;
            }//end if
        }//end for each
        if (counter == 0) {
            System.err.println("That book is not in the records");//inform the user that the book is not in the array
        }
        if (counter == 1) {
            BookList.removeAll(removeBookList);//we remove the one element in the array
            System.err.println("Removed " + title);
        }//end if
        if (counter > 1) {
            do {
                while (!validInput1) {
                System.err.println("There's " + counter + " instances of this book, how many do you want to delete? \n1. One\n2. Some\n3. All\n4. Exit");
                try {//validates that the user enters a number
                    userInput = scan.nextInt();
                    validInput1 = true;//the user entered a number
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    scan.next(); //consumes the invalid input to prevent an infinite loop
                }//end try_catch
                }//end while
                validInput1 = false;
                switch (userInput) {
                    case 1://if the user wants to delete one book
                        BookList.remove(removeBookList.get(0));//we remove the one element in the array
                        System.err.println("Removed one instance of " + title);
                        userInput = 4;//to escape the switch
                        break;
                    case 2:
                        while (!validInput1 || !validInput2) {
                            System.err.println("How many do you want to delete? There are " + counter + " books with that title");
                            try {
                                userInput = scan.nextInt();
                                validInput1 = true;//the user entered a number
                            } catch (InputMismatchException e) {
                                System.out.println("Invalid input. Please enter a number.");
                                scan.next(); //consumes the invalid input to prevent an infinite loop
                            }//end try_catch
                            try {
                                //System.err.println(removeAllBookList.size());
                                removeBookList.get((userInput-1));
                                validInput2 = true;
                            } catch (IndexOutOfBoundsException e) {
                                System.out.println("Invalid input. Please enter a positive number smaller than " + counter + ".");
                                scan.next(); //consumes the invalid input to prevent an infinite loop

                            }//end try_catch
                        }//end while
                        //when this while is finished we know that the input the user gave us is valid
                        if ((userInput-1) == removeBookList.size()) {//if the user puts the max amount of books
                            BookList.removeAll(removeBookList);//we remove all elements in the array
                            System.err.println("Removed all instances of " + title);
                            userInput = 4;//to escape the switch
                            break;
                        }
                        counter = 1;//reset counter and use it to count how many times we have added the book
                        booksToKeep = (removeBookList.size() - userInput);//calculates how many books we want to keep removeBookList has the amount of books that we have in total with that name
                        removeBookList.clear();//we clear removeBookList to prepare it to contain all the new array 
                        for (Book book : BookList) {
                            if (booksToKeep>=counter && book.getTitle().equals(title)) {//if the book has the same name and we still have not reached the amount of books that we need to keep
                                removeBookList.add(book);//we add that book to the array
                                counter++;//add to the counter
                            } if (!book.getTitle().equals(title)){//if the book has a different title
                                removeBookList.add(book);//add the book
                            }//end ifs
                        }//end for

                        BookList = removeBookList;
                        System.err.println("Removed " + title +", "+ userInput + " times");
                        userInput = 4;//to escape the switch
                    
                    break; 

                    case 3://if the user wants to delete all books
                        BookList.removeAll(removeBookList);//we remove all elements in the array
                        System.err.println("Removed all instances of " + title);
                        userInput = 4;//to escape the switch
                    break;
                    case 4:
                    System.err.println("Goodbye");
                    break;
                    default:
                        System.err.println("Select between 1 and 4");
                    break;
            }//end switch
            } while (userInput != 4);//end do-while
            //scan.close();//closes here because it will no longer be used
        }//end if
    }//end removeBook
    
    public void showAllBooks(){
        System.err.println("----------\n");
        for (Book book : BookList) {
            System.err.println(book.toString() + "\n");
        }
        System.err.println("----------\n");
    }//end showAllBooks
    
    public void removeOldBooks(int yearLimit){
        boolean validInput = false;// is set to false so that the while loop can work
        String userInput = "";
        List <Book> removeBookList = new ArrayList<Book>(); //array that will save all the books we want to delete    
        Scanner scanner = new Scanner(System.in);


        for (Book book : BookList) {//for each that will tell how many books exist before the year given
            if (yearLimit>book.getYear()) {//if the year of the book is smaller than the yearLimit
            removeBookList.add(book);//add the boot to the array 
            }//end if
        }//end for each
        if (removeBookList.size() == 0) {
            System.err.println("There are no books before that year");
        }if (removeBookList.size() == BookList.size()) {
            while (!validInput) {
                System.err.println("This will remove all books from the library, proceed? [Y]es, [N]o");
                try {//validates that the user enters a String
                    userInput = scanner.nextLine();
                    validInput = true;//the user entered a String
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter [Y]es or [N]o.");
                    scanner.next(); //consumes the invalid input to prevent an infinite loop
                }//end try_catch
            }//end while
            userInput = userInput.toUpperCase();
            if (userInput.equals("Y")){
                BookList.removeAll(removeBookList);//we remove all elements in the array   
                System.err.println("Removed all books"); 
            } if (userInput.contains("N")) {
                System.err.println("Canceled the operation");
            }//end if
        }else{
            BookList.removeAll(removeBookList);//we remove all elements in the array    
        }//end if-else
        //scanner.close(); //Cant close scanner because it brakes Main
    }//end removeOldBooks
    
    public void searchByAuthor(String author){
        System.err.println("The books by that author are: \n");
        for (Book book : BookList) {
            if (book.getAuthor().equals(author)) {
            System.err.println(book.toString() + "\n");
            }//end if
        }
    }//end searchByAuthor
    

    /*
     * -----------
     * GET AND SET
     * -----------
     */
    public void setBookList(List<Book> BookList){
        this.BookList = BookList;
    }
    public List<Book> getBookList(){
        return BookList;
    }

}//end class Library

