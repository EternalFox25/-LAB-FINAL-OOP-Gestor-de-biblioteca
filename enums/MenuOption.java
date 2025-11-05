package enums;

public enum MenuOption {
    ADD("Add a book"),
    SHOW("Show all books"),
    SEARCH_AUTHOR("Show all books by an author"),
    DELETE_TITLE("Delete a book by it's title"),
    DELETE_YEAR("Delete all books before a given year"),
    EXIT("Exit program");
    
    /*
     * ---------
     * ATTRIBUTES 
     * ---------
     */
    private final String description;
    
    /*
     * -----------
     * CONSTRUCTOR
     * -----------
     */
    MenuOption(String description){
        this.description = description;
    }//end MenuOption constructor

    public String getDescription(){
        return description;
    }
    //only define get since set can't be used because all are constants

    /*
     * -------
     * METHODS
     * -------
     */

    //Prints the menu
    public static void printMenu(){
        System.err.println("---------- Welcome to the library ----------");
        for (MenuOption option : MenuOption.values()) {
            System.out.printf("%d. %s%n", option.ordinal() + 1, option.getDescription());
        }//end for-each
    }//end printMenu

    //changes the input to a constant for enum
    public static MenuOption fromCode(int code){
        if (code < 1 || code > values().length) {
            throw new IllegalArgumentException();
        }//end if
        return values()[code-1];
    } //end fromCode
}//ends enum MenuOption
