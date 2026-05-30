package com.example.letterland;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import java.util.List;
import androidx.room.Update;
import androidx.room.Delete;

@Dao
public interface WordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(WordEntry word);


    @Query("SELECT * FROM word_table WHERE word = :searchWord AND profileName = :playerName LIMIT 1")
    WordEntry findWordForProfile(String searchWord, String playerName);


    @Query("SELECT * FROM word_table WHERE profileName = :playerName ORDER BY rowid DESC")
    List<WordEntry> getAllWordsForProfile(String playerName);


    @Query("SELECT * FROM word_table WHERE profileName = :playerName AND isStarred = 1 ORDER BY rowid DESC")
    List<WordEntry> getStarredWordsForProfile(String playerName);


    @Query("SELECT * FROM word_table ORDER BY rowid DESC")
    List<WordEntry> getAllWords();



    @Query("UPDATE word_table SET profileName = :newName WHERE profileName = :oldName")
    void updateProfileName(String newName, String oldName);
    @Update
    void update(WordEntry word);

    @Delete
    void delete(WordEntry word);
}