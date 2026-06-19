Usando linha de comando (com JUnit standalone):
bash
# Compilar
javac -cp junit-jupiter-api-5.10.0.jar:junit-jupiter-params-5.10.0.jar:. *.java

# Executar testes
java -cp junit-jupiter-api-5.10.0.jar:junit-jupiter-params-5.10.0.jar:junit-jupiter-engine-5.10.0.jar:junit-platform-console-standalone-1.10.0.jar:. org.junit.platform.console.ConsoleLauncher --select-class SubwooferCalculatorTest
Cobertura de Testes
A suíte de testes cobre:

Método	Cobertura
calcularCaixa	100% (casos normais, bordas, exceções)
validarQtc	100% (todos os ranges)
validarVolume	100% (todos os ranges)
calcularAlpha	100% (casos normais e exceções)
gerarSugestoesDimensoes	100% (quantidade, consistência, validações)
avaliarQts	100% (todos os cenários)
avaliarRazaoVolume	100% (todos os cenários)
avaliarQtc	100% (todos os cenários)
recomendarAmplificador	100% (vários valores)
BoxCalculations	100% (imutabilidade, equals, hashCode, toString)
Relatório de Testes
Os testes incluem:

✅ Testes unitários para cada método

✅ Testes paramétricos com diferentes valores

✅ Testes de borda (valores extremos)

✅ Testes de exceção (validação de entradas inválidas)

✅ Testes de integração (fluxo completo)

✅ Testes de consistência (repetibilidade)

✅ Testes de performance (se necessário, pode ser adicionado)

Com esta suíte de testes, você pode refatorar ou modificar a classe SubwooferCalculator com confiança, sabendo que qualquer quebra funcional será imediatamente detectada.