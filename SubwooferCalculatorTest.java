import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para a classe SubwooferCalculator
 * Testa todos os métodos e cenários, incluindo bordas e exceções
 */
class SubwooferCalculatorTest {
    
    private static final double DELTA = 0.01; // Tolerância para comparações de double
    
    @BeforeAll
    static void setUpBeforeClass() {
        System.out.println("Iniciando testes do SubwooferCalculator...");
    }
    
    @AfterAll
    static void tearDownAfterClass() {
        System.out.println("Todos os testes concluídos.");
    }
    
    @BeforeEach
    void setUp() {
        System.out.println("Executando teste...");
    }
    
    @AfterEach
    void tearDown() {
        System.out.println("Teste finalizado.");
    }
    
    // ==================== TESTES DO MÉTODO calcularCaixa ====================
    
    @Test
    @DisplayName("Deve calcular corretamente para o JBL GTO1014 (caso real)")
    void testCalcularCaixa_CasoRealJBL() {
        // Dados do JBL GTO1014
        double qts = 0.46;
        double vas = 37.5;
        double fs = 28.7;
        double qtc = 0.7;
        
        SubwooferCalculator.BoxCalculations resultado = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, qtc);
        
        // Valores esperados conforme cálculo manual
        assertEquals(28.5, resultado.getVolumeLitros(), DELTA);
        assertEquals(43.7, resultado.getFc(), DELTA);
        assertEquals(39.3, resultado.getF3(), DELTA);
    }
    
    @Test
    @DisplayName("Deve calcular volume menor quando Qtc é maior")
    void testCalcularCaixa_QtcMaior_VolumeMenor() {
        double qts = 0.46;
        double vas = 37.5;
        double fs = 28.7;
        
        SubwooferCalculator.BoxCalculations resultadoQtc07 = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, 0.7);
        SubwooferCalculator.BoxCalculations resultadoQtc09 = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, 0.9);
        
        assertTrue(resultadoQtc09.getVolumeLitros() < resultadoQtc07.getVolumeLitros());
        assertTrue(resultadoQtc09.getFc() > resultadoQtc07.getFc());
    }
    
    @Test
    @DisplayName("Deve calcular volume maior quando Qtc é menor")
    void testCalcularCaixa_QtcMenor_VolumeMaior() {
        double qts = 0.46;
        double vas = 37.5;
        double fs = 28.7;
        
        SubwooferCalculator.BoxCalculations resultadoQtc07 = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, 0.7);
        SubwooferCalculator.BoxCalculations resultadoQtc06 = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, 0.6);
        
        assertTrue(resultadoQtc06.getVolumeLitros() > resultadoQtc07.getVolumeLitros());
        assertTrue(resultadoQtc06.getFc() < resultadoQtc07.getFc());
    }
    
    @Test
    @DisplayName("Deve lançar exceção quando Qts é zero ou negativo")
    void testCalcularCaixa_QtsInvalido_LancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularCaixa(0, 37.5, 28.7, 0.7);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularCaixa(-0.5, 37.5, 28.7, 0.7);
        });
    }
    
    @Test
    @DisplayName("Deve lançar exceção quando Vas é zero ou negativo")
    void testCalcularCaixa_VasInvalido_LancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularCaixa(0.46, 0, 28.7, 0.7);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularCaixa(0.46, -10, 28.7, 0.7);
        });
    }
    
    @Test
    @DisplayName("Deve lançar exceção quando Fs é zero ou negativo")
    void testCalcularCaixa_FsInvalido_LancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularCaixa(0.46, 37.5, 0, 0.7);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularCaixa(0.46, 37.5, -20, 0.7);
        });
    }
    
    @ParameterizedTest
    @CsvSource({
        "0.46, 37.5, 28.7, 0.5, 10.7, 31.2, 40.1",
        "0.46, 37.5, 28.7, 0.8, 62.5, 49.9, 37.4",
        "0.46, 37.5, 28.7, 1.0, 18.9, 62.4, 39.3"
    })
    @DisplayName("Teste paramétrico para diferentes valores de Qtc")
    void testCalcularCaixa_DiferentesQtc(double qts, double vas, double fs, double qtc, 
                                         double volEsperado, double fcEsperado, double f3Esperado) {
        SubwooferCalculator.BoxCalculations resultado = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, qtc);
        
        assertEquals(volEsperado, resultado.getVolumeLitros(), 1.0);
        assertEquals(fcEsperado, resultado.getFc(), 1.0);
        assertEquals(f3Esperado, resultado.getF3(), 2.0);
    }
    
    // ==================== TESTES DO MÉTODO validarQtc ====================
    
    @Test
    @DisplayName("Deve retornar DEFAULT_QTC quando Qtc é zero ou negativo")
    void testValidarQtc_ValorInvalido_RetornaDefault() {
        assertEquals(SubwooferCalculator.DEFAULT_QTC, 
                    SubwooferCalculator.validarQtc(0), DELTA);
        assertEquals(SubwooferCalculator.DEFAULT_QTC, 
                    SubwooferCalculator.validarQtc(-1.5), DELTA);
    }
    
    @Test
    @DisplayName("Deve retornar MIN_QTC quando Qtc é menor que o mínimo")
    void testValidarQtc_ValorMenorQueMinimo_RetornaMinimo() {
        assertEquals(SubwooferCalculator.MIN_QTC, 
                    SubwooferCalculator.validarQtc(0.3), DELTA);
        assertEquals(SubwooferCalculator.MIN_QTC, 
                    SubwooferCalculator.validarQtc(0.4), DELTA);
    }
    
    @Test
    @DisplayName("Deve retornar MAX_QTC quando Qtc é maior que o máximo")
    void testValidarQtc_ValorMaiorQueMaximo_RetornaMaximo() {
        assertEquals(SubwooferCalculator.MAX_QTC, 
                    SubwooferCalculator.validarQtc(1.5), DELTA);
        assertEquals(SubwooferCalculator.MAX_QTC, 
                    SubwooferCalculator.validarQtc(2.0), DELTA);
    }
    
    @Test
    @DisplayName("Deve manter o valor quando Qtc está dentro do range")
    void testValidarQtc_ValorValido_MantemValor() {
        assertEquals(0.7, SubwooferCalculator.validarQtc(0.7), DELTA);
        assertEquals(0.8, SubwooferCalculator.validarQtc(0.8), DELTA);
        assertEquals(0.6, SubwooferCalculator.validarQtc(0.6), DELTA);
    }
    
    @ParameterizedTest
    @ValueSource(doubles = {0.55, 0.65, 0.75, 0.85, 0.95, 1.05, 1.15})
    @DisplayName("Teste paramétrico para valores válidos de Qtc")
    void testValidarQtc_ValoresValidos(double qtc) {
        double resultado = SubwooferCalculator.validarQtc(qtc);
        assertTrue(resultado >= SubwooferCalculator.MIN_QTC);
        assertTrue(resultado <= SubwooferCalculator.MAX_QTC);
        assertEquals(qtc, resultado, DELTA);
    }
    
    // ==================== TESTES DO MÉTODO validarVolume ====================
    
    @Test
    @DisplayName("Deve retornar MIN_VOLUME quando volume é muito pequeno")
    void testValidarVolume_VolumeMuitoPequeno_RetornaMinimo() {
        assertEquals(SubwooferCalculator.MIN_VOLUME_LITERS, 
                    SubwooferCalculator.validarVolume(1.0), DELTA);
        assertEquals(SubwooferCalculator.MIN_VOLUME_LITERS, 
                    SubwooferCalculator.validarVolume(0.1), DELTA);
        assertEquals(SubwooferCalculator.MIN_VOLUME_LITERS, 
                    SubwooferCalculator.validarVolume(-10.0), DELTA);
    }
    
    @Test
    @DisplayName("Deve retornar MAX_VOLUME quando volume é muito grande")
    void testValidarVolume_VolumeMuitoGrande_RetornaMaximo() {
        assertEquals(SubwooferCalculator.MAX_VOLUME_LITERS, 
                    SubwooferCalculator.validarVolume(600.0), DELTA);
        assertEquals(SubwooferCalculator.MAX_VOLUME_LITERS, 
                    SubwooferCalculator.validarVolume(1000.0), DELTA);
    }
    
    @Test
    @DisplayName("Deve manter o volume quando está dentro do range")
    void testValidarVolume_VolumeValido_MantemValor() {
        assertEquals(28.5, SubwooferCalculator.validarVolume(28.5), DELTA);
        assertEquals(100.0, SubwooferCalculator.validarVolume(100.0), DELTA);
        assertEquals(5.0, SubwooferCalculator.validarVolume(5.0), DELTA);
        assertEquals(500.0, SubwooferCalculator.validarVolume(500.0), DELTA);
    }
    
    // ==================== TESTES DO MÉTODO calcularAlpha ====================
    
    @Test
    @DisplayName("Deve calcular alpha corretamente")
    void testCalcularAlpha_ValoresValidos() {
        double alpha = SubwooferCalculator.calcularAlpha(0.46, 0.7);
        double esperado = Math.pow(0.7 / 0.46, 2) - 1;
        assertEquals(esperado, alpha, DELTA);
    }
    
    @Test
    @DisplayName("Deve lançar exceção quando Qts é zero ou negativo")
    void testCalcularAlpha_QtsInvalido_LancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularAlpha(0, 0.7);
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            SubwooferCalculator.calcularAlpha(-0.5, 0.7);
        });
    }
    
    @Test
    @DisplayName("Alpha deve ser zero quando Qtc igual a Qts")
    void testCalcularAlpha_QtcIgualQts_AlphaZero() {
        double alpha = SubwooferCalculator.calcularAlpha(0.5, 0.5);
        assertEquals(0.0, alpha, DELTA);
    }
    
    @Test
    @DisplayName("Alpha deve ser positivo quando Qtc maior que Qts")
    void testCalcularAlpha_QtcMaiorQts_AlphaPositivo() {
        double alpha = SubwooferCalculator.calcularAlpha(0.4, 0.7);
        assertTrue(alpha > 0);
    }
    
    // ==================== TESTES DO MÉTODO gerarSugestoesDimensoes ====================
    
    @Test
    @DisplayName("Deve gerar 3 sugestões de dimensões")
    void testGerarSugestoesDimensoes_QuantidadeSugestoes() {
        double[][] sugestoes = SubwooferCalculator.gerarSugestoesDimensoes(28.5);
        assertEquals(3, sugestoes.length);
        assertEquals(3, sugestoes[0].length);
    }
    
    @Test
    @DisplayName("O volume calculado a partir das dimensões deve ser aproximadamente o original")
    void testGerarSugestoesDimensoes_VolumeConsistente() {
        double volumeOriginal = 28.5;
        double[][] sugestoes = SubwooferCalculator.gerarSugestoesDimensoes(volumeOriginal);
        
        for (int i = 0; i < sugestoes.length; i++) {
            double largura = sugestoes[i][0];
            double altura = sugestoes[i][1];
            double profundidade = sugestoes[i][2];
            double volumeCalculado = (largura * altura * profundidade) / 1000; // cm³ para litros
            
            assertEquals(volumeOriginal, volumeCalculado, 0.5);
        }
    }
    
    @Test
    @DisplayName("Todas as dimensões devem ser positivas")
    void testGerarSugestoesDimensoes_DimensoesPositivas() {
        double[][] sugestoes = SubwooferCalculator.gerarSugestoesDimensoes(50.0);
        
        for (double[] sugestao : sugestoes) {
            for (double dimensao : sugestao) {
                assertTrue(dimensao > 0);
            }
        }
    }
    
    @Test
    @DisplayName("Deve gerar dimensões diferentes para cada sugestão")
    void testGerarSugestoesDimensoes_SugestoesDiferentes() {
        double[][] sugestoes = SubwooferCalculator.gerarSugestoesDimensoes(30.0);
        
        // Verifica que as sugestões não são idênticas
        assertFalse(sugestoes[0][0] == sugestoes[1][0] && 
                   sugestoes[0][1] == sugestoes[1][1]);
        assertFalse(sugestoes[1][0] == sugestoes[2][0] && 
                   sugestoes[1][1] == sugestoes[2][1]);
    }
    
    // ==================== TESTES DOS MÉTODOS DE AVALIAÇÃO ====================
    
    @Test
    @DisplayName("Deve avaliar corretamente diferentes valores de Qts")
    void testAvaliarQts() {
        assertEquals("Qts muito baixo: Este alto-falante é mais adequado para caixas reflex.",
                    SubwooferCalculator.avaliarQts(0.25));
        
        assertEquals("Qts na faixa ideal para caixas seladas.",
                    SubwooferCalculator.avaliarQts(0.4));
        
        assertEquals("Qts alto: Este alto-falante funciona melhor em caixas seladas.",
                    SubwooferCalculator.avaliarQts(0.6));
    }
    
    @Test
    @DisplayName("Deve avaliar corretamente diferentes relações de volume")
    void testAvaliarRazaoVolume() {
        assertEquals("Caixa muito compacta: O grave pode ser limitado.",
                    SubwooferCalculator.avaliarRazaoVolume(10, 50));
        
        assertEquals("Volume da caixa bem dimensionado.",
                    SubwooferCalculator.avaliarRazaoVolume(30, 50));
        
        assertEquals("Caixa muito grande: Considere reduzir o Qtc ou usar caixa reflex.",
                    SubwooferCalculator.avaliarRazaoVolume(80, 50));
    }
    
    @Test
    @DisplayName("Deve avaliar corretamente diferentes valores de Qtc")
    void testAvaliarQtc() {
        assertEquals("Qtc baixo: Grave mais controlado, mas menos extensão.",
                    SubwooferCalculator.avaliarQtc(0.6));
        
        assertEquals("Qtc ideal para home cinema e música.",
                    SubwooferCalculator.avaliarQtc(0.7));
        
        assertEquals("Qtc alto: Mais impacto, mas pode haver leve 'borra' no grave.",
                    SubwooferCalculator.avaliarQtc(0.9));
    }
    
    // ==================== TESTES DO MÉTODO recomendarAmplificador ====================
    
    @Test
    @DisplayName("Deve recomendar potência entre 60% e 100% da RMS")
    void testRecomendarAmplificador() {
        double potenciaRms = 350;
        double[] recomendacao = SubwooferCalculator.recomendarAmplificador(potenciaRms);
        
        assertEquals(210.0, recomendacao[0], DELTA); // 60%
        assertEquals(350.0, recomendacao[1], DELTA); // 100%
    }
    
    @Test
    @DisplayName("Deve recomendar potência zero quando RMS é zero")
    void testRecomendarAmplificador_PotenciaZero() {
        double[] recomendacao = SubwooferCalculator.recomendarAmplificador(0);
        
        assertEquals(0.0, recomendacao[0], DELTA);
        assertEquals(0.0, recomendacao[1], DELTA);
    }
    
    @ParameterizedTest
    @CsvSource({
        "100, 60, 100",
        "250, 150, 250",
        "500, 300, 500",
        "1000, 600, 1000"
    })
    @DisplayName("Teste paramétrico para recomendação de amplificador")
    void testRecomendarAmplificador_VariosValores(double rms, double minEsperado, double maxEsperado) {
        double[] recomendacao = SubwooferCalculator.recomendarAmplificador(rms);
        
        assertEquals(minEsperado, recomendacao[0], DELTA);
        assertEquals(maxEsperado, recomendacao[1], DELTA);
    }
    
    // ==================== TESTES DE INTEGRAÇÃO ====================
    
    @Test
    @DisplayName("Fluxo completo: do cálculo à recomendação final")
    void testFluxoCompleto_SubwooferReal() {
        // Simula um subwoofer real (Dayton Audio 10")
        double qts = 0.38;
        double vas = 42.0;
        double fs = 32.0;
        double qtc = 0.7;
        
        // Passo 1: Calcular caixa
        SubwooferCalculator.BoxCalculations resultado = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, qtc);
        
        assertTrue(resultado.getVolumeLitros() > 0);
        assertTrue(resultado.getFc() > 0);
        
        // Passo 2: Gerar dimensões
        double[][] dimensoes = SubwooferCalculator.gerarSugestoesDimensoes(resultado.getVolumeLitros());
        assertNotNull(dimensoes);
        
        // Passo 3: Avaliar qualidade
        String avaliacaoQts = SubwooferCalculator.avaliarQts(qts);
        assertNotNull(avaliacaoQts);
        
        String avaliacaoVolume = SubwooferCalculator.avaliarRazaoVolume(resultado.getVolumeLitros(), vas);
        assertNotNull(avaliacaoVolume);
        
        // Passo 4: Recomendar amplificador
        double[] amp = SubwooferCalculator.recomendarAmplificador(300);
        assertTrue(amp[0] > 0);
        assertTrue(amp[1] > amp[0]);
    }
    
    // ==================== TESTES DE CONSISTÊNCIA E VALIDAÇÕES ====================
    
    @Test
    @DisplayName("Constantes devem ter valores coerentes")
    void testConstantes_ValoresCoerentes() {
        assertTrue(SubwooferCalculator.MIN_QTC > 0);
        assertTrue(SubwooferCalculator.MAX_QTC > SubwooferCalculator.MIN_QTC);
        assertTrue(SubwooferCalculator.DEFAULT_QTC >= SubwooferCalculator.MIN_QTC);
        assertTrue(SubwooferCalculator.DEFAULT_QTC <= SubwooferCalculator.MAX_QTC);
        assertTrue(SubwooferCalculator.MIN_VOLUME_LITERS < SubwooferCalculator.MAX_VOLUME_LITERS);
    }
    
    @Test
    @DisplayName("BoxCalculations deve ser imutável e consistente")
    void testBoxCalculations_Imutabilidade() {
        SubwooferCalculator.BoxCalculations calc = 
            new SubwooferCalculator.BoxCalculations(28.5, 43.7, 39.3);
        
        // Teste de igualdade
        SubwooferCalculator.BoxCalculations calc2 = 
            new SubwooferCalculator.BoxCalculations(28.5, 43.7, 39.3);
        
        assertEquals(calc, calc2);
        assertEquals(calc.hashCode(), calc2.hashCode());
        
        // Teste toString
        assertNotNull(calc.toString());
        assertTrue(calc.toString().contains("28.5"));
    }
    
    @Test
    @DisplayName("Cálculos devem ser consistentes entre diferentes chamadas")
    void testConsistencia_CalculosRepetidos() {
        double qts = 0.46;
        double vas = 37.5;
        double fs = 28.7;
        
        SubwooferCalculator.BoxCalculations resultado1 = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, 0.7);
        SubwooferCalculator.BoxCalculations resultado2 = 
            SubwooferCalculator.calcularCaixa(qts, vas, fs, 0.7);
        
        assertEquals(resultado1.getVolumeLitros(), resultado2.getVolumeLitros(), DELTA);
        assertEquals(resultado1.getFc(), resultado2.getFc(), DELTA);
        assertEquals(resultado1.getF3(), resultado2.getF3(), DELTA);
    }
}