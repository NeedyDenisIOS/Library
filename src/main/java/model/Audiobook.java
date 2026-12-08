package model;

public class Audiobook extends LibraryItem {

    private final int durationMinutes;
    private final String narrator;

    public Audiobook(int id, String title, String author, String genre, int year, int durationMinutes, String narrator) {
        super(id, title, author, genre, year);
        this.durationMinutes = durationMinutes;
        this.narrator = narrator;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNarrator() {
        return narrator;
    }


    @Override
    public String getType() {
        return "Audiobook";
    }

    @Override
    public String toString() {
        return super.toString() + String.format("durationMinutes: %d, narrator: %s",
                getDurationMinutes(), getNarrator());
    }

}
