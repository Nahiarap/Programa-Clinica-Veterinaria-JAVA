# Sistema de Clínica Veterinária (Vet Care) - Avaliação II (JAVA)

Este é o projeto de gerenciamento de animais da Clínica Veterinária (Vet Care), desenvolvido como parte da Avaliação II da disciplina de Programação Orientada a Objetos em Java. O sistema foi construído visando robustez, flexibilidade para expansões futuras (sprint II) e validação rigorosa de dados de entrada.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java (JDK 8 ou superior)
- **Paradigma:** Orientação a Objetos (Herança, Polimorfismo, Encapsulamento, Abstração)
- **Interface:** Console (Terminal de texto robusto com suporte a UTF-8)

---

## 📐 Estrutura e Arquitetura de Classes

A arquitetura do projeto segue estritamente as melhores práticas de POO, utilizando uma hierarquia de classes organizada da seguinte forma:

- **Animal (Classe Abstrata):** Classe base para todos os animais da clínica. Contém os atributos comuns a qualquer tipo de animal: `codigo`, `nome`, `idade` e `peso`. Utiliza um contador estático privado (`proximoCodigo`) que incrementa automaticamente a cada instância criada, garantindo que o código seja gerado internamente pelo sistema e seja único.
- **AnimalDomestico (Classe Abstrata):** Herda de `Animal`. Adiciona atributos específicos para animais domésticos: `nomeTutor` e `raca`. Define o método abstrato `calcularTaxaBanho()`, delegando a regra de cálculo da taxa para as classes filhas (Cachorro e Gato).
- **Cachorro:** Herda de `AnimalDomestico`. Contém os atributos exclusivos: `porte` (pequeno, médio ou grande), `vacinadoContraRaiva` (booleano) e `adestrado` (booleano). Implementa `calcularTaxaBanho()` com a regra específica de acréscimo de porte sobre a taxa base de R$ 50,00.
- **Gato:** Herda de `AnimalDomestico`. Contém os atributos exclusivos: `tipoPelagem` (curta, média ou longa), `castrado` (booleano) e `temperamento` (calmo ou agressivo). Implementa `calcularTaxaBanho()` com a regra específica de acréscimo de pelagem sobre a taxa base de R$ 30,00.
- **CadastroInvalidoException:** Exceção customizada criada para interromper o fluxo de cadastro e capturar erros de validação de dados de forma limpa e modular.
- **Main:** Controla o fluxo de telas por meio de menus interativos. Gerencia o banco de dados temporário em memória (`List<Animal>`). Implementa robustez de input (evita falhas por entrada de dados incorretos e trata a substituição de vírgula `,` por ponto `.` em pesos decimais).

---

## 🧼 Regras de Taxa de Banho

Sempre que as informações de um animal são exibidas, o sistema apresenta o valor calculado da taxa de banho:

| Animal | Taxa Base | Acréscimos |
| :--- | :--- | :--- |
| **Cachorro** | R$ 50,00 | - Porte Pequeno: Sem acréscimo<br>- Porte Médio: +R$ 20,00<br>- Porte Grande: +R$ 40,00 |
| **Gato** | R$ 30,00 | - Pelagem Curta: Sem acréscimo<br>- Pelagem Média: +R$ 15,00<br>- Pelagem Longa: +R$ 30,00 |

---

## 🔍 Funcionalidade de Busca

1. **Busca por Código:** Retorna as informações completas do animal correspondente ao código digitado ou uma mensagem de "não encontrado".
2. **Busca por Nome:** Utiliza o método `.contains()` da classe `String` para realizar a verificação de substring de forma case-insensitive, permitindo buscas flexíveis (ex: buscar "Mel" retornará "Mel", "Melzinha", "Caramelo").

---

## 🚀 Como Executar o Projeto

### Método 1: Utilizando o script automático (Windows)
No diretório raiz do projeto, clique duas vezes ou execute no terminal o arquivo:
```cmd
run.bat
```
*Este script cria a pasta `bin`, compila todas as classes com codificação UTF-8 e inicia o programa automaticamente.*

### Método 2: Manualmente pelo Terminal
1. Abra o terminal na pasta raiz do projeto.
2. Compile o código:
   ```cmd
   javac -encoding UTF-8 -d bin src/clinica/*.java
   ```
3. Execute a aplicação:
   ```cmd
   java -Dfile.encoding=UTF-8 -cp bin clinica.Main
   ```

*(O uso dos argumentos `-encoding UTF-8` e `-Dfile.encoding=UTF-8` garante a correta exibição dos caracteres acentuados da língua portuguesa no terminal).*
