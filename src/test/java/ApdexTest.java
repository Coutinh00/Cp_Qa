// Lucas Barreto Consentino - RM: 557107
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ApdexTest {
    
    private Apdex apdex;
    
    @BeforeEach
    void setUp() {
        apdex = new Apdex();
    }
    
    @Test
    void testConstructor() {
        assertEquals(0, apdex.getSatisfiedCount());
        assertEquals(0, apdex.getToleratingCount());
        assertEquals(0, apdex.getFrustratedCount());
        assertEquals(0, apdex.getTotalResponses());
    }
    
    @Test
    void testTotalAmostras() {
        assertEquals(557107, Apdex.getTotalAmostras());
    }
    
    @Test
    void testAddResponseTimeSatisfied() {
        apdex.addResponseTime(0.3); // Menor que 0.5s
        assertEquals(1, apdex.getSatisfiedCount());
        assertEquals(0, apdex.getToleratingCount());
        assertEquals(0, apdex.getFrustratedCount());
    }
    
    @Test
    void testAddResponseTimeTolerating() {
        apdex.addResponseTime(1.0); // Entre 0.5s e 4.0s
        assertEquals(0, apdex.getSatisfiedCount());
        assertEquals(1, apdex.getToleratingCount());
        assertEquals(0, apdex.getFrustratedCount());
    }
    
    @Test
    void testAddResponseTimeFrustrated() {
        apdex.addResponseTime(5.0); // Maior que 4.0s
        assertEquals(0, apdex.getSatisfiedCount());
        assertEquals(0, apdex.getToleratingCount());
        assertEquals(1, apdex.getFrustratedCount());
    }
    
    @Test
    void testCalculateApdexWithNoResponses() {
        assertEquals(0.0, apdex.calculateApdex());
    }
    
    @Test
    void testCalculateApdexAllSatisfied() {
        apdex.addResponseTime(0.1);
        apdex.addResponseTime(0.2);
        apdex.addResponseTime(0.3);
        assertEquals(1.0, apdex.calculateApdex());
    }
    
    @Test
    void testCalculateApdexMixedResponses() {
        apdex.addResponseTime(0.1); // Satisfied
        apdex.addResponseTime(1.0); // Tolerating
        apdex.addResponseTime(5.0); // Frustrated
        assertEquals(0.5, apdex.calculateApdex()); // (1 + 0.5*1 + 0*1) / 3 = 0.5
    }
    
    @Test
    void testClassificationExcelente() {
        // Para ser Excelente, precisa de >= 0.94
        // Vamos criar um cenário com 94% satisfied e 6% tolerating
        for (int i = 0; i < 94; i++) {
            apdex.addResponseTime(0.1); // Satisfied
        }
        for (int i = 0; i < 6; i++) {
            apdex.addResponseTime(1.0); // Tolerating
        }
        assertEquals("Excelente", apdex.getClassification());
    }
    
    @Test
    void testClassificationBom() {
        // Para ser Bom, precisa de >= 0.85 e < 0.94
        // Vamos criar um cenário com 85% satisfied e 15% tolerating
        for (int i = 0; i < 85; i++) {
            apdex.addResponseTime(0.1); // Satisfied
        }
        for (int i = 0; i < 15; i++) {
            apdex.addResponseTime(1.0); // Tolerating
        }
        assertEquals("Bom", apdex.getClassification());
    }
    
    @Test
    void testClassificationAceitavel() {
        // Para ser Aceitável, precisa de >= 0.70 e < 0.85
        // Vamos criar um cenário com 70% satisfied e 30% tolerating
        for (int i = 0; i < 70; i++) {
            apdex.addResponseTime(0.1); // Satisfied
        }
        for (int i = 0; i < 30; i++) {
            apdex.addResponseTime(1.0); // Tolerating
        }
        assertEquals("Aceitável", apdex.getClassification());
    }
    
    @Test
    void testClassificationPobre() {
        // Para ser Pobre, precisa de >= 0.50 e < 0.70
        // Vamos criar um cenário com 50% satisfied e 50% tolerating
        for (int i = 0; i < 50; i++) {
            apdex.addResponseTime(0.1); // Satisfied
        }
        for (int i = 0; i < 50; i++) {
            apdex.addResponseTime(1.0); // Tolerating
        }
        assertEquals("Pobre", apdex.getClassification());
    }
    
    @Test
    void testClassificationInaceitavel() {
        // Para ser Inaceitável, precisa de < 0.50
        // Vamos criar um cenário com 40% satisfied e 60% tolerating
        for (int i = 0; i < 40; i++) {
            apdex.addResponseTime(0.1); // Satisfied
        }
        for (int i = 0; i < 60; i++) {
            apdex.addResponseTime(1.0); // Tolerating
        }
        assertEquals("Inaceitável", apdex.getClassification());
    }
    
    @Test
    void testClassificationWithFrustratedResponses() {
        // Cenário com algumas respostas frustradas
        apdex.addResponseTime(0.1); // Satisfied
        apdex.addResponseTime(1.0); // Tolerating
        apdex.addResponseTime(5.0); // Frustrated
        // Apdex = (1 + 0.5*1 + 0*1) / 3 = 0.5
        assertEquals("Pobre", apdex.getClassification());
    }
    
    @Test
    void testReset() {
        apdex.addResponseTime(0.1);
        apdex.addResponseTime(1.0);
        apdex.addResponseTime(5.0);
        
        apdex.reset();
        
        assertEquals(0, apdex.getSatisfiedCount());
        assertEquals(0, apdex.getToleratingCount());
        assertEquals(0, apdex.getFrustratedCount());
        assertEquals(0, apdex.getTotalResponses());
        assertEquals(0.0, apdex.calculateApdex());
    }
    
    @Test
    void testBoundaryValues() {
        // Testando valores limite
        apdex.addResponseTime(0.5); // Exatamente no limite satisfied/tolerating
        apdex.addResponseTime(4.0); // Exatamente no limite tolerating/frustrated
        
        assertEquals(1, apdex.getSatisfiedCount()); // 0.5 <= 0.5, então satisfied
        assertEquals(1, apdex.getToleratingCount()); // 4.0 <= 4.0, então tolerating
        assertEquals(0, apdex.getFrustratedCount());
    }
    
    @Test
    void testMultipleResponses() {
        // Testando múltiplas respostas para verificar contadores
        for (int i = 0; i < 10; i++) {
            apdex.addResponseTime(0.1); // Satisfied
        }
        for (int i = 0; i < 5; i++) {
            apdex.addResponseTime(2.0); // Tolerating
        }
        for (int i = 0; i < 3; i++) {
            apdex.addResponseTime(6.0); // Frustrated
        }
        
        assertEquals(10, apdex.getSatisfiedCount());
        assertEquals(5, apdex.getToleratingCount());
        assertEquals(3, apdex.getFrustratedCount());
        assertEquals(18, apdex.getTotalResponses());
        
        // Apdex = (10 + 0.5*5 + 0*3) / 18 = 12.5 / 18 = 0.694...
        assertEquals("Aceitável", apdex.getClassification());
    }
}
