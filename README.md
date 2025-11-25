# 🎓 Sistema de Gerenciamento de Bootcamp - POO

Um sistema completo de gerenciamento de bootcamps desenvolvido em Java, demonstrando na prática os 4 pilares da Programação Orientada a Objetos: **Abstração**, **Encapsulamento**, **Herança** e **Polimorfismo**.

## 📋 Sobre o Projeto

Este projeto foi desenvolvido como parte de um desafio prático sobre Programação Orientada a Objetos. O sistema simula um ambiente de bootcamp onde desenvolvedores podem se inscrever em cursos e mentorias, progredir nos conteúdos, acumular experiência (XP) e receber certificados de conclusão.

## ✨ Funcionalidades

- 📚 **Gestão de Conteúdos**: Cursos com diferentes níveis de dificuldade e mentorias
- 👨‍💻 **Cadastro de Desenvolvedores**: Gerenciamento de devs com sistema de níveis
- 🎯 **Sistema de XP**: Cálculo inteligente de experiência baseado em dificuldade
- 🏆 **Níveis de Experiência**: Júnior, Pleno, Sênior e Especialista
- 🎓 **Certificados**: Geração automática ao concluir bootcamps
- 📊 **Ranking**: Sistema de classificação por XP acumulado
- ✅ **Validações**: Validação de dados em todas as entradas

## 🔧 Tecnologias Utilizadas

- **Java 11+**
- **Programação Orientada a Objetos**
- **Stream API**
- **Collections Framework**
- **LocalDate API**

## 🏗️ Estrutura do Projeto

```
src/
├── Main.java                                    # Classe principal
└── com/bootcamp/sistema/
    ├── dominio/
    │   ├── Bootcamp.java                       # Representa um bootcamp
    │   ├── Certificado.java                    # Certificado de conclusão
    │   ├── Conteudo.java                       # Classe abstrata base
    │   ├── Curso.java                          # Curso com nível de dificuldade
    │   ├── Dev.java                            # Desenvolvedor
    │   └── Mentoria.java                       # Mentoria com data
    ├── enums/
    │   ├── NivelDificuldade.java              # Níveis: Iniciante a Expert
    │   └── NivelDev.java                       # Níveis: Júnior a Especialista
    └── util/
        └── RankingUtil.java                    # Utilitário de ranking
```

## 🎯 Conceitos de POO Implementados

### 1️⃣ Abstração
A classe `Conteudo` é abstrata e define o comportamento comum entre cursos e mentorias:

```java
public abstract class Conteudo {
    protected static final double XP_PADRAO = 15d;
    private String titulo;
    private String descricao;
    
    public abstract double calcularXp();
}
```

### 2️⃣ Encapsulamento
Todos os atributos são privados com validações nos setters:

```java
public void setTitulo(String titulo) {
    if (titulo == null || titulo.trim().isEmpty()) {
        throw new IllegalArgumentException("Título não pode ser vazio");
    }
    this.titulo = titulo;
}
```

### 3️⃣ Herança
`Curso` e `Mentoria` herdam de `Conteudo`:

```java
public class Curso extends Conteudo {
    private int cargaHoraria;
    private NivelDificuldade nivelDificuldade;
    // ...
}
```

### 4️⃣ Polimorfismo
Cada classe implementa `calcularXp()` de forma diferente:

```java
// Em Curso
@Override
public double calcularXp() {
    return XP_PADRAO * cargaHoraria * nivelDificuldade.getMultiplicadorXp();
}

// Em Mentoria
@Override
public double calcularXp() {
    return XP_PADRAO + 30d;
}
```

## 🎮 Como Executar

### Pré-requisitos
- Java JDK 11 ou superior
- IDE Java (IntelliJ IDEA, Eclipse, VS Code) ou terminal

### Compilação e Execução

**Via Terminal:**
```bash
# Navegar até o diretório do projeto
cd desafio-poo-dio-master

# Compilar
javac -d out src/Main.java src/com/bootcamp/sistema/**/*.java

# Executar
java -cp out Main
```

**Via IDE:**
1. Abra o projeto na sua IDE
2. Execute a classe `Main.java`

## 📊 Exemplo de Saída

```
════════════════════════════════════════════════════════════
        SISTEMA DE GERENCIAMENTO DE BOOTCAMP - POO         
════════════════════════════════════════════════════════════

📚 Criando cursos...
🎓 Criando bootcamp...
✓ Bootcamp criado: Bootcamp Java Full Stack Developer
  Total de conteúdos: 6
  XP total disponível: 1125 XP

👨‍💻 Criando desenvolvedores...
📝 Inscrevendo desenvolvedores no bootcamp...

━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
📊 Progresso de Ana Silva
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

✓ Ana Silva concluiu: Java Fundamentos
✓ Ana Silva concluiu: Java Avançado - Spring Boot
...

🎓 Parabéns Ana Silva! Você concluiu o bootcamp!

╔════════════════════════════════════════════════════════════╗
║              CERTIFICADO DE CONCLUSÃO                     ║
╠════════════════════════════════════════════════════════════╣
║ Código: CERT-A1B2C3D4                                     ║
║ Desenvolvedor: Ana Silva                                  ║
║ Bootcamp: Bootcamp Java Full Stack Developer              ║
║ Data de Emissão: 25/11/2025                               ║
║ XP Total Conquistado: 1125 XP                             ║
╚════════════════════════════════════════════════════════════╝

🏆 RANKING FINAL
╔════════════════════════════════════════════════════════════╗
║                  RANKING DE DESENVOLVEDORES                ║
╠════════════════════════════════════════════════════════════╣
║ 🥇 1º - Ana Silva                | Nível: Especialista  | XP: 1125   ║
║ 🥈 2º - Carlos Santos            | Nível: Sênior        | XP: 555    ║
║ 🥉 3º - Beatriz Oliveira         | Nível: Pleno         | XP: 240    ║
╚════════════════════════════════════════════════════════════╝
```

## 🚀 Melhorias Implementadas

Este projeto inclui várias melhorias sobre a versão base:

- ✅ **Sistema de Níveis de Dificuldade**: Cursos com 4 níveis (Iniciante, Intermediário, Avançado, Expert)
- ✅ **Multiplicadores de XP**: XP varia conforme a dificuldade do curso
- ✅ **Níveis de Desenvolvedor**: Sistema de progressão (Júnior → Especialista)
- ✅ **Certificados Digitais**: Geração automática com código único
- ✅ **Sistema de Ranking**: Classificação por XP com medalhas
- ✅ **Validações Robustas**: Validação de dados em todas as classes
- ✅ **Construtores Parametrizados**: Facilita criação de objetos
- ✅ **Stream API**: Código mais limpo e funcional
- ✅ **Mensagens Formatadas**: Interface visual aprimorada
- ✅ **Documentação Completa**: JavaDoc em todas as classes

## 📚 Conceitos Aplicados

- **SOLID Principles**
- **Clean Code**
- **Design Patterns** (Builder implícito nos construtores)
- **Functional Programming** (Stream API)
- **Exception Handling**
- **Immutability** (datas finais no Bootcamp)

## 👨‍💻 Autor

Desenvolvido como projeto de estudo em Programação Orientada a Objetos.

## 📄 Licença

Este projeto está sob a licença MIT. Sinta-se livre para usar, modificar e distribuir.

---

⭐ Se este projeto te ajudou, considere dar uma estrela!
