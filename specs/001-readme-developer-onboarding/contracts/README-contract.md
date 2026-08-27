# Contrato: README.md

Este projeto não expõe interfaces externas (APIs, CLIs, parsers). O único "contrato" é o próprio formato e estrutura do arquivo README.md, que deve seguir convenções da comunidade para garantir legibilidade em diferentes plataformas.

## Contrato do Documento

### Formato
- **Tipo**: Markdown (GitHub Flavored Markdown — GFM)
- **Encoding**: UTF-8
- **Localização**: raiz do repositório
- **Nome do arquivo**: `README.md` (case-sensitive em sistemas Unix)

### Estrutura mínima esperada
- Cabeçalho com título do projeto (H1)
- Descrição breve (parágrafo introdutório)
- Seções de instalação e uso
- Seção de contribuição

### Comportamento esperado
- Renderiza corretamente em:
  - GitHub (web)
  - GitLab (web)
  - VS Code / IDEs comuns
  - `cat` / `less` em terminal
- Links relativos funcionam a partir da raiz do repositório
- Blocos de código são copiáveis (linguagem declarada)
