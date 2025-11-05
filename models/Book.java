package models;

public class Book {
    /*
     * ---------
     * ATTRIBUTES
     * ---------
     */
    private String title, author;
    private int year;

    /*
     * -----------
     * CONSTRUCTOR
     * -----------
     */
    /**
     * @param title
     * @param author
     * @param year
     */
    public Book (String title, String author, int year){
        this.title = title;
        this.author = author;
        this.year = year;
    }//ends constructor
    

    /*
     * -------
     * METHODS
     * -------
     */
    //toString() shows all the info in a string that can be easily accessed
    @Override
    public String toString(){
        String testing = String.format("Title: %20s\nAuthor: %10s\nYear: %6d",title, author, year);
        return testing;
    }//end toString

    /*
     * -----------
     * GET AND SET
     * -----------
     */
    /**
     * @param title
     */
    public String getTitle(){
        return title;
    }//end getTitle
    public void setTitle(String title){
        this.title = title;
    }//end setTitle

    /**
     * @param author
     */
    public String getAuthor(){
        return author;
    }//end getAuthor
    public void setAuthor(String author){
        this.author = author;
    }//end setAuthor

     /**
     * @param year
     */
    public int getYear(){
        return year;
    }//end getYear
    public void setYear(int year){
        this.year = year;
    }//end setYear
}//end class Book
