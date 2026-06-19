package com.itarocha.calculadoracaixa;

import java.util.Scanner;

/**
 * Subwoofer Box Calculator - Calcula dimensões ideais para caixas seladas
 * Baseado nos parâmetros Thiele-Small do alto-falante
 * 
 * Autor: Assistente Técnico de Áudio
 * Versão: 1.0
 */
public class SubwooferBoxCalculatorSemTestes {
    
    // Constantes para formatação e limites
    private static final double MIN_QTC = 0.5;
    private static final double MAX_QTC = 1.2;
    private static final double DEFAULT_QTC = 0.7;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=" .repeat(60));
        System.out.println("   CALCULADORA DE CAIXA SELADA PARA SUBWOOFER");
        System.out.println("   Baseado nos parâmetros Thiele-Small");
        System.out.println("=" .repeat(60));
        System.out.println();
        
        // Entrada dos parâmetros do alto-falante
        System.out.println("--- PARÂMETROS DO ALTO-FALANTE ---");
        
        System.out.print("Nome do alto-falante: ");
        String nomeDriver = scanner.nextLine();
        
        System.out.print("Qts (fator de atenuação total, ex: 0.46): ");
        double qts = lerDouble(scanner);
        
        System.out.print("Vas (volume equivalente em litros, ex: 37.5): ");
        double vas = lerDouble(scanner);
        
        System.out.print("Fs (frequência de ressonância em Hz, ex: 28.7): ");
        double fs = lerDouble(scanner);
        
        System.out.print("Potência RMS em Watts (ex: 350): ");
        double potenciaRms = lerDouble(scanner);
        
        System.out.print("Impedância em Ohms (ex: 4): ");
        double impedancia = lerDouble(scanner);
        
        // Escolha do Qtc alvo
        System.out.println("\n--- CONFIGURAÇÃO DA CAIXA ---");
        System.out.println("Valores típicos de Qtc:");
        System.out.println("  0.5-0.6: Superamortecido (grave seco, para estúdio)");
        System.out.println("  0.7-0.8: Criticamente amortecido (RECOMENDADO para home cinema)");
        System.out.println("  0.9-1.1: Subamortecido (mais impacto, menos definição)");
        System.out.print("Digite o Qtc desejado (padrão 0.7): ");
        
        double qtc = lerDouble(scanner);
        if (qtc <= 0) {
            qtc = DEFAULT_QTC;
            System.out.println("Usando Qtc padrão: " + DEFAULT_QTC);
        }
        
        // Validar Qtc
        if (qtc < MIN_QTC) {
            System.out.println("Aviso: Qtc muito baixo (" + qtc + "). Ajustando para mínimo " + MIN_QTC);
            qtc = MIN_QTC;
        } else if (qtc > MAX_QTC) {
            System.out.println("Aviso: Qtc muito alto (" + qtc + "). Ajustando para máximo " + MAX_QTC);
            qtc = MAX_QTC;
        }
        
        // Realizar cálculos
        System.out.println("\n" + "=" .repeat(60));
        System.out.println("   RESULTADOS DOS CÁLCULOS");
        System.out.println("=" .repeat(60));
        
        BoxCalculations resultado = calcularCaixa(qts, vas, fs, qtc);
        
        // Exibir resultados
        System.out.printf("\n--- PARA O ALTO-FALANTE: %s ---\n", nomeDriver);
        System.out.printf("  Qts original: %.3f\n", qts);
        System.out.printf("  Vas original: %.1f litros\n", vas);
        System.out.printf("  Fs original: %.1f Hz\n", fs);
        
        System.out.println("\n--- CAIXA SELADA OTIMIZADA ---");
        System.out.printf("  Qtc escolhido: %.3f\n", qtc);
        System.out.printf("  Volume interno (Vb): %.1f litros\n", resultado.volumeLitros);
        System.out.printf("  Frequência de corte (Fc): %.1f Hz\n", resultado.fc);
        System.out.printf("  Frequência de -3dB (F3): aproximadamente %.1f Hz\n", resultado.f3);
        
        // Sugestões de dimensões
        System.out.println("\n--- SUGESTÕES DE DIMENSÕES INTERNAS ---");
        exibirSugestoesDimensoes(resultado.volumeLitros);
        
        // Informações sobre potência e amplificação
        System.out.println("\n--- INFORMAÇÕES DE AMPLIFICAÇÃO ---");
        System.out.printf("  Potência do alto-falante: %.0fW RMS\n", potenciaRms);
        System.out.printf("  Impedância: %.1f Ohms\n", impedancia);
        System.out.printf("  Amplificador recomendado: %.0f - %.0fW RMS em %.1f Ohms\n", 
                         potenciaRms * 0.6, potenciaRms * 1.0, impedancia);
        
