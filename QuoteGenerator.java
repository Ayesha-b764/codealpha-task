import java.awt.*;
import java.util.Random;
import javax.swing.*;

public class QuoteGenerator extends JFrame {
    private JLabel quoteLabel, authorLabel;
    private JButton generateBtn;

    // Quotes stored as [quote, author]
    private String[][] quotes = {
        {"The best way to get started is to quit talking and begin doing.", "Walt Disney"},
        {"Don't let yesterday take up too much of today.", "Will Rogers"},
        {"It's not whether you get knocked down, it's whether you get up.", "Vince Lombardi"},
        {"Success is not final, failure is not fatal: it is the courage to continue that counts.", "Winston Churchill"},
        {"Hardships often prepare ordinary people for an extraordinary destiny.", "C.S. Lewis"},
        {"Your time is limited, don't waste it living someone else's life.", "Steve Jobs"},
        {"Believe you can and you're halfway there.", "Theodore Roosevelt"}
    };

    public QuoteGenerator() {
        setTitle("Random Quote Generator");
        setSize(500, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Quote Label
        quoteLabel = new JLabel("Click the button to get a quote!", SwingConstants.CENTER);
        quoteLabel.setFont(new Font("Serif", Font.BOLD, 16));

        // Author Label
        authorLabel = new JLabel("", SwingConstants.CENTER);
        authorLabel.setFont(new Font("Serif", Font.ITALIC, 14));

        // Button
        generateBtn = new JButton("New Quote");
        generateBtn.addActionListener(e -> showRandomQuote());

        // Add components
        add(generateBtn, BorderLayout.NORTH);
        add(quoteLabel, BorderLayout.CENTER);
        add(authorLabel, BorderLayout.SOUTH);

        // Center the window
        setLocationRelativeTo(null);

        // Show the app
        setVisible(true);
    }

    // Method to show a random quote
    private void showRandomQuote() {
        Random rand = new Random();
        int index = rand.nextInt(quotes.length);
        quoteLabel.setText("\"" + quotes[index][0] + "\"");
        authorLabel.setText("- " + quotes[index][1]);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuoteGenerator());
    }
}
