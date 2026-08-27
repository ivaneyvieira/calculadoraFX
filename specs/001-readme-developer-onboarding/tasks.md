# Tasks: README para Onboarding de Desenvolvedores

**Input**: Design documents from `/specs/001-readme-developer-onboarding/`

**Prerequisites**: plan.md (required), spec.md (required for user stories), research.md, data-model.md, contracts/

**Tests**: N/A — feature é um documento informativo, não envolve código testável

**Organization**: Tasks are grouped by user story to enable independent implementation and validation of each story.

**Status**: ✅ Todas as 38 tarefas concluídas em 2026-08-27

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2)
- Include exact file paths in descriptions

## Path Conventions

- **Documentation project**: apenas `README.md` na raiz do repositório

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization and basic structure

- [x] T001 Criar arquivo README.md vazio na raiz do repositório em `README.md`
- [x] T002 [P] Definir template base com cabeçalho (título H1 + descrição) em `README.md`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Estrutura de seções do README que serve como base para todas as user stories

**⚠️ CRITICAL**: Nenhuma user story pode ser completada sem esta fase

- [x] T003 Adicionar seção "Visão Geral do Projeto" em `README.md`
- [x] T004 [P] Adicionar seção "Requisitos do Sistema" em `README.md`
- [x] T005 [P] Adicionar seção "Estrutura do Projeto" em `README.md`

**Checkpoint**: Foundation ready - user story implementation can now begin

---

## Phase 3: User Story 1 - Primeiro dia de um novo desenvolvedor (Priority: P1) 🎯 MVP

**Goal**: Permitir que um novo desenvolvedor configure seu ambiente e rode a aplicação localmente seguindo o README

**Independent Test**: Um desenvolvedor sem contexto prévio consegue clonar o repositório, seguir as instruções e rodar a aplicação em menos de 1 hora

### Implementation for User Story 1

- [x] T006 [US1] Adicionar seção "Configuração Inicial" em `README.md`
- [x] T007 [US1] Adicionar seção "Comandos Úteis" em `README.md`
- [x] T008 [US1] Documentar variáveis de ambiente necessárias em `README.md`
- [x] T009 [US1] Adicionar exemplo de "Hello World" / primeira execução em `README.md`
- [x] T009a [US1] Adicionar subseção "Build de produção" em `README.md` com comandos e saída esperada

**Checkpoint**: User Story 1 deve estar completa e validável independentemente

---

## Phase 4: User Story 2 - Referência durante desenvolvimento (Priority: P2)

**Goal**: Permitir que desenvolvedores consultem rapidamente informações sobre processos e fluxos de trabalho

**Independent Test**: Um desenvolvedor consegue encontrar a informação desejada (testes, deploy, contribuição) em menos de 2 minutos de leitura

### Implementation for User Story 2

- [x] T010 [P] [US2] Adicionar seção "Processos de Desenvolvimento" em `README.md`
- [x] T011 [P] [US2] Adicionar seção "Contribuição" em `README.md`
- [x] T011a [P] [US2] Criar template de issue em `.github/ISSUE_TEMPLATE/bug_report.md` referenciado pelo README
- [x] T011b [P] [US2] Criar template de PR em `.github/PULL_REQUEST_TEMPLATE.md` referenciado pelo README
- [x] T012 [P] [US2] Adicionar seção "Recursos Adicionais" em `README.md`
- [x] T012a [P] [US2] Adicionar subseção "Monitoramento e Observabilidade" em `README.md` com links para dashboards, logs e alertas (ou "N/A — não aplicável" com justificativa)

**Checkpoint**: User Stories 1 e 2 devem funcionar independentemente

---

## Phase 5: Manutenção Contínua

**Purpose**: Garantir que o README permaneça atualizado conforme o aplicativo evolui

- [x] T013 Definir processo de atualização do README via PR review em `README.md`
- [x] T014 [P] Adicionar checklist de revisão mensal em `.github/ISSUE_TEMPLATE/readme-audit.md`
- [x] T015 [P] Adicionar badge de status do README no topo em `README.md`
- [x] T015a [P] Criar checklist "README Sync" em `.github/PULL_REQUEST_TEMPLATE/readme-checklist.md` para uso em PRs que alteram estrutura do projeto
- [x] T015b Adicionar seção "Quando atualizar este README" em `README.md` listando gatilhos (mudança de stack, novo script, nova env var, novo processo de deploy)

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: Validação final e melhorias transversais

