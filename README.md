Como usar o programa
Salve o código em um arquivo chamado SubwooferBoxCalculator.java

Compile o programa:

bash
javac SubwooferBoxCalculator.java

Execute o programa:

bash
java SubwooferBoxCalculator
============================================================
   CALCULADORA DE CAIXA SELADA PARA SUBWOOFER
   Baseado nos parâmetros Thiele-Small
============================================================

--- PARÂMETROS DO ALTO-FALANTE ---
Nome do alto-falante: JBL GTO1014
Qts (fator de atenuação total, ex: 0.46): 0.46
Vas (volume equivalente em litros, ex: 37.5): 37.5
Fs (frequência de ressonância em Hz, ex: 28.7): 28.7
Potência RMS em Watts (ex: 350): 350
Impedância em Ohms (ex: 4): 4

--- CONFIGURAÇÃO DA CAIXA ---
Valores típicos de Qtc:
  0.5-0.6: Superamortecido (grave seco, para estúdio)
  0.7-0.8: Criticamente amortecido (RECOMENDADO para home cinema)
  0.9-1.1: Subamortecido (mais impacto, menos definição)
Digite o Qtc desejado (padrão 0.7): 

============================================================
   RESULTADOS DOS CÁLCULOS
============================================================

--- PARA O ALTO-FALANTE: JBL GTO1014 ---
  Qts original: 0.460
  Vas original: 37.5 litros
  Fs original: 28.7 Hz

--- CAIXA SELADA OTIMIZADA ---
  Qtc escolhido: 0.700
  Volume interno (Vb): 28.5 litros
  Frequência de corte (Fc): 43.7 Hz
  Frequência de -3dB (F3): aproximadamente 39.3 Hz

--- SUGESTÕES DE DIMENSÕES INTERNAS ---
Opção 1 - Proporção clássica (recomendada):
  Largura × Altura × Profundidade: 44.8 × 29.9 × 14.9 cm
Opção 2 - Proporção baixa e larga (estética moderna):
  Largura × Altura × Profundidade: 55.9 × 27.9 × 14.0 cm
Opção 3 - Proporção para espaço reduzido:
  Largura × Altura × Profundidade: 37.8 × 37.8 × 18.9 cm
  