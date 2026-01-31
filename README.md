# Runtime-Rendering-Experiment

Este repositório é um **projeto experimental em Java**, criado inicialmente para testar conceitos estatísticos e que evoluiu para um **sistema leve de renderização e execução em tempo real**.

O foco do projeto é sim servir como um **ambiente de estudo prático** sobre organização de código, lógica de runtime, concorrência e desenho gráfico usando apenas APIs nativas do Java (AWT).

---

## Objetivos do projeto

* Explorar **arquitetura simples e legível**
* Testar **loops de renderização**
* Trabalhar com **threads reais** (sync e async)
* Criar um sistema extensível sem frameworks externos
* Aprender na prática, não “acertar de primeira”

---

## O que o sistema oferece

* **Viewport**

  * Registro e controle de elementos visíveis
  * Renderização centralizada
  * Gerenciamento simples de ciclo de vida visual

* **Element**

  * Geometria local (x, y, width, height)
  * Sistema de visibilidade seguro
  * Renderização desacoplada da lógica

* **Update System**

  * Execução de tarefas sincronizadas ou assíncronas
  * Eventos de atualização independentes do render
  * Suporte a eventos de execução única (`ONCE`)
  * Liberdade total para o usuário definir comportamento (inclusive loops infinitos)

* **Threading**

  * Uso explícito de threads para lógica e testes de desempenho
  * O sistema não “protege” o usuário de más decisões — ele apenas executa

---

## O que este projeto **não é**

* ❌ Não é uma game engine
* ❌ Não é um framework pronto para produção
* ❌ Não tenta esconder complexidade
* ❌ Não impõe padrões rígidos

Este projeto prioriza **controle, simplicidade e clareza**, mesmo que isso signifique menos “segurança automática”.

---

## Principais aprendizados

* Organização importa mais que quantidade de código
* Simplicidade escala melhor que abstrações prematuras
* Threads são poderosas, mas exigem responsabilidade
* Renderização contínua expõe gargalos reais rapidamente
* Código não precisa ser perfeito para ser bom
* Projetos pessoais funcionam melhor sem compromissos artificiais

---

## Estado do projeto

🟢 **Encerrado conscientemente**

O projeto cumpriu seu papel como estudo e sandbox técnico.
Não esta completo e exitem erros a serem tratados antes de uso em larga escala.
Não há planos de evolução ativa, o código permanece apenas como referência.

---

## Licença

Uso livre para estudo e experimentação.
