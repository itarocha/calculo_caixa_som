## Projeto de caixa de som

Após você ter considerado reaproveitar uma caixa automotiva, a ideia de construir sua própria caixa **passiva** para home cinema é um grande passo na direção certa. Projetar e construir você mesmo é a única maneira de garantir que o subwoofer se comporte de forma previsível e de alta fidelidade dentro de casa.

Vou te ajudar com um plano direto e recomendar um ótimo woofer JBL que serve perfeitamente para isso.

### Por que construir uma caixa passiva (e não automotiva)?

A construção da caixa é tudo. Como você viu na discussão anterior, usar uma caixa automotiva dentro de casa dá errado porque elas são projetadas para o ganho do interior do carro. Agora, fazendo a sua própria, você terá o controle total.

| Tipo de Caixa | Vantagem para HOME CINEMA (sala de 10-20m²) | Desvantagem |
| :--- | :--- | :--- |
| **Selada (Recomendada)** | Grave mais **controlado, preciso e rápido**. Ideal para filmes, pois não "borra" os efeitos. A resposta em frequência é mais suave e "musical".  | Precisa de um pouco mais de potência do amplificador para atingir o mesmo volume de uma caixa reflex. |
| **Reflex (com duto)** | Mais **eficiência** (mais grave com menos potência) e "soco" maior em torno de 40-60Hz.  | Maior e mais difícil de projetar. Se mal dimensionada, o grave fica "booming" (exagerado) e mal definido. **Não é a melhor escolha para um primeiro projeto.** |

**Minha recomendação:** Comece com uma **caixa selada**. É muito mais simples de calcular e construir, e o resultado sonoro para uma sala pequena/média será fantástico, com um grave muito limpo que integra bem com as caixas de home cinema.

---

### O Woofer Ideal: JBL GTO1014 (4 Ohms)

O woofer que você já tem em mente, o **JBL GTO1014 de 10"**, é uma excelente escolha para este projeto, desde que usado da maneira correta. Os manuais da JBL confirmam que ele foi otimizado para operar em caixas seladas e vented (reflex) .

Aqui estão os parâmetros técnicos dele, que usaremos para calcular a caixa :

*   **Modelo:** JBL GTO1014 (4 Ohms)
*   **Tamanho:** 10 polegadas
*   **Potência RMS:** 350W (aguenta picos de 1400W)
*   **Impedância:** 4 Ohms (ideal para a maioria dos amplificadores de subwoofer domésticos)
*   **Fs (Frequência de Ressonância):** 28.7 Hz
*   **Qts (Fator de Atenuação Total):** 0.46 (valor excelente para caixa selada)

### O Projeto da Caixa Passo a Passo

Para uma caixa selada, o objetivo é encontrar o volume interno (litros) que "case" perfeitamente com o woofer. Vou te passar um projeto direto, que resultará em um Qtc (fator de qualidade do sistema) em torno de 0.7, considerado o ponto ideal para um som natural e controlado.

#### Cálculo do Volume Interno Bruto (Vb)

Para o JBL GTO1014 em uma caixa selada, o volume interno ideal (antes de descontar o volume do woofer) é de aproximadamente **28 litros**.



Um woofer de 10" em um projeto de alta performance selado fica excelente nessa faixa.

#### Desenho da Caixa (Dimensões Internas)

Para atingir os 28 litros, você pode construir uma caixa com as seguintes **dimensões internas** (lado de dentro da madeira):

*   **Largura:** 40 cm
*   **Altura:** 35 cm
*   **Profundidade:** 20 cm

**Cálculo:** `40 x 35 x 20 = 28.000 cm³ = 28 Litros`

#### Corte da Madeira (para MDF de 18mm)

Use **MDF de 18mm** como padrão. Para sua caixa, você precisará cortar as seguintes peças:

