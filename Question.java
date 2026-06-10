public class Question {

    String question;
    String[] options;
    int correct;

    public Question(String question, String[] options, int correct) {

        this.question = question;
        this.options = options;
        this.correct = correct;
    }
}