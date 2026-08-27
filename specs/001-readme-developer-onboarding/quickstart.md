# Quickstart: Validando o README

Guia de validação para confirmar que o README.md atende aos requisitos funcionais definidos em [spec.md](./spec.md).

## Pré-requisitos

- Repositório Git clonado localmente
- Editor Markdown ou navegador para visualizar o resultado

## Cenários de Validação

### 1. Renderização básica
**Comando**: Abrir o arquivo `README.md` no GitHub (ou renderizador Markdown)

**Resultado esperado**:
- O título do projeto aparece como cabeçalho H1
- Todas as seções são renderizadas corretamente
- Blocos de código aparecem formatados
- Links são clicáveis

### 2. Checklist de conteúdo
Verificar que o README.md contém as seguintes seções obrigatórias:

- [ ] Título e descrição do projeto
- [ ] Lista de requisitos/pré-requisitos
- [ ] Instruções de instalação
- [ ] Instruções de uso (como rodar)
- [ ] Como executar testes
- [ ] Guia de contribuição
- [ ] Seção de licença

### 3. Validação de comandos
**Ação**: Copiar cada bloco de código de comando do README e executar em um terminal limpo

**Resultado esperado**:
- Todos os comandos executam sem erro
- As instruções permitem que um novo desenvolvedor configure o ambiente em menos de 1 hora

### 4. Verificação de links
**Ação**: Clicar em todos os links internos e externos

**Resultado esperado**:
- Nenhum link quebrado (HTTP 404)
- Links relativos apontam para arquivos existentes no repositório

## Critérios de Aceitação

A feature é considerada completa quando:

1. O arquivo `README.md` existe na raiz do repositório
2. Todas as seções obrigatórias estão presentes
3. Todos os comandos documentados foram testados e funcionam
4. Nenhum link quebrado foi encontrado
5. Um novo desenvolvedor consegue seguir o documento do zero até a aplicação rodando localmente
