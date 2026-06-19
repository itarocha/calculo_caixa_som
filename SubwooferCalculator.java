import java.util.Objects;

/**
 * Subwoofer Box Calculator - Lógica de cálculo para dimensionamento de caixas seladas
 * Versão refatorada para ser testável (sem dependências de I/O)
 */
public class SubwooferCalculator {
    
    // Constantes
    public static final double MIN_QTC = 0.5;
    public static final double MAX_QTC = 1.2;
    public static final double DEFAULT_QTC = 0.7;
    public static final double MIN_VOLUME_LITERS = 5.0;
    public static final double MAX_VOLUME_LITERS = 500.0;
    
    /**
     * Classe imutável para armazenar resultados dos cálculos
     */
    public static class BoxCalculations {
        private final double volumeLitros;
        private final double fc;
        private final double f3;
        
        public BoxCalculations(double volumeLitros, double fc, double f3) {
            this.volumeLitros = volumeLitros;
            this.fc = fc;
            this.f3 = f3;
        }
        
        public double getVolumeLitros() { return volumeLitros; }
        public double getFc() { return fc; }
        public double getF3() { return f3; }
        
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            BoxCalculations that = (BoxCalculations) o;
            return Double.compare(that.volumeLitros, volumeLitros) == 0 &&
                   Double.compare(that.fc, fc) == 0 &&
                   Double.compare(that.f3, f3) == 0;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(volumeLitros, fc, f3);
        }
        
        @Override
        public String toString() {
            return String.format("BoxCalculations{volume=%.1fL, fc=%.1fHz, f3=%.1fHz}", 
                               volumeLitros, fc, f3);
        }
    }
    
    /**
     * Calcula o volume da caixa e a frequência de ressonância
     * Fórmula: Vb = Vas / [(Qtc/Qts)² - 1]
     *         Fc = Fs × (Qtc / Qts)
     */
    public static BoxCalculations calcularCaixa(double qts, double vas, double fs, double qtc) {
        // Validações de entrada
        if (qts <= 0) {
            throw new IllegalArgumentException("Qts deve ser maior que zero");
        }
        if (vas <= 0) {
            throw new IllegalArgumentException("Vas deve ser maior que zero");
        }
        if (fs <= 0) {
            throw new IllegalArgumentException("Fs deve ser maior que zero");
        }
        
        // Validar e ajustar Qtc
        double qtcValidado = validarQtc(qtc);
        
        // Cálculo do volume
        double razao = qtcValidado / qts;
        double denominador = Math.pow(razao, 2) - 1;
        
        if (denominador <= 0.01) {
            denominador = 0.01;
        }
        
        double volumeLitros = vas / denominador;
        volumeLitros = validarVolume(volumeLitros);
        
        // Cálculo da frequência de ressonância
        double fc = fs * razao;
        
        // Estimativa do ponto de -3dB (F3)
        double f3 = fc * (DEFAULT_QTC / qtcValidado) * 0.9;
        
        return new BoxCalculations(volumeLitros, fc, f3);
    }
    
    /**
     * Valida e ajusta o Qtc para valores dentro do range permitido
     */
    public static double validarQtc(double qtc) {
        if (qtc <= 0) {
            return DEFAULT_QTC;
        }
        if (qtc < MIN_QTC) {
            return MIN_QTC;
        }
        if (qtc > MAX_QTC) {
            return MAX_QTC;
        }
        return qtc;
    }
    
    /**
     * Valida e ajusta o volume para valores práticos
     */
    public static double validarVolume(double volume) {
        if (volume < MIN_VOLUME_LITERS) {
            return MIN_VOLUME_LITERS;
        }
        if (volume > MAX_VOLUME_LITERS) {
            return MAX_VOLUME_LITERS;
        }
        return volume;
    }
    
    /**
     * Calcula o fator alpha (relação de rigidez da caixa)
     */
    public static double calcularAlpha(double qts, double qtc) {
        if (qts <= 0) {
            throw new IllegalArgumentException("Qts deve ser maior que zero");
        }
        double razao = qtc / qts;
        return Math.pow(razao, 2) - 1;
    }
    
    /**
     * Gera sugestões de dimensões baseadas no volume
     * Retorna um array com 3 conjuntos de dimensões [largura, altura, profundidade]
     */
    public static double[][] gerarSugestoesDimensoes(double volumeLitros) {
        double volumeCm3 = volumeLitros * 1000;
        double[][] sugestoes = new double[3][3];
        
        // Opção 1 - Proporção clássica 3:2:1
        double profundidade = Math.cbrt(volumeCm3 / 6.0);
        sugestoes[0][0] = profundidade * 3.0;  // largura
        sugestoes[0][1] = profundidade * 2.0;  // altura
        sugestoes[0][2] = profundidade;         // profundidade
        
        // Opção 2 - Proporção baixa e larga 4:2:1
        profundidade = Math.cbrt(volumeCm3 / 8.0);
        sugestoes[1][0] = profundidade * 4.0;  // largura
        sugestoes[1][1] = profundidade * 2.0;  // altura
        sugestoes[1][2] = profundidade;         // profundidade
        
        // Opção 3 - Proporção compacta 2:2:1
        profundidade = Math.cbrt(volumeCm3 / 4.0);
        sugestoes[2][0] = profundidade * 2.0;  // largura
        sugestoes[2][1] = profundidade * 2.0;  // altura
        sugestoes[2][2] = profundidade;         // profundidade
        
        return sugestoes;
    }
    
    /**
     * Avalia a qualidade do projeto baseado no Qts
     */
    public static String avaliarQts(double qts) {
        if (qts < 0.3) {
            return "Qts muito baixo: Este alto-falante é mais adequado para caixas reflex.";
        } else if (qts > 0.5) {
            return "Qts alto: Este alto-falante funciona melhor em caixas seladas.";
        } else {
            return "Qts na faixa ideal para caixas seladas.";
        }
    }
    
    /**
     * Avalia a relação volume da caixa vs Vas
     */
    public static String avaliarRazaoVolume(double vb, double vas) {
        double razao = vb / vas;
        if (razao < 0.3) {
            return "Caixa muito compacta: O grave pode ser limitado.";
        } else if (razao > 1.5) {
            return "Caixa muito grande: Considere reduzir o Qtc ou usar caixa reflex.";
        } else {
            return "Volume da caixa bem dimensionado.";
        }
    }
    
    /**
     * Avalia o Qtc escolhido
     */
    public static String avaliarQtc(double qtc) {
        if (Math.abs(qtc - DEFAULT_QTC) < 0.01) {
            return "Qtc ideal para home cinema e música.";
        } else if (qtc < DEFAULT_QTC) {
            return "Qtc baixo: Grave mais controlado, mas menos extensão.";
        } else {
            return "Qtc alto: Mais impacto, mas pode haver leve 'borra' no grave.";
        }
    }
    
    /**
     * Calcula a potência recomendada para o amplificador
     */
    public static double[] recomendarAmplificador(double potenciaRms) {
        double minPotencia = potenciaRms * 0.6;
        double maxPotencia = potenciaRms * 1.0;
        return new double[]{minPotencia, maxPotencia};
    }
}