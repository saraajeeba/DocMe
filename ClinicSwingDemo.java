import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.List;

// -------------------- Patient (Encapsulation) --------------------
class Patient {
    private String name;
    private int age;
    private List<String> reportedSymptoms = new ArrayList<>();

    public Patient(String name, int age) {
        this.name = name.isEmpty() ? "Unknown" : name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void addSymptom(String s) {
        reportedSymptoms.add(s);
    }

    public List<String> getReportedSymptoms() {
        return reportedSymptoms;
    }
}

// -------------------- DiagnosisResult --------------------
class DiagnosisResult {
    private List<String> likelyConditions = new ArrayList<>();
    private boolean emergency = false;

    public void addCondition(String c) {
        likelyConditions.add(c);
    }

    public List<String> getLikelyConditions() {
        return likelyConditions;
    }

    public void setEmergency(boolean e) {
        emergency = e;
    }

    public boolean isEmergency() {
        return emergency;
    }
}

// -------------------- Diagnosis Engine --------------------
class DiagnosisEngine {
    private Map<String, String> rules = new HashMap<>();
    private Set<String> emergencies = new HashSet<>();

    public DiagnosisEngine() {
        // General illness rules
        rules.put("fever", "Viral Infection");
        rules.put("cough", "Common Cold or Flu");
        rules.put("headache", "Migraine or Dehydration");
        rules.put("sore throat", "Throat Infection");
        rules.put("fatigue", "Anemia or Viral Fever");
        rules.put("vomiting", "Food Poisoning");
        rules.put("nausea", "Stomach Infection");
        rules.put("rash", "Allergic Reaction");
        rules.put("diarrhea", "Gastroenteritis");
        rules.put("stomach pain", "Ulcer or Indigestion");
        rules.put("dizziness", "Low Blood Pressure");
        rules.put("body pain", "Viral Fever");
        rules.put("runny nose", "Cold or Sinusitis");
        rules.put("chest pain", "Possible Heart Problem");
        rules.put("shortness of breath", "Asthma or Cardiac Issue");
        rules.put("unconscious", "Severe Emergency");
        rules.put("bleeding", "Wound or Internal Injury");

        // Emergency symptoms
        emergencies.addAll(Arrays.asList("chest pain", "shortness of breath", "unconscious", "severe bleeding"));
    }

    public DiagnosisResult evaluate(Patient p) {
        DiagnosisResult result = new DiagnosisResult();

        for (String s : p.getReportedSymptoms()) {
            String symptom = s.toLowerCase().trim();
            if (rules.containsKey(symptom))
                result.addCondition(rules.get(symptom));
            if (emergencies.contains(symptom))
                result.setEmergency(true);
        }

        if (result.getLikelyConditions().isEmpty()) {
            result.addCondition("No clear diagnosis found. Consult a doctor.");
        }

        return result;
    }
}

// -------------------- Prescription --------------------
class Prescription {
    private String doctorName;
    private LocalDateTime issuedAt;
    private List<String> medicines = new ArrayList<>();
    private String note;

    public Prescription(String doctorName) {
        this.doctorName = doctorName;
        this.issuedAt = LocalDateTime.now();
    }

    public void addMedicine(String m) {
        medicines.add(m);
    }

    public void addNote(String n) {
        this.note = n;
    }

    @Override
    public String toString() {
        return "Doctor: " + doctorName +
                "<br>Date: " + issuedAt +
                "<br>Medicines: " + medicines +
                "<br>Note: " + note;
    }
}

// -------------------- Gradient Panel --------------------
class GradientPanel extends JPanel {
    private Color color1, color2;

    public GradientPanel(Color c1, Color c2) {
        color1 = c1;
        color2 = c2;
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
        super.paintComponent(g);
    }
}

// -------------------- Rounded Panel --------------------
class RoundedPanel extends JPanel {
    private int radius;

    public RoundedPanel(int radius, Color bg) {
        this.radius = radius;
        setBackground(bg);
        setOpaque(true); // Fix: allow input in child components
        setBorder(new EmptyBorder(20, 30, 20, 30));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
        // Shadow effect
        g2.setColor(new Color(0, 0, 0, 30));
        g2.fillRoundRect(5, getHeight() - 10, getWidth() - 10, 10, radius, radius);
        super.paintComponent(g);
    }
}

// -------------------- Styled Button --------------------
class StyledButton extends JButton {
    private Color normal, hover;

