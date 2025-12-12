💊 DocMe — Intelligent Symptom Checker (Java OOP + Swing GUI)

DocMe is a smart medical helper system built using Java OOP and Swing GUI.
Users enter symptoms, and the system instantly gives:

✔️ Likely conditions
✔️ Emergency detection
✔️ Auto-generated prescription
✔️ Clean, modern GUI

Built with real OOP design in mind — Encapsulation, Modularity, Clean Architecture, and extensibility.

🚀 Features
🧬 Symptom Diagnosis

Matches each symptom with predefined rules to suggest likely conditions
(e.g., fever → Viral Infection, cough → Flu/Common Cold).

🚨 Emergency Detection

Flags life-threatening symptoms like:

chest pain

unconsciousness

severe bleeding

shortness of breath

If detected → user is warned immediately to seek medical help.

🧾 Prescription Generator

Automatically suggests medicines based on conditions and adds doctor notes.

👤 Patient Management

Stores patient name, age, and all reported symptoms using secure OOP encapsulation.

🖥️ Beautiful Swing GUI

A custom GUI with:

Gradient backgrounds

Rounded cards

Styled buttons

HTML-rendered output area

Smooth, modern, and user-friendly.

🏗️ Class Structure (OOP Breakdown)
1. Patient

Stores:

name

age

symptoms (List<String>)
Provides controlled access → core example of Encapsulation.

2. DiagnosisEngine

Processes symptoms → returns:

likely conditions

emergency status

Uses HashMap, HashSet, and rule-based evaluation.

3. DiagnosisResult

Holds:

conditions list

boolean emergency flag

4. Prescription

Generates:

medicines

notes

timestamp
Formatted using HTML for GUI output.

5. ClinicSwingDemo

Main GUI class (extends JFrame). Handles:

User input

Button actions

Displaying results visually

🧠 How It Works (Flow)

User enters name, age, symptoms

Patient object is created

DiagnosisEngine evaluates symptoms

DiagnosisResult is produced

Prescription builds recommended medicines

GUI displays everything neatly

📸 Screenshots
<img width="1153" height="739" alt="image" src="https://github.com/user-attachments/assets/5084eeed-3050-4dc9-a07f-ca6dc6e77173" />



🛠️ Technologies Used

Java 8+

Swing GUI

OOP Concepts

Collections (Map, Set, List)

📚 References

Core Java Vol. I – Cay Horstmann

Java: The Complete Reference – Herbert Schildt

Oracle Java Docs

WHO medical symptom guidelines

WebMD symptom reference

🧭 Future Scope

AI-based diagnosis

Real hospital API integration

Android version

Doctor & medicine database backend

🙌 Team 

Athmana Devi 

Ayisha Zahrin 

Fathima Hindh

Sara Ajeeba 



❤️ Closing Note

DocMe makes healthcare guidance fast, simple, and safe —
so you never get stuck wondering “Should I see a doctor… or is this nothing?”

Use DocMe. Stay smart. Stay safe.
