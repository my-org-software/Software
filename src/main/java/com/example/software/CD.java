package com.example.software;

import java.time.LocalDate;

public class CD extends Item {
    private String artist;

    public CD(String title, String artist) {
        super(title);
        this.artist = artist;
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
}
