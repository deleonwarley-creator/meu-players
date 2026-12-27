# Documento de migração para Android — Meu Player

Referência: Space web fullstack `meu-player`, em português brasileiro,
mobile-first, funcionando também no computador. Este documento descreve o app
como ele está na versão congelada, para outro agente reconstruir/migrar sem
precisar da conversa original. Onde algo não consta da conversa, está marcado
**a confirmar no código/backup**.

## 1. Telas, fluxos e regras atuais

### Navegação principal
- Navegação inferior, acima do player mini: **Músicas, Online, Rádio, Mais**.
- Trocar de aba não para o que está tocando (exceto YouTube, que pausa ao sair
  da tela do vídeo — regra da fonte, ver seção 3).
- Conteúdo primeiro: cada aba abre mostrando músicas/estações/resultados, sem
  painel de ferramentas empurrando o conteúdo.

### Aba Músicas
- Busca única: “Buscar música ou playlist”, filtrando em tempo real por título
  ou artista.
- Botão discreto **Surpreenda-me** (fila com favoritos/mais tocadas e coisas
  pouco tocadas).
- Playlists em uma única linha rolável lateral: fixas **Todas, Favoritas,
  Relaxar, Estrada, Manhã**, playlists próprias e inteligentes; no fim da
  linha: nova playlist, playlist inteligente, importar M3U.
- Botão **+** discreto para adicionar música: **Do meu celular** (arquivos do
  aparelho) ou **Por link** (link direto de áudio, com título, artista, álbum,
  gênero e playlist de destino).
- Lista de músicas visível logo na abertura. Linha limpa: capa em tile
  colorido, título em destaque, informação secundária menor; favoritar com
  coração; menu por música (adicionar à playlist, editar informações, remover,
  letra, mix de parecidas — itens exatos do menu **a confirmar no app**).
- Seções automáticas: Recentes, Mais tocadas, Adicionadas recentemente, Nunca
  tocadas.
- Playlists próprias: criar sem duplicar nome, renomear, excluir com
  confirmação (excluir playlist não apaga músicas), uma música pode estar em
  várias playlists, tocar dentro da playlist usa só ela como fila.
- Playlists inteligentes com até duas condições combinadas (favoritas, gênero,
  artista, ano, mais tocadas, não toca há 30 dias, nunca tocadas).
- Importar/exportar playlists em M3U; backup completo com restaurar.
- Letras sincronizadas via arquivo LRC importado ou letra colada, linha a linha
  acompanhando a música; sem letra, tela vazia amigável com botão de adicionar.
- Aviso/bloqueio de música duplicada ao adicionar.
- Editar informações da música (título/artista/álbum/gênero — campos exatos
  **a confirmar no app**).

### Aba Online
- Título “Online” à esquerda, ícone de informação (ⓘ) pequeno à direita: a
  explicação das fontes abre por ele, sem texto fixo ocupando a tela.
- Busca de largura total (52dp), placeholder “Buscar música ou colar link”,
  sem botão Buscar lateral: busca pela lupa e pela tecla de buscar do teclado.
- Seletor de largura total (40dp): **YouTube** | **Catálogo gratuito**.
- Chips de gênero (36dp, rolagem horizontal) no catálogo.
- Recentes direto quando existem; estado vazio só sem recentes, em frase curta
  e discreta. Critério visual: busca, seletor, chips e pelo menos 3 recentes
  visíveis sem rolar, mesmo com miniplayer e navegação inferior.
- Item de vídeo recente compacto (~68dp): capa 52dp sem play por cima, título e
  subtítulo em 1 linha, só coração e três pontos.
- YouTube: busca dentro do YouTube, colar link de vídeo/playlist, favoritos e
  histórico de vídeos, fila de vídeos separada, botão Abrir no YouTube.
- Catálogo gratuito só de áudio: Audius (mais tocadas e gêneros) e Internet
  Archive (acervo livre, licença Creative Commons quando houver).
- Faixas online podem ser salvas, favoritadas e postas em playlists, ficando
  na aba Músicas ao reabrir.

### Aba Rádio
- Busca única: “Buscar estação”.
- Linha rolável: **Brasil, Mundo, Favoritas, Minhas estações** (Brasil abre
  selecionado).
- **Seleção de local** (aprovada; não redesenhar sem necessidade):
  - Brasil: linha com dois botões compactos “Estado: Todos” e
    “Cidade: Todas” (cidade desabilitada enquanto estado for Todos, com texto
    “Cidade: escolha o estado”), acima dos gêneros.
  - Bottom sheet de estado com busca, só estados com pelo menos uma estação no
    catálogo atual, ordem alfabética, “SP: São Paulo (42)”, primeiro item
    “Todos os estados”.
  - Bottom sheet de cidade com busca, só cidades daquele estado com estação,
    com quantidade, primeiro item “Todas as cidades”. Trocar o estado volta a
    cidade para Todas.
  - Normalização para não duplicar grafias (SP = São Paulo). Estação sem
    estado/cidade entra como “Não informado”, no fim, e aparece em Todos.
  - Mundo: botão largo “País: Todos”; bottom sheet com busca, só países das
    estações que já aparecem na aba Mundo, nome em português e quantidade
    (“França (12)”), primeiro item “Todos os países”. Interface sempre em
    português (Brasil, França), mesmo se o dado interno vier Brazil/France.
  - Favoritas: linha de local escondida por completo.
  - Filtros combinam aba + local + gênero + busca, filtrando na hora, incluindo
    a seção “Favoritas e recentes”. Título da lista muda com o filtro
    (“Estações: SP, São Paulo”, “Estações: França”); em Todos, título atual.
  - Sem resultado: mensagem vazia simples com botão “Limpar filtros”.
  - Última seleção do Brasil e do Mundo salvas separadamente e restauradas.
  - Botão de local ativo destacado em ciano com X para limpar só aquele filtro;
    sem fileira de chips de lugares; gêneros continuam logo abaixo.
- Botão **Filtros** reunindo estado/país (conforme a aba), gênero e economia de
  dados. Chips de gênero: MPB, sertanejo, rock, pop, jazz, clássica, samba,
  forró, gospel, notícias.
- Sem busca ativa, favoritas e recentes primeiro.
- Linha de estação limpa: nome podendo usar duas linhas, segunda linha com
  cidade/gênero em português (sem “Brazil”), coração de favorito, tocar na
  linha inteira toca. Codec, bitrate, página oficial e excluir ficam no menu
  ⋮/detalhes da estação.
- Favoritar salva cópia dos dados da estação (continua em Favoritas mesmo se o
  diretório cair). Minhas estações: adicionar nome + link direto + gênero ou
  cidade opcional, excluir, favoritar. Três SomaFM pré-cadastradas (ver
  arquivo 01).
- Economia de dados: opção para preferir estações de bitrate menor.
- Se o diretório não responder: aviso amigável e Favoritas, Minhas estações e
  salvas continuam funcionando.

### Aba Mais
- Temporizador, Equalizador, Alarme, Filas, Modo carro, Histórico e
  estatísticas, Surpreenda-me, Configurações.
- **Configurações**: tema Escuro/Claro, cor dos botões (8 opções:
  azul-esverdeado, vermelho, dourado, verde, azul, roxo, rosa, laranja),
  atalhos de temporizador/equalizador, modo simples, crossfade, normalização,
  economia de dados, privacidade (o que fica salvo + apagar todos os dados),
  backup e seção **Diagnóstico** com **Testar reprodução**.
- **Testar reprodução**: testes separados de demo, SomaFM Groove Salad, rádio
  brasileira, YouTube por link colado e arquivo de áudio; cada um mostra
  Tocando/Pausado/erro exato com código; botão Copiar diagnóstico por teste e
  diagnóstico completo. Testes internos: crossfade entre demos, temporizador
  curto, normalização ligada/desligada.

### Player mini e expandido
- Mini fixo acima da navegação inferior, mais baixo (~64dp, play 44dp), capa,
  título, artista/estação, play/pause, anterior, próxima; barra de progresso
  fina para música; selo **AO VIVO** para rádio; selos discretos quando
  temporizador/equalizador estão ligados; espaço no fim das listas para não
  cobrir o último item.
- Expandido em tela cheia: capa grande, progresso clicável, tempos, todos os
  controles, favoritar, seção **A seguir** (tocar num item pula para ele),
  acesso rápido a temporizador e equalizador, visualizador de espectro pequeno
  estilo Winamp (barrinhas segmentadas com pico) para fontes que permitem
  análise; volume visível já na primeira tela do celular, sem precisar rolar,
  e arrastar o slider não rola a tela.
- Fila profissional: tocar a seguir, adicionar ao fim, reordenar, remover,
  desfazer, limpar, salvar fila como playlist; várias filas ao mesmo tempo sem
  perder o lugar de cada uma.
- Aleatório inteligente (não repete a faixa de imediato nem o mesmo artista
  várias vezes seguidas), anterior pelo histórico real; repetir em 3 estados
  (desligado, fila, faixa com indicador 1).
- Retomar onde parou ao reabrir: música, posição, fila, volume, aleatório,
  repetir.
- Loop A-B, velocidade de reprodução, pular ±10 segundos.
- Volume com slider e mudo, voltando ao volume anterior ao desmutar.
- Crossfade ajustável de 0 a 12 segundos com pré-carregamento; gapless com
  crossfade desligado; fade ao pausar, retomar e pular trecho.
- Normalização de volume estilo ReplayGain (ganho analisado e guardado por
  música quando possível); volume guardado por estação e por fonte
  (rádio/YouTube).

### Equalizador
- 10 bandas (de Graves a Agudos; faixas exatas **a confirmar no app**),
  presets Normal, Graves, Voz, Rock, Pop, Jazz, Clássica, Carro (lista exata
  **a confirmar no app**), ajuste manual, liga/desliga, preferência salva.
- Graves, agudos, balanço esquerda/direita, modo mono, pré-amplificador com
  limitador.
- Perfis por saída: Alto-falante, Fone, Bluetooth, Carro, cada um com seu
  ajuste; troca rápida e automática quando a plataforma informa a saída.
- Vale para demo, arquivos, links e rádio quando a transmissão permite
  processamento. No YouTube: desativado com explicação curta e controles
  desligados, sem fingir que age.
- Na rádio com equalizador em Normal, o áudio toca direto (sem passar pelo
  caminho que o Android suspende com a tela apagada) — correção do problema de
  parar ~20 segundos. Com preset ativo e tela apagada, reconecta sem
  equalizador para não parar. Consequência: visualizador na rádio só com preset
  ativo e estação que permite análise.

### Temporizador e alarme
- Temporizador para desligar qualquer reprodução (demo, arquivo, link, rádio,
  catálogo): 15 minutos a 8 horas, tempos rápidos (15/30/45/60) e
  personalizado, parar no fim da faixa, parar no fim da fila, estender +10
  minutos, contagem no topo/mini/expandido, volume diminuindo nos últimos
  10 segundos antes de parar.
- Alarme para acordar com playlist ou estação, volume subindo aos poucos.
  Limitação declarada na tela: no Space, só funciona com o app aberto.

### Descoberta, histórico e estatísticas
- Mix de parecidas a partir de uma música (artista, gênero, histórico).
- Surpreenda-me.
- Histórico do que tocou, com data e fonte, tocar de novo ou limpar.
- Estatísticas: minutos ouvidos, músicas/artistas/estações mais tocados, dias
  seguidos, retrospectiva do mês e do ano (cobertura atual: últimos 500
  registros de histórico).
- Compartilhar playlist e estações favoritas por arquivo/texto, sem conta.
- Modo simples e modo carro (botões e letras enormes).

## 2. Pronto, parcial e limitações conhecidas

### Pronto e confirmado em teste (navegador de auditoria/servidor)
Player mini/expandido sincronizados, demos Web Audio, playlists fixas/próprias/
inteligentes, favoritos, busca por aba, fila profissional e várias filas,
aleatório/repetir, retomar posição, loop A-B/velocidade/±10s, crossfade entre
demos, normalização ligada/desligada, equalizador com perfis, temporizador
(inclusive desligamento em teste interno curto e +10 min), letras
sincronizadas, M3U, backup exportar→apagar→restaurar (sandbox), rádio com
diretório e seleção de local, nome da música na rádio quando a estação envia,
economia de dados, busca YouTube e colar link, catálogo Audius/Internet
Archive, modo carro, Surpreenda-me, estatísticas, configurações de tema/cor,
Testar reprodução com diagnóstico, erro honesto de rádio com código e opções
(Tentar novamente, Abrir fora do app, Favoritar mesmo assim).

### Parcial / depende do aparelho e da fonte
- Reprodução real de rádio, YouTube e catálogo dentro do app: streams e buscas
  foram confirmados entregando dados/áudio real fora do navegador bloqueado,
  mas ouvir dentro do app depende do aparelho do Warley (o navegador de
  auditoria bloqueia mídia externa).
- Arquivos do celular: importar/tocar/permanecer ao reabrir não foi exercido no
  navegador de teste (sem seletor de arquivos); caminho de reprodução é o
  mesmo das músicas por link, com URL local.
- Equalizador/visualizador em rádio/link: depende de a fonte permitir
  processamento (CORS); se não permitir, toca direto sem equalizar, com aviso.
- Metadados/capa de arquivos: lidos quando o formato permite; parser de
  MP4/AAC não existia na rodada registrada (**a confirmar no app atual**).
- Troca automática de perfil do equalizador depende de o navegador informar a
  saída de áudio.
- Abertura totalmente offline depende de o shell do Muse abrir o Space;
  biblioteca/playlists/favoritos/ajustes vêm de snapshot local quando abre.

### Limitações conhecidas (declaradas, não fingir)
- **Não é app Android instalável**: sem serviço nativo de mídia, notificação
  nativa, tela bloqueada e fone Bluetooth não são garantidos. Media Session da
  web está correta como reserva (sessão única, capa/título/artista ou estação/
  fonte, play/pause/stop/próxima/anterior/seek pelo mesmo controlador da tela,
  rádio troca de estação e sem barra falsa, anterior volta ao início após 3s,
  YouTube fora da sessão).
