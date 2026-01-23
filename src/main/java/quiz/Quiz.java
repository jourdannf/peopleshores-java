package quiz;

import java.util.ArrayList;
import java.util.List;

public class Quiz {
    private static int quizID = 0;
    private int ID;
    private String title;
    private List<Question> questions;

    Quiz(String title, List<Question> questions) {
        this.title = title;
        this.questions = questions;

        ++quizID;
        this.ID = quizID;
    }

    public int getID() {
        return ID;
    }

    public List<Question> getQuestions() {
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
