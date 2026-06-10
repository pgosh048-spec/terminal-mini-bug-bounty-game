import java.awt.*;
import java.util.List;
import javax.swing.*;

public class GameFrame extends JFrame {

    List<Question> questions;

    int index = 0;
    int score = 0;

    JLabel questionLabel;
    JLabel scoreLabel;
    JLabel progressLabel;

    JRadioButton[] options;

    ButtonGroup group;

    String username;

    public GameFrame(String username) {

        this.username = username;

        // LEVEL SELECT
        String[] levels = {"Easy", "Medium", "Hard"};

        String level = (String) JOptionPane.showInputDialog(
                this,
                "Select Difficulty Level",
                "Level Selection",
                JOptionPane.QUESTION_MESSAGE,
                null,
                levels,
                levels[0]
        );

        // USER CANCEL
        if(level == null) {

            JOptionPane.showMessageDialog(this,
                    "No Level Selected!");

            return;
        }

        // LOAD QUESTIONS
        questions = QuestionBank.getQuestions(level);

        // DEBUG MESSAGE
        System.out.println("Game Started");

        // QUESTION CHECK
        if(questions == null || questions.size() == 0) {

            JOptionPane.showMessageDialog(this,
                    "Questions Not Loaded!");

            return;
        }

        // FRAME
        setTitle("Cyber Quiz Master");

        setSize(700, 500);

        setLayout(null);

        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(20,20,20));

        // TITLE
        JLabel title = new JLabel("CYBER QUIZ MASTER");

        title.setBounds(170, 20, 400, 40);

        title.setForeground(Color.ORANGE);

        title.setFont(new Font("Arial", Font.BOLD, 30));

        add(title);

        // USER LABEL
        JLabel userLabel = new JLabel("Player: " + username);

        userLabel.setBounds(20, 80, 200, 30);

        userLabel.setForeground(Color.WHITE);

        userLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(userLabel);

        // SCORE LABEL
        scoreLabel = new JLabel("Score: 0");

        scoreLabel.setBounds(550, 80, 120, 30);

        scoreLabel.setForeground(Color.GREEN);

        scoreLabel.setFont(new Font("Arial", Font.BOLD, 16));

        add(scoreLabel);

        // PROGRESS LABEL
        progressLabel = new JLabel();

        progressLabel.setBounds(20, 120, 200, 30);

        progressLabel.setForeground(Color.CYAN);

        progressLabel.setFont(new Font("Arial", Font.BOLD, 15));

        add(progressLabel);

        // QUESTION LABEL
        questionLabel = new JLabel();

        questionLabel.setBounds(20, 170, 650, 30);

        questionLabel.setForeground(Color.WHITE);

        questionLabel.setFont(new Font("Arial", Font.BOLD, 18));

        add(questionLabel);

        // OPTIONS
        options = new JRadioButton[4];

        group = new ButtonGroup();

        for(int i = 0; i < 4; i++) {

            options[i] = new JRadioButton();

            options[i].setBounds(40, 220 + (i * 45), 500, 35);

            options[i].setBackground(new Color(20,20,20));

            options[i].setForeground(Color.WHITE);

            options[i].setFont(new Font("Arial", Font.PLAIN, 16));

            group.add(options[i]);

            add(options[i]);
        }

        // NEXT BUTTON
        JButton nextBtn = new JButton("Next Question");

        nextBtn.setBounds(240, 400, 180, 40);

        nextBtn.setFont(new Font("Arial", Font.BOLD, 16));

        nextBtn.setBackground(Color.ORANGE);

        nextBtn.setFocusPainted(false);

        add(nextBtn);

        // BUTTON ACTION
        nextBtn.addActionListener(e -> checkAnswer());

        // LOAD QUESTION
        loadQuestion();

        // SHOW FRAME
        setVisible(true);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    // LOAD QUESTION METHOD
    void loadQuestion() {

        if(index < questions.size()) {

            Question q = questions.get(index);

            progressLabel.setText(
                    "Question "
                            + (index + 1)
                            + " of "
                            + questions.size()
            );

            questionLabel.setText(q.question);

            for(int i = 0; i < 4; i++) {

                options[i].setText(q.options[i]);
            }
        }

        else {

            dispose();

            new ScoreFrame(score, username);
        }
    }

    // CHECK ANSWER METHOD
    void checkAnswer() {

        Question q = questions.get(index);

        int selected = -1;

        for(int i = 0; i < 4; i++) {

            if(options[i].isSelected()) {

                selected = i;
            }
        }

        // CORRECT ANSWER
        if(selected == q.correct) {

            score += 100;

            JOptionPane.showMessageDialog(this,
                    "Correct Answer!");
        }

        // WRONG ANSWER
        else {

            JOptionPane.showMessageDialog(this,
                    "Wrong Answer!\nCorrect Answer: "
                            + q.options[q.correct]);
        }

       
        scoreLabel.setText("Score: " + score);

        
        group.clearSelection();

       
        index++;

        loadQuestion();
    }
}