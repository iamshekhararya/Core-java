package shekhar;
class Library{
    String[] Books;
    int no_of_books;
    Library(){
            this.Books = new String[100];
            this.no_of_books =0;
    }
    void addbook(String book){
        this.Books[no_of_books]=book;
        no_of_books++;
        System.out.println(book+"has been added");
    }
    void showAvailablebook(){
        System.out.println("Available Books are:");
        for (String book: this.Books){
            if(book==null){
                continue;
            }
            else {
                System.out.println("*"+book);
            }
        }
    }
    void issubook(String book){
        for (int i = 0; i<this.Books.length;i++){
            if (this.Books[i].equals(book)){
                System.out.println("the book has been issued");
                this.Books[i]=null;
                return;
            }
        }
    }
    void returnbook(String book){
        addbook(book);
    }
}
public class OnlinrLibrary {
    public static void main(String[] args) {
        Library l = new Library();
        l.addbook("golden morg");
        l.showAvailablebook();
        l.issubook("golden morg");
        l.returnbook("golden morg");
        l.showAvailablebook();

    }
}
