package quiz;

import java.util.ArrayList;
import java.util.Map;

public class TestTaker {
    private int ID;
    private String name;
    private Map<Integer, ArrayList<QuestionResult>> results;

    TestTaker(int ID, String name) {
        this.ID = ID;
        this.name = name;
    }

    public int calculateFinalScore(int quizID) {
        int finalScore = 0;

        //loop through QuestionResult for individual quiz
        //add on to finalScore for every answer that's correct

        for(QuestionResult result : this.results.get(quizID)) {
            if (result.isCorrect()) {
                ++finalScore;
            }
        }

        return finalScore;
    }

    public Map<Integer, ArrayList<QuestionResult>> getResults() {
        return results;
    }

    public void setResults(Map<Integer, ArrayList<QuestionResult>> results) {
        this.results = results;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }
}