    public StyledButton(String text, Color normal, Color hover) {
        super(text);
        this.normal = normal;
        this.hover = hover;
        setFocusPainted(false);
        setBackground(normal);
        setForeground(Color.WHITE);
        setFont(new Font("Segoe UI", Font.BOLD, 16));
        setBorder(new StyledButton.RoundedBorder(18));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                setBackground(hover);
            }

            public void mouseExited(MouseEvent e) {
                setBackground(normal);
            }
        });
    }

    static class RoundedBorder extends LineBorder {
        public RoundedBorder(int radius) {
            super(new Color(0, 0, 0, 0), 0, true);
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0, 0, 0, 30));
            g2.drawRoundRect(x, y, width - 1, height - 1, 18, 18);
        }
    }
}

// -------------------- Swing GUI --------------------
public class ClinicSwingDemo extends JFrame {
    private JTextField nameField, ageField, symptomsField;
    private JEditorPane outputArea;

    public ClinicSwingDemo() {
        setTitle("💊 DocMe");
        setSize(800, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // --- Gradient Background ---
        GradientPanel bgPanel = new GradientPanel(new Color(180, 210, 255), new Color(0, 70, 160));
        bgPanel.setLayout(new BorderLayout(0, 0));
        setContentPane(bgPanel);

        // --- Gradient Header ---
        GradientPanel header = new GradientPanel(new Color(0, 70, 160), new Color(0, 120, 255));
        header.setPreferredSize(new Dimension(800, 80));
        header.setLayout(new BorderLayout());
        JLabel title = new JLabel("💊 DocMe", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 36));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(10, 0, 10, 0));
        header.add(title, BorderLayout.CENTER);
        bgPanel.add(header, BorderLayout.NORTH);

