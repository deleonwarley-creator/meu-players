# Meu Player — Pacote de saída e migração para Android

Preparado para Warley, que só tem celular (sem computador ou notebook).
Versão de referência congelada: o Space **Meu Player** (`meu-player`) no estado
aprovado em 26/12/2026, incluindo a seleção de local na Rádio (aprovada, com a
ressalva da cidade registrada como limitação conhecida).

## O que este pacote contém

| Arquivo | Para que serve |
|---|---|
| `00-LEIA-ME.md` | Este guia: conteúdo, limites e lembretes. |
| `01-INVENTARIO-E-EXPORTACAO.md` | O que foi possível exportar, o que não foi e por quê; passo a passo do backup pelo app; estações iniciais conhecidas; como rodar a versão web fora do Space quando houver código. |
| `02-DOCUMENTO-DE-MIGRACAO-ANDROID.md` | Telas, fluxos, regras, fontes de áudio, APIs, dados salvos, visual, testes e licenças do app atual. |
| `03-COMPARACAO-E-RECOMENDACAO.md` | Casca Android + Media3 versus Kotlin/Jetpack Compose + Media3, considerando desenvolvimento só com celular (nuvem/CI). |
| `04-PROMPT-NOVO-AMBIENTE.md` | Prompt completo e autossuficiente para colar no novo ambiente de desenvolvimento. |
| `05-PLANO-EM-FASES.md` | Fase 1 (prova mínima instalável) e fases seguintes, até a publicação com AAB assinado. |

## O que este pacote NÃO contém (importante)

- **Não contém o código-fonte do Space.** O Meu Player é um Space fullstack
  (com servidor e banco de dados próprios). A exportação para um único arquivo
  HTML foi recusada pela plataforma porque o comportamento do app vive fora da
  página. Pelas ferramentas disponíveis, não foi possível baixar o código-fonte
  completo, os ícones/imagens internos nem os dados iniciais exatos.
  Detalhes e alternativas em `01-INVENTARIO-E-EXPORTACAO.md`.
- **Não contém seus dados pessoais.** Playlists, favoritos, estações,
  configurações e histórico continuam no Space e no seu aparelho. Para levá-los,
  exporte o backup pelo próprio app (passo a passo no arquivo 01).
- **Não contém nenhum segredo**: nenhuma senha, chave pessoal ou token foi
  incluído. Onde cada chave deve ser configurada no projeto novo está listado
  abaixo.
- **Não é um app Android instalável.** Tela bloqueada, notificação nativa e
  comandos de fone Bluetooth **não** estão prontos e não são prometidos por
  este pacote. Isso é exatamente o objetivo da fase 1 do plano de migração.

## Lembrete obrigatório antes da troca

**Exporte o backup dos seus dados pelo próprio Meu Player antes de qualquer
troca de ambiente** e guarde o arquivo em lugar seguro (nuvem pessoal ou outro
aparelho). Sem esse backup, playlists, favoritos, estações e ajustes criados no
Space não têm como ser restaurados no app novo. O passo a passo está em
`01-INVENTARIO-E-EXPORTACAO.md`.

## Chaves e segredos no projeto novo (onde configurar)

Nenhuma chave vai dentro do pacote nem dentro do código versionado. No projeto
Android novo, configure assim:

- **Chave de assinatura do app (keystore)**: guardar fora do repositório; na
  compilação na nuvem (CI), cadastrar como *secret* do serviço de CI e nunca
  commitar o arquivo `.jks`/`.keystore` nem as senhas.
- **Senhas da keystore e alias**: somente como secrets do CI / variáveis de
  ambiente do build, nunca em texto no código.
- **Chaves de API, se um dia forem necessárias** (por exemplo, uma chave
  oficial de busca do YouTube): em `local.properties` fora do versionamento no
  desenvolvimento local, ou como secret do CI; no app, ler via
  `BuildConfig`/variável de ambiente de build. Nunca embutir chave pessoal em
  repositório público.
- **Contas de serviço** (Google Play Console, serviço de CI): login somente nas
  contas do próprio Warley; nenhum token vai para o pacote.

Hoje, conforme o que consta da conversa, as fontes usadas (Radio Browser,
Audius, Internet Archive, YouTube incorporado) foram acessadas sem chave
pessoal do Warley. Se o projeto novo adotar alguma API com chave, vale a regra
acima: secret fora do código.

## Como usar este pacote só com o celular

1. Baixe o ZIP e guarde junto com o arquivo de backup exportado do app.
2. Leia `03-COMPARACAO-E-RECOMENDACAO.md` para entender o caminho recomendado.
3. Ao abrir o novo ambiente de desenvolvimento (na nuvem), cole o conteúdo de
   `04-PROMPT-NOVO-AMBIENTE.md` e envie junto este pacote e o backup.
4. Exija a fase 1 de `05-PLANO-EM-FASES.md` antes de qualquer outra tela:
   app instalável tocando rádio e música local, com notificação, tela
   bloqueada e fone Bluetooth funcionando no seu aparelho real.

## Decisão final registrada em 26/12/2026 — seguir para a versão nativa

Warley decidiu **seguir para a versão nativa** em 2026-12-26.

- A tentativa de PWA/exportação do Space foi feita e **recusada neste
  ambiente**: o Meu Player é um app com servidor (histórico, favoritos e
  configurações vivem nele), o comportamento não vive só na página e não há
  endereço público permanente para o Chrome instalar. Portanto, **não há
  ZIP de PWA, link permanente nem APK gerados daqui** — este pacote continua
  sendo documentação de migração, sem código-fonte.
- Dentro do app ficaram prontos, como referência: **Versão 1.0.0 ·
  26/12/2026** em Mais > Configurações > Sobre o Meu Player; manifest com
  caminhos relativos (nome Meu Player, display standalone, orientation any,
  tema preto, ícones 192/512/maskable); e detecção de atualização que troca
  só a estrutura, sem apagar playlists, histórico, favoritos nem
  configurações.
- Música, vídeo e foto escolhidos do celular são **lidos localmente, sem
  upload**: não há envio de arquivo do usuário para servidor no app atual, e
  a versão nativa deve manter essa regra.

### Próximo passo prático

1. **Exportar o backup pelo Meu Player** e guardar o arquivo **junto deste
   ZIP** antes de qualquer troca. Sem o backup, playlists, favoritos,
   estações e ajustes não têm como ser restaurados no app novo.
2. Abrir o ambiente Android **na nuvem** (Google AI Studio ou equivalente) —
   Warley só tem celular, sem computador; nada de presumir Android Studio
   local.
3. Colar o prompt de `04-PROMPT-NOVO-AMBIENTE.md`, enviando junto este
   pacote e o backup.
4. Pedir **só a fase 1**: prova mínima instalável — abrir o app, tocar rádio
   e música local, notificação com capa e botões, tela bloqueada por
   **5 minutos**, pausar/trocar pelo fone Bluetooth, abrir outro app sem
   parar e pausar ao desconectar o fone.
5. Gerar **APK de teste** para instalar no celular do Warley e **só avançar
   às demais fases depois que essa prova passar no aparelho real**.
6. Nenhum segredo neste pacote: chaves e keystore somente como **secrets do
   CI**, nunca no código nem no repositório.
