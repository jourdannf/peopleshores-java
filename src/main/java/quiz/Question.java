package quiz;

import java.util.ArrayList;
import java.util.List;

public class Question {
    private static int questionID = 0;
    private int ID;
    private String type;
    private String prompt;
    private List<String> choices;
    private List<String> answers;

    Question(String type, String prompt, List<String> choices, List<String> answers) {
        this.type = type;
        this.prompt = prompt;
        this.choices = choices;
        this.answers = answers;

        ++questionID;
        this.ID = questionID;
    }

    public boolean addChoice(String choice) {
        return getChoices().add(choice);
    }

    public void editChoice(int pos, String choice) {
        getChoices().set(pos, choice);
    }

    public int getID() {
        return ID;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public List<String> getChoices() {
        return choices;
    }

    public void setChoices(ArrayList<String> choices) {
        this.choices = choices;
    }

    public List<String> getAnswers() {
        return answers;
    }

    public void setAnswers(ArrayList<String> answers) {
        this.answers = answers;
    }
}

