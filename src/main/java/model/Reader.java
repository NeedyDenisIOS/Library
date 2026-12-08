package model;

import java.util.ArrayList;
import java.util.List;

public class Reader {

    private final int id;
    private final String fullName;
    private final String contact;

    private final List<Integer> borrowedBookId = new ArrayList<>();

    public Reader(int id, String fullName, String contact) {
        this.id = id;
        this.fullName = fullName;
        this.contact = contact;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getContact() {
        return contact;
    }

    public List<Integer> getBorrowedBookId() {
        return borrowedBookId;
    }

    public void borrowBook(int bookId) {
        borrowedBookId.add(id);
    }

    public void returnBook(int bookId) {
        borrowedBookId.remove(Integer.valueOf(bookId));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Reader reader = (Reader) obj;
        return this.getId() == ((Reader) obj).getId();
    }

    @Override
    public String toString() {
        return String.format("id: %d, fullName: %s, contact: %s",
                getId(), getFullName(), getContact());
    }


    @Override
    public int hashCode() {
        return Integer.hashCode(getId());
    }
}
