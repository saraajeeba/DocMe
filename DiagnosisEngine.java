import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

class DiagnosisEngine {
   private Map<String, String> rules = new HashMap();
   private Set<String> emergencies = new HashSet();

   public DiagnosisEngine() {
      this.rules.put("fever", "Viral Infection");
      this.rules.put("cough", "Common Cold or Flu");
      this.rules.put("headache", "Migraine or Dehydration");
      this.rules.put("sore throat", "Throat Infection");
      this.rules.put("fatigue", "Anemia or Viral Fever");
      this.rules.put("vomiting", "Food Poisoning");
      this.rules.put("nausea", "Stomach Infection");
      this.rules.put("rash", "Allergic Reaction");
      this.rules.put("diarrhea", "Gastroenteritis");
      this.rules.put("stomach pain", "Ulcer or Indigestion");
      this.rules.put("dizziness", "Low Blood Pressure");
      this.rules.put("body pain", "Viral Fever");
      this.rules.put("runny nose", "Cold or Sinusitis");
      this.rules.put("chest pain", "Possible Heart Problem");
      this.rules.put("shortness of breath", "Asthma or Cardiac Issue");
      this.rules.put("unconscious", "Severe Emergency");
      this.rules.put("bleeding", "Wound or Internal Injury");
      this.emergencies.addAll(Arrays.asList("chest pain", "shortness of breath", "unconscious", "severe bleeding"));
   }

   public DiagnosisResult evaluate(Patient var1) {
      DiagnosisResult var2 = new DiagnosisResult();
      Iterator var3 = var1.getReportedSymptoms().iterator();

      while(var3.hasNext()) {
         String var4 = (String)var3.next();
         String var5 = var4.toLowerCase().trim();
         if (this.rules.containsKey(var5)) {
            var2.addCondition((String)this.rules.get(var5));
         }

         if (this.emergencies.contains(var5)) {
            var2.setEmergency(true);
         }
      }

      if (var2.getLikelyConditions().isEmpty()) {
         var2.addCondition("No clear diagnosis found. Consult a doctor.");
      }

      return var2;
   }
}