- **Problema relatado em 2026-12-26 e correção no Space**: ao bloquear a tela
  do celular, a música pausava. Causa encontrada no código: arquivo do
  celular, catálogo gratuito e link passavam sempre pelo Web Audio do
  equalizador/visualizador, mesmo com o equalizador desligado/plano (Normal),
  e o Android suspende o `AudioContext` com a tela bloqueada — o elemento
  continuava "tocando", mas sem som. Na rádio com preset ativo, a recuperação
  dependia de um vigia com `setInterval`, que o sistema congela com a tela
  apagada. Correção aplicada no Space: rádio, música local, catálogo e link
  tocam direto no elemento `<audio>` persistente (fora das telas, no corpo da
  página) sempre que o equalizador está plano/desligado ou a página está
  escondida; com preset/ajuste ativo e tela aberta o equalizador entra (se a
  fonte permitir CORS) e, ao bloquear a tela/abrir outro app
  (`visibilitychange`/`pagehide`), a fonte migra para o caminho direto no
  mesmo ponto (rádio reconecta no ao vivo) em vez de pausar, voltando o
  equalizador na próxima faixa/estação ou ao pausar e dar play com a tela
  aberta. Nenhum evento de visibilidade, blur, troca de aba ou desmontagem de
  tela pausa rádio/música local/catálogo; pausa só por ação do usuário, fim
  da faixa, erro real, temporizador, ou pausa do sistema (foco de áudio/fone
  desconectado), que sincroniza a tela e a Media Session sem retomar sozinha.
  Fades e crossfade não dependem mais só de `requestAnimationFrame` (que não
  roda com a tela bloqueada). Sem Wake Lock, sem áudio silencioso em loop, sem
  janela flutuante. Media Session da web: sessão única com título,
  artista/estação, álbum/fonte, capa real ou tile gerado, `playbackState`
  (conectando conta como tocando), posição/duração só em faixa com duração
  (rádio sem barra falsa) e comandos play/pause/stop/próxima/anterior/
  voltar/avançar/buscar posição pelo mesmo controlador da tela, atualizados a
  cada troca de faixa/estação. **Nenhum resultado em aparelho real é afirmado
  aqui**: se o aplicativo que contém o Space (shell do Muse/WebView) pausar
  ou matar a página em segundo plano, ou não expuser a Media Session à tela
  bloqueada/fone, a música ainda pode parar — é limite do ambiente, não
  promessa. Registrar o resultado do teste do Warley quando ele mandar. A
  demo instrumental é Web Audio puro por natureza e pode ser suspensa com a
  tela bloqueada; o YouTube segue no player oficial visível e pode pausar ao
  bloquear a tela, sem contorno.
- **Requisito principal da fase 1 do app Android nativo**: continuar tocando
  com a tela bloqueada, ao abrir outro app e pelos botões do fone Bluetooth,
  com Media3, `MediaSessionService` e serviço em primeiro plano do tipo
  `mediaPlayback`. **Teste de aceite da fase 1**: tocar rádio e música local,
  bloquear por 5 minutos, pausar e retomar pela tela bloqueada e pelo fone,
  trocar de faixa pelo fone e abrir outro app sem a música parar. Sem passar
  nesse teste em aparelho real, a fase 1 não está pronta. O YouTube continua
  fora desse requisito: player oficial visível, podendo pausar ao bloquear a
  tela.
- **Sem proxy de streaming** neste ambiente: transmissões tocam direto do
  endereço HTTPS público; estação que só permite ouvir no site oficial mostra
  erro com alternativa.
- **Cidade das estações brasileiras**: o diretório não tem campo de cidade
  confiável; a cidade só aparece quando a própria estação a cita no
  nome/etiquetas, e o restante fica em “Não informado”. **Tarefa futura
  registrada**: as estações brasileiras principais devem ter cidade e UF
  conferidas em fonte confiável, sem inventar cidade para estação que não
  informa.
- **Contagem no Mundo**: a quantidade por país no seletor vem do conjunto das
  estações mais ouvidas carregado (ex.: França 27 entre as 1.000 mais ouvidas),
  mas a lista filtrada por país pode alcançar estações fora desse conjunto e
  passar da contagem.
- **Voltar minutos na rádio ao vivo**: não implementado neste ambiente.
- **Alarme**: só com o app aberto no Space.
- **YouTube**: sem segundo plano, sem áudio separado, sem offline — por regra
  da fonte (seção 3).
- Estatísticas cobrem os últimos 500 registros de histórico.
- Leitura do nome da música na rádio: valida redirecionamentos e bloqueia IPs
  privados literais, mas não resolve DNS para barrar hostname público que
  aponte para endereço interno; resposta exposta é só o título. No app nativo,
  revisar esse ponto com resolução/validação completa.

## 3. Fontes de áudio e regras de cada uma

### Música local (arquivos do aparelho) e demos
- Formatos aceitos: MP3, AAC, OGG, Opus, FLAC, WAV (importação inicial era
  MP3/WAV e foi ampliada).
- Arquivos ficam guardados no próprio aparelho (armazenamento local/IndexedDB),
  sem enviar para a internet; remover do player não apaga o arquivo original.
- Título/artista tirados de metadados quando disponíveis, senão do nome do
  arquivo (ex.: “Artista - Faixa.wav”, removendo prefixo de faixa). Duplicados
  e formatos fora da lista são recusados com aviso. Importar dentro de uma
  playlist já coloca as músicas nela.
- 6 faixas demo instrumentais geradas com Web Audio API, sem arquivo externo.

### Música por link direto
- Link precisa ser direto de áudio (mp3/ogg etc.); erro amigável se não tocar.
- Mesmas regras de fila, favoritos, playlists, equalizador quando a fonte
  permite.

### Rádio online
- Diretório aberto Radio Browser; só transmissões públicas HTTPS, preferindo
  MP3/AAC, escondendo quebradas, deduplicando, usando `url_resolved` e, se
  falhar, a URL original quando HTTPS.
- “Tocando/AO VIVO” só quando o áudio realmente começa; tempo limite de
  12 segundos por URL, uma nova tentativa, erro exato com código e botões
  Tentar novamente / Abrir fora do app / Favoritar mesmo assim.
- Pausar para a transmissão; retomar reconecta no ao vivo (sem continuar
  atrasado). “Conectando…” enquanto carrega; “Reconectando…” se cair depois de
  começar. Sem barra de progresso nem duração. Volume/mudo valem.
- Nome da música tocando quando a transmissão informa (metadado ICY/HLS),
  atualizando a cada 30 segundos, no mini, expandido, linha da estação e tela
  de bloqueio (via Media Session); sem metadado, só nome da rádio, sem inventar.
- HLS (m3u8): suporte nativo do navegador ou biblioteca HLS quando necessário,
  sem quebrar MP3/AAC.
- Nunca baixar, gravar ou redistribuir conteúdo das rádios.

### Catálogo gratuito (só áudio)
- Audius: mais tocadas e gêneros. Internet Archive: acervo livre, licença
  Creative Commons quando houver.
- Toca no player normal, com equalizador, temporizador, fila, favoritos e
  playlists. Não é catálogo comercial.

### YouTube (do jeito certo)
- Player oficial incorporado e **visível**; nunca separar só o áudio, nunca
  esconder o player, nunca tocar em segundo plano, nunca baixar, nunca offline.
- Ao sair da tela do vídeo (ou bloquear), pausa. Regra explicada na interface
  em frase simples.
- Fila de vídeos separada, avançando para o próximo vídeo visível; botão Abrir
  no YouTube; erro de incorporação bloqueada com código, mensagem clara e
  Abrir no YouTube.
- Equalizador desativado nessa fonte, com explicação. Sem notificação falsa de
  segundo plano. Temporizador/volume/fila valem enquanto o vídeo está visível,
  conforme já implementado.

## 4. APIs e endereços usados

Confirmar termos atuais de cada serviço antes de publicar o app nativo; os
limites abaixo são os conhecidos/observados, não garantia contratual.

- **Radio Browser** (diretório aberto de estações)
  - Documentação: https://www.radio-browser.info/webservice
  - Base principal: https://de1.api.radio-browser.info/json
  - Espelhos: https://nl1.api.radio-browser.info/json e
    https://at1.api.radio-browser.info/json
  - Busca: `/stations/search` com `hidebroken=true`, `order=clickcount`,
    `reverse=true`, `limit=50`, `offset` para “Carregar mais”;
    `countrycode=BR` no Brasil; `state` para estado; `countrycode` para país
    no Mundo; `tag` para gênero e, quando ajuda, `language=portuguese`.
  - Uso observado: catálogo Brasil com 2.552 estações no teste (SP 325, cidade
    de São Paulo citada em 18, Campinas 27, sem estado 1.195); Mundo a partir
    das mais ouvidas. Respeitar boas práticas do serviço (identificação do app,
    cache, não martelar a API) — **confirmar termos atuais**.
- **Audius** (catálogo gratuito): busca/mais tocadas/gêneros e stream MP3
  confirmados entregando áudio real (HTTP 206 `audio/mpeg` no teste).
  Endereços exatos da API **a confirmar no código**; confirmar termos atuais e
  atribuição exigida.
- **Internet Archive** (acervo livre): busca e arquivos de áudio confirmados
  (faixas reais, deduplicadas, sem compilações de horas). Endereços exatos
  **a confirmar no código**; respeitar a licença de cada item.
- **YouTube**: busca dentro do app, resolução de link colado com título/autor
  reais via oEmbed (confirmado), player oficial incorporado (embed/IFrame).
  Sem chave pessoal do Warley no uso atual registrado. Regras: player visível,
  sem extrair áudio, sem segundo plano, sem download/offline; anúncios podem
  aparecer e alguns vídeos bloqueiam incorporação. **Confirmar termos atuais**
  do YouTube e, se um dia usar a API oficial de busca com chave, guardar a
  chave como secret (ver arquivo 00).
- **Estações SomaFM** pré-cadastradas: endereços no arquivo 01.
- **Nome da música na rádio**: leitura de metadado da própria transmissão
  (ICY/HLS) pelo servidor, com leitura limitada (registrado: até 512 KB/12 s,
  sem gravar nem repassar a transmissão; só o título é exposto).

## 5. Dados salvos hoje

- **No servidor do Space** (banco do próprio Space), tabelas conhecidas pelos
  relatórios de entrega: `lyrics`, `my_stations`, `play_history`,
  `playlist_tracks`, `playlists`, `prefs`, `saved_tracks`, `smart_playlists`,
  `station_favorites`, `track_favorites`, `track_gains`, `track_overrides`,
  `user_tracks`. Contagens variam com o uso; schema exato de colunas/chaves
  **a confirmar no código/backup**.
- **No aparelho**: arquivos de áudio importados do celular (armazenamento local
  do navegador, IndexedDB), sem envio para a internet; snapshot local para
  abertura offline (biblioteca, playlists, favoritos, ajustes).
- **Preferências salvas**: tema claro/escuro, cor dos botões, volume, aleatório,
  repetir, equalizador e perfis, crossfade, normalização, economia de dados,
  seleções de local da Rádio (Brasil e Mundo separadas), fila e posição para
  retomar, temporizador/alarme conforme implementado.
- **Backup exportado pelo app**: arquivo de backup completo (músicas,
  playlists, favoritos, estações, histórico e ajustes) gerado pela ação de
  exportação (`exportbackup`) e restaurado pela importação (`importbackup`);
  formato JSON conforme registrado na tarefa de migração. **Schema exato das
  chaves a confirmar a partir de um backup real** antes de escrever o
  importador do app nativo. Exportar também playlists em M3U e compartilhar
  playlist/estações por arquivo ou texto.
- **Hoje, no Space: sem conta real, sem anúncio, permissões mínimas.** Tela de
  privacidade explica o que fica salvo e tem botão para apagar todos os dados.
  A conta opcional futura está especificada na seção 9 — no Space, apenas
  protótipo visual de visitante/entrar/criar conta, sem guardar senha e sem
  fingir cadastro real.

## 6. Visual atual

- Preto intenso de fundo; cartões cinza bem escuro com borda discreta.
- Cor de destaque atual: azul-esverdeado/ciano (tom estilo Amazon Music),
  usado só no play, aba escolhida, filtro ativo e indicadores — mas a cor é
  configurável (8 opções) e há modo claro; não forçar troca do que o Warley
  salvou.
- Capas em tiles quadrados coloridos com iniciais ou ícone musical, sem
  depender de imagens externas; capa grande no expandido; cor do player
  combinando com a capa quando possível (regra pedida; intensidade exata
  **a confirmar no app**).
- Barra de tempo fina (trilho de 3px com área de toque confortável, registrada
  como 36px), visualizador pequeno (30% do tamanho original: mini ~7px,
  expandido ~24/29px).
- Aba Online: busca 52dp, seletor 40dp, chips 36dp, item recente 68dp, capa
  52dp, miniplayer 64dp com play 44dp, margens laterais 16dp, espaçamento 12dp
  entre blocos.
- Fontes de botões/cartões um pouco menores, título de item em destaque,
  informação secundária menor e apagada; sem texto cortado com fonte do celular
  ampliada; alvos de toque confortáveis e rótulos acessíveis. Fonte tipográfica
  exata **a confirmar no código** (presumir fonte do sistema até confirmar).

## 7. Testes já feitos e testes que faltam

### Já feitos (navegador de auditoria, servidor/sandbox e medições)
Demos tocando com progresso e mini/expandido sincronizados; busca e filtros;
playlists criar/adicionar/favoritar/renomear/excluir; playlist inteligente;
letras sincronizadas; fila remover/desfazer, várias filas sem perder posição;
aleatório/repetir/volume/mudo; crossfade entre demos; normalização
ligada/desligada (+6 dB → 2,00× ligada/1,00× desligada; −6 dB → 0,50×);
temporizador 15/30 min, +10 min, parar no fim da faixa e desligamento em teste
interno curto; equalizador presets/manual/perfil Fone e persistência após
recarregar; retomar posição após recarregar; backup exportar→apagar→restaurar
(sandbox); busca de rádios brasileiras com estações reais; seleção de local
(SP→São Paulo, trocar estado limpa cidade, França só francesas, Favoritas sem
seletor, busca+local+gênero); nome da música ao vivo no servidor (SomaFM e
JB FM retornaram título real; Mix/Jovem Pan/BandNews honestamente sem título);
streams SomaFM/Rádio Mix/Audius/Internet Archive entregando áudio real fora do
navegador bloqueado; busca YouTube com vídeos reais e link colado resolvido via
oEmbed; modo carro, modo simples, estatísticas/retrospectiva; reorganização
visual e medidas da aba Online; erro honesto de rádio bloqueada (código 4,
duas tentativas, sem marcar tocando); auditorias sem erros de console e sem
overflow mobile nas entregas registradas.

### Faltam em aparelho real (não afirmar sem testar)
Ouvir rádio/YouTube/catálogo dentro do app no celular do Warley; importar e
tocar arquivo real do celular e conferir permanência ao reabrir; rádio com tela
apagada por mais de 1 minuto após a correção dos ~20 segundos; tela bloqueada,
painel de mídia e notificação; gestos/botões do fone Bluetooth (1 toque
pausa/continua, 2 próxima, 3 anterior, botões físicos); desconectar Bluetooth
pausando; abrir outro app sem parar; temporizador desligando no prazo real;
alarme no horário real; crossfade ouvido entre faixas reais; equalizar arquivo
local e rádio real. O Warley vai testar fone e tela bloqueada no Space atual e
mandar o resultado — registrar esse resultado no projeto novo quando chegar.

