import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class OnlineFeedbackForm extends JFrame implements ActionListener {
    private JRadioButton rb1, rb2, rb3, rb4, rb5;
    private JTextArea taComments;
    private JButton btnSubmit;
    private ButtonGroup ratingGroup;

    public OnlineFeedbackForm() {
        setTitle("Online Feedback Form");
        setSize(400, 350);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ---------- Rating Panel ----------
        JPanel panelRating = new JPanel();
        panelRating.setLayout(new GridLayout(2, 1));
        panelRating.setBorder(BorderFactory.createTitledBorder("Rate Our Service (1 - 5 Stars)"));

        JPanel starsPanel = new JPanel(new FlowLayout());
        rb1 = new JRadioButton("★ 1");
        rb2 = new JRadioButton("★ 2");
        rb3 = new JRadioButton("★ 3");
        rb4 = new JRadioButton("★ 4");
        rb5 = new JRadioButton("★ 5");

        ratingGroup = new ButtonGroup();
        ratingGroup.add(rb1);
        ratingGroup.add(rb2);
        ratingGroup.add(rb3);
        ratingGroup.add(rb4);
        ratingGroup.add(rb5);

        starsPanel.add(rb1);
        starsPanel.add(rb2);
        starsPanel.add(rb3);
        starsPanel.add(rb4);
        starsPanel.add(rb5);
        panelRating.add(starsPanel);

        // ---------- Comment Panel ----------
        JPanel panelComment = new JPanel(new BorderLayout(5, 5));
        panelComment.setBorder(BorderFactory.createTitledBorder("Additional Comments"));
        taComments = new JTextArea(5, 30);
        panelComment.add(new JScrollPane(taComments), BorderLayout.CENTER);

        // ---------- Submit Button ----------
        btnSubmit = new JButton("Submit Feedback");
        btnSubmit.addActionListener(this);

        // ---------- Add to Frame ----------
        add(panelRating, BorderLayout.NORTH);
        add(panelComment, BorderLayout.CENTER);
        add(btnSubmit, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int rating = 0;
        if (rb1.isSelected()) rating = 1;
        else if (rb2.isSelected()) rating = 2;
        else if (rb3.isSelected()) rating = 3;
        else if (rb4.isSelected()) rating = 4;
        else if (rb5.isSelected()) rating = 5;

        String comments = taComments.getText().trim();

        if (rating == 0) {
            JOptionPane.showMessageDialog(this, "Please select a rating!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this,
                "⭐ Thank you for your feedback! ⭐\n\nYour Rating: " + rating + " stars\nYour Comments: " + comments,
                "Feedback Submitted",
                JOptionPane.INFORMATION_MESSAGE);

        // Clear fields after submission
        ratingGroup.clearSelection();
        taComments.setText("");
    }

    public static void main(String[] args) {
        new OnlineFeedbackForm();
    }
}
