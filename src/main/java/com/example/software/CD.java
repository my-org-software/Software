package com.example.software;
public class CD extends Item {
    private String artist;
    public CD(String title, String artist,String isbn) {
        super(title, isbn);
        this.artist = artist;
        category=Category.CD;
    }
    @Override
    public int getBorrowDuration() {
        return 0;
    }
    @Override
    public double claculateFine(int overDueDays) {
        return 20*overDueDays;
    }

    @Override
    public int getDueDays() {
        return 7;
    }

    public String getArtist(){
        return artist;
    }
    public void setArtist(String artist){
        this.artist = artist;
    }
}