## 8. Inventário de licenças (o que se sabe; confirmar no código)

- **Faixas demo**: instrumentais geradas no próprio app com Web Audio API, sem
  arquivo externo — conteúdo criado para o app; composições/gerador exatos
  **a confirmar no código** antes de redistribuir.
- **Capas**: tiles coloridos gerados com iniciais/ícone musical, sem imagens
  externas; capas de arquivos locais vêm dos metadados do próprio usuário;
  miniaturas do YouTube/catálogo pertencem às respectivas fontes.
- **Ícones**: origem exata (biblioteca/licença) **a confirmar no código**;
  antes de publicar, trocar por ícones com licença clara ou confirmar a
  licença atual.
- **Fontes tipográficas**: **a confirmar no código**; se for fonte do sistema,
  sem custo de licença no Android.
- **Rádio, YouTube, Audius, Internet Archive**: conteúdo de terceiros, não
  incluído no pacote, sujeito aos termos e licenças de cada fonte/item. O app
  só reproduz transmissões públicas e o player oficial do YouTube; não baixa,
  grava nem redistribui.
- **Bibliotecas de terceiros do Space** (frameworks, HLS etc.): lista e
  licenças **a confirmar no código/package.json** quando houver acesso.

## 9. Visitante e conta opcional (especificação registrada em 2026-12-26)

Conta é **opcional e nunca bloqueia o uso do app**. Nenhuma função básica pode
ser escondida para forçar cadastro.

### Fluxo de visitante

- Na primeira abertura: **Continuar como visitante** como botão principal,
  além de **Entrar** e **Criar conta**.
- Quem escolhe visitante tem a escolha lembrada e abre direto no app nas
  próximas vezes, sem pedir cadastro toda hora.
- No perfil do visitante: deixar claro que os dados estão salvos **só neste
  aparelho** e oferecer **Criar conta** e **Entrar**.
- Visitante pode ouvir rádio, música local, catálogo gratuito e YouTube,
  favoritar, criar playlists e mudar configurações — tudo que o app já faz.

### Conta real: só na versão Android nativa

- A conta de verdade é da **versão Android nativa**, com **Firebase
  Authentication** e **Cloud Firestore**, provisionados pelo **Google AI
  Studio**.
- Métodos: **Continuar com Google** e **email com senha**, com confirmação de
  email e recuperação de senha. **Sem login por SMS nesta fase.**
- No Space atual: apenas as telas e o fluxo visual de visitante, entrar e
  criar conta (**protótipo**). Não guardar senha no navegador, não criar
  cadastro local fingindo ser conta real e deixar claro no relatório o que é
  protótipo.

### O que sincroniza (e o que não sincroniza)

- Sincroniza: favoritos de rádio, catálogo e YouTube; playlists;
  configurações; tema; equalizador; e seleção de local das estações (estado e
  cidade no Brasil, país no Mundo).
- **Histórico só sincroniza se a pessoa ligar essa opção, desligada por
  padrão** (opt-in).
- **Nunca sincronizar localização precisa.**
- **Nunca enviar arquivos de música do aparelho para a nuvem.** Playlist com
  música local sincroniza só a referência e os metadados da faixa. Em outro
  aparelho, mostrar **“arquivo não está neste aparelho”** e permitir localizar
  ou importar o arquivo.

### Migração do visitante para a conta

- Ao criar conta ou entrar em conta existente neste aparelho, **perguntar** se
  quer enviar favoritos, playlists e configurações de visitante para a conta.
- Misturar **sem apagar**: favoritos repetidos viram um só (dedupe); playlists
  com conflito são **mantidas** (nenhuma é descartada silenciosamente);
  configurações valem as **alteradas por último** (last-write-wins);
  **exclusões também sincronizam** (tombstones/marcas de exclusão, para um item
  apagado num aparelho não ressuscitar a partir de outro).
- Preparar os dados locais desde já com **identificação estável (ID)**,
  **data de alteração (`updatedAt`)** e **marca de exclusão**, para a
  sincronização funcionar depois sem redesenhar o modelo.
- Mostrar **estado da sincronização** na interface; funcionar **sem internet**
  e enviar as alterações quando a conexão voltar.

### Saída e exclusão

- Ao sair da conta, oferecer **manter os dados neste aparelho** ou **apagar os
  dados locais**.
- No perfil com conta: **exportar backup**, **sair** e **excluir conta e dados
  da nuvem**, com confirmação clara do que será apagado.
- Requisitos de publicação ligados à conta: **política de privacidade**,
  **formulário de segurança de dados (Data Safety) da Play Store**, **email de
  suporte** e **página web para pedir exclusão da conta**.
- Segurança: regras do Firestore para cada usuário **só ler e alterar os
  próprios documentos**; **nenhuma chave secreta dentro do app** (configuração
  pública do Firebase não é segredo, mas credenciais administrativas e
  keystore ficam fora do app, em secrets do CI).

### Ordem no projeto

Conta entra **depois** da prova do player com tela bloqueada (fase 1) e
**depois** de biblioteca, favoritos e playlists locais estáveis, e **antes**
do lançamento público. **Não atrasar a fase 1 do player por causa da conta.**

### Testes de aceite (visitante/conta)

1. Entrar como visitante e usar sem cadastro.
2. Fechar e reabrir sem pedir login.
3. Criar favorito e playlist como visitante.
4. Criar conta e importar esses dados.
5. Entrar na mesma conta em outro aparelho ou emulador e ver favoritos e
   playlists.
6. Alterar sem internet e sincronizar depois que a conexão voltar.
7. Sair mantendo os dados locais; sair apagando os dados locais.
8. Excluir a conta e confirmar que os dados da nuvem somem.

### O que foi implementado no Space em 2026-12-26 (protótipo + preparação)

- **Real no Space**: tela de primeira abertura com **Continuar como
  visitante** como botão principal, além de Entrar e Criar conta; escolha de
  visitante lembrada neste aparelho (`meu-player-entry-choice` no
  localStorage), reabrindo direto sem pedir cadastro; perfil do visitante em
  Mais → Perfil, com contagens, estado de sincronização (online/offline e
  alterações preparadas), opção de sincronizar histórico desligada por
  padrão, acesso a backup/privacidade/apagar dados e botões Criar conta/
  Entrar. Visitante usa todas as funções básicas, sem nada escondido.
  Precisão sobre onde os dados ficam no Space: favoritos, playlists e
  ajustes ficam no banco do próprio Space; arquivos de música importados,
  escolha de visitante, seleção de local e preferências de migração ficam
  neste aparelho. Nada sincroniza com conta/nuvem no Space — a frase "só
  neste aparelho" vale literalmente para a versão Android local; no Space a
  interface diz "sem conta e sem sincronizar" e detalha onde cada dado fica.
- **Protótipo visual apenas**: telas Entrar, Criar conta e Recuperar senha
  (Continuar com Google, email/senha, confirmação de email e recuperação
  descritos), com campos desligados e aviso de que nenhuma senha é pedida ou
  guardada e nenhum cadastro é criado. A pergunta de migração
  visitante→conta aparece como preferência guardada neste aparelho
  (enviar para a conta / manter só neste aparelho) para quando a conta
  existir. Sair da conta e excluir conta/dados da nuvem são apenas
  explicados no perfil — não há conta no Space para sair ou excluir.
- **Preparação de dados para sincronizar**: tabela `sync_changes` (migração
  0006) registrando cada alteração sincronizável com identificação estável
  (entity + entity_key: `custom:<id>`, `smart:<id>`, `mine:<id>`, chaves de
  faixa/estação, `playlistKey|trackKey`, `settings`), data de alteração
  (`updated_at`), payload e marca de exclusão (`action="delete"`); a
  alteração mais recente da mesma entidade substitui a anterior não
  sincronizada, e `synced_at` fica nulo até a versão nativa enviar. Cobre
  favoritos de faixa/estação, playlists e participações (música local só
  como referência `local:<id>`, nunca o arquivo), faixas salvas de
  catálogo/YouTube, estações próprias, músicas por link, correções de
  metadados e configurações sincronizáveis (tema, cor, equalizador, modo,
  economia de dados, normalização, crossfade, volumes por estação e a opção
  de histórico). Seleção de estado/cidade/país é registrada no aparelho com
  data. Playlist/favoritos com música local ausente neste aparelho mostram
  "arquivo não está neste aparelho" com botão para localizar/importar.
  Estado visível no perfil: alterações preparadas aguardando, funcionando
  sem internet; no Space elas **não** sobem para nuvem nenhuma.
- **Só na versão Android nativa**: conta real (Firebase Authentication +
  Cloud Firestore via Google AI Studio, Google e email/senha com confirmação
  e recuperação, sem SMS), sincronização de verdade entre aparelhos, merge
  visitante→conta, envio ao reconectar, sair mantendo/apagando dados locais,
  excluir conta e dados da nuvem, regras do Firestore por usuário, política
  de privacidade, formulário Data Safety, email de suporte e página web de
  exclusão de conta. Ordem mantida: depois da fase 1 do player e da
  biblioteca local estável, antes do lançamento público, sem atrasar a
  fase 1.

## 10. Músicas salvas na nuvem (especificação registrada em 2026-12-26)

Princípio: reproduzir músicas salvas na nuvem **sem prometer o que cada
serviço não permite**. Nada de login falso, extrator de link ou contorno de
limites. No Space atual, apenas a tela **Nuvem** e o fluxo visual (sem login
falso de MEGA ou TeraBox); a reprodução de nuvem de verdade é da versão
Android nativa.

### Área Nuvem na Biblioteca

Na Biblioteca, área **Nuvem** com estas opções:

- **Importar músicas ou pasta** pelo seletor de arquivos do Android
  (Storage Access Framework).
- **Receber música compartilhada** de outro aplicativo (intent de
  compartilhamento) na versão nativa.
- **Adicionar link direto público** de arquivo de áudio.
- **Conectar nuvem** somente para serviços com integração oficial pronta.

### Regras por serviço

- **Google Drive**: começar pelo seletor do Android, com a pessoa escolhendo
  arquivos ou pasta. **Não** pedir acesso à conta inteira nesta fase.
- **OneDrive, Dropbox e pCloud**: integração oficial futura, com login do
  próprio serviço (OAuth oficial) e permissão **somente de leitura**.
- **Nextcloud e WebDAV**: endereço do servidor, usuário e **senha de
  aplicativo** (nunca a senha principal como padrão).
- **MEGA**: **não** tratar link compartilhado como MP3 direto. Antes de
  qualquer integração, usar **importar arquivo baixado** ou **receber pelo
  compartilhamento do app oficial**. Integração com SDK oficial é fase
  posterior separada, com estudo prévio de login, verificação em duas
  etapas, descriptografia, cache e limites de transferência.
- **TeraBox**: **não** conectar conta, **não** pedir senha, **não** usar
  cookie de navegador, **não** usar extrator de link e **não** tentar
  contornar limites do serviço. Mostrar apenas orientação para baixar pelo
  app oficial e importar o arquivo.
- **Link direto**: aceitar somente endereço público que aponte para o
  arquivo de áudio. Se abrir página de download, login, captcha ou arquivo
  protegido, mostrar erro claro e não tentar contornar.

### Funcionamento

- Música da nuvem entra na biblioteca e em playlists com **origem
  identificada** (serviço/importado/compartilhado/link direto).
- Tocar por **streaming baixando em partes**, com cache temporário,
  avançar e voltar na faixa (seek), continuar com tela bloqueada e pelos
  botões do fone (mesmo player nativo Media3 da fase 1).
- Botão separado **Baixar para ouvir sem internet**. Mostrar tamanho,
  espaço usado pelo cache e opção de **limpar cache**.
- Avisar antes de usar **dados móveis** para baixar arquivo grande,
  conforme configuração da pessoa.
- Ler título, artista, álbum e capa quando o arquivo tiver esses dados.
- Se o arquivo sumir da nuvem, a conta for desconectada ou a permissão
  acabar, marcar a faixa como **indisponível** sem apagar a playlist.
- **Visitante pode conectar nuvem neste aparelho.** A conta do Meu Player
  **não guarda senha nem token de nuvem**; token fica só no aparelho,
  protegido (armazenamento seguro do Android), com botão **Desconectar**.
- **Não** enviar músicas do usuário para servidor nosso e **não** copiar
  arquivo de nuvem para nossa conta.

### Ordem das fases (nuvem)

1. Importar pelo seletor, receber compartilhamento e link direto público —
   depois da biblioteca local estável, reaproveitando o player nativo.
2. Google Drive pelo seletor do Android (sem acesso à conta inteira).
3. Nextcloud/WebDAV e integrações oficiais somente leitura
   (OneDrive/Dropbox/pCloud), cada uma com login oficial do serviço.
4. MEGA via SDK oficial apenas como fase posterior separada, após o estudo
   de login/2FA/descriptografia/cache/limites. TeraBox nunca conecta:
   permanece baixar pelo app oficial e importar.
Nada disso atrasa a fase 1 do player com tela bloqueada.

### Testes de aceite (nuvem)

- Importar MP3 baixado do MEGA e importar MP3 baixado do TeraBox.
- Receber arquivo compartilhado de outro aplicativo.
- Tocar link direto público; link para página de download/login/captcha
  mostra erro claro.
- Avançar e voltar na faixa em streaming; bloquear a tela e continuar
  ouvindo, com comandos do fone.
- Baixar para ouvir sem internet; conferir tamanho, espaço de cache e
  limpar cache; aviso de dados móveis conforme configuração.
- Desconectar a nuvem e abrir playlist com faixa indisponível, sem a
  playlist ser apagada.

### Estado implementado no Space em 2026-12-26 (nuvem)

- Área **Nuvem** real como tela na Biblioteca (botão de nuvem ao lado do
  `+` em Músicas e no painel de adicionar): importar músicas e importar
  pasta pelo seletor de arquivos (reais, reaproveitando a importação local
  com metadados/capa), link direto público (real, reaproveitando o
  formulário existente, com validação de endereço e orientação de que
  página de download/login/captcha/arquivo protegido não toca) e lista de
  serviços com as regras de cada um.
- **Protótipo visual apenas**: receber compartilhamento, conectar
  OneDrive/Dropbox/pCloud, Nextcloud/WebDAV, streaming em partes com cache
  temporário, baixar para offline com tamanho/cache/limpar, faixa
  indisponível e Desconectar. Nenhum login de MEGA ou TeraBox, nenhuma
  senha pedida, nenhum extrator de link.
