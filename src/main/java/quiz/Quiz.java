package quiz;

import java.util.ArrayList;

public class Quiz {
    private static int quizID = 0;
    private int ID;
    private String title;
    private ArrayList<Question> questions;

    Quiz(String title, ArrayList<Question> questions) {
        this.title = title;
        this.questions = questions;

        ++quizID;
        this.ID = quizID;
    }

    public int getID() {
        return ID;
    }

    public ArrayList<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(ArrayList<Question> questions) {
        this.questions = questions;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
