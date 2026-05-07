import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class GiftListApp extends JFrame {

    private static final String FILE_NAME = "gifts.txt";

    private final ArrayList<Gift> gifts = new ArrayList<>();
    private double total = 0.0;

    private final JTextField nameField = new JTextField(18);
    private final JTextField priceField = new JTextField(18);
    private final JTextField makerField = new JTextField(18);
    private final JComboBox<String> receiverBox =
            new JComboBox<>(new String[]{"Anne", "David", "Elsa", "John"});

    private final JLabel totalLabel = new JLabel("Total: 0.00 €");

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new Object[]{"Gift", "Price", "Maker", "Receiver"}, 0) {
        @Override
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    public GiftListApp() {
        setTitle("Gift List");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(650, 320);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(main);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 4, 4, 4);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0; c.gridy = 0;
        form.add(new JLabel("Gift name:"), c);
        c.gridx = 1;
        form.add(nameField, c);

        c.gridx = 0; c.gridy = 1;
        form.add(new JLabel("Price (€):"), c);
        c.gridx = 1;
        form.add(priceField, c);

        c.gridx = 0; c.gridy = 2;
        form.add(new JLabel("Maker:"), c);
        c.gridx = 1;
        form.add(makerField, c);

        c.gridx = 0; c.gridy = 3;
        form.add(new JLabel("Receiver:"), c);
        c.gridx = 1;
        form.add(receiverBox, c);

        JButton addButton = new JButton("Add gift");
        c.gridx = 0; c.gridy = 4; c.gridwidth = 2;
        c.anchor = GridBagConstraints.CENTER;
        form.add(addButton, c);

        main.add(form, BorderLayout.NORTH);
        main.add(new JScrollPane(new JTable(tableModel)), BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        bottom.add(totalLabel);
        main.add(bottom, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addGift());

        loadFromFile(); // ⬅️ load saved data
        setVisible(true);
    }

    private void addGift() {
        try {
            Gift gift = new Gift(
                    nameField.getText().trim(),
                    Double.parseDouble(priceField.getText().replace(",", ".")),
                    makerField.getText().trim(),
                    (String) receiverBox.getSelectedItem()
            );

            gifts.add(gift);
            saveToFile();
            addGiftToTable(gift);

            nameField.setText("");
            priceField.setText("");
            makerField.setText("");
            nameField.requestFocus();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input.");
        }
    }

    private void addGiftToTable(Gift gift) {
        tableModel.addRow(new Object[]{
                gift.getName(),
                String.format("%.2f €", gift.getPrice()),
                gift.getMaker(),
                gift.getReceiver()
        });
        total += gift.getPrice();
        totalLabel.setText("Total: " + String.format("%.2f €", total));
    }

    // ================= FILE HANDLING =================

    private void saveToFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Gift g : gifts) {
                out.println(g);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving file.");
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = in.readLine()) != null) {
                Gift gift = Gift.fromString(line);
                gifts.add(gift);
                addGiftToTable(gift);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error loading file.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GiftListApp::new);
    }
}