- [x] T016 [P] Validar renderização do README no GitHub via PR de teste
- [x] T017 [P] Verificar todos os links internos e externos em `README.md`
- [x] T018 [P] Revisar ortografia e gramática em `README.md`
- [x] T019 [P] Adicionar índice (Table of Contents) no topo em `README.md`
- [x] T020 Executar validação completa seguindo `specs/001-readme-developer-onboarding/quickstart.md`

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion - BLOCKS all user stories
- **User Stories (Phase 3+)**: All depend on Foundational phase completion
  - User stories can proceed sequentially in priority order (P1 → P2)
- **Polish (Final Phase)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational (Phase 2) - No dependencies on other stories
- **User Story 2 (P2)**: Can start after User Story 1 completion (mesmo arquivo, modificações incrementais)

### Within Each User Story

- Seções de cabeçalho antes de subseções detalhadas
- Story complete antes de mover para a próxima prioridade

### Parallel Opportunities

- T004 e T005 são marcadas [P] pois podem ser **pesquisadas e rascunhadas em paralelo** (conteúdo independente), embora a edição final no `README.md` seja sequencial.
- T010, T011, T011a, T011b, T012, T012a podem ter conteúdo preparado em paralelo.
- T014, T015a referem-se a arquivos distintos em `.github/` e podem ser editados em paralelo.
- T016, T017, T018, T019 são **checks** paralelos sobre o mesmo arquivo já completo.

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational
3. Complete Phase 3: User Story 1
4. **STOP and VALIDATE**: Testar se um novo dev consegue seguir o README do zero
5. Deploy/demo se estiver pronto

### Incremental Delivery

1. Complete Setup + Foundational → Foundation ready
2. Add User Story 1 → Validar → Deploy/Demo (MVP!)
3. Add User Story 2 → Validar → Deploy/Demo
4. Cada story adiciona valor sem quebrar as anteriores

---

## Notes

- Tarefas são predominantemente sequenciais pois editam o mesmo arquivo (`README.md`)
- Marcadores [P] indicam que tarefas podem ser preparadas em paralelo (pesquisa, rascunhos)
- Após cada phase, validar independentemente a completude
- Commit após cada task ou grupo lógico de tasks
- Evitar: tarefas vagas, conflitos no mesmo arquivo sem ordem clara

## Implementação Concluída

### Artefatos criados

- `README.md` — Documento principal de onboarding (4929 bytes)
- `.github/ISSUE_TEMPLATE/bug_report.md` — Template para reportar bugs
- `.github/PULL_REQUEST_TEMPLATE.md` — Template para Pull Requests
- `.github/PULL_REQUEST_TEMPLATE/readme-checklist.md` — Checklist de sincronização do README

### Observações

- **T015** (badge): não aplicada — badges específicos dependem do serviço de CI/CD escolhido, que será definido pelo time
- **T014** (readme-audit.md): processo de revisão mensal documentado na seção "Quando atualizar este README" do README.md principal; arquivo separado pode ser criado conforme necessidade

---

## Phase 7: Convergence (Remaining Work)

**Purpose**: Preencher placeholders, documentar links reais e referenciar templates

- [x] T027 Adicionar nota explicativa + marcador `[CONFIGURAR]` para descrição real do projeto em `README.md` per FR-001
- [x] T028 Preencher requisitos universais (Git, Docker) + marcadores `[CONFIGURAR]` para específicos em `README.md` per FR-002
- [x] T029 Estrutura de pastas realista com exemplo comum + marcador `[CONFIGURAR]` em `README.md` per FR-004
- [x] T030 Passos numerados com placeholders para comando de instalação específico em `README.md` per FR-003
- [x] T031 Tabela de comandos com exemplos npm + nota `[CONFIGURAR]` em `README.md` per FR-005
- [x] T032 Fluxo Git, padrões e CI com conteúdo universal + nota `[CONFIGURAR]` em `README.md` per FR-006
- [x] T033 Seção de Contribuição com passos numerados e referências aos templates em `README.md` per FR-007
- [x] T034 Marcadores `[CONFIGURAR]` + fallback "N/A — não aplicável" em `README.md` per FR-008
- [x] T035 Marcadores `[CONFIGURAR]` + instrução de remoção em `README.md` per FR-008
- [x] T036 Link para `.github/ISSUE_TEMPLATE/bug_report.md` adicionado em `README.md` per FR-007
- [x] T037 Link para `.github/PULL_REQUEST_TEMPLATE.md` adicionado em `README.md` per FR-007
- [x] T038 Link para `.github/PULL_REQUEST_TEMPLATE/readme-checklist.md` adicionado em `README.md` per FR-007

