# 📊 Sistema Acadêmico de Gestão de Notas (Java Swing + Estrutura de Pilha)

Este é um projeto acadêmico desenvolvido em **Java** voltado para o controle, cálculo de médias e validação do status de aprovação de estudantes. A aplicação utiliza uma interface gráfica dinâmica para interação com o usuário e implementa o conceito estrutural de **Pilha Sequencial (LIFO)**.

---

## 🚀 Funcionalidades

- **Menu Interativo Dinâmico:** Controlado via caixas de diálogo `JOptionPane` com contador de ocupação de memória em tempo real.
- **Gerenciamento por Estrutura de Pilha:** Inserção de registros de alunos através da operação de `Push` e desempilhamento sequencial ordenado por meio de `Pop`.
- **Formulário com Interface Gráfica (GUI):** Telas personalizadas para captura de dados cadastrais e notas de múltiplas disciplinas simultaneamente.
- **Relatório Estruturado:** Exibição final dos dados processados utilizando o componente visual `JTable` acoplado a um painel de rolagem (`JScrollPane`).
- **Validação de Regras de Negócio:** Cálculo automatizado de médias institucionais com dupla validação (média aritmética geral e nota mínima individual por matéria para aprovação direta).

---

## 🛠️ Tecnologias e Conceitos Utilizados

- **Linguagem:** Java (JDK 17 ou superior)
- **Interface Gráfica (GUI):** Java Swing (`JOptionPane`, `JTable`, `JTextField`, `JScrollPane`)
- **Estrutura de Dados:** Pilha Dinâmica Estática (Implementação manual de Tipo Abstrato de Dados - TAD)
- **Paradigma:** Programação Orientada a Objetos (POO) com encapsulamento rigoroso.

---

## 📂 Arquitetura do Código

O projeto foi construído de forma modularizada seguindo boas práticas de desenvolvimento:

1. **`TAD_Pilha.java`**: Interface que define o contrato e as operações primitivas da estrutura de dados.
2. **`Pilha.java`**: Implementação concreta da estrutura de pilha utilizando vetor de objetos (`Object[]`), controle de ponteiro (`topo`) e tratamento para estados de saturação (`isFull`) ou vacuidade (`isEmpty`).
3. **`Aluno.java`**: Modelo de dados da entidade estudantil, contendo encapsulamento (Getters/Setters) e os métodos de negócio `calcularMedia()` e `verificarAprovacao()`.
4. **`Lista_de_Notas.java`**: Classe de entrada (`main`), controladora do fluxo da aplicação e responsável pela renderização dos formulários visuais.

---

## 💻 Como Executar o Projeto

1. Clone o repositório para sua máquina local:
   ```bash
   git clone [https://github.com/seu-usuario/sistema-notas-java-pilha.git](https://github.com/seu-usuario/sistema-notas-java-pilha.git)