package models;

public class Book {
    //declaramos atributos
    private String title, author;
    private int year;

    //constructores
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
    
    //toString()
    @Override
    public String toString(){
        String testing = String.format("Title: %20s\nAuthor: %10s\nYear: %6d",title, author, year);
        return testing;
    }//end toString

    //get y set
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
