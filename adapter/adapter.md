# Atividade: Adapter

## Contexto
Você está desenvolvendo uma aplicação que padroniza logs com métodos específicos (`info`, `error`).
Porém, a empresa já possui uma biblioteca antiga (legada) para logs, que não pode ser alterada.

- O sistema **novo** espera a interface: `Logger`
- A biblioteca **legada** oferece: `LegacyLogger`

Sua missão é criar um **Adapter** para que o sistema novo funcione usando a biblioteca legada internamente, sem que o código cliente precise conhecer o legado.

## Instruções

### Parte 1: Criar os Contratos
1. Crie a interface `Logger` (Target) com os métodos:
   - `void info(String message);`
   - `void error(String message);`
2. Crie a classe `LegacyLogger` (Adaptee) com o método:
   - `void log(String level, String text);`
   - Este método deve imprimir no console no formato: `[LEVEL] text`

   > Observação: no mundo real, essa classe viria pronta de outra biblioteca. Aqui você vai implementá-la apenas para simular o legado, mas **não deve alterá-la depois**.

### Parte 2: Criar o Adapter
1. Crie a classe `LegacyLoggerAdapter` que:
   - **implementa** `Logger`
   - recebe um `LegacyLogger` no construtor
   - guarda esse objeto em um atributo privado e final
2. Implemente a adaptação das chamadas:
   - `info(message)` deve chamar: `legacy.log("INFO", message)`
   - `error(message)` deve chamar: `legacy.log("ERROR", message)`

### Parte 3: Criar o Código Cliente
1. Crie a classe `Application` que:
   - recebe um `Logger` no construtor
   - possui um método `run()` que executa:
     1. `info("Iniciando aplicação")`
     2. `error("Falha ao conectar no banco")`
   - **não pode usar `LegacyLogger` diretamente**, apenas `Logger`

### Parte 4: Utilizar o Pattern
1. Crie uma classe `Main` (ou equivalente) que:
   - instancia o legado: `LegacyLogger legacy = new LegacyLogger();`
   - cria o adapter: `Logger logger = new LegacyLoggerAdapter(legacy);`
   - injeta no cliente: `Application app = new Application(logger);`
   - executa: `app.run();`

## Requisitos
- **Não modificar** a classe `LegacyLogger`
- O código cliente (classe `Application`) deve depender apenas de `Logger` (interface)
- O Adapter deve converter as chamadas de `Logger` para `LegacyLogger`

## Exemplo de Saída Esperada
```
[INFO] Iniciando aplicação
[ERROR] Falha ao conectar no banco
```
