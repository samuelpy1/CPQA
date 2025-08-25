// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//
// Nome: Samuel Patrick Yariwake
// RM: 556461

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import br.com.samuelyariwake.cpqa.Apdex;

public class ApdexTest {
    
    private Apdex apdex;
    private int total = 556461;

    @BeforeEach
    public void arrange() {
        this.apdex = new Apdex();
    }

    @Test
    public void testExcellentApdex() {
        float score = apdex.calcApdex(540000, 10000, total);
        assertEquals(0.98f, score, 0.01f);
    }

    @Test
    public void testGoodApdex() {
        float score = apdex.calcApdex(480000, 50000, total);
        assertEquals(0.91f, score, 0.01f);
    }

    @Test
    public void testFairApdex() {
        float score = apdex.calcApdex(390000, 80000, total);
        assertEquals(0.77f, score, 0.01f);
    }

    @Test
    public void testPoorApdex() {
        float score = apdex.calcApdex(280000, 120000, total);
        assertEquals(0.61f, score, 0.01f);
    }

    @Test
    public void testBadApdex() {
        float score = apdex.calcApdex(150000, 50000, total);
        assertEquals(0.31f, score, 0.01f);
    }

    @Test
    public void testUnacceptableApdex() {
        float score = apdex.calcApdex(50000, 20000, total);
        assertEquals(0.11f, score, 0.01f);
    }

    @Test
    public void testPerfectApdex() {
        float score = apdex.calcApdex(total, 0, total);
        assertEquals(1.0f, score, 0.01f);
    }

    @Test
    public void testWorstApdex() {
        float score = apdex.calcApdex(0, 0, total);
        assertEquals(0.0f, score, 0.01f);
    }

}