- Google Drive, MEGA e TeraBox apontam para o caminho honesto de hoje:
  baixar pelo aplicativo oficial (ou escolher pelo seletor, no Drive) e
  importar o arquivo. Preferência "avisar antes de baixar arquivo grande
  nos dados móveis" guardada neste aparelho, ligada por padrão.
- Só na versão Android: seletor oficial com pasta do Drive, receber
  compartilhamento, integrações oficiais somente leitura, WebDAV com senha
  de aplicativo, token só no aparelho protegido, streaming/cache/offline
  pelo player nativo e MEGA via SDK oficial em fase separada. TeraBox
  nunca conecta.

## 11. Player de vídeo (especificação registrada em 2026-12-26)

Player de vídeo de alta qualidade, sem quebrar música, rádio e YouTube que
já funcionam. Aba **Vídeos** com cinco fontes:

1. Arquivo de vídeo do celular.
2. Link direto MP4 ou WebM.
3. Streaming HLS `.m3u8`.
4. Streaming DASH `.mpd`.
5. Link do YouTube somente pelo player oficial incorporado.

### Versão web (Space)

- Elemento de vídeo do navegador para arquivo local e link direto.
- **Shaka Player** para HLS e DASH adaptativos, com a biblioteca carregada
  somente quando a pessoa abrir um vídeo desse tipo (sob demanda).
- HLS nativo do navegador como reserva quando for mais estável.
- Vídeo local nunca é enviado nem comprimido: toca o arquivo original.
- Formatos principais: MP4 com H.264 + AAC e WebM com VP9 + Opus. MOV e
  MKV devem ser tentados; se o codec não for compatível, mensagem clara
  em português e opção de abrir no player do aparelho quando possível.
- Link direto: validar HTTPS, detectar o tipo e tratar erro de CORS, erro
  de avanço (seek) no arquivo e codec incompatível com mensagens simples,
  sem código técnico na tela.

### Qualidade

- **Automática** como padrão; **Alta** preferindo a maior qualidade útil
  para o tamanho real do player e da tela; **Economia** limitando a
  qualidade nos dados móveis; **Manual** listando somente as qualidades
  reais oferecidas pela fonte.
- Durante a reprodução, mostrar resolução atual, bitrate, codec e fps
  quando a fonte informar.
- Nunca inventar selo 4K, HDR ou Full HD: só mostrar se a faixa atual
  realmente tiver isso.
- Preferência de qualidade separada para Wi-Fi e dados móveis quando o
  navegador informar o tipo de conexão; avisar ao escolher manualmente
  uma qualidade muito alta nos dados móveis.

### Controles

Play/pause; voltar e avançar 10 segundos; barra de tempo com parte já
carregada; tempo atual e duração; velocidade de 0,5x a 2x; tela cheia com
paisagem para vídeo horizontal e retrato para vídeo vertical quando o
navegador permitir; janela flutuante (picture-in-picture) quando navegador
e aparelho suportarem; bloquear controles; gestos para avançar, voltar,
volume e brilho sem conflitar com a rolagem da página (no navegador,
brilho é só ajuste visual do player, sem prometer mudar o brilho do
sistema); legenda externa VTT e SRT convertida localmente para VTT;
escolha de faixa de áudio e de legenda quando HLS/DASH oferecer; repetir,
próximo vídeo e fila de vídeos.

### Biblioteca de vídeos

Recentes, Favoritos e Continuar assistindo com posição salva; nome,
duração, resolução, tamanho e miniatura quando der para gerar localmente;
links salvos com nome editável. Não guardar cópia pesada do vídeo local sem
necessidade: somente dados leves, posição e favorito.

### Convivência com o áudio

Ao iniciar vídeo, pausar música, rádio e áudio do YouTube; ao iniciar
música ou rádio, pausar o vídeo. Nunca dois áudios ao mesmo tempo. Usar
Media Session quando disponível, com título, capa, play, pause, voltar e
avançar.

### YouTube e conteúdo permitido

YouTube somente pelo player oficial incorporado: não extrair endereço de
stream, não prometer forçar qualidade, tocar com tela bloqueada, baixar ou
remover anúncio; botão Abrir no YouTube; a qualidade fica dentro do player
oficial. Conteúdo somente próprio, público, autorizado ou link fornecido
pela pessoa. Nada de catálogo pirata, IPTV ilegal, Netflix, Prime Video ou
outro serviço fechado com DRM.

### Preparação para o Android nativo

Favoritos, posição, fila e preferência de qualidade em formato
reaproveitável na migração. Na versão nativa, o player de vídeo usa
**Media3 ExoPlayer**, com qualidade adaptativa, legendas, janela flutuante
e controles do sistema.

### Testes de aceite (vídeo)

1. Vídeo local MP4 1080p tocando na qualidade original.
2. Link direto MP4 com avanço e retorno na barra.
3. HLS com pelo menos três qualidades, trocando entre Automática, Alta,
   Economia e Manual.
4. DASH com legenda e faixa de áudio quando disponíveis.
5. YouTube no player oficial, sem botão falso de qualidade.
6. Tela cheia horizontal e vertical.
7. Janela flutuante quando suportada.
8. Continuar assistindo depois de fechar e reabrir.
9. Erro de link sem permissão e erro de codec incompatível com mensagem
   clara.
10. Confirmar que vídeo, música e rádio nunca tocam juntos.

## 12. Foto de perfil (especificação registrada em 2026-12-26)

Foto de perfil estilo Spotify, funcionando para visitante e para usuário
com conta, sem quebrar música, rádio, vídeo e YouTube.

### Interface

- Avatar redondo no topo da tela inicial; tocar abre a tela de perfil.
- Perfil com foto grande redonda, nome de exibição, situação Visitante ou
  Conta, favoritos, playlists e acesso às configurações.
- Botão **Editar perfil** com câmera ou lápis sobre a foto; permitir trocar
  foto, remover foto e alterar nome de exibição.
- Sem foto: iniciais do nome em círculo com cor agradável. Visitante sem
  nome: ícone de pessoa e nome **Visitante**.

### Escolha e recorte da foto

- Seletor de imagens do aparelho, sem pedir acesso total à galeria.
- Aceitar JPG, PNG e WebP; tentar HEIC quando o aparelho suportar.
  Recusar SVG e arquivo que não seja imagem de verdade.
- Limite de 10 MB para o arquivo original, com mensagem simples se passar.
- Tela de recorte quadrado com máscara redonda: arrastar, zoom por pinça e
  por controle deslizante, girar 90°, prévia do avatar pequeno e da foto
  grande, botões **Cancelar** e **Salvar foto** bem visíveis.

### Processamento

- Corrigir orientação de foto tirada com celular.
- Gerar imagem principal quadrada de 512×512 em WebP, ou JPG se WebP não
  funcionar, e miniatura de 128×128 para o avatar pequeno.
- Comprimir sem deixar a foto borrada; remover EXIF, localização e outros
  metadados; não guardar a foto original gigante.

### Visitante

- Nome, foto principal e miniatura salvos somente no aparelho. Na versão
  web, IndexedDB guardando a imagem como Blob; nunca foto grande em base64
  no localStorage.
- Deve continuar salva depois de fechar e reabrir. Se o ambiente não
  permitir armazenamento persistente, avisar claramente em vez de fingir
  que salvou.
- Aviso discreto no perfil: “Perfil salvo neste aparelho. Crie uma conta
  para sincronizar.”

### Conta e nuvem

- Com login e armazenamento existentes, enviar a foto processada para a
  conta e sincronizar nome e avatar entre aparelhos. Sem backend ainda,
  deixar camada de perfil separada, pronta para ligar depois sem refazer a
  tela.
- No banco, guardar somente endereço da foto, miniatura e data da última
  alteração (`updatedAt`); usar versão na URL ou a data para não mostrar
  foto antiga presa no cache.
- Somente o dono troca ou apaga a própria foto. Remover a foto da conta
  apaga também o arquivo da nuvem, não só esconde da tela; excluir a conta
  apaga foto e miniatura da nuvem.
- Foto privada por padrão; só aparece para outras pessoas se a pessoa
  ativar perfil público ou publicar conteúdo com avatar (playlist,
  comentário etc.).

### Migração de visitante para conta e login com Google

- Ao criar conta ou entrar, perguntar se quer levar nome, foto, favoritos e
  playlists locais para a conta; se aceitar, enviar a foto já processada e
  manter tudo igual na tela; se recusar, não apagar dados locais sem
  confirmação.
- Login com Google, se implantado: usar a foto da conta Google somente com
  permissão da pessoa, permitir trocar depois por foto do aparelho e nunca
  substituir foto escolhida manualmente sem avisar.

### Android nativo futuro

- Seletor de fotos do sistema Android (Photo Picker), sem permissão para
  ler toda a galeria; câmera somente se a pessoa tocar em **Tirar foto**.
- Reaproveitar a mesma tela de recorte, nome, avatar e sincronização.

### Testes de aceite (foto de perfil)

1. Visitante colocando foto e reabrindo o app.
2. Foto grande sendo reduzida e carregando rápido.
3. Foto tirada deitada sendo corrigida.
4. Recorte com zoom e arrasto.
5. Trocar foto.
6. Remover foto e voltar para iniciais.
7. Nome de exibição aparecendo no perfil e no topo.
8. Visitante criando conta e levando a foto local.
9. Conta abrindo em outro navegador ou aparelho com a mesma foto, quando a
   nuvem estiver ligada.
10. Confirmar que a foto não pede acesso total à galeria.

## 13. Compartilhamento do que está tocando (especificação registrada em 2026-12-26)

Compartilhar sem quebrar música local, rádio, vídeo, YouTube, perfil e
playlists, e sem vazar dado privado.

### Onde fica o botão

- Botão **Compartilhar** na tela Tocando agora; opção Compartilhar no menu
  de três pontos do miniplayer; e opção Compartilhar em cada música,
  estação de rádio, vídeo e playlist.
- Ícone simples de compartilhar, com texto acessível para leitor de tela.

### Folha de compartilhamento do app

Ao tocar em Compartilhar, abrir folha inferior do app com prévia e opções:
compartilhar cartão com capa; compartilhar texto e link; copiar texto e
link; salvar imagem do cartão; alternar o formato do cartão entre
**Quadrado** e **Stories**; e **Mostrar meu perfil**, desligado por
padrão — se ligado, inclui foto e nome de exibição no cartão.

### Cartão de compartilhamento

- Imagem quadrada **1080×1080** (WhatsApp, Facebook, feed) e vertical
  **1080×1920** (Stories/Status).
- Capa da música, fundo desfocado a partir da capa, título, artista, álbum
  ou estação, nome e logo do Meu Player.
- Sem capa: fundo bonito com iniciais da música ou do artista.
- Título e artista muito longos são cortados sem quebrar o desenho.
- Link curto ou QR Code somente quando existir página pública válida.
- Se a capa externa bloquear o desenho por CORS, usar capa reserva e não
  travar o compartilhamento.

### Texto compartilhado (sem localização, e-mail, telefone ou dados da conta)

- Música: `Estou ouvindo “Título”, de Artista, no Meu Player.`
- Rádio: `Estou ouvindo Nome da estação no Meu Player.` Se houver música
  atual nos metadados confiáveis, incluir título e artista.
- YouTube: título, canal e link oficial, com tempo atual quando fizer
  sentido.
- Playlist: nome da playlist, quantidade de músicas e link público se
  existir.

### Compartilhamento na versão web

- Usar `navigator.share` quando disponível, sempre a partir do toque da
  pessoa; para imagem, testar `navigator.canShare` com o arquivo antes.
- Cascata de reserva: imagem + texto + link juntos quando o navegador
  aceitar; se falhar, somente imagem; se arquivo não for suportado, texto e
  link; se nada disso existir, mostrar **Copiar texto** e **Salvar imagem**.
- Cancelar fecha sem mostrar erro.
- Nada de fileira fixa de ícones fingindo que todos os apps estão
  instalados: a escolha principal é a folha de compartilhamento do sistema.
- Atalho direto de WhatsApp, se existir, usa link de texto pronto e deixa
  claro que é só texto. Atalho direto de Facebook, se existir, compartilha
  o link público, sem prometer texto pronto na publicação.

### Regras por origem

- **Música local:** cartão e texto; não enviar o arquivo MP3 por padrão e
  não inventar link público.
- **Rádio:** estação e música atual somente se os metadados forem
  confiáveis.
- **YouTube:** somente link oficial; não baixar, não extrair áudio, não
  compartilhar arquivo.
- **Nuvem privada:** nunca compartilhar link com senha, token ou endereço
  privado; link público ou temporário só se a pessoa autorizar.
- **Catálogo online futuro:** link direto para música, álbum, artista,
  rádio ou playlist.

### Página pública de compartilhamento (quando houver domínio e backend)

- Endereço público curto para música, rádio, vídeo e playlist
  compartilhável, com título, descrição, imagem de prévia e dados Open
  Graph para WhatsApp, Facebook e outras redes mostrarem capa e nome.
- Com o app instalado, o link abre o item dentro do app (deep link, futuro
  Android nativo). Sem o app, página simples com capa, título, artista e
  botões Ouvir / Abrir no app / Baixar app, conforme o conteúdo permitir.
- Música local compartilhada não toca na página pública, salvo se houver
  direito e autorização para isso.

### Android nativo futuro

- Folha de compartilhamento do Android com imagem e texto; cartão em
  arquivo temporário seguro, compartilhado com permissão temporária de
  leitura.
- **Compartilhar nos Stories** do Instagram e do Facebook somente se os
  apps estiverem instalados e pelo caminho oficial de Stories; se falhar,
  voltar para a folha normal.
- Não pedir permissão de galeria só para compartilhar o cartão gerado.

### Testes de aceite (compartilhamento)

1. Compartilhar música local com capa para o WhatsApp.
2. Compartilhar cartão vertical para Status ou Stories quando o app de
   destino oferecer essa escolha.
3. Compartilhar para o Instagram e confirmar se ele oferece Direct, Feed
   ou Stories.
4. Compartilhar link para o Facebook e conferir a prévia com capa e título.
5. Compartilhar rádio com e sem nome da música atual.
6. Compartilhar YouTube com link oficial e tempo atual.
7. Compartilhar música sem capa.
8. Compartilhar título e artista muito longos.
9. Copiar texto quando o compartilhamento direto não estiver disponível.
10. Salvar imagem do cartão.
11. Confirmar que música privada da nuvem não vaza link com token.
12. Confirmar que cancelar o compartilhamento não mostra erro.

## 14. Catálogo de rádios ampliado (implementado no Space em 2026-12-26)