| Peça | Quantidade | Dimensão (Largura x Altura) |
| :--- | :--- | :--- |
| **Frente** (onde o woofer vai) | 1 | 43.6 cm x 38.6 cm |
| **Traseira** | 1 | 43.6 cm x 38.6 cm |
| **Laterais (Esquerda/Direita)** | 2 | 20 cm x 38.6 cm |
| **Topo e Fundo** | 2 | 43.6 cm x 20 cm |

Essas medidas já consideram que as placas laterais e de topo são fixadas entre a placa frontal e traseira.

#### Passo a Passo da Construção

1.  **Corte:** Peça para cortarem o MDF com precisão na loja ou use uma serra circular com guia.
2.  **Furo do Woofer:** Na placa **Frente**, corte um furo de **228mm** (diâmetro exato de montagem do GTO1014) .
3.  **Montagem (Cole e Parafuse):**
    *   Aplique uma camada generosa de **cola branca para madeira** em todas as emendas.
    *   Junte as peças e fixe com parafusos de madeira de 35mm a cada 10-15cm (pré-fure para não rachar o MDF).
    *   Use grampos de aperto para garantir que as emendas fiquem firmes enquanto a cola seca.
4.  **Vedação:** Passe **cola de silicone (PU ou acrílica)** por dentro em todas as quinas para garantir que não haja vazamento de ar. Um milímetro de fuga já compromete o grave. 
5.  **Instalação do Woofer:** Use o **gasket de espuma** que vem com o woofer entre ele e a madeira para vedar. Prenda com parafusos específicos para alto-falantes.
6.  **Terminal:** Instale um terminal de conexão (conector de banana ou borne de aperto) na placa traseira.
7.  **Acabamento:** Passe selador, lixe e depois pinte, envernize ou aplique vinil adesivo (o famoso "bakof").

### Como Conectar e Alimentar seu Sub Passivo

Agora, seu subwoofer é uma caixa **passiva** (não tem amplificador interno). Para usá-lo no home cinema, você precisará de:

1.  **Amplificador de Potência Externo (Módulo ou Rack):**
    *   Procure um amplificador de **1 canal (mono)** ou um módulo para subwoofer.
    *   **Potência recomendada:** Entre 200W e 400W RMS em **4 Ohms**. (Seu woofer suporta 350W RMS, então um amp de 300W @ 4 Ohms é ideal).
    *   **Requisito crítico:** O amplificador precisa ter uma **entrada de nível de linha (RCA)** e uma saída **LFE** ou **Sub Out**.
    *   *Exemplo de busca:* "Módulo amplificador subwoofer 300W 4 ohms" ou "Amplificador de potência mono 300W".

2.  **O Receiver (AVR):**
    *   Seu receiver de home cinema terá uma saída dedicada **SUBWOOFER PRE-OUT** (é uma saída RCA). 
    *   Você conecta um **cabo RCA** da saída **Sub Out** do receiver na **entrada RCA** do amplificador externo.
    *   O amplificador externo, então, alimenta seu subwoofer passivo via cabo de alto-falante (fio comum fino).

### Resumo e Próximos Passos

Você está no caminho certo. Construir o próprio subwoofer é um dos projetos de marcenaria e áudio mais gratificantes.

*   **Resumo da Ópera:**
    *   **Woofer:** JBL GTO1014 (4 Ohms) - **EXCELENTE** escolha.
    *   **Tipo de Caixa:** Selada.
    *   **Volume Interno:** 28 Litros.
    *   **Material:** MDF 18mm.
    *   **Dimensões internas (LxAxP):** 40 x 35 x 20 cm.
    *   **Amplificador Necessário:** Módulo externo de aprox. 300W RMS @ 4 Ohms, com entrada RCA.

Com esse projeto, você terá um subwoofer **muito superior** a qualquer caixa automotiva adaptada e vai competir com facilidade com subs de entrada de grandes marcas, pelo mesmo custo ou menor. Mãos à obra e depois volte para contar o resultado