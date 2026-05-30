package com.example.letterland;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;


@Entity(tableName = "word_table")
public class WordEntry {



    @PrimaryKey(autoGenerate = true)
    public int id;

    @NonNull
    public String word;

    @NonNull
    public String profileName;

    public String imagePath;


    public boolean isStarred = false;


    @Ignore
    public boolean isSelected = false;

    public WordEntry(@NonNull String word, @NonNull String profileName, String imagePath) {
        this.word = word;
        this.profileName = profileName;
        this.imagePath = imagePath;
    }
}