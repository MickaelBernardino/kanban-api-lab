# 📋 Comandos da Atividade — Failing Fast no Pull Request

## ✅ PRÉ-REQUISITO
Crie o repositório vazio no GitHub com o nome: **kanban-api-lab**
- Sem README, sem .gitignore, sem licença (tudo vazio mesmo)

---

## ETAPA 1 — Subir o projeto inicial (branch main + develop)

Abra o terminal DENTRO da pasta `atividade_26_05` e rode:

```bash
git init
git checkout -b main
git add .
git commit -m "chore: setup inicial do projeto Spring Boot"
git remote add origin https://github.com/SEU_USUARIO/kanban-api-lab.git
git push -u origin main
```

Agora crie a branch develop:

```bash
git checkout -b develop
git push -u origin develop
```

---

## ETAPA 2 — Criar a feature branch com o erro intencional

```bash
git checkout -b feature/teste-404
git add .
git commit -m "test: adiciona teste de integracao para listagem de tarefas"
git push -u origin feature/teste-404
```

---

## ETAPA 3 — Abrir o Pull Request no GitHub

1. Vá ao seu repositório no GitHub
2. Clique em **"Compare & pull request"**
3. ⚠️ CONFIRME que o destino é a branch **develop**
4. Clique em **"Create pull request"**
5. Aguarde o ❌ vermelho aparecer
6. Clique em **"Details"** → expanda o passo **"Rodar testes com Maven"**
7. 📸 **PRINT 1:** Tire o print mostrando o erro:
   `AssertionError: Status expected:<200> but was:<404>`

---

## ETAPA 4 — Corrigir o teste e liberar o merge

Abra o arquivo:
`src/test/java/br/com/faculdadedonaduzzi/lab/TaskControllerTest.java`

Mude a linha:
```java
mockMvc.perform(get("/tarefa"))   // ❌ errado
```
Para:
```java
mockMvc.perform(get("/tarefas"))  // ✅ correto
```

Salve e rode no terminal:

```bash
git add .
git commit -m "fix: corrige nomenclatura da rota no teste unitario"
git push origin feature/teste-404
```

Volte ao Pull Request no GitHub.
A pipeline vai rodar automaticamente.
8. 📸 **PRINT 2:** Tire o print do PR com o ✅ verde (check passed).

---

## 🎯 Resumo dos prints para entregar

| Print | O que deve aparecer |
|-------|---------------------|
| 📸 1  | Log do Actions com `Status expected:<200> but was:<404>` |
| 📸 2  | Tela do Pull Request com ✅ verde liberando o merge |
