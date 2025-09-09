# README - Sensores UDP (breve)

Este projeto simula sensores que enviam leituras (temperatura e umidade) para um servidor central usando **UDP**.
O servidor mantém a **última** leitura de cada sensor e exibe no console.

## Arquivos
- ServidorUDP.java
- SensorUDP.java
- MainServidor.java
- MainSensor.java

## Compilar
```bash
javac *.java
```

## Rodar
1. Inicie o servidor (em um terminal):
```bash
java MainServidor
```

2. Inicie um ou mais sensores (em terminais separados):
```bash
java MainSensor
```

## Observações
- Porta padrão do servidor: **9876**.
- Para simular múltiplos sensores, execute `MainSensor` em terminais separados. Para nomes diferentes, altere o nome dentro de `MainSensor.java` antes de compilar.
- UDP não garante entrega de pacotes; perdas ocasionais são aceitáveis neste projeto.
