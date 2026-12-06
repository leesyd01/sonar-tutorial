package edu.byu.cs.sonar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.*;

class CustomFileReaderTest {

    private CustomFileReader sut;

    @BeforeEach
    void setUp() {
        sut = new CustomFileReader("readMe1.txt");
    }

    @Test
    void testHowManyWordsInFile() throws FileNotFoundException {
        assertEquals(4, sut.howManyWordsInFile(), "There should be 4 words in readMe1.txt");
    }

    @Test
    void testReturnThatWord() throws FileNotFoundException {
        assertEquals("I", sut.returnThatWord(1), "The first word should be I in readMe1.txt");
    }

    @Test
    void testFindNewWord() throws FileNotFoundException {
        sut.findNewWord("C");
        assertEquals("Computer ", sut.getNewSentence(), "Computer should be found when C queried");
    }

    @Test
    void testGetNewSentence() {
        assertEquals("", sut.getNewSentence(), "New sentence should be empty initially");
    }

    @Test
    void setNewSentence() {
        String betterSentence = "New Sentence.";
        sut.setNewSentence(betterSentence);
        assertEquals(betterSentence, sut.getNewSentence());
    }

    @Test
    void testToString() {
        assertEquals(" 0", sut.toString(), "Empty sentence, a space, then a count of 0");
    }

    @Test
    void testMissingFileThrows() {
        CustomFileReader missing = new CustomFileReader("doesNotExist.txt");
        assertThrows(FileNotFoundException.class, missing::howManyWordsInFile);
    }

    @Test
    void testEqualsSameObject() {
        CustomFileReader alias = sut;
        assertEquals(sut, alias);
    }

    @Test
    void testEqualsNull() {
        assertNotEquals(null, sut);
    }

    @Test
    void testEqualsDifferentClass() {
        Object other = new Object();
        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsDifferentSentence() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.setNewSentence("Hi ");
        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsDifferentCount() throws FileNotFoundException {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        other.howManyWordsInFile();
        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsDifferentPath() {
        CustomFileReader other = new CustomFileReader("readMe2.txt");
        assertNotEquals(sut, other);
    }

    @Test
    void testEqualsEqualReaders() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        assertEquals(sut, other);
    }

    @Test
    void testHashCodeEqualReaders() {
        CustomFileReader other = new CustomFileReader("readMe1.txt");
        sut.setNewSentence("Hi ");
        other.setNewSentence("Hi ");
        assertEquals(sut.hashCode(), other.hashCode());
    }
}