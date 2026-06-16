// Class 2 — Stores a single MCQ question

public class Question {

    private String   questionText;
    private String[] options;
    private int      correctOption; // 1 to 4

    public Question(String questionText, String[] options, int correctOption) {
        this.questionText  = questionText;
        this.options       = options;
        this.correctOption = correctOption;
    }

    public String getQuestionText()  { return questionText; }
    public String[] getOptions()     { return options; }
    public int getCorrectOption()    { return correctOption; }

    public boolean isCorrect(int answer) {
        return answer == correctOption;
    }

    public void printQuestion(int questionNumber) {
        System.out.println("  Q" + questionNumber + ". " + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println("     " + (i + 1) + ". " + options[i]);
        }
    }
}