- Fonte principal Radio Browser, sem lista fixa pequena: descoberta de
  espelhos por `/json/servers` (all.api) com reserva para espelhos
  conhecidos, `User-Agent: MeuPlayer/1.0`, `hidebroken=true`, ordenação
  padrão `order=clickcount&reverse=true`, alternativa `order=name`,
  paginação `limit=50` + `offset` com rolagem contínua e botão Carregar
  mais, contagem de carregadas e total do catálogo quando a API informa
  (listas de países/estados). Busca e filtros consultam o servidor;
  consulta antiga é descartada por sequência quando a pessoa digita ou
  troca filtro.
- Brasil com `countrycode=BR`, Todas + estados da lista `/states`
  filtrada pelo Brasil com quantidade (27 UFs; SP 348, MG 176, total BR
  2.817 no teste); Mundo com países da lista `/countries` com quantidade
  (231 países; Portugal 545). Cidade não é inventada: campo de busca
  procura nome e etiquetas no servidor (nome OU etiqueta), cidade do
  seletor é a citada no nome/etiquetas dentro do estado, e a interface
  diz isso. Estado é o filtro confiável (`state=<nome>` no servidor).
- Filtros combináveis: país, estado, idioma, gênero, qualidade mínima
  (`bitrateMin`) e ordenação Mais ouvidas/Nome, além da economia de
  dados existente.
- Qualidade da lista: deduplicação por `stationuuid` e endereço resolvido
  normalizado; variantes da mesma rádio (nome + origem) agrupadas com
  opções de qualidade no menu da estação; `url_resolved` preferida, com
  original como reserva; nome, estado/país, gênero, codec e bitrate na
  linha; favicon com reserva; HTTPS preferido e HTTP marcado "pode não
  tocar no navegador" (na nativa, HTTP sem enviar senha/dado pessoal);
  MP3, AAC, AAC+, OGG e HLS aceitos. Erro com Tentar de novo, Próxima
  rádio e Ocultar esta estação neste aparelho (ocultas gerenciáveis em
  Filtros). Ao tocar estação do diretório, contador de clique da API
  (`/url/<stationuuid>`) sem bloquear a reprodução.
- Favoritas/recentes pelo `stationuuid` com nome e endereço guardados;
  adicionar manualmente por endereço direto, M3U/PLS (resolvido no
  servidor para o endereço direto) ou HLS; cache de países/estados e da
  última busca neste aparelho para abrir rápido e mostrar algo offline.
  Sem raspagem de TuneIn/radio.net ou catálogo fechado.
- Testes via servidor/API em 2026-12-26: Brasil página 1 com 50 e página
  2 com mais 50 (hasMore); MG + "Belo Horizonte" 10 estações pelo nome;
  Portugal + português 50 na primeira página (545 no catálogo); gêneros
  sertanejo/gospel/news/rock com 50 cada na primeira página; ordenação
  por nome funcionando; HLS e HTTP presentes e marcados na lista. Tocar
  de verdade, favoritar/reabrir e estação quebrada dependem do aparelho
  (mídia externa bloqueada no navegador de teste).

## 15. Estado implementado: vídeo, foto de perfil e compartilhamento (2026-12-26)

- **Vídeos (real no Space)**: aba Vídeos com arquivo do celular (original,
  sem enviar/comprimir), link direto MP4/WebM, HLS e DASH com Shaka
  Player carregado sob demanda e HLS nativo como reserva, YouTube só pelo
  player oficial incorporado com Abrir no YouTube e sem botão falso de
  qualidade. Qualidade Automática/Alta/Economia/Manual (só qualidades
  reais da fonte), resolução/bitrate/codec/fps quando informados, sem
  selo inventado, preferência separada Wi-Fi/dados móveis e aviso de
  qualidade alta nos dados móveis. Controles: play/pause, ±10 s, barra
  com parte carregada, tempos, velocidade 0,5–2x, tela cheia com
  orientação quando o navegador permite, janela flutuante quando
  suportada, bloquear controles, gestos (dois toques ±10 s, arrastar
  volume e brilho visual do player), legenda externa VTT/SRT convertida
  localmente, faixa de áudio/legenda do HLS/DASH, repetir, próximo e
  fila. Biblioteca com recentes, favoritos, continuar assistindo
  (posição salva), nome editável, duração/resolução/tamanho e miniatura
  local quando possível; arquivo local só como referência leve. Vídeo,
  música e rádio nunca tocam juntos; Media Session do vídeo quando
  disponível. Erros de CORS/codec/avanço em português simples. Na nativa:
  Media3 ExoPlayer com adaptativo, legendas, PiP e controles do sistema;
  favoritos/posição/fila/qualidade já em formato reaproveitável
  (tabela `videos` + preferências + registro de sincronização).
- **Foto de perfil (real e local no Space)**: avatar redondo no topo da
  tela inicial abrindo o perfil; foto grande, nome de exibição, situação
  Visitante, favoritos/playlists/configurações; Editar perfil com
  câmera/lápis, trocar/remover foto e alterar nome; sem foto, iniciais
  ou ícone de pessoa + Visitante. Seletor de imagens sem acesso total à
  galeria; JPG/PNG/WebP, HEIC tentado quando o aparelho suporta, SVG e
  não-imagem recusados, original até 10 MB com mensagem simples.
  Recorte quadrado com máscara redonda, arrastar, zoom por pinça e
  controle, girar 90°, prévias de avatar e perfil, Cancelar/Salvar.
  Orientação corrigida, 512×512 WebP (JPG reserva) + miniatura 128×128,
  EXIF/localização removidos, original gigante não guardado. Visitante:
  nome e fotos só neste aparelho em IndexedDB como Blob, com aviso
  discreto e erro honesto se o ambiente não persistir. Conta/nuvem:
  camada de perfil separada (`profileStore`) pronta para ligar depois —
  no banco só endereço, miniatura e data de alteração, versão para não
  mostrar foto antiga, só o dono troca/apaga, remover/excluir apaga o
  arquivo da nuvem, foto privada por padrão. Migração pergunta se leva
  nome/foto/favoritos/playlists; Google só com permissão e sem substituir
  foto manual sem avisar. **Sincronização de conta não está ligada no
  Space** (conta é protótipo visual sem backend).
- **Compartilhamento (real no Space)**: botão no Tocando agora, opção no
  menu de três pontos do mini player e em cada música, estação, vídeo e
  playlist. Folha inferior com prévia, cartão com capa, texto e link,
  copiar, salvar imagem, formato Quadrado/Stories e Mostrar meu perfil
  desligado por padrão. Cartão 1080×1080 e 1080×1920 gerado no aparelho
  com capa, fundo desfocado, título/artista/álbum ou estação e Meu
  Player; sem capa, iniciais; títulos longos cortados sem quebrar; link
  só quando há página pública válida (sem QR inventado); capa externa
  bloqueada por CORS cai para a reserva. Texto por origem (música,
  rádio com música atual só com metadado confiável, YouTube com link
  oficial e tempo, playlist com quantidade), sem localização/email/
  telefone/conta. Web: `navigator.share` do toque, `canShare` com
  arquivo, imagem+texto+link, depois só imagem, depois texto/link, senão
  copiar/salvar; cancelar sem erro; sem fileira fixa de apps; WhatsApp
  só texto e Facebook só link público, rotulados. Música local sem
  enviar MP3 nem inventar link; nuvem privada sem vazar token. Página
  pública com Open Graph e deep link é da fase com domínio/backend;
  Android nativo usa a folha do sistema com arquivo temporário seguro e
  Stories oficial só com app instalado. Compartilhar para WhatsApp/
  Instagram/Facebook de verdade depende dos apps do aparelho.

## 16. Localização, navegação e Modo carro (especificação registrada em 2026-12-26)

Objetivo: rádios perto da pessoa e da cidade escolhida, botão **Como
chegar** abrindo Google Maps ou Waze, Modo carro simples e seguro, e
estrutura preparada para eventos perto de mim, Android Auto e futura
parceria com o Waze — sem prometer o que a versão web não faz e sem
quebrar música local, rádio, vídeo, YouTube, perfil, conta, visitante e
compartilhamento.

### Localização com privacidade

- Nunca pedir localização ao abrir o app. Só pedir quando a pessoa tocar
  em **Perto de mim**, **Rádios da minha cidade** ou **Eventos perto de
  mim**.
- Antes do pedido do navegador/sistema, mostrar explicação curta: "Usamos
  sua cidade aproximada para mostrar rádios e eventos perto de você. Você
  também pode escolher a cidade manualmente."
- Oferecer três caminhos: **Usar minha localização**, **Escolher cidade
  manualmente** e **Agora não**. Se negar, não insistir e abrir a escolha
  manual.
- Guardar somente cidade, estado e país quando possível — nunca endereço
  exato. Se vier coordenada, usar só para descobrir a cidade aproximada e
  ordenar rádios próximas; não salvar trilha de localização e não rastrear
  em segundo plano.
- Não mostrar localização no perfil público, no cartão de compartilhamento
  nem para outros usuários.
- Em Configurações: **Cidade atual**, **Alterar cidade** e **Apagar
  localização salva**.
- Se o ambiente web bloquear geolocalização, avisar com mensagem simples e
  manter a escolha manual funcionando.

### Escolha manual

- Brasil: selecionar Estado e depois Cidade. Mundo: países que
  correspondem às estações e eventos disponíveis. Permitir buscar cidade
  pelo nome.
- Salvar a escolha para visitante neste aparelho e para conta na nuvem, se
  a conta já existir.
- Deixar claro quando a cidade foi escolhida manualmente e quando veio da
  localização aproximada.

### Rádios perto de mim

- Seções **Rádios da minha cidade** e **Perto de mim** na aba Rádio,
  usando cidade, estado, país e coordenadas da estação quando a fonte
  fornecer.
- Ordenar primeiro rádios da mesma cidade, depois do mesmo estado, depois
  do país. Mostrar selo **Local**, nome da cidade e estado da estação.
- Se não houver rádio da cidade, mostrar rádios do estado e avisar, sem
  deixar a tela vazia. Não inventar cidade da estação quando a fonte não
  informar.

### Lugares e eventos

- Estrutura de lugar: nome, endereço, cidade, estado, país, latitude,
  longitude e identificador do lugar quando existir.
- Tela **Eventos perto de mim** somente se houver fonte real de eventos;
  sem fonte, deixar a estrutura pronta e não inventar shows.
- Cada evento/lugar mostra data, local, endereço resumido e botão **Como
  chegar**; permitir salvar evento nos favoritos.
- Não vender ingresso dentro do app sem parceiro e regra clara; por
  enquanto, link oficial externo quando existir.

### Botão Como chegar

- Ao tocar, abrir folha inferior com **Google Maps**, **Waze**, **Copiar
  endereço** e **Compartilhar local**.
- Google Maps: Maps URLs oficial com `api=1`, destino codificado e
  navegação quando fizer sentido; preferir coordenadas ou identificador do
  lugar, porque endereço escrito pode cair em lugar parecido.
- Waze: link universal `https://waze.com/ul` com busca ou coordenadas e
  `navigate=yes` ao tocar em Como chegar, incluindo
  `utm_source=meuplayer`. Não usar somente `waze://` (sem o Waze instalado
  pode não acontecer nada); link universal com reserva web.
- Sem endereço nem coordenada: esconder Como chegar ou mostrar endereço
  indisponível.
- Ao abrir navegação, não parar a música por decisão do app; se a versão
  web pausar ao trocar de app, registrar no teste em vez de esconder.

### Modo carro

- Botão **Modo carro** na tela Tocando agora e no menu principal. Tela com
  capa grande, título, artista ou estação e botões grandes de voltar, play
  e pausa, avançar e favoritar.
- Atalhos grandes: **Abrir Waze**, **Abrir Google Maps**, **Rádios
  locais**, **Favoritos** e **Recentes**. Destino rápido somente com
  lugares salvos pela pessoa (Casa, Trabalho ou outro), sempre privados,
  nunca públicos.
- Bloquear vídeo, comentários, digitação longa e telas poluídas. Busca por
  voz somente se aparelho e navegador suportarem, com botão grande e
  confirmação simples.
- Alto contraste, texto grande, poucos elementos. Manter tela acesa somente
  com opção ligada pela pessoa e aviso de bateria, se o navegador
  suportar. Botão **Sair do Modo carro** bem visível.
- Aviso curto: "Configure antes de dirigir. Não use o celular dirigindo."

### Android nativo futuro

- Reprodução em segundo plano com serviço em primeiro plano e
  MediaSession, para a música continuar ao abrir Waze ou Google Maps.
- Foco de áudio correto: baixar o volume da música quando a navegação
  falar e voltar depois (ducking), sem pausar sem necessidade.
- Android Auto com `MediaLibraryService` e MediaSession; biblioteca simples
  de favoritos, recentes, rádios locais e playlists.
- Permissão de localização aproximada em primeiro plano; nada de
  localização em segundo plano para este recurso.
- Como chegar com links oficiais e, quando fizer sentido, seletor de apps
  de mapas do Android.
- Waze Audio Kit somente depois de app publicado, usuários reais e
  inscrição como parceiro; nada de gambiarra para aparecer dentro do Waze.
- Controles dentro do Google Maps não devem ser prometidos: dependem da
  lista e das configurações do Google Maps.

### Testes de aceite (localização, navegação e Modo carro)

1. Abrir o app sem pedir localização.
2. Tocar em Perto de mim e ver a explicação antes da permissão.
3. Permitir localização e ver a cidade aproximada.
4. Negar localização e escolher a cidade manualmente.
5. Brasil com estado e cidade; Mundo com países das estações.
6. Rádios da cidade aparecendo primeiro, com selo Local.
7. Apagar localização salva.
8. Abrir Como chegar no Google Maps com rota para um lugar de teste.
9. Abrir Como chegar no Waze com navegação para o mesmo lugar.
10. Testar sem Waze instalado ou simulando a reserva web.
11. Entrar no Modo carro e usar play, pausa, avançar, voltar e favoritar
    com botões grandes.
12. Abrir Waze ou Google Maps pelo Modo carro e relatar se a música
    continuou ou pausou na versão web.
13. Confirmar que a localização não aparece no perfil nem no cartão de
    compartilhamento.

## 16. Localização e navegação (implementado no Space em 2026-12-26)

- Privacidade: localização nunca é pedida ao abrir; só ao tocar em Perto
  de mim, Rádios da minha cidade ou Eventos, com explicação antes da
  permissão e três caminhos (usar localização, escolher manualmente,
  agora não). Negar não insiste e abre a escolha manual. Guarda só
  cidade/estado/país (manual ou aproximada, rotulada); coordenada só na
  sessão para descobrir a cidade, sem trilha, sem segundo plano, sem
  aparecer em perfil/compartilhamento. Configurações com Cidade atual,
  Alterar cidade, Apagar localização salva e lugares privados
  Casa/Trabalho. Geolocalização bloqueada avisa simples e mantém manual.
