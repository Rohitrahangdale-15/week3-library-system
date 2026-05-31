import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully!");
    }

    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available.");
            return;
        }

        for (Book b : books) {
            System.out.println(b);
        }
    }

    public void addMember(Member member) {
        members.add(member);
        System.out.println("Member Added Successfully!");
    }

    public void viewMembers() {

        if (members.isEmpty()) {
            System.out.println("No Members Available.");
            return;
        }

        for (Member m : members) {
            System.out.println(m);
        }
    }

    public void searchBook(String title) {

        boolean found = false;

        for (Book b : books) {

            if (b.getTitle().equalsIgnoreCase(title)) {

                System.out.println(b);

                found = true;
            }
        }

        if (!found) {
            System.out.println("Book Not Found.");
        }
    }
}