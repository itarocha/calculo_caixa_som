# Como calcular


Excelente pergunta! É fundamental entender o **porquê** dos números, e não apenas segui-los. Vou te explicar passo a passo como se chega ao volume ideal de uma caixa selada a partir dos parâmetros do alto-falante, usando o **JBL GTO1014** como exemplo.

Não se preocupe — é mais simples do que parece. Vamos usar apenas conceitos e algumas contas básicas.

## A base de tudo: os parâmetros Thiele-Small

Todo alto-falante de qualidade vem com uma série de parâmetros que descrevem seu comportamento eletromecânico. Os dois mais importantes para projetar uma caixa selada são:

- **Qts** (fator de atenuação total do alto-falante)
- **Vas** (volume de ar equivalente à suspensão do alto-falante)

Para o **JBL GTO1014**, os valores informados no manual técnico são:

| Parâmetro | Valor |
|-----------|-------|
| **Qts** | 0,46 |
| **Vas** | 37,5 litros |
| **Fs** | 28,7 Hz |

## O objetivo do projeto: determinar o Qtc desejado

Numa caixa selada, o objetivo é **definir um Qtc alvo** — que é o Qts do sistema completo (alto-falante + caixa). Esse valor determina como o subwoofer vai responder.

- **Qtc = 0,5 a 0,6**: resposta superamortecida, grave muito seco e controlado, mas com pouca extensão (ideal para monitoramento de estúdio).
- **Qtc = 0,7 a 0,8**: resposta criticamente amortecida, ponto ideal para home cinema e música. A resposta é plana, com uma pequena elevação suave antes de cair.
- **Qtc = 0,9 a 1,1**: resposta subamortecida, mais "socada" e impactante, mas com uma leve "borra" no grave.
- **Qtc > 1,2**: resposta com pico acentuado (booming), som sujo e indefinido — queremos evitar.

**Para home cinema em sala pequena (10-20m²), o Qtc ideal é 0,7.** É o que vou usar no cálculo.

## A fórmula mágica (simples)

Para uma caixa selada, a relação entre o volume da caixa (**Vb**) e o volume equivalente do alto-falante (**Vas**) é dada por:

> **Vb = Vas / [ (Qtc / Qts)² - 1 ]**

Vamos substituir os valores:

- Vas = 37,5 litros
- Qtc desejado = 0,7
- Qts = 0,46

**Passo 1:** Calcular `Qtc / Qts`  
`0,7 / 0,46 = 1,5217`

**Passo 2:** Elevar ao quadrado  
`1,5217² = 2,3156`

**Passo 3:** Subtrair 1  
`2,3156 - 1 = 1,3156`

**Passo 4:** Dividir Vas por esse número  
`37,5 / 1,3156 = 28,5 litros`

**Resultado:** `Vb ≈ 28,5 litros` — que arredondamos para **28 litros** por questões práticas.

É exatamente daí que saiu o volume que eu te passei.

## Como transformar 28 litros em dimensões de caixa

O volume interno da caixa é simplesmente: **Largura × Altura × Profundidade**.

Com 28 litros = 28.000 cm³, escolhemos proporções que:
1. Evitem que a caixa fique muito "quadrada" (o que cria ondas estacionárias internas)
2. Sejam práticas para construir em MDF
3. Comportem o woofer de 10" (que exige largura mínima de ~28 cm)

A combinação que sugeri foi:

> **40 cm (L) × 35 cm (A) × 20 cm (P) = 28.000 cm³**

Uma proporção de aproximadamente **2 : 1,75 : 1** — alongada o suficiente para evitar ressonâncias internas problemáticas.

## Mas por que eu escolhi Qtc = 0,7?

Essa é a parte mais subjetiva do projeto. Eu poderia ter escolhido outros valores:

| Qtc | Volume (Vb) | Característica do som |
|-----|-------------|----------------------|
| 0,65 | 50 litros | Mais extensão, grave mais "solto" |
| **0,70** | **28 litros** | **Ponto ideal — extensão e controle** |
| 0,75 | 20 litros | Mais controle, menos extensão |
| 0,80 | 15 litros | Muito controlado, grave mais seco |

Optar por **0,70** foi uma escolha de compromisso excelente, porque:
- A caixa fica compacta (28L é fácil de acomodar na sala)
- O woofer ainda atinge **~40 Hz** com boa eficiência
- O fator de amortecimento é ideal para transientes de filmes (explosões, batidas de porta)

## E como sei qual frequência o sub vai atingir?

A frequência de ressonância do sistema (Fc) — o ponto onde o sub começa a perder força — é dada por:

> **Fc = Fs × (Qtc / Qts)**

`Fc = 28,7 × (0,7 / 0,46) = 28,7 × 1,5217 = 43,7 Hz`

Isso significa que, com esta caixa, o subwoofer terá resposta praticamente plana até cerca de **44 Hz**, e abaixo disso cairá gradualmente a 12 dB por oitava.

Para uma sala de 10-20m², isso é mais que suficiente — a própria sala vai reforçar os graves mais profundos (o chamado "ganho de sala").

## Resumo do raciocínio

1.  **Medi** os parâmetros do alto-falante (Qts e Vas) — já fornecidos pela JBL.
2.  **Escolhi** um Qtc alvo (0,7) baseado na aplicação (home cinema, sala pequena).
3.  **Calculei** o volume da caixa usando a fórmula `Vb = Vas / [(Qtc/Qts)² - 1]`.
4.  **Converti** volume em dimensões práticas (40×35×20 cm internas).

## Se você quiser fazer o cálculo sozinho no futuro

Existem simuladores gratuitos que fazem todo esse trabalho automaticamente:

- **WinISD** (Windows, gratuito, o mais usado)
- **Basta** (online, mais simples)
- **REW** (Room EQ Wizard) — profissional, mas tem calculadora de box

Você insere os parâmetros T/S do alto-falante (fornecidos pelo fabricante), escolhe o tipo de caixa (selada/reflex) e o Qtc desejado, e o software já te dá o volume ideal, a resposta de frequência e até as dimensões.

Agora você não só sabe **o que** fazer, mas **por que** fazer assim. Essa é a diferença entre copiar um projeto e realmente entender o que está construindo — e o resultado final sempre soa melhor quando você entende a física por trás.