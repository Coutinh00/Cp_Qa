// Lucas Barreto Consentino - RM: 557107
public class Apdex {
    
    private static final int TOTAL_AMOSTRAS = 557107; // RM do aluno
    private static final double TARGET_TIME = 0.5; // Tempo alvo em segundos
    private static final double FRUSTRATED_TIME = 4.0; // Tempo de frustração em segundos
    
    private int satisfiedCount;
    private int toleratingCount;
    private int frustratedCount;
    
    public Apdex() {
        this.satisfiedCount = 0;
        this.toleratingCount = 0;
        this.frustratedCount = 0;
    }
    
    public void addResponseTime(double responseTime) {
        if (responseTime <= TARGET_TIME) {
            satisfiedCount++;
        } else if (responseTime <= FRUSTRATED_TIME) {
            toleratingCount++;
        } else {
            frustratedCount++;
        }
    }
    
    public double calculateApdex() {
        int totalResponses = satisfiedCount + toleratingCount + frustratedCount;
        if (totalResponses == 0) {
            return 0.0;
        }
        
        double satisfiedScore = satisfiedCount;
        double toleratingScore = toleratingCount * 0.5;
        
        return (satisfiedScore + toleratingScore) / totalResponses;
    }
    
    public String getClassification() {
        double apdex = calculateApdex();
        
        if (apdex >= 0.94) {
            return "Excelente";
        } else if (apdex >= 0.85) {
            return "Bom";
        } else if (apdex >= 0.70) {
            return "Aceitável";
        } else if (apdex >= 0.50) {
            return "Pobre";
        } else {
            return "Inaceitável";
        }
    }
    
    public int getSatisfiedCount() {
        return satisfiedCount;
    }
    
    public int getToleratingCount() {
        return toleratingCount;
    }
    
    public int getFrustratedCount() {
        return frustratedCount;
    }
    
    public int getTotalResponses() {
        return satisfiedCount + toleratingCount + frustratedCount;
    }
    
    public static int getTotalAmostras() {
        return TOTAL_AMOSTRAS;
    }
    
    public void reset() {
        this.satisfiedCount = 0;
        this.toleratingCount = 0;
        this.frustratedCount = 0;
    }
}