        // Análise da qualidade do projeto
        System.out.println("\n--- ANÁLISE DO PROJETO ---");
        analisarProjeto(qts, qtc, resultado.volumeLitros, vas);
        
        // Perguntar se quer salvar em arquivo
        System.out.print("\nDeseja salvar os resultados em arquivo? (s/n): ");
        String salvar = scanner.nextLine().trim().toLowerCase();
        if (salvar.equals("s") || salvar.equals("sim")) {
            salvarResultados(nomeDriver, resultado, qts, vas, fs, qtc, potenciaRms, impedancia);
        }
        
        System.out.println("\nPrograma encerrado. Boa construção!");
        scanner.close();
    }
    
    /**
     * Estrutura para armazenar os resultados dos cálculos
     */
    static class BoxCalculations {
        double volumeLitros;
        double fc;
        double f3;
        
        BoxCalculations(double volumeLitros, double fc, double f3) {
            this.volumeLitros = volumeLitros;
            this.fc = fc;
            this.f3 = f3;
        }
    }
    
    /**
     * Calcula o volume da caixa e a frequência de ressonância
     * Fórmula: Vb = Vas / [(Qtc/Qts)² - 1]
     *         Fc = Fs × (Qtc / Qts)
     */
    private static BoxCalculations calcularCaixa(double qts, double vas, double fs, double qtc) {
        // Validação para evitar divisão por zero ou valores negativos
        if (qts <= 0) {
            throw new IllegalArgumentException("Qts deve ser maior que zero");
        }
        
        // Cálculo do volume (fórmula principal)
        double razao = qtc / qts;
        double denominador = Math.pow(razao, 2) - 1;
        
        // Se denominador for muito pequeno ou negativo, ajustar
        if (denominador <= 0.01) {
            System.out.println("Aviso: Qtc muito próximo de Qts. Usando volume mínimo.");
            denominador = 0.01;
        }
        
        double volumeLitros = vas / denominador;
        
        // Limitar volume a valores práticos (5 a 500 litros)
        if (volumeLitros < 5) {
            volumeLitros = 5;
            System.out.println("Aviso: Volume muito pequeno. Ajustado para mínimo de 5 litros.");
        } else if (volumeLitros > 500) {
            volumeLitros = 500;
            System.out.println("Aviso: Volume muito grande. Ajustado para máximo de 500 litros.");
        }
        
        // Cálculo da frequência de ressonância do sistema (Fc)
        double fc = fs * razao;
        
        // Estimativa aproximada do ponto de -3dB (F3)
        // Fórmula empírica para caixa selada: F3 ≈ 0.9 × Fc para Qtc = 0.7
        // Para outros valores de Qtc, ajustamos
        double f3 = fc * (0.7 / qtc) * 0.9;
        
        return new BoxCalculations(volumeLitros, fc, f3);
    }
    
    /**
     * Gera sugestões de dimensões internas baseadas no volume
     * Evita proporções que criam ondas estacionárias (evita cubos perfeitos)
     */
    private static void exibirSugestoesDimensoes(double volumeLitros) {
        double volumeCm3 = volumeLitros * 1000; // Converter para cm³
        
        System.out.println("Opção 1 - Proporção clássica (recomendada):");
        double profundidade = Math.cbrt(volumeCm3 / 6.0); // Proporção 3:2:1
        double largura = profundidade * 3.0;
        double altura = profundidade * 2.0;
        System.out.printf("  Largura × Altura × Profundidade: %.1f × %.1f × %.1f cm\n", 
                         largura, altura, profundidade);
        
        System.out.println("Opção 2 - Proporção baixa e larga (estética moderna):");
        profundidade = Math.cbrt(volumeCm3 / 8.0);
        largura = profundidade * 4.0;
        altura = profundidade * 2.0;
        System.out.printf("  Largura × Altura × Profundidade: %.1f × %.1f × %.1f cm\n", 
                         largura, altura, profundidade);
        
        System.out.println("Opção 3 - Proporção para espaço reduzido:");
        profundidade = Math.cbrt(volumeCm3 / 4.0);
        largura = profundidade * 2.0;
        altura = profundidade * 2.0;
        System.out.printf("  Largura × Altura × Profundidade: %.1f × %.1f × %.1f cm\n", 
                         largura, altura, profundidade);
        
        System.out.println("\nNOTA: Estas são dimensões INTERNAS. Para o MDF de 18mm,");
        System.out.println("adicione 3.6cm (18mm × 2) em cada dimensão para obter as medidas externas.");
    }
    
    /**
     * Analisa a qualidade do projeto e dá recomendações
     */
    private static void analisarProjeto(double qts, double qtc, double vb, double vas) {
        // Análise do Qts
        if (qts < 0.3) {
            System.out.println("  ⚠ Qts muito baixo: Este alto-falante é mais adequado para caixas reflex.");
        } else if (qts > 0.5) {
            System.out.println("  ⚠ Qts alto: Este alto-falante funciona melhor em caixas seladas.");
        } else {
            System.out.println("  ✓ Qts na faixa ideal para caixas seladas.");
        }
        
        // Análise da relação volume da caixa vs Vas
        double razaoVolume = vb / vas;
        if (razaoVolume < 0.3) {
            System.out.println("  ⚠ Caixa muito compacta: O grave pode ser limitado.");
        } else if (razaoVolume > 1.5) {
            System.out.println("  ⚠ Caixa muito grande: Considere reduzir o Qtc ou usar caixa reflex.");
        } else {
            System.out.println("  ✓ Volume da caixa bem dimensionado.");
        }
        
        // Análise do Qtc escolhido
        if (qtc == DEFAULT_QTC) {
            System.out.println("  ✓ Qtc ideal para home cinema e música.");
        } else if (qtc < DEFAULT_QTC) {
            System.out.println("  ℹ Qtc baixo: Grave mais controlado, mas menos extensão.");
        } else {
            System.out.println("  ℹ Qtc alto: Mais impacto, mas pode haver leve 'borra' no grave.");
        }
        
        // Cálculo do fator de amortecimento da caixa
        double alpha = Math.pow(qtc / qts, 2) - 1;
        System.out.printf("  Fator alpha (relação de rigidez): %.2f\n", alpha);
        if (alpha > 2) {
            System.out.println("    → Caixa rígida, boa para transientes rápidos.");
        } else if (alpha > 1) {
            System.out.println("    → Caixa equilibrada, resposta suave.");
        } else {
            System.out.println("    → Caixa 'macia', grave mais profundo.");
        }
    }
    
    /**
     * Salva os resultados em arquivo texto
     */
    private static void salvarResultados(String nomeDriver, BoxCalculations resultado, 
                                        double qts, double vas, double fs, double qtc,
                                        double potencia, double impedancia) {
        try {
            String nomeArquivo = "subwoofer_" + nomeDriver.replace(" ", "_") + ".txt";
            java.io.FileWriter writer = new java.io.FileWriter(nomeArquivo);
            writer.write("PROJETO DE SUBWOOFER - CAIXA SELADA\n");
            writer.write("=" .repeat(50) + "\n\n");
            writer.write("Data: " + new java.util.Date() + "\n\n");
            writer.write("PARÂMETROS DO ALTO-FALANTE\n");
            writer.write(String.format("  Modelo: %s\n", nomeDriver));
            writer.write(String.format("  Qts: %.3f\n", qts));
            writer.write(String.format("  Vas: %.1f litros\n", vas));
            writer.write(String.format("  Fs: %.1f Hz\n", fs));
            writer.write(String.format("  Potência RMS: %.0fW\n", potencia));
            writer.write(String.format("  Impedância: %.1f Ohms\n\n", impedancia));
            writer.write("DIMENSÕES DA CAIXA\n");
            writer.write(String.format("  Volume interno (Vb): %.1f litros\n", resultado.volumeLitros));
            writer.write(String.format("  Frequência de corte (Fc): %.1f Hz\n", resultado.fc));
            writer.write(String.format("  Frequência de -3dB (F3): %.1f Hz\n\n", resultado.f3));
            writer.write("RECOMENDAÇÕES\n");
            writer.write("  - Use MDF de 18mm no mínimo\n");
            writer.write("  - Aplique cola silicone em todas as emendas internas\n");
            writer.write("  - Adicione manta acústica interna (opcional)\n");
            writer.write("  - Use amplificador de potência externo dedicado\n");
            writer.close();
            System.out.println("Resultados salvos em: " + nomeArquivo);
        } catch (java.io.IOException e) {
            System.out.println("Erro ao salvar arquivo: " + e.getMessage());
        }
    }
    
    /**
     * Lê um double do teclado tratando entradas inválidas
     */
    private static double lerDouble(Scanner scanner) {
        while (true) {
            try {
                String linha = scanner.nextLine().trim();
                if (linha.isEmpty()) {
                    return 0;
                }
                double valor = Double.parseDouble(linha.replace(',', '.'));
                if (valor < 0) {
                    System.out.print("Valor não pode ser negativo. Digite novamente: ");
                    continue;
                }
                return valor;
            } catch (NumberFormatException e) {
                System.out.print("Valor inválido. Digite um número (ex: 0.46): ");
            }
        }
    }
}