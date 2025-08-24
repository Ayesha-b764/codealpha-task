import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class FlashcardApp extends JFrame {
    private ArrayList<Flashcard> flashcards = new ArrayList<>();
    private int currentIndex = 0;
    private boolean showingAnswer = false;

    private JLabel cardText;
    private JButton toggleBtn, nextBtn, prevBtn, addBtn, editBtn, deleteBtn;
    private JTextField questionField, answerField;

    public FlashcardApp() {
        setTitle("Flashcard Quiz App");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top - Display
        cardText = new JLabel("No flashcards yet", SwingConstants.CENTER);
        cardText.setFont(new Font("Arial", Font.BOLD, 16));
        add(cardText, BorderLayout.NORTH);

        // Center - Buttons
        JPanel centerPanel = new JPanel();
        toggleBtn = new JButton("Show Answer");
        nextBtn = new JButton("Next");
        prevBtn = new JButton("Previous");

        centerPanel.add(prevBtn);
        centerPanel.add(toggleBtn);
        centerPanel.add(nextBtn);
        add(centerPanel, BorderLayout.CENTER);

        // Bottom - Add/Edit
        JPanel bottomPanel = new JPanel(new GridLayout(5, 1));
        questionField = new JTextField();
        answerField = new JTextField();
        addBtn = new JButton("Add");
        editBtn = new JButton("Edit");
        deleteBtn = new JButton("Delete");

        bottomPanel.add(new JLabel("Question:"));
        bottomPanel.add(questionField);
        bottomPanel.add(new JLabel("Answer:"));
        bottomPanel.add(answerField);

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(editBtn);
        btnPanel.add(deleteBtn);
        bottomPanel.add(btnPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        // Event Listeners
        toggleBtn.addActionListener(e -> toggleCard());
        nextBtn.addActionListener(e -> nextCard());
        prevBtn.addActionListener(e -> prevCard());
        addBtn.addActionListener(e -> addCard());
        editBtn.addActionListener(e -> editCard());
        deleteBtn.addActionListener(e -> deleteCard());

        setVisible(true);
    }

    private void toggleCard() {
        if (flashcards.isEmpty()) return;

        Flashcard card = flashcards.get(currentIndex);
        showingAnswer = !showingAnswer;
        cardText.setText(showingAnswer ? "Answer: " + card.answer : "Question: " + card.question);
    }

    private void nextCard() {
        if (flashcards.isEmpty()) return;
        currentIndex = (currentIndex + 1) % flashcards.size();
        showingAnswer = false;
        updateCard();
    }

    private void prevCard() {
        if (flashcards.isEmpty()) return;
        currentIndex = (currentIndex - 1 + flashcards.size()) % flashcards.size();
        showingAnswer = false;
        updateCard();
    }

    private void updateCard() {
        if (flashcards.isEmpty()) {
            cardText.setText("No flashcards yet");
        } else {
            cardText.setText("Question: " + flashcards.get(currentIndex).question);
        }
    }

    private void addCard() {
        String q = questionField.getText().trim();
        String a = answerField.getText().trim();
        if (!q.isEmpty() && !a.isEmpty()) {
            flashcards.add(new Flashcard(q, a));
            currentIndex = flashcards.size() - 1;
            showingAnswer = false;
            updateCard();
            questionField.setText("");
            answerField.setText("");
        }
    }

    private void editCard() {
        if (flashcards.isEmpty()) return;
        String q = questionField.getText().trim();
        String a = answerField.getText().trim();
        if (!q.isEmpty() && !a.isEmpty()) {
            flashcards.get(currentIndex).question = q;
            flashcards.get(currentIndex).answer = a;
            showingAnswer = false;
            updateCard();
            questionField.setText("");
            answerField.setText("");
        }
    }

    private void deleteCard() {
        if (flashcards.isEmpty()) return;
        flashcards.remove(currentIndex);
        if (currentIndex >= flashcards.size()) currentIndex = flashcards.size() - 1;
        showingAnswer = false;
        updateCard();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlashcardApp::new);
    }

    static class Flashcard {
        String question, answer;

        Flashcard(String q, String a) {
            question = q;
            answer = a;
        }
    }
}


