package model;

public abstract class LibraryItem {

    private final int id;
    private final String title;
    private final String author;
    private final String genre;
    private final int year;

    public LibraryItem(int id, String title, String author, String genre, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
    public String getGenre() {
        return genre;
    }
    public int getYear() {
        return year;
    }

    public abstract String getType();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        LibraryItem libraryItem = (LibraryItem) obj;
        return this.getId() == ((LibraryItem) obj).getId();
    }

    @Override
    public String toString() {
        return String.format("id: %d, title: %s, author: %s, genre: %s, year: %d",
                getId(), getTitle(), getAuthor(), getGenre(), getYear());
    }


    @Override
    public int hashCode() {
        return Integer.hashCode(getId());
    }
}