        // --- Form Card ---
        RoundedPanel formPanel = new RoundedPanel(28, new Color(255, 255, 255, 220));
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 18, 10, 18);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel nameLabel = new JLabel("Patient Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        nameLabel.setForeground(new Color(10, 30, 80));
        formPanel.add(nameLabel, gbc);

        gbc.gridx = 1;
        nameField = new JTextField();
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        nameField.setToolTipText("Enter full patient name");
        nameField.setPreferredSize(new Dimension(220, 32)); // Fix: make field wide enough
        formPanel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        ageLabel.setForeground(new Color(10, 30, 80));
        formPanel.add(ageLabel, gbc);

        gbc.gridx = 1;
        ageField = new JTextField();
        ageField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        ageField.setToolTipText("Enter age in years");
        ageField.setPreferredSize(new Dimension(220, 32)); // Fix: make field wide enough
        formPanel.add(ageField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        JLabel symptomsLabel = new JLabel("Symptoms (comma-separated):");
        symptomsLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        symptomsLabel.setForeground(new Color(10, 30, 80));
        formPanel.add(symptomsLabel, gbc);

        gbc.gridx = 1;
        symptomsField = new JTextField();
        symptomsField.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        symptomsField.setToolTipText("e.g., fever, cough, headache");
        symptomsField.setPreferredSize(new Dimension(220, 32)); // Fix: make field wide enough
        formPanel.add(symptomsField, gbc);

        gbc.gridx = 0;
        gbc.gridy++;
        StyledButton submitBtn = new StyledButton("🩺 Diagnose", new Color(0, 180, 90), new Color(0, 220, 120));
        StyledButton clearBtn = new StyledButton("🧹 Clear", new Color(220, 40, 40), new Color(255, 80, 80));
        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 16, 0));
        btnPanel.setOpaque(false);
        btnPanel.add(submitBtn);
        btnPanel.add(clearBtn);
        gbc.gridwidth = 2;
        formPanel.add(btnPanel, gbc);

        // --- Center the form ---
        JPanel formWrapper = new JPanel(new GridBagLayout());
        formWrapper.setOpaque(false);
        formWrapper.add(formPanel, new GridBagConstraints());
        bgPanel.add(formWrapper, BorderLayout.CENTER);

        // --- Output Card ---
        RoundedPanel outputCard = new RoundedPanel(28, new Color(230, 245, 255, 230));
        outputCard.setLayout(new BorderLayout());
        outputCard.setBorder(new EmptyBorder(10, 30, 10, 30));
        JLabel outputLabel = new JLabel("Diagnosis & Prescription");
        outputLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        outputLabel.setForeground(new Color(0, 70, 160));
        outputLabel.setBorder(new EmptyBorder(8, 0, 8, 0));
        outputCard.add(outputLabel, BorderLayout.NORTH);

        outputArea = new JEditorPane();
        outputArea.setContentType("text/html");
        outputArea.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        outputArea.setEditable(false);
        outputArea.setBackground(new Color(230, 245, 255, 230));
        outputArea.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);

        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        outputCard.add(scroll, BorderLayout.CENTER);

        // --- Output area at bottom ---
        bgPanel.add(outputCard, BorderLayout.SOUTH);

        // --- Button Actions ---
        submitBtn.addActionListener(e -> handleSubmit());
        clearBtn.addActionListener(e -> {
            nameField.setText("");
            ageField.setText("");
            symptomsField.setText("");
            outputArea.setText("");
        });
    }

    private void handleSubmit() {
        try {
            String name = nameField.getText().trim();
            int age;
            try {
                age = Integer.parseInt(ageField.getText().trim());
            } catch (NumberFormatException ex) {
                age = -1;
            }

            String[] symps = symptomsField.getText().trim().split(",");
            Patient patient = new Patient(name, age);
            for (String s : symps) {
                if (!s.trim().isEmpty())
                    patient.addSymptom(s.trim());
            }

            DiagnosisEngine engine = new DiagnosisEngine();
            DiagnosisResult result = engine.evaluate(patient);

            Prescription pres = new Prescription("Dr. Emily Johnson");
            if (result.isEmergency()) {
                pres.addMedicine("Immediate ER Attention Required!");
                pres.addNote("Call ambulance or go to the nearest hospital!");
            } else {
                Map<String, String> medMap = new HashMap<>();
                medMap.put("fever", "Paracetamol 500mg");
                medMap.put("cold", "Cetrizine");
                medMap.put("flu", "Oseltamivir");
                medMap.put("infection", "Amoxicillin 250mg");
                medMap.put("allergic", "Antihistamine");
                medMap.put("pain", "Ibuprofen 400mg");

                for (String condition : result.getLikelyConditions()) {
                    for (String key : medMap.keySet()) {
                        if (condition.toLowerCase().contains(key)) {
                            pres.addMedicine(medMap.get(key));
                        }
                    }
                }
                pres.addNote("Drink fluids, rest, and follow up if not improved.");
            }

            // --- Output (HTML formatting) ---
            StringBuilder sb = new StringBuilder();
            sb.append("<html><body style='font-family:Segoe UI,Poppins,sans-serif;color:#003366;'>");
            sb.append("<b>👤 Patient:</b> ").append(patient.getName())
                    .append(" <span style='color:#0055aa;'>(Age: ")
                    .append(patient.getAge() == -1 ? "N/A" : patient.getAge()).append(")</span><br>");
            sb.append("<b>🩹 Symptoms:</b> ").append(String.join(", ", patient.getReportedSymptoms())).append("<br>");
            sb.append("<b>💡 Likely Conditions:</b> ").append(String.join(", ", result.getLikelyConditions()))
                    .append("<br>");
            sb.append("<b>🚨 Emergency:</b> ");
            if (result.isEmergency()) {
                sb.append("<span style='color:#d8000c;font-weight:bold;'>YES</span>");
            } else {
                sb.append("<span style='color:#009900;'>NO</span>");
            }
            sb.append("<br><br>");
            sb.append("<b>🧾 Prescription:</b><br><div style='margin-left:18px;'>").append(pres.toString())
                    .append("</div>");
            sb.append("</body></html>");

            outputArea.setText(sb.toString());
            outputArea.setCaretPosition(0);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClinicSwingDemo().setVisible(true));
    }
}