- Manual: Brasil estado→cidade e Mundo países das estações, com busca;
  visitante salva neste aparelho (conta sincroniza quando existir).
- Rádios perto de mim: seção Rádios da minha cidade na aba Rádio,
  ordenando mesma cidade (só citada pela fonte, selo Local), estado e
  país; sem rádio da cidade, mostra estado/país sem tela vazia; cidade
  da estação nunca inventada.
- Lugares/eventos: estrutura de lugar (nome, endereço, cidade, estado,
  país, lat/lng, placeId) e tela Eventos perto de mim honesta sem fonte
  real (nenhum show inventado), com favoritos locais e Como chegar
  prontos; sem venda de ingresso, só link oficial externo futuro.
- Como chegar: folha com Google Maps (Maps URLs api=1, destino
  codificado, place_id/coordenadas preferidos), Waze universal
  `https://waze.com/ul` com `navigate=yes&utm_source=meuplayer` (nunca só
  `waze://`), copiar endereço e compartilhar local; sem endereço/
  coordenada, endereço indisponível. Abrir navegação não para a música
  por decisão do app; pausa ao trocar de app na web é limite registrado.
- Modo carro: botão no Tocando agora e no menu Mais; capa/título/botões
  grandes, atalhos Waze/Google Maps/Rádios locais/Favoritos, destino
  rápido Casa/Trabalho privados, sem vídeo/digitação, voz quando o
  navegador suporta com confirmação, alto contraste, tela acesa só com
  opção ligada e aviso de bateria, Sair visível e aviso "Configure antes
  de dirigir. Não use o celular dirigindo."
- Android nativo futuro: serviço em primeiro plano + MediaSession ao
  abrir Waze/Maps, foco de áudio com ducking para voz da navegação,
  Android Auto com MediaLibraryService (favoritos/recentes/rádios
  locais/playlists), localização aproximada só em primeiro plano, links
  oficiais/seletor de mapas, Waze Audio Kit só após publicação e
  parceria, sem prometer controles dentro do Google Maps.

## 17. Capas de álbum e cor dinâmica da capa (especificação registrada em 2026-12-26)

Objetivo: capa correta para música local e online, buscar capa faltando ou
errada, trocar manualmente, salvar a capa como imagem quando a origem
permitir e deixar o player na cor de cada capa com texto sempre legível —
sem quebrar música local, rádio, vídeo, YouTube, nuvem, perfil, conta,
visitante, compartilhamento e Modo carro.

### Menu da música

- Menu de três pontos com: **Buscar capa**, **Trocar capa**, **Salvar capa**,
  **Remover capa** e **Restaurar capa original**.
- Em Tocando agora, tocar e segurar a capa abre as mesmas opções.
- Mostrar a origem da capa atual: Do arquivo, Buscada online, Escolhida por
  você, Logo da rádio, Miniatura do vídeo ou Sem capa.
- Erro honesto: se não achar, dizer "Não encontramos capa para esta música"
  e oferecer escolher imagem do aparelho.

### Capa de música local

- Ler capa embutida quando existir: MP3, FLAC, M4A, AAC, OGG, Opus e WAV
  quando o formato tiver imagem.
- Sem capa embutida: reserva bonita com iniciais do artista ou da música.
- Busca usa título, artista, álbum, ano e duração quando existirem,
  limpando sujeira comum do nome do arquivo (número da faixa, qualidade,
  site de download, colchetes) **sem apagar** remix, ao vivo ou versão
  quando fizerem parte do título.
- Grade de capas encontradas com álbum, artista, ano e tamanho da imagem;
  a pessoa escolhe. Não aplicar automaticamente havendo dúvida; se a
  correspondência for muito forte, sugerir "Esta parece ser a capa certa",
  ainda deixando trocar.
- Capa escolhida salva na biblioteca do app, ligada à música e ao álbum;
  aplicar às outras músicas do mesmo álbum somente com confirmação.
- Na web, **não alterar o arquivo original**; a capa fica dentro do app.
  No Android nativo futuro, "Gravar capa dentro do arquivo" somente com
  permissão, cópia de segurança e teste de integridade (MP3: imagem nas
  tags; FLAC/M4A: campos próprios de imagem).

### Buscar capas faltando (Biblioteca)

- Opção **Buscar capas faltando** mostrando quantas músicas estão sem capa
  antes de começar; busca em fila sem travar o player.
- Respeitar limite da fonte, com pausa entre pedidos e nova tentativa com
  espera em erro temporário.
- Resultado separado em: **Aplicadas com certeza**, **Precisam de revisão**
  e **Não encontradas**. Permitir pausar, cancelar e continuar depois.
- Não buscar de novo capa já escolhida manualmente; cache de consulta para
  não repetir a mesma busca gastando internet.

### Fontes de capa

- Primeiro capa embutida e capa já escolhida pela pessoa.
- Busca online: **MusicBrainz** para identificar o álbum e **Cover Art
  Archive** para capa da frente e miniaturas, guardando o identificador do
  álbum para não confundir edição.
- Não raspar capa de Spotify, Deezer, YouTube nem sites de busca de imagem;
  não usar capa de loja/catálogo fora dos termos do fornecedor. Catálogo
  online futuro: capa do fornecedor para exibir e salvar imagem só se os
  termos permitirem. Mostrar crédito/origem quando a fonte exigir.

### Música online, rádio, vídeo e nuvem

- Catálogo online usa capa do fornecedor.
- Rádio usa logo da estação; se informar título/artista da música atual,
  oferecer **Buscar capa da música atual** sem trocar o logo automaticamente.
- YouTube usa miniatura do vídeo; **Buscar capa do álbum** é opção separada.
- Vídeo local usa quadro do vídeo ou imagem escolhida, sem fingir capa de
  álbum. Nuvem pessoal segue a regra da música local.

### Salvar capa no aparelho

- Baixar em JPG ou PNG conforme a origem, com nome `Artista - Álbum.jpg`
  (sem álbum: `Artista - Música.jpg`) e tamanho 500, 1000 ou original
  quando existir.
- Web: pasta de downloads do navegador, avisando onde foi salvo quando
  possível. Android nativo: Imagens/Pictures, pasta Meu Player, pelo
  caminho oficial de mídia do Android.
- CORS ou termos bloqueando download: aviso simples, mantendo a capa
  exibindo no app. Sem marca d'água do app (cartão de compartilhar é outra
  função).

### Cor dinâmica da capa

- Configurações → Aparência → **Cor da capa**: Desligado, **Só no player**
  (padrão inicial) ou App inteiro.
- Paleta extraída de versão pequena da imagem, sem travar a troca de
  música: cor principal, cor escura de fundo e cor de destaque para botões
  e barra de progresso.
- Tocando agora com degradê da cor da capa para fundo escuro/claro conforme
  o tema; mini player só com um toque da cor; progresso, play, favorito
  ativo e item tocando agora na cor de destaque; letras, fila e detalhes
  acompanham o fundo. App inteiro muda fundo/destaques com suavidade sem
  pintar cada linha de cor forte, mantendo listas legíveis.
- Transição suave ao trocar de música, respeitando reduzir movimento;
  paleta em cache por capa.
- Capa branca, preta, cinza ou muito clara: ajustar para fundo elegante e
  texto legível, com contraste mínimo de **4,5:1** no texto normal —
  escurecer/clarear o fundo automaticamente se não der.
- CORS bloqueando leitura de pixels: fundo desfocado da capa ou cor padrão,
  sem mostrar erro. Android nativo: biblioteca **Palette** para cores e
  cores de texto adequadas.

### Qualidade e desempenho

- Miniatura pequena nas listas, capa média no mini player, capa maior só em
  Tocando agora e no cartão de compartilhar; não baixar original gigante
  para a lista.
- Cache de capas com limite de tamanho e botão **Limpar cache de capas**;
  falha ao carregar mostra reserva bonita sem quebrar a música.
- Trocar capa atualiza na hora lista, mini player, Tocando agora,
  notificação (quando existir), compartilhamento e Modo carro.

### Testes de aceite (capas e cor dinâmica)

1. Música local com capa embutida.
2. Música local sem capa buscando e escolhendo capa.
3. Nome de arquivo sujo encontrando opções sem aplicar capa errada sozinho.
4. Aplicar capa ao álbum inteiro com confirmação.
5. Trocar capa por imagem do aparelho.
6. Remover capa e restaurar capa original.
7. Salvar capa no aparelho mostrando nome do arquivo.
8. Buscar capas faltando em várias músicas, pausar e continuar.
9. Rádio com logo e rádio sem logo.
10. YouTube com miniatura e opção de buscar capa do álbum.
11. Capa vermelha, azul, amarela clara, branca e preta mudando a cor do
    player sem texto ilegível.
12. Configuração Desligado, Só no player e App inteiro.
13. Trocar de música rápido sem travar e sem piscar cor errada.
14. Capa externa bloqueada para leitura de cor usando fundo reserva sem erro.

## 17. Capas de álbum e cor dinâmica (implementado no Space em 2026-12-26)

- Menu da música e segurar a capa no Tocando agora: Buscar capa, Trocar
  capa (imagem do aparelho), Salvar capa (JPG, "Artista - Álbum.jpg",
  downloads do navegador; CORS/termos bloqueando avisa sem travar),
  Remover capa e Restaurar capa original. Origem exibida: Do arquivo,
  Buscada online, Escolhida por você, Logo da rádio, Miniatura do vídeo
  ou Sem capa. Sem resultado: "Não encontramos capa para esta música" +
  escolher do aparelho.
- Local: capa embutida lida dos metadados; reserva com iniciais; busca
  com título/artista/álbum/ano, limpeza de sujeira do nome sem apagar
  remix/ao vivo/versão; grade com álbum/artista/ano; pessoa escolhe
  (sugestão "Esta parece ser a capa certa" em correspondência forte);
  salvar ligada à música e, com confirmação, ao álbum inteiro; arquivo
  original não é alterado na web (manual fica no IndexedDB do aparelho).
  Android futuro: gravar no arquivo só com permissão, backup e teste de
  integridade (MP3 tags, FLAC/M4A campos próprios).
- Buscar capas faltando na Biblioteca: contagem antes, fila sem travar
  o player, pausa entre pedidos, pausar/cancelar/continuar, resultados
  Aplicadas com certeza / Precisam de revisão / Não encontradas, nunca
  rebusca capa manual, cache de consulta no aparelho.
- Fontes: embutida/manual primeiro; MusicBrainz identifica (release_id
  guardado) e Cover Art Archive entrega capa/miniaturas 250/500/1200/
  original, com crédito. Sem raspar Spotify/Deezer/YouTube/busca de
  imagem nem capa de loja fora dos termos.
- Online/rádio/vídeo: catálogo usa capa do fornecedor; rádio usa logo e
  oferece Buscar capa da música atual sem trocar o logo; YouTube usa
  miniatura e Buscar capa do álbum separado; vídeo local quadro/imagem
  escolhida; nuvem pessoal igual ao local.
- Cor dinâmica em Configurações > Aparência > Cor da capa: Desligado,
  Só no player (padrão), App inteiro. Paleta de versão pequena com
  cache, degradê no Tocando agora, toque no mini player, destaque em
  progresso/play/favorito, ajuste para capa branca/preta/cinza/clara,
  contraste mínimo 4,5:1 no texto, CORS usando fundo reserva sem erro,
  transição suave respeitando reduzir movimento. Android futuro:
  biblioteca Palette.
- Cache de capas com Limpar cache de capas; miniatura nas listas, média
  no mini, maior no Tocando agora/compartilhar; falha mostra reserva;
  troca atualiza lista/mini/Tocando agora/compartilhar/Modo carro.

## 18. Vídeo grande / filme longo (especificação registrada em 2026-12-26)

Requisito principal da versão Android nativa, com Media3 e ExoPlayer:
reproduzir vídeos grandes, de duração de filme ou mais, sem travar —
sem prometer o que o aparelho não suporta.

### Meta oficial

1. Filme longo local ou online em até 4K, sem travar, quando o codec
   tiver decodificação por hardware no aparelho.
2. 8K somente em aparelho com decodificador 8K por hardware. Nunca
   prometer 8K para todo celular.
3. Se o aparelho não suportar, avisar antes de reproduzir e oferecer
   qualidade menor quando existir. Nunca decodificar filme 8K por
   software como se fosse normal.
4. No Space/web, implementar só o que a web permite, sem fingir que é
   igual ao Android nativo.

### Reprodução de vídeo grande

- Nunca carregar o arquivo inteiro na memória, nunca copiar o filme
  inteiro para abrir e nunca gerar miniatura de todos os quadros.
- Vídeo local lido aos poucos pelo endereço do arquivo, com avanço
  rápido (seek) para qualquer ponto.
- Vídeo online em arquivo único com leitura por partes (range) quando
  o servidor permitir, para avançar sem baixar o filme inteiro.
- Vídeo online com várias qualidades via HLS ou DASH quando a fonte
  oferecer, com troca automática de qualidade conforme rede e aparelho.
- Começar rápido com buffer inicial pequeno e depois aumentar o buffer
  à frente conforme rede, bateria e espaço.
- Cache em disco com limite configurável e botão para limpar; não
  encher o celular sem avisar.
- Opção **Preparar para assistir**: baixar antes o filme ou parte dele
  para ver sem travar, mostrando tamanho, progresso, pausar, cancelar
  e apagar depois.
- Em rede móvel, avisar antes de baixar ou reproduzir qualidade muito
  pesada; opção de só baixar no Wi-Fi.

### Detecção antes do play

- Capacidade do aparelho: codecs com decodificação por hardware,
  resolução máxima, quadros por segundo e HDR.
- Vídeo: resolução, codec, quadros por segundo, taxa de dados,
  duração, tamanho, HDR, faixas de áudio e legendas.
- Selo simples no vídeo: 4K, 1080p, HDR, Original ou Rede lenta, sem
  texto técnico na tela principal.
- Se o vídeo passar da capacidade do aparelho, aviso curto com opções
  conforme o que existir: reproduzir em qualidade menor, baixar o
  original para outro aparelho ou cancelar.
- Se cair para decodificação por software em vídeo pesado, avisar que
  pode travar e esquentar; não esconder isso.

### Qualidade

- Seletor no player: Automática, Original, 2160p, 1440p, 1080p, 720p
  e 480p, mostrando só o que a fonte tiver.
- Automática é o padrão e limita pela tela do aparelho, pelo
  decodificador e pela velocidade real da rede.
- Original força a maior qualidade e avisa se a rede não sustentar.
- Preferência guardada separada para Wi-Fi e rede móvel.
- Não gastar dados com 8K numa tela que não mostra 8K, salvo se a
  pessoa escolher Original.

### Formatos de filme

- Recipientes: MP4, MKV, WebM, MOV e TS quando o aparelho e o
  ambiente permitirem.
- Vídeo: H.264, HEVC, VP9 e AV1 quando houver decodificação por
  hardware.
- Áudio: AAC, AC3 e EAC3. Para DTS, TrueHD ou outro áudio sem
  suporte, avisar com clareza e oferecer outra faixa quando existir.
- Legendas embutidas e externas: SRT, WebVTT e ASS quando possível,
  com troca de legenda, tamanho da letra e fundo da legenda.
- Capítulos, faixas de áudio e legenda lembrados por filme.

### Experiência de filme longo

- Continuar de onde parou mesmo fechando e abrindo o app, com botão
  Recomeçar.
- Avançar e voltar 10 segundos, arrastar na barra com prévia quando
  possível e ir para capítulo.
- Tela cheia, girar para deitado, travar toque na tela, brilho e
  volume por gesto somente se não atrapalhar os botões.
- Janela flutuante quando o ambiente permitir.
- Temporizador para dormir e pausar no fim do filme sem ficar
  repetindo.
- Não deixar a tela apagar durante o filme; ao pausar, liberar a tela
  normalmente.
- Se esquentar demais ou a bateria estiver baixa, sugerir qualidade
  menor sem interromper de repente.

### YouTube e catálogo

- YouTube continua no player oficial visível, sem prometer 4K ou 8K:
  a qualidade é decisão do YouTube e do aparelho.
- Catálogo online usa a qualidade que o fornecedor entregar, com
  seletor somente se o fornecedor oferecer várias qualidades.
- Não baixar nem converter vídeo de serviço de terceiros fora das
  regras dele.

### Diagnóstico escondido para teste

Tela de diagnóstico fora do uso normal, mostrando resolução, codec,
quadros por segundo, taxa, decodificador por hardware ou software,
quadros perdidos, saúde do buffer e velocidade da rede. É para teste,
não para poluir a tela do filme.

### Testes de aceite (vídeo grande)

1. Filme local 4K HEVC de mais de 2 horas, tocando 15 minutos sem
   travar.
2. Avançar direto para perto do fim e voltar para o meio.
3. Pausar, fechar o app, abrir de novo e continuar do mesmo ponto.
4. MKV com legenda embutida e troca de faixa de áudio.
5. Vídeo online em HLS ou DASH com a rede caindo no meio, baixando a
   qualidade sem parar.
6. Arquivo online grande com leitura por partes, avançando sem baixar
   tudo.
7. Preparar para assistir baixando antes, pausando o download e
   apagando depois.
8. Vídeo 8K em aparelho sem suporte, mostrando aviso antes de travar.
9. Filme longo com tela bloqueada somente onde a regra permitir,
   janela flutuante e temporizador.
10. Relatório simples: onde tocou liso, onde travou e se foi rede,
    codec, calor ou limite do ambiente web.

### Estado implementado no Space/web (2026-12-26)

- Detecção de capacidade por MediaCapabilities (codecs até 8K,
  fluidez/eficiência, HDR), selo simples e aviso antes de reproduzir
  acima da capacidade ou em dados móveis, com qualidade menor quando a
  fonte é HLS/DASH.
- Qualidade Automática limitada por tela/decodificador, Original
  forçando a maior, Economia e alturas reais da fonte; buffer inicial
  pequeno no Shaka.
- Preparar para assistir em link direto: download aos poucos para o
  disco do navegador (OPFS), progresso, pausar/continuar, apagar,
  limite de cache configurável, só Wi-Fi opcional e assistir baixado.
- Diagnóstico escondido, tela acesa durante o filme, temporizador,
  Recomeçar, legenda ASS/tamanho/fundo, capítulos quando informados,
  faixas lembradas por filme e sugestão por bateria baixa.
- Continua sendo requisito nativo (Media3/ExoPlayer): garantia de 4K
  liso com decodificação por hardware, 8K só com decodificador 8K,
  cache/download nativos, calor/bateria reais e os 10 testes em
  aparelho de verdade. A web não confirma filme 4K de 2h nem o
  decodificador do celular do usuário.


## 19. Apoio voluntário por Pix (especificação registrada em 2026-12-26)

Contribuição voluntária entre pessoas, **sem benefício digital em troca**. Dados oficiais, guardados em um lugar só do código para troca fácil no futuro, usados exatamente assim, sem inventar outra chave, nome ou cidade:

- `PIX_CHAVE = deleonwarley2017@gmail.com`
- `PIX_NOME_RECEBEDOR = Deleon Warley da Silva`
- `PIX_CIDADE = IPATINGA`

### Onde fica e regras de comportamento

- Somente em **Configurações > Sobre o Meu Player > Apoiar o desenvolvedor**. Nunca na tela inicial, no player, em janela que abre sozinha ou em notificação, e nunca interrompendo música, rádio ou vídeo.
- Nenhum aviso automático pedindo Pix: nada ao abrir o app, depois de ouvir música, ao fechar ou com contagem de dias.
- Nenhuma função presa atrás do Pix: quem apoia e quem não apoia usam exatamente o mesmo app.
- Nada em troca: sem selo, medalha, retirada de anúncio, função liberada, lista de apoiadores ou vantagem de conta.
- Sem login para apoiar, sem comprovante e sem tentar descobrir quem pagou.
- Sem texto de culpa, urgência, meta, barra de progresso ou ranking. Tom simples e agradecido.
- A tela abre mesmo sem internet, porque a chave fica guardada no app.

### Texto da tela

- Título: **Apoiar o desenvolvedor**
- Texto: “O Meu Player é gratuito e continua completo para todo mundo. Se ele te ajudou e você quiser, pode enviar qualquer valor por Pix. Isso não libera função, não muda sua conta e não é obrigatório. Obrigado por considerar.”

### Valores e botões

- Opções rápidas: **Qualquer valor** (padrão), **R$ 2**, **R$ 5** e **R$ 10**. Ao escolher um valor, atualizar o código Pix copia e cola e o QR Code com aquele valor. Não impedir outro valor: pela chave, a pessoa pode apagar o valor no banco e digitar o que quiser.
- Botões nesta ordem: **Copiar chave Pix** (principal), **Copiar código Pix** (secundário) e **Mostrar QR Code** discreto, abrindo o QR somente quando a pessoa tocar.
- Confirmações curtas: “Chave Pix copiada. Cole no app do seu banco.” e “Código Pix copiado. Cole no app do seu banco.”
- Mostrar a chave `deleonwarley2017@gmail.com` em campo selecionável, sem quebrar o layout.

### Segurança e confiança

- Mostrar na tela: “Confira no seu banco se o recebedor é: Deleon Warley da Silva.”
- Aviso curto: “A chave oficial fica só dentro do app. Se alguém pedir Pix por mensagem em nome do Meu Player, não pague.”
- Não compartilhar a chave automaticamente em redes sociais nem abrir conversa com ninguém.
- Não coletar nome, CPF, banco ou comprovante de quem apoia.

### Código Pix e QR Code

- Gerar código copia e cola e QR Code dentro do próprio app, sem enviar a chave para servidor de terceiros e sem site gerador de QR.
- Padrão Pix do Banco Central, com a chave `deleonwarley2017@gmail.com`, nome `DELEON WARLEY DA SILVA`, cidade `IPATINGA` e valor quando escolhido.
- Códigos esperados para conferência da geração:
  - Qualquer valor: `00020126480014br.gov.bcb.pix0126deleonwarley2017@gmail.com5204000053039865802BR5922DELEON WARLEY DA SILVA6008IPATINGA62070503***63049B4F`
  - R$ 2: `00020126480014br.gov.bcb.pix0126deleonwarley2017@gmail.com52040000530398654042.005802BR5922DELEON WARLEY DA SILVA6008IPATINGA62070503***6304C5B9`
  - R$ 5: `00020126480014br.gov.bcb.pix0126deleonwarley2017@gmail.com52040000530398654045.005802BR5922DELEON WARLEY DA SILVA6008IPATINGA62070503***6304BE4D`
  - R$ 10: `00020126480014br.gov.bcb.pix0126deleonwarley2017@gmail.com520400005303986540510.005802BR5922DELEON WARLEY DA SILVA6008IPATINGA62070503***6304E697`
- Testar colando o código em aplicativo de banco de verdade e lendo o QR com outro celular, sem precisar concluir pagamento. Se o código com valor falhar em algum banco, **Copiar chave Pix** continua como caminho principal.

### Visual e acessibilidade

- Tela simples, na limpeza visual do perfil: sem card dentro de card, sem parágrafo longo e um botão principal só.
- Ícone discreto de coração ou mão estendida somente na linha **Apoiar o desenvolvedor** e no título da tela. Nada piscando nem botão flutuante.
- Funcionar com letra grande do Android e leitor de tela: botões com nome claro e QR Code com descrição.

### Testes de aceite (apoio por Pix)

1. Caminho Configurações > Sobre o Meu Player > Apoiar o desenvolvedor.
2. Tela de apoio com Qualquer valor selecionado, mostrando a chave e o recebedor Deleon Warley da Silva.
3. Copiar chave e colar no banco, mostrando o recebedor certo antes de confirmar, sem precisar pagar.
4. Escolher R$ 5, copiar o código Pix e colar no banco, mostrando R$ 5 e o recebedor, sem precisar pagar.
5. Mostrar QR Code e ler com outro celular.
6. Abrir e usar o app normalmente sem nenhum pedido de Pix aparecendo.
7. Confirmar que nenhuma função muda para quem apoia ou não apoia.

### Nota para o futuro

Apoio voluntário por Pix é contribuição entre pessoas, sem benefício digital em troca. Chave oficial: deleonwarley2017@gmail.com. Recebedor: Deleon Warley da Silva. Se um dia existir plano pago, função liberada ou retirada de anúncio, isso é outra coisa e precisa seguir a cobrança oficial da loja.

## 20. Funções futuras e downloads por origem (especificação registrada em 2026-12-26)

Registrar as melhores ideias dos serviços de música conhecidos (Deezer, TIDAL,
Amazon Music, YouTube Music, Spotify e Apple Music) com nomes próprios do
Meu Player, sem copiar nomes de outros apps, e implementar baixar músicas do
jeito certo, com regra por origem.

### Documento de funções futuras, nesta ordem

1. **Agora, sem catálogo famoso:** fila de verdade, Meu Fluxo, aleatório
   inteligente, Descoberta da Semana, Meu Dia, Trechinhos, letra sincronizada,
   karaokê local, sem pausa entre faixas (gapless), passagem suave (crossfade),
   igualar volume (normalização), equalizador, qualidade honesta, biblioteca
   inteligente, playlists espertas, importar e exportar playlists, estatísticas,
   Meu Ano em Música, downloads permitidos, downloads inteligentes, modo carro,
   modo simples, temporizador e despertador.
2. **Depois, com conta e servidor:** Ouvir Junto, Mistura de Amigos, playlist
   colaborativa, perfil musical, sincronizar aparelhos, avisos de lançamento e
   DJ do Meu Player.
3. **Só com catálogo licenciado ou fornecedor de dados:** catálogo famoso, baixar
   música famosa para ouvir sem internet dentro do app, letra oficial, créditos
   completos, capas oficiais, biografia, shows, áudio espacial de catálogo,
   reconhecimento de música e paradas de sucesso.
4. **Não copiar nomes de outros apps.** Usar nomes próprios: Meu Fluxo,
   Descobrir Ouvindo, Mistura de Amigos, Ouvir Junto, Capa Viva, Por Dentro da
   Música, Trechinhos, Meu Dia, Descoberta da Semana, Meu Ano em Música e
   Karaokê.

### Downloads com regra por origem

1. Cada música, episódio ou vídeo guarda a origem e as permissões: pode baixar,
   pode ouvir sem internet dentro do app, pode salvar cópia do arquivo, licença
   e data de vencimento quando houver.
2. Se a permissão não estiver clara, tratar como não pode baixar. O botão não
   aparece.
3. Arquivo local: mostrar Salvar cópia do arquivo e Compartilhar arquivo. Não
   chamar de baixar, porque já está no aparelho.
4. Nuvem da pessoa e arquivo enviado por ela: mostrar Baixar para este aparelho.
5. Podcast por RSS: mostrar Baixar episódio, com apagar depois de ouvir quando
   a pessoa ativar.
6. Música livre ou com licença que permite baixar: mostrar Baixar e guardar a
   licença junto da música.
7. Catálogo licenciado futuro: mostrar Ouvir sem internet. O arquivo fica só
   dentro do app, ligado à conta, sem virar MP3 exportável e apagando quando a
   licença ou assinatura acabar.
8. YouTube e YouTube Music: nunca mostrar baixar, nunca extrair áudio, nunca
   guardar cópia para ouvir sem internet fora do player oficial.
9. Rádio online: nunca gravar a rádio para virar arquivo. Pode favoritar estação,
   favoritar música identificada e adicionar em Quero ouvir depois.
10. Catálogo online atual sem licença clara de download: não mostrar baixar.

### Tela de downloads

1. Área Baixados dentro da biblioteca, separando Músicas, Podcasts e Vídeos
   permitidos.
2. Mostrar tamanho total, espaço livre, baixar só no Wi-Fi, qualidade do
   download e limite de espaço.
3. Download com pausar, continuar, cancelar, tentar de novo e apagar.
4. Download continua em segundo plano quando o ambiente permitir e avisa só no
   fim ou se der erro.
5. Downloads inteligentes opcionais: preparar favoritos e mais ouvidas somente
   das fontes que permitem baixar, com limite de espaço e só no Wi-Fi por padrão.
6. Modo sem internet: mostrar só o que toca sem conexão, sem quebrar playlist
   que mistura item baixado e item online. Item online fica marcado como
   precisa de internet.

### Textos para a pessoa

1. Quando não puder baixar por regra da fonte, não mostrar botão. Se a pessoa
   abrir os detalhes, mostrar uma linha simples: Esta fonte permite ouvir
   online, mas não baixar.
2. Não usar texto de pirataria, não ensinar atalho e não sugerir site de
   download.
3. Nos termos do app, deixar claro que arquivo enviado pela pessoa é
   responsabilidade dela e fica privado, sem publicação para outras pessoas.

### Testes de aceite (funções futuras e downloads)

1. Música local com Salvar cópia do arquivo.
2. Música da nuvem da pessoa com Baixar para este aparelho, pausar e continuar.
3. Podcast com Baixar episódio.
4. Música livre com Baixar e licença visível nos detalhes.
5. YouTube sem botão de baixar em nenhum lugar.
6. Rádio sem botão de gravar ou baixar.
7. Catálogo online sem licença clara sem botão de baixar.
8. Área Baixados com tamanho total, só Wi-Fi, limite de espaço e apagar
   download.
9. Playlist misturada em modo sem internet, tocando o que está baixado e
   marcando o que precisa de internet.
10. Documento de funções futuras atualizado com Agora, Depois, Só com licença
    e Não copiar.

## 21. Tela do player de vídeo limpa e motor de vídeo (especificação registrada em 2026-12-26)

Pedido do Warley: refazer somente a tela do player de vídeo, que estava
poluída e com o vídeo pequeno, com visual limpo no estilo dos players de
vídeo conhecidos, sem quebrar Músicas, Online e Rádio e sem adicionar
nenhum botão novo na tela principal do vídeo.

### Como a tela deve ficar

1. O vídeo é o principal: grande, no topo, fundo preto, na proporção
   original, sem cortar e sem ficar espremido.
2. Sem painel fixo embaixo com todos os botões abertos.
3. Controles por cima do vídeo, com degradê preto em cima e embaixo,
   sumindo sozinhos em 3 segundos. Tocar na tela mostra; tocar de novo
   esconde.
4. Na tela só aparece: botão voltar, título em 1 linha, play/pause no
   centro, voltar/avançar 10 segundos, barra de progresso fina embaixo com
   tempo atual/total, botão tela cheia e menu de 3 pontos. Nada além disso.
5. Com o vídeo aberto, esconder a barra inferior
   Músicas/Online/Rádio/Vídeos/Mais e o miniplayer de música. Nunca dois
   players na tela.
6. Fora da tela principal: velocidades (0,5x, 0,75x, 1,25x, 1,5x, 2x),
   legenda VTT/SRT/ASS, qualidade (ex.: 480p), Diagnóstico, Temporizador
   (15/30/45/60 min, Fim do filme) e tamanho de legenda
   Pequena/Média/Grande.
7. Tudo isso vai para a folha inferior limpa do menu de 3 pontos:
   Velocidade, Faixa de áudio, Legenda embutida/importar SRT/VTT/ASS e
   tamanho da legenda, Temporizador, Repetir, PiP/janela flutuante,
   Ajustar/Preencher tela, Bloquear controles, Girar e Diagnóstico só no
   final. Ao escolher, a folha fecha.
8. Arquivo local não tem seletor de qualidade: não mostrar 480p para vídeo
   do celular nem reduzir a qualidade dele. Qualidade só aparece em vídeo
   online com opções reais da fonte.

### Tela cheia e girar

9. Tela cheia de verdade: vídeo ocupando 100% da tela, escondendo barra de
   status, navegação e todos os menus.
10. Girar pelo sensor de orientação: ao deitar o celular, o vídeo deita; ao
    voltar para em pé, volta para em pé. Vídeo horizontal deita; vídeo
    vertical (ex.: de WhatsApp) continua em pé, sem esticar.
11. Botão Girar dentro do menu de 3 pontos para forçar deitado/em pé
    manualmente.
12. Girar, entrar e sair da tela cheia nunca reinicia o vídeo, nunca pausa
    sozinho e nunca perde o tempo onde estava.

### Gestos

13. Toque duplo na esquerda volta 10s e na direita avança 10s, mostrando
    -10/+10 na tela.
14. Arrastar para os lados busca no vídeo mostrando o tempo; arrastar
    vertical na esquerda muda o brilho e na direita muda o volume; pinça
    dá zoom.

### Formatos e reprodução

15. Tocar o máximo de formatos: recipientes MP4, MKV, AVI, MOV, WEBM, TS,
    M2TS, FLV, WMV, 3GP e MPEG; vídeo H.264, H.265/HEVC, VP9 e AV1; áudio
    AAC, MP3, AC3, E-AC3, DTS, FLAC e Opus; legenda embutida no MKV e
    externa SRT/VTT/ASS/SSA.
16. Decodificação por hardware primeiro, para filme grande em 4K/8K tocar
    sem travar e sem esquentar; software só quando o hardware não suportar
    aquele codec (ver também a seção 18: 8K só com decodificador 8K por
    hardware, com aviso antes em vez de tentar por software como normal).
17. Vídeo grande e vídeo da nuvem tocam por streaming, sem baixar o arquivo
    inteiro antes, com buffer e podendo avançar para o meio do filme.
    Salvar onde parou para continuar depois.

### Decisão de motor (linguagem simples) — decisão ativa, alinhada ao entregue

- **Android nativo: libVLC como motor principal de vídeo.** É o motor do
  VLC e dá a maior compatibilidade de formatos, codecs e legendas
  (MP4/MKV/AVI/MOV/WEBM/TS/M2TS/FLV/WMV/3GP/MPEG; H.264/H.265/HEVC/VP9/AV1;
  AAC/MP3/AC3/E-AC3/DTS/FLAC/Opus; legenda embutida no MKV e externa
  SRT/VTT/ASS/SSA), que é a prioridade pedida para "tocar qualquer formato
  igual VLC". Decodificação por hardware primeiro para filme 4K/8K sem
  travar/esquentar; software só quando o hardware não suportar o codec
  (8K só com decodificador 8K por hardware, com aviso antes — seção 18).
- **Media3 para áudio em segundo plano** (música/rádio): notificação, tela
  bloqueada, fone Bluetooth, MediaSession/Android Auto. Vídeo e áudio não
  tocam juntos; abrir vídeo pausa a música.
- **Alternativa registrada: Media3 ExoPlayer + extensão FFmpeg** como motor
  de vídeo (hardware, HLS/DASH adaptativo, PiP, integração oficial). Critério
  de troca, por teste real e não por preferência: só trocar o motor principal
  de vídeo se, em aparelho real, o libVLC falhar de forma comprovada em
  filme grande 4K/HLS/DASH/PiP/calor/bateria **e** o Media3 + FFmpeg passar
  nos mesmos testes sem perder os formatos/codecs/legendas que motivaram o
  libVLC; ou, inversamente, manter libVLC se AVI/FLV/WMV/M2TS/DTS/legenda
  embutida falharem no Media3 + FFmpeg. Registrar o resultado dos testes
  antes de qualquer troca; não manter duas decisões ativas contraditórias.
- **Space/web:** o motor continua sendo o do navegador do aparelho (com
  Shaka para HLS/DASH). Não dá para embutir libVLC nem Media3 na página web;
  AVI/FLV/WMV, DTS/AC3 e legenda embutida podem não tocar ali, com erro
  claro e opção de abrir no player do celular. Compatibilidade ampla é
  requisito da versão Android nativa acima.

### Testes de aceite (player de vídeo limpo)

1. Vídeo vertical de WhatsApp em pé e deitado, sem esticar.
2. Filme horizontal grande em tela cheia girando o celular (100% da tela,
   sem barra de status, navegação nem menus).
3. Um MKV, um AVI e um vídeo com legenda (embutida ou externa).
4. Girar e entrar/sair da tela cheia sem reiniciar, sem pausar sozinho e
   sem perder o tempo.
5. Controles sumindo em 3 segundos; tocar mostra, tocar de novo esconde.
6. Nenhum miniplayer de música nem barra inferior aparecendo com o vídeo
   aberto; nenhum botão novo na tela principal além dos combinados.
7. Gestos: toque duplo ±10s com indicação, arrastar para buscar com tempo,
   brilho/volume verticais e pinça com zoom.
8. Arquivo local sem seletor de qualidade; qualidade só em online com
   opções reais.
9. Vídeo grande/nuvem por streaming com seek para o meio e continuar de
   onde parou.
10. Relatório resumido: o que mudou, qual motor ficou e como testar,
    separando o que foi confirmado em aparelho real do que é limite do
    ambiente web.

## 22. Tela cheia, rotação e travamento em vídeo de câmera (registrado em 2026-12-26)

Correção de comportamento do player de vídeo, investigando a causa de
verdade (não só trocar ícone de botão), mantendo a tela limpa e sem quebrar
Músicas, Online, Rádio e Fotos. Vale para a web/Space no que a web permite
e como requisito do Android nativo.

### Tela cheia

1. O botão chama `requestFullscreen()` no **container do player** (vídeo +
   controles juntos), nunca só no elemento de vídeo, senão os controles
   próprios somem.
2. A chamada acontece direto no toque do botão, com `catch`. Se der erro,
   se a API não existir ou se a janela do app bloquear, ativar na hora o
   **plano B por CSS**: player fixo ocupando `100dvw` × `100dvh`, fundo
   preto, escondendo navegação inferior e miniplayer.
3. No Safari do iPhone, usar `webkitEnterFullscreen()` como alternativa.
4. Vídeo sempre com `object-fit: contain`, ocupando a tela sem cortar e sem
   esticar, com barras pretas quando precisar.
5. Escutar `fullscreenchange` para atualizar o ícone de entrar/sair. Sair
   restaura a tela anterior, sem reiniciar o vídeo e sem perder o tempo.

### Girar com o telefone

6. Remover qualquer trava que prenda o app ou a tela do player só na
   vertical.
7. Deitar o celular durante vídeo horizontal gira e ocupa a tela toda na
   horizontal sozinho; levantar volta para a vertical. Vídeo vertical não
   é forçado para horizontal.
8. Ao entrar em tela cheia com vídeo horizontal, tentar
   `screen.orientation.lock("landscape")` somente depois que a tela cheia
   abrir, com `catch`; ao sair, `screen.orientation.unlock()`.
9. Botão manual de girar ao lado do botão de tela cheia, funcionando mesmo
   com a rotação automática do Android desligada: um toque força
   horizontal, outro volta para vertical.
10. Se a trava de orientação não for suportada ou falhar, o botão manual
    usa o plano B por CSS: girar o container inteiro (vídeo + controles),
    trocando largura/altura, centralizado e ocupando a tela toda.
11. Girar e entrar/sair da tela cheia nunca remontam o player, recriam a
    URL do arquivo nem recarregam o vídeo: é o mesmo elemento o tempo todo,
    só muda a classe CSS; tempo e estado tocando/pausado se mantêm.

### Vídeo da câmera travando

12. Tocar o arquivo direto no player nativo: elemento de vídeo do navegador
    com `URL.createObjectURL()` do arquivo/blob, sem converter, comprimir
    nem copiar.
13. Proibido passar o vídeo por canvas, converter para base64, ler o
    arquivo inteiro para a memória, aplicar filtro, desfoque, sombra
    animada ou `backdrop-filter` sobre o vídeo.
14. Android nativo: para esse caminho, Media3 ExoPlayer com decodificação
    por hardware, e não vídeo dentro de WebView (sem prejuízo da decisão de
    motor de vídeo da seção 21 — libVLC principal por compatibilidade, com
    o critério de troca por teste real ali registrado; o ponto aqui é
    hardware primeiro e nada de WebView para vídeo de câmera). Web/PWA:
    elemento de vídeo nativo como no item 12.
15. Na lista, `preload="metadata"`; só o player aberto carrega o vídeo.
    Revogar a URL antiga só ao trocar ou fechar o vídeo.
16. Durante a reprodução, pausar música, qualquer outro vídeo e a geração
    de miniaturas da lista.
17. Atualizar a barra de progresso no máximo 4 vezes por segundo; nada de
    atualizar a tela a cada frame.
18. `playsInline` e não reiniciar o `src` ao girar, mostrar/esconder
    controles ou atualizar a barra de progresso.

### Diagnóstico, para não chutar

19. No menu "⋮" do player, "Informações do vídeo": nome, formato,
    resolução, duração, tamanho, bitrate estimado em Mbps, codec quando
    der para detectar, se tela cheia é suportada, orientação atual e frames
    perdidos durante a reprodução via `getVideoPlaybackQuality()` quando
    existir.
20. Codec não detectável: escrever "não informado". Não inventar codec.
21. Vídeo 4K, 60fps, HEVC ou HDR perdendo muitos frames: aviso curto e
    discreto "Vídeo pesado para este player", com "Modo leve" (desliga
    efeitos/animações da tela sem alterar o arquivo) e "Abrir no player do
    celular". Não prometer converter o vídeo no aparelho.

### Manter o que já funciona

22. Vídeo selecionado sem tocar sozinho; só toca ao apertar o play.
23. Vídeo terminado repete ao tocar no vídeo ou no play.
24. Controles somem após 3 segundos e voltam ao tocar, também em tela
    cheia e girado.

### Testes obrigatórios

25. Vídeo horizontal e vertical, rotação automática ligada e desligada,
    apertando tela cheia, apertando girar, deitando e levantando o celular.
26. Vídeo gravado na câmera do celular de pelo menos 1 minuto, em 1080p e
    na maior qualidade da câmera, conferindo travamento e frames perdidos.

Critério de pronto: tela cheia funciona mesmo se a API for bloqueada;
deitar gira o vídeo horizontal; botão manual gira com rotação automática
desligada; nada reinicia o vídeo ao girar; vídeo da câmera toca sem travar
ou o diagnóstico mostra exatamente o motivo, com opção de abrir no player
do celular.

## 23. Decisão final (26/12/2026) — versão nativa; PWA/exportação recusada

Warley decidiu **seguir para a versão nativa** em 2026-12-26.

- PWA/exportação do Space: tentada e **recusada neste ambiente**. O app tem
  servidor (histórico, favoritos e configurações vivem nele), o
  comportamento não vive só na página e não existe endereço público
  permanente para instalação pelo Chrome. Não há ZIP de PWA, link
  permanente nem APK gerados daqui; este documento é a referência para a
  reconstrução nativa.
- Estado final dentro do app (referência visual/de regras):
  **Versão 1.0.0 · 26/12/2026** em Mais > Configurações > Sobre o Meu
  Player; manifest com caminhos relativos (`start_url` "." e `scope` ".",
  nome Meu Player, display standalone, orientation any, tema preto, ícones
  192/512/maskable); detecção de atualização que avisa e troca só a
  estrutura, sem apagar playlists, histórico, favoritos nem configurações.
- Arquivos do celular: música, vídeo e foto escolhidos são **lidos
  localmente, sem upload** (endereço local do arquivo e referência guardada
  no aparelho; ao servidor vão só dados leves de histórico). A versão nativa
  mantém essa regra: arquivo do usuário nunca sobe para servidor nosso.

### Próximo passo prático

1. Exportar o backup pelo Meu Player e guardar junto do ZIP do pacote antes
   da troca.
2. Abrir o ambiente Android na nuvem (Google AI Studio ou equivalente);
   Warley só tem celular, sem computador.
3. Colar o prompt de `04-PROMPT-NOVO-AMBIENTE.md` com pacote e backup.
4. Pedir só a fase 1 (prova mínima instalável): abrir, rádio e música
   local, notificação com capa/botões, tela bloqueada por 5 minutos,
   fone Bluetooth pausar/trocar, abrir outro app sem parar, pausar ao
   desconectar o fone.
5. APK de teste para instalar no celular; demais fases só após a prova
   passar no aparelho real.
6. Sem segredos no pacote; chaves/keystore como secrets do CI.
