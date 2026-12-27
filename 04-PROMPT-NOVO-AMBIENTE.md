# Prompt para o novo ambiente de desenvolvimento

Copie tudo o que está entre as linhas `--- INÍCIO DO PROMPT ---` e
`--- FIM DO PROMPT ---` e cole no novo ambiente, enviando junto o ZIP do pacote
de migração e o arquivo de backup exportado do Meu Player.

--- INÍCIO DO PROMPT ---

Você vai criar a versão Android instalável do **Meu Player**, um aplicativo de
música e rádio online em português brasileiro. Eu, Warley, só tenho celular,
sem computador: todo o desenvolvimento e a compilação precisam acontecer neste
ambiente/na nuvem, gerando APK de teste para eu instalar no meu celular e,
depois, AAB assinado para a Google Play. Não presuma que tenho Android Studio.

## Antes de qualquer código

1. Verifique e me diga, com evidência, se este ambiente tem **Java, Android
   SDK e Gradle** (versões) e se consegue compilar um APK e um AAB. Se não
   tiver, pare e me diga exatamente o que falta e qual é a alternativa na
   nuvem (CI) — sem fingir que compilou.
2. Importe e leia o pacote de migração que vou enviar (arquivos 00 a 05),
   especialmente `02-DOCUMENTO-DE-MIGRACAO-ANDROID.md`,
   `03-COMPARACAO-E-RECOMENDACAO.md` e `05-PLANO-EM-FASES.md`. O app atual é um
   Space web congelado como referência visual e de regras; o código-fonte dele
   não foi exportável, então a reconstrução é a partir da documentação.
3. Importe o arquivo de backup que vou enviar (exportado pelo próprio app) e
   confirme o schema real das chaves antes de escrever o importador. Não
   invente campos: o que não estiver no backup/documentação, pergunte ou marque
   como a confirmar.
4. Congele a referência: não mude visual nem regras aprovadas sem me mostrar o
   motivo. Em especial, a seleção de local da Rádio está aprovada; a cidade das
   estações brasileiras é limitação conhecida (o diretório não tem campo de
   cidade confiável; cidade só quando a estação cita; tarefa futura: conferir
   cidade/UF das principais estações brasileiras em fonte confiável, sem
   inventar cidade).

## Arquitetura decidida

Kotlin + Jetpack Compose + Media3/ExoPlayer com `MediaSessionService` e serviço
em primeiro plano do tipo `mediaPlayback`. Uma única sessão de mídia ativa para
música local, rádio e catálogo gratuito; comandos de fone, notificação e tela
bloqueada chamando o mesmo controlador dos botões da tela, com estado sempre
sincronizado. Não peça permissão de Bluetooth sem necessidade (comando de fone
não precisa). Peça permissão de notificação na primeira reprodução; se eu
negar, mostre em Configurações um botão para abrir os ajustes de notificação
do app, explicando que sem isso os controles podem não aparecer.

Regras de reprodução obrigatórias:
- Atualizar título, artista ou estação, fonte, capa, duração e posição ao
  tocar, pausar, trocar de faixa e entrar em buffering. Rádio ao vivo sem
  barra de progresso falsa.
- Comandos play, pause, stop, próxima, anterior e buscar posição. Em música
  local/catálogo, próxima/anterior seguem a fila, respeitando aleatório e
  repetição. Na rádio, próxima/anterior trocam de estação na lista atual.
- Anterior em música: se passou de 3 segundos, volta ao início; se está no
  começo, vai para a faixa anterior.
- Notificação de mídia com capa, título, artista ou estação e botões anterior,
  play/pause e próxima; tocar na notificação abre o player na faixa atual;
  pausado e dispensando a notificação, encerra o serviço e some o card.
- Foco de áudio: ligação ou outro app pausa ou abaixa conforme o caso e só
  retoma se estava tocando. Desconectar fone/Bluetooth pausa (nunca jogar o som
  no alto-falante); reconectar não dá play sozinho.
- Rádio: pausar para a transmissão; retomar reconecta no ao vivo. Só marcar
  tocando quando o áudio realmente começar; tentar `url_resolved`, depois URL
  original HTTPS, repetir uma vez, timeout de 12 segundos, erro exato com
  código e botões Tentar novamente / Abrir fora do app / Favoritar mesmo assim.
- YouTube fora do serviço de mídia: player oficial incorporado e visível, pausa
  ao sair da tela ou bloquear, sem separar áudio, sem segundo plano, sem
  download/offline, sem notificação falsa. Equalizador desativado nessa fonte,
  com explicação curta.
- Só transmissões públicas HTTPS; nunca baixar, gravar ou redistribuir rádio;
  respeitar termos atuais de Radio Browser, Audius, Internet Archive e YouTube
  (confirmar antes de publicar).

## Fase 1 antes de todo o resto (prova mínima instalável)

**Requisito principal da fase 1**: continuar tocando com a tela bloqueada, ao
abrir outro app e pelos botões do fone Bluetooth, com Media3,
`MediaSessionService` e serviço em primeiro plano do tipo `mediaPlayback`.
Contexto: em 2026-12-26 relatei que, no Space atual, ao bloquear a tela do
celular a música pausava. A causa era o Web Audio do equalizador/visualizador
no caminho do som (suspenso pelo Android com a tela bloqueada); o Space foi
corrigido para tocar direto no elemento de áudio em segundo plano, mas nenhum
resultado em aparelho real deve ser presumido, porque o aplicativo que contém
o Space pode pausar a página — é exatamente por isso que este requisito é da
fase 1 nativa. O YouTube
continua fora desse requisito: player oficial visível, podendo pausar ao
bloquear a tela.

**Teste de aceite da fase 1** (no meu aparelho real): tocar rádio e música
local, bloquear por 5 minutos, pausar e retomar pela tela bloqueada e pelo
fone, trocar de faixa pelo fone e abrir outro app sem a música parar. Sem
passar nesse teste, a fase 1 não está pronta e não se avança para portar o
resto.

Não porte o app inteiro primeiro. Entregue e prove, com APK instalável no meu
celular:
1. Abrir o app.
2. Tocar uma rádio (SomaFM Groove Salad:
   https://ice5.somafm.com/groovesalad-128-mp3) e uma música local do aparelho.
3. Mostrar notificação com capa e botões anterior/play-pause/próxima.
4. Responder na tela bloqueada.
5. Pausar e trocar de faixa pelo fone Bluetooth.
6. Continuar tocando ao abrir outro app.
7. Pausar ao desconectar o fone/Bluetooth.

Só depois dessa prova aprovada por mim no aparelho real entram as outras telas
e funções, na ordem do `05-PLANO-EM-FASES.md`. Publicação na Google Play vem
por último, com AAB assinado.


## Visitante e conta opcional (depois da fase 1, antes do lançamento público)

Conta é opcional e nunca bloqueia o uso; não esconda função básica para forçar
cadastro e não atrase a fase 1 do player por causa da conta. Ordem: conta só
depois da prova do player com tela bloqueada e de biblioteca, favoritos e
playlists locais estáveis.

- Primeira abertura: **Continuar como visitante** como botão principal, além
  de Entrar e Criar conta. Escolha de visitante é lembrada; reabrir vai direto
  ao app, sem pedir cadastro toda hora. Perfil do visitante diz que os dados
  estão só neste aparelho e oferece Criar conta/Entrar. Visitante ouve rádio,
  música local, catálogo e YouTube, favorita, cria playlists e muda
  configurações.
- Conta real com **Firebase Authentication + Cloud Firestore** (Google AI
  Studio): Continuar com Google e email/senha com confirmação de email e
  recuperação de senha; sem SMS nesta fase. (No Space anterior havia só
  protótipo visual, sem senha guardada nem cadastro fingido — não trate aquilo
  como conta.)
- Sincronizar favoritos de rádio/catálogo/YouTube, playlists, configurações,
  tema, equalizador e seleção de local (estado/cidade ou país). Histórico só
  com opt-in ligado pela pessoa, **desligado por padrão**. Nunca localização
  precisa. Nunca enviar arquivos de música do aparelho: playlist com música
  local sincroniza só referência/metadados e, em outro aparelho, mostra
  “arquivo não está neste aparelho” com opção de localizar/importar.
- Migração visitante→conta: ao criar conta ou entrar neste aparelho, perguntar
  se envia favoritos/playlists/configurações de visitante. Merge sem apagar:
  favoritos duplicados viram um; playlists em conflito são mantidas;
  configurações last-write-wins; exclusões sincronizam via tombstones. Modelo
  local com IDs estáveis, `updatedAt` e marca de exclusão desde o início.
  Mostrar estado da sincronização; funcionar offline e enviar ao reconectar.
- Sair da conta: oferecer manter ou apagar dados locais. Perfil com conta:
  exportar backup, sair, excluir conta e dados da nuvem com confirmação clara.
- Publicação: política de privacidade, formulário de segurança de dados da
  Play Store, email de suporte e página web de exclusão de conta. Regras do
  Firestore: cada usuário só lê/altera os próprios documentos. Nenhuma chave
  secreta no app.
- Testes de aceite: visitante usando sem cadastro; fechar/reabrir sem pedir
  login; favorito e playlist como visitante; criar conta importando esses
  dados; mesma conta em outro aparelho/emulador vendo favoritos e playlists;
  alterar offline e sincronizar depois; sair mantendo e saindo apagando dados
  locais; excluir conta confirmando que os dados da nuvem somem.

## Músicas salvas na nuvem (sem prometer o que cada serviço não permite)

Na Biblioteca, área **Nuvem**: importar músicas/pasta pelo seletor de
arquivos do Android; receber música compartilhada de outro aplicativo;
adicionar link direto público de arquivo de áudio; conectar nuvem somente
para serviços com integração oficial pronta. (No Space anterior havia só a
tela/fluxo visual, sem login falso de MEGA ou TeraBox — não trate aquilo
como integração.)

- **Google Drive**: começar pelo seletor do Android, pessoa escolhendo
  arquivos/pasta; não pedir acesso à conta inteira nesta fase.
- **OneDrive, Dropbox e pCloud**: integração oficial futura, login do
  próprio serviço, permissão somente de leitura.
- **Nextcloud/WebDAV**: endereço do servidor, usuário e senha de aplicativo.
- **MEGA**: nunca tratar link compartilhado como MP3 direto; primeiro
  importar arquivo baixado ou receber pelo compartilhamento do app oficial.
  SDK oficial só em fase posterior separada, com estudo de login,
  verificação em duas etapas, descriptografia, cache e limites de
  transferência.
- **TeraBox**: não conectar conta, não pedir senha, não usar cookie de
  navegador, não usar extrator de link, não contornar limites; só orientar
  baixar pelo app oficial e importar.
- **Link direto**: só endereço público para o arquivo de áudio; página de
  download, login, captcha ou arquivo protegido = erro claro, sem contorno.
- Funcionamento: origem identificada na biblioteca/playlists; streaming
  baixando em partes com cache temporário, seek, tela bloqueada e fone pelo
  player nativo; botão separado **Baixar para ouvir sem internet**, com
  tamanho, espaço usado pelo cache e limpar cache; aviso de dados móveis
  para arquivo grande conforme configuração; metadados/capa do arquivo;
  arquivo sumido/conta desconectada/permissão encerrada = faixa
  **indisponível** sem apagar a playlist. Visitante pode conectar nuvem
  neste aparelho; a conta do Meu Player não guarda senha nem token de
  nuvem — token só no aparelho, protegido, com botão Desconectar. Nunca
  enviar músicas do usuário para servidor nosso nem copiar arquivo de nuvem
  para nossa conta.
- Ordem: importar/compartilhamento/link direto após a biblioteca local
  estável; Drive pelo seletor; depois WebDAV e oficiais somente leitura;
  MEGA SDK por último e separado; TeraBox nunca conecta. Não atrasar a
  fase 1 do player por causa da nuvem.
- Testes de aceite: importar MP3 baixado do MEGA e do TeraBox; receber
  arquivo compartilhado; tocar link direto (e erro claro em link protegido);
  avançar/voltar; bloquear a tela continuando a ouvir; baixar offline e
  limpar cache; desconectar a nuvem e abrir playlist com faixa indisponível.

## Player de vídeo (aba Vídeos)

- Fontes: arquivo de vídeo do celular; link direto MP4/WebM; HLS `.m3u8`;
  DASH `.mpd`; YouTube somente pelo player oficial incorporado. Não quebrar
  música, rádio e YouTube existentes.
- Na web de referência: elemento de vídeo do navegador para local/link
  direto, Shaka Player sob demanda para HLS/DASH adaptativos e HLS nativo
  como reserva quando mais estável. Na versão nativa, Media3 ExoPlayer com
  qualidade adaptativa, legendas, janela flutuante e controles do sistema,
  reaproveitando favoritos, posição, fila e preferência de qualidade.
- Nunca enviar nem comprimir vídeo local: tocar o original. Formatos
  principais MP4 (H.264 + AAC) e WebM (VP9 + Opus); MOV/MKV tentar e, se o
  codec for incompatível, mensagem clara em português e opção de abrir no
  player do aparelho quando possível. Link direto só HTTPS, com tipo
  detectado e erros de CORS, de avanço no arquivo e de codec em mensagens
  simples, sem código técnico na tela.
- Qualidade: Automática (padrão), Alta (maior qualidade útil para player e
  tela), Economia (limite nos dados móveis) e Manual (somente qualidades
  reais da fonte). Mostrar resolução, bitrate, codec e fps quando a fonte
  informar; nunca inventar selo 4K/HDR/Full HD. Preferência separada para
  Wi-Fi e dados móveis quando o tipo de conexão for conhecido, com aviso ao
  escolher qualidade muito alta nos dados móveis.
- Controles: play/pause, ±10 segundos, barra com parte carregada, tempos,
  velocidade 0,5x–2x, tela cheia com orientação conforme o vídeo, janela
  flutuante quando suportada, bloquear controles, gestos de avançar/voltar/
  volume/brilho sem conflitar com a rolagem (na web, brilho é só ajuste
  visual do player), legenda externa VTT e SRT convertida localmente,
  faixas de áudio/legenda de HLS/DASH, repetir, próximo e fila.
- Biblioteca: Recentes, Favoritos e Continuar assistindo com posição salva;
  nome, duração, resolução, tamanho e miniatura local quando der; links
  salvos com nome editável; sem guardar cópia pesada do vídeo local.
- Convivência: iniciar vídeo pausa música/rádio/YouTube e vice-versa; nunca
  dois áudios juntos. Media Session com título, capa, play, pause, voltar e
  avançar quando disponível.
- YouTube só oficial: não extrair stream, não prometer forçar qualidade,
  tela bloqueada, download ou remover anúncio; botão Abrir no YouTube.
  Conteúdo só próprio, público, autorizado ou link da pessoa; nada de
  pirataria, IPTV ilegal ou serviço fechado com DRM.
- Testes de aceite: (1) MP4 local 1080p na qualidade original; (2) link
  direto MP4 com avanço/retorno; (3) HLS com 3+ qualidades trocando
  Automática/Alta/Economia/Manual; (4) DASH com legenda e áudio quando
  houver; (5) YouTube oficial sem botão falso de qualidade; (6) tela cheia
  horizontal e vertical; (7) janela flutuante quando suportada; (8)
  continuar assistindo após fechar e reabrir; (9) erros de link sem
  permissão e codec incompatível com mensagem clara; (10) vídeo, música e
  rádio nunca tocando juntos.

## Foto de perfil (visitante e conta)

- Avatar redondo no topo da tela inicial; tocar abre o perfil (foto grande
  redonda, nome de exibição, Visitante ou Conta, favoritos, playlists,
  configurações). Botão Editar perfil com câmera/lápis sobre a foto: trocar
  foto, remover foto, alterar nome. Sem foto: iniciais em círculo com cor
  agradável; visitante sem nome: ícone de pessoa e nome Visitante.
- Escolha pelo seletor de imagens do aparelho, sem acesso total à galeria.
  JPG/PNG/WebP; HEIC quando o aparelho suportar; recusar SVG e não-imagem;
  limite de 10 MB no original com mensagem simples. Recorte quadrado com
  máscara redonda: arrastar, zoom por pinça e slider, girar 90°, prévias do
  avatar pequeno e da foto grande, Cancelar e Salvar foto visíveis.
- Processamento: corrigir orientação; gerar 512×512 WebP (JPG como reserva)
  e miniatura 128×128; comprimir sem borrar; remover EXIF/localização/
  metadados; não guardar o original gigante.
- Visitante: nome e fotos só no aparelho (web: IndexedDB como Blob, nunca
  foto grande em base64 no localStorage); persistir ao reabrir e avisar com
  honestidade se o ambiente não persistir; aviso no perfil: “Perfil salvo
  neste aparelho. Crie uma conta para sincronizar.”
- Conta/nuvem: camada de perfil separada; banco só com URL da foto,
  miniatura e `updatedAt`, com versão/data na URL contra cache antigo; só o
  dono altera/apaga; remover apaga o arquivo da nuvem; excluir conta apaga
  foto e miniatura; foto privada por padrão, pública só com perfil público
  ativado ou publicação com avatar.
- Migração visitante→conta: perguntar se leva nome, foto, favoritos e
  playlists; enviar a foto já processada mantendo a tela igual; recusar não
  apaga dados locais sem confirmação. Google: foto da conta só com
  permissão, trocável depois, sem substituir foto manual sem avisar.
- Android nativo: Photo Picker do sistema, sem ler toda a galeria; câmera
  só ao tocar Tirar foto; reaproveitar recorte, nome, avatar e
  sincronização.
- Testes de aceite: (1) visitante põe foto e reabre; (2) foto grande
  reduzida e rápida; (3) foto deitada corrigida; (4) recorte com zoom e
  arrasto; (5) trocar foto; (6) remover e voltar às iniciais; (7) nome no
  perfil e no topo; (8) visitante cria conta e leva a foto; (9) mesma conta
  em outro navegador/aparelho com a mesma foto, quando a nuvem estiver
  ligada; (10) sem acesso total à galeria.

## Compartilhamento do que está tocando

- Botão **Compartilhar** em Tocando agora, no menu de três pontos do
  miniplayer e em cada música, estação, vídeo e playlist, com ícone simples
  e texto acessível. Ao tocar, folha inferior do app com prévia: cartão com
  capa, texto e link, copiar texto e link, salvar imagem, formato
  Quadrado/Stories e **Mostrar meu perfil** desligado por padrão (ligado,
  inclui foto e nome de exibição no cartão).
- Cartão 1080×1080 e 1080×1920: capa, fundo desfocado da capa, título,
  artista, álbum ou estação, nome e logo do Meu Player; sem capa, fundo com
  iniciais; truncar textos longos sem quebrar o desenho; link curto/QR só
  com página pública válida; capa externa bloqueada por CORS usa capa
  reserva sem travar.
- Textos: música `Estou ouvindo “Título”, de Artista, no Meu Player.`;
  rádio com estação e música atual só se metadado confiável; YouTube com
  título, canal, link oficial e tempo atual quando fizer sentido; playlist
  com nome, quantidade e link público se existir. Nunca incluir
  localização, e-mail, telefone ou dados da conta.
- Web: `navigator.share` a partir do toque, `navigator.canShare` para
  arquivo, cascata imagem+texto+link → só imagem → texto e link → Copiar
  texto/Salvar imagem; cancelar sem erro; sem fileira falsa de apps (a
  folha do sistema é a escolha principal); atalho WhatsApp só texto e
  Facebook só link público, sem prometer texto pronto.
- Por origem: música local só cartão e texto, sem enviar MP3 por padrão nem
  inventar link; YouTube só link oficial, sem baixar/extrair/compartilhar
  arquivo; nuvem privada nunca com senha/token/endereço privado, link
  público/temporário só com autorização; catálogo futuro com link direto.
- Página pública futura (com domínio/backend): endereço curto, Open Graph
  com capa e nome, deep link para o app e página simples sem o app; música
  local não toca na página pública salvo direito e autorização.
- Nativo: share sheet do Android com imagem e texto, cartão em arquivo
  temporário seguro com permissão temporária de leitura; Stories oficiais
  de Instagram/Facebook só se instalados, com reserva para a folha normal;
  sem permissão de galeria para compartilhar o cartão.
- Testes de aceite: (1) música local com capa para WhatsApp; (2) cartão
  vertical para Status/Stories quando o destino oferecer; (3) Instagram
  oferecendo Direct/Feed/Stories; (4) link no Facebook com prévia de capa e
  título; (5) rádio com e sem música atual; (6) YouTube com link oficial e
  tempo; (7) música sem capa; (8) título/artista muito longos; (9) copiar
  texto sem compartilhamento direto; (10) salvar imagem; (11) nuvem privada
  sem vazar token; (12) cancelar sem erro.

## Localização, navegação e Modo carro

- Privacidade: nunca pedir localização ao abrir; só ao tocar em Perto de
  mim, Rádios da minha cidade ou Eventos perto de mim, com explicação antes
  ("Usamos sua cidade aproximada para mostrar rádios e eventos perto de
  você. Você também pode escolher a cidade manualmente.") e três caminhos:
  Usar minha localização, Escolher cidade manualmente e Agora não. Negou,
  não insistir: abrir a escolha manual. Guardar só cidade/estado/país,
  nunca endereço exato; coordenada só para cidade aproximada e ordenar
  rádios próximas, sem trilha e sem segundo plano. Localização nunca no
  perfil público, no cartão de compartilhamento ou para outros usuários.
  Configurações com Cidade atual, Alterar cidade e Apagar localização
  salva. Geolocalização bloqueada na web: mensagem simples e manual
  funcionando.
- Escolha manual: Brasil Estado→Cidade; Mundo com países das
  estações/eventos disponíveis; busca de cidade pelo nome; salvar visitante
  neste aparelho e conta na nuvem se existir; deixar clara a origem
  (manual vs. localização aproximada).
- Rádios perto de mim: seções Rádios da minha cidade e Perto de mim na aba
  Rádio; ordenar mesma cidade → mesmo estado → país, com selo Local, cidade
  e estado da estação; sem rádio da cidade, mostrar as do estado avisando,
  sem tela vazia; nunca inventar cidade da estação.
- Lugares/eventos: estrutura com nome, endereço, cidade, estado, país,
  latitude, longitude e id do lugar; Eventos perto de mim só com fonte
  real (sem fonte, estrutura pronta e nenhum show inventado); data, local,
  endereço resumido, Como chegar e favoritar evento; sem vender ingresso
  sem parceiro/regra clara, só link oficial externo.
- Como chegar: folha com Google Maps, Waze, Copiar endereço e Compartilhar
  local. Maps URLs oficial `api=1`, destino codificado, preferindo
  coordenadas/place id. Waze por link universal `https://waze.com/ul` com
  busca/coordenadas, `navigate=yes` e `utm_source=meuplayer`, nunca só
  `waze://`. Sem endereço/coordenada, esconder ou mostrar indisponível.
  Abrir navegação não para a música por decisão do app; pausa da versão web
  ao trocar de app deve ser registrada no teste.
- Modo carro: botão em Tocando agora e no menu principal; capa grande,
  título, artista/estação, botões grandes de voltar/play/pausa/avançar/
  favoritar; atalhos Abrir Waze, Abrir Google Maps, Rádios locais,
  Favoritos e Recentes; destino rápido só com lugares salvos privados
  (Casa/Trabalho); sem vídeo, comentários, digitação longa ou telas
  poluídas; voz só se suportada, com botão grande e confirmação; alto
  contraste, texto grande; tela acesa só opt-in com aviso de bateria; Sair
  do Modo carro visível; aviso "Configure antes de dirigir. Não use o
  celular dirigindo."
- Android nativo: segundo plano com foreground service + MediaSession
  (música continua no Waze/Maps); foco de áudio com ducking quando a
  navegação falar; Android Auto com `MediaLibraryService` + MediaSession e
  biblioteca simples (favoritos, recentes, rádios locais, playlists);
  localização aproximada só em primeiro plano; Como chegar com links
  oficiais/seletor de mapas; Waze Audio Kit só pós-publicação, usuários
  reais e parceria; não prometer controles dentro do Google Maps.
- Testes de aceite: (1) abrir sem pedir localização; (2) Perto de mim com
  explicação antes da permissão; (3) permitir e ver cidade aproximada;
  (4) negar e escolher manualmente; (5) Brasil estado/cidade e Mundo com
  países das estações; (6) rádios da cidade primeiro com selo Local;
  (7) apagar localização salva; (8) Como chegar no Google Maps com rota;
  (9) Como chegar no Waze com navegação; (10) sem Waze instalado/reserva
  web; (11) Modo carro com botões grandes; (12) abrir Waze/Maps pelo Modo
  carro relatando se a música continuou ou pausou na web; (13) localização
  fora do perfil e do cartão de compartilhamento.

## Capas de álbum e cor dinâmica da capa

- Menu da música (três pontos; em Tocando agora, segurar a capa): Buscar
  capa, Trocar capa, Salvar capa, Remover capa, Restaurar capa original.
  Mostrar origem (Do arquivo, Buscada online, Escolhida por você, Logo da
  rádio, Miniatura do vídeo, Sem capa) e erro honesto "Não encontramos
  capa para esta música" com opção de escolher imagem do aparelho.
- Local: ler capa embutida (MP3, FLAC, M4A, AAC, OGG, Opus, WAV com
  imagem); sem capa, reserva com iniciais. Busca por título/artista/álbum/
  ano/duração limpando nome sujo (número, qualidade, site, colchetes) sem
  apagar remix/ao vivo/versão; grade com álbum/artista/ano/tamanho, pessoa
  escolhe, nunca aplicar com dúvida (sugerir só se muito forte). Salvar
  ligada à música/álbum; aplicar ao álbum só com confirmação. Não alterar
  o arquivo na web; gravar no arquivo só no nativo com permissão, backup e
  teste de integridade.
- Biblioteca: Buscar capas faltando com contagem prévia, fila sem travar,
  limites/pausas/retry com espera, resultados Aplicadas com certeza /
  Precisam de revisão / Não encontradas, pausar/cancelar/continuar, não
  refazer capa manual, cache de consulta.
- Fontes: embutida/manual primeiro; MusicBrainz identifica álbum e Cover
  Art Archive fornece capa/miniaturas, guardando o ID do álbum. Nada de
  raspar Spotify/Deezer/YouTube/busca de imagem nem capa fora dos termos;
  crédito quando exigido.
- Online usa capa do fornecedor; rádio mantém logo (Buscar capa da música
  atual é opção separada); YouTube usa miniatura (Buscar capa do álbum
  separado); vídeo local usa quadro/imagem escolhida; nuvem pessoal segue
  música local.
- Salvar capa JPG/PNG como `Artista - Álbum.jpg` (ou `Artista - Música.jpg`),
  tamanhos 500/1000/original; web em Downloads, Android em
  Pictures/Meu Player pelo caminho oficial; CORS/termos com aviso simples;
  sem marca d'água.
- Cor dinâmica: Configurações → Aparência → Cor da capa (Desligado, Só no
  player = padrão, App inteiro). Paleta de imagem pequena, degradê em
  Tocando agora, mini player discreto, destaques na cor da capa, transição
  suave respeitando reduzir movimento, cache de paleta, contraste mínimo
  4,5:1 ajustando fundo claro/escuro, CORS com fundo reserva sem erro;
  Android usa Palette.
- Desempenho: tamanhos por contexto, cache de capas limitado com Limpar
  cache de capas, reserva sem quebrar a música, troca de capa atualizando
  lista/mini/Tocando agora/notificação/compartilhamento/Modo carro na hora.
- Testes de aceite: (1) capa embutida; (2) sem capa buscando/escolhendo;
  (3) nome sujo sem aplicar errado; (4) aplicar ao álbum com confirmação;
  (5) trocar por imagem do aparelho; (6) remover/restaurar original;
  (7) salvar capa com nome do arquivo; (8) buscar faltando, pausar e
  continuar; (9) rádio com/sem logo; (10) YouTube miniatura + buscar capa
  do álbum; (11) capas vermelha/azul/amarela clara/branca/preta legíveis;
  (12) Desligado/Só no player/App inteiro; (13) troca rápida sem travar nem
  piscar cor errada; (14) CORS na cor com fundo reserva sem erro.

## Vídeo grande / filme longo (requisito principal do Android nativo)

Com Media3 e ExoPlayer, sem prometer o que o aparelho não suporta:

- Meta: filme longo local ou online em até 4K sem travar quando houver
  decodificação por hardware; 8K somente com decodificador 8K por
  hardware, nunca prometido para todo celular. Se não suportar, avisar
  antes do play e oferecer qualidade menor quando existir; nunca
  decodificar filme 8K por software como se fosse normal.
- Nunca carregar nem copiar o arquivo inteiro para abrir, nem gerar
  miniatura de todos os quadros. Local lido aos poucos com seek para
  qualquer ponto; online em arquivo único por partes/range quando o
  servidor permitir; várias qualidades via HLS/DASH adaptativo conforme
  rede e aparelho. Buffer inicial pequeno, crescendo à frente conforme
  rede, bateria e espaço. Cache em disco com limite configurável e
  limpar, sem encher o celular sem avisar. **Preparar para assistir**
  baixa antes (tamanho, progresso, pausar, cancelar, apagar depois);
  em rede móvel avisar antes de qualidade pesada e oferecer só Wi-Fi.
- Antes do play, detectar capacidade do aparelho (codecs por hardware,
  resolução máxima, fps, HDR) e do vídeo (resolução, codec, fps, taxa,
  duração, tamanho, HDR, áudios, legendas). Selo simples: 4K, 1080p,
  HDR, Original ou Rede lenta. Se exceder a capacidade: qualidade
  menor, baixar original para outro aparelho ou cancelar. Software em
  vídeo pesado avisa que pode travar e esquentar.
- Qualidade: Automática (padrão, limitada por tela, decodificador e
  rede real), Original (força a maior e avisa se a rede não sustentar),
  2160p/1440p/1080p/720p/480p só quando a fonte tiver. Preferência
  separada Wi-Fi/rede móvel; sem gastar 8K em tela menor salvo Original.
- Formatos: MP4/MKV/WebM/MOV/TS quando permitidos; H.264/HEVC/VP9/AV1
  por hardware; áudio AAC/AC3/EAC3, com aviso claro e outra faixa para
  DTS/TrueHD sem suporte; legendas SRT/WebVTT/ASS embutidas e externas
  com troca, tamanho e fundo; capítulos e faixas lembrados por filme.
- Filme longo: continuar de onde parou com Recomeçar, ±10 s, arrastar
  com prévia quando possível, capítulos, tela cheia/deitado, travar
  toque, gestos sem atrapalhar botões, janela flutuante quando
  permitida, temporizador, pausar no fim sem repetir, tela acesa
  durante o filme e liberada ao pausar, calor/bateria sugerindo
  qualidade menor sem interromper.
- YouTube só no player oficial visível, sem prometer 4K/8K; catálogo na
  qualidade do fornecedor, seletor só se ele oferecer; sem baixar nem
  converter terceiros fora das regras. Diagnóstico escondido de teste:
  resolução, codec, fps, taxa, hardware/software, quadros perdidos,
  buffer e velocidade da rede.
- Testes de aceite: (1) filme local 4K HEVC de 2 h+ por 15 min sem
  travar; (2) seek para perto do fim e volta ao meio; (3) pausar,
  fechar, reabrir e continuar do ponto; (4) MKV com legenda embutida e
  troca de áudio; (5) HLS/DASH com rede caindo, baixando qualidade sem
  parar; (6) arquivo online grande por partes sem baixar tudo; (7)
  Preparar para assistir com pausar/apagar; (8) 8K sem suporte avisando
  antes; (9) tela bloqueada só onde a regra permitir, janela flutuante
  e temporizador; (10) relatório liso/travou e causa: rede, codec,
  calor ou limite web.

### Apoio voluntário por Pix

Implemente apoio voluntário por Pix como contribuição entre pessoas, sem benefício digital em troca, somente em Configurações > Sobre o Meu Player > Apoiar o desenvolvedor — nunca na tela inicial, no player, em janela automática ou notificação, e sem interromper reprodução. Dados oficiais em um lugar só do código: `PIX_CHAVE = deleonwarley2017@gmail.com`, `PIX_NOME_RECEBEDOR = Deleon Warley da Silva`, `PIX_CIDADE = IPATINGA`. Nenhum aviso automático, nenhuma função presa, nada em troca, sem login/comprovante/identificar pagador, sem culpa/urgência/meta/progresso/ranking, e a tela abre sem internet. Texto da tela: título “Apoiar o desenvolvedor” e “O Meu Player é gratuito e continua completo para todo mundo. Se ele te ajudou e você quiser, pode enviar qualquer valor por Pix. Isso não libera função, não muda sua conta e não é obrigatório. Obrigado por considerar.” Valores Qualquer valor (padrão), R$ 2, R$ 5 e R$ 10 atualizando código/QR, sem impedir outro valor pela chave. Botões nesta ordem: Copiar chave Pix (principal), Copiar código Pix e Mostrar QR Code somente ao tocar, com confirmações curtas e chave selecionável. Mostre “Confira no seu banco se o recebedor é: Deleon Warley da Silva” e o aviso de que a chave oficial fica só dentro do app e Pix pedido por mensagem em nome do Meu Player não deve ser pago. Não compartilhe automaticamente nem colete nome/CPF/banco/comprovante. Gere código copia e cola e QR dentro do app, no padrão Banco Central (chave deleonwarley2017@gmail.com, nome DELEON WARLEY DA SILVA, cidade IPATINGA), conferindo com os códigos esperados registrados na seção 19 do documento de migração. Visual limpo, ícone discreto, letra grande e leitor de tela. Testes: caminho até a tela; Qualquer valor com chave/recebedor; copiar chave e conferir no banco sem pagar; R$ 5 copiado e conferido no banco sem pagar; QR lido com outro celular; uso normal sem pedido de Pix; nenhuma função muda para quem apoia ou não. Se um dia houver plano pago, função liberada ou retirada de anúncio, isso é outra coisa e segue a cobrança oficial da loja.


### Funções futuras e downloads por origem

Mantenha o documento de funções futuras nesta ordem, com nomes próprios e sem
copiar nomes de outros apps: (1) **Agora, sem catálogo famoso:** fila de
verdade, Meu Fluxo, aleatório inteligente, Descoberta da Semana, Meu Dia,
Trechinhos, letra sincronizada, karaokê local, sem pausa entre faixas,
passagem suave, igualar volume, equalizador, qualidade honesta, biblioteca
inteligente, playlists espertas, importar/exportar playlists, estatísticas,
Meu Ano em Música, downloads permitidos, downloads inteligentes, modo carro,
modo simples, temporizador e despertador. (2) **Depois, com conta e servidor:**
Ouvir Junto, Mistura de Amigos, playlist colaborativa, perfil musical,
sincronizar aparelhos, avisos de lançamento e DJ do Meu Player. (3) **Só com
catálogo licenciado ou fornecedor de dados:** catálogo famoso, baixar música
famosa para ouvir sem internet dentro do app, letra oficial, créditos
completos, capas oficiais, biografia, shows, áudio espacial de catálogo,
reconhecimento de música e paradas de sucesso. (4) **Não copiar nomes:** Meu
Fluxo, Descobrir Ouvindo, Mistura de Amigos, Ouvir Junto, Capa Viva, Por Dentro
da Música, Trechinhos, Meu Dia, Descoberta da Semana, Meu Ano em Música e
Karaokê.

Downloads sempre com regra por origem: cada música, episódio ou vídeo guarda
origem e permissões (pode baixar, pode ouvir sem internet dentro do app, pode
salvar cópia do arquivo, licença e data de vencimento quando houver);
permissão não clara significa não pode baixar e o botão não aparece. Arquivo
local mostra Salvar cópia do arquivo e Compartilhar arquivo, nunca “baixar”.
Nuvem da pessoa e arquivo enviado por ela mostram Baixar para este aparelho.
Podcast por RSS mostra Baixar episódio, com apagar depois de ouvir opcional.
Música livre ou com licença que permite mostra Baixar, guardando a licença
junto. Catálogo licenciado futuro mostra Ouvir sem internet, com o arquivo só
dentro do app, ligado à conta, sem MP3 exportável e apagando ao fim da licença
ou assinatura. YouTube e YouTube Music nunca mostram baixar, nunca extraem
áudio e nunca guardam cópia fora do player oficial. Rádio online nunca é
gravada para virar arquivo; pode favoritar estação, favoritar música
identificada e adicionar em Quero ouvir depois. Catálogo online atual sem
licença clara de download não mostra baixar.

Área Baixados dentro da biblioteca, separando Músicas, Podcasts e Vídeos
permitidos, com tamanho total, espaço livre, baixar só no Wi-Fi, qualidade do
download e limite de espaço; pausar, continuar, cancelar, tentar de novo e
apagar; segundo plano quando o ambiente permitir, avisando só no fim ou em
erro; downloads inteligentes opcionais preparando favoritos e mais ouvidas
somente de fontes que permitem baixar, com limite de espaço e só no Wi-Fi por
padrão; modo sem internet mostrando só o que toca sem conexão, sem quebrar
playlist mista e marcando o item online como precisa de internet. Nos
detalhes de fonte que não permite baixar, uma linha simples: “Esta fonte
permite ouvir online, mas não baixar.” Sem texto de pirataria, atalho ou site
de download; nos termos, arquivo enviado pela pessoa é responsabilidade dela
e fica privado, sem publicação para outras pessoas. Testes: os 10 da seção 20
do documento de migração (local com Salvar cópia; nuvem com baixar/pausar/
continuar; podcast; música livre com licença; YouTube sem baixar; rádio sem
gravar/baixar; catálogo sem licença sem baixar; Baixados com tamanho/Wi-Fi/
limite/apagar; playlist mista sem internet; documento Agora/Depois/Só com
licença/Não copiar).

### Tela do player de vídeo limpa e motor de vídeo

Refaça somente a tela do player de vídeo, sem quebrar Músicas, Online e
Rádio e sem botão novo na tela principal: vídeo grande no topo, fundo preto,
proporção original sem cortar nem espremer; sem painel fixo de botões;
controles por cima do vídeo com degradê preto em cima e embaixo, sumindo em
3 segundos (tocar mostra, tocar de novo esconde); na tela só voltar, título
em 1 linha, play/pause no centro, voltar/avançar 10 segundos, barra fina com
tempo atual/total, tela cheia e menu de 3 pontos; com vídeo aberto, esconder
barra inferior e miniplayer de música (nunca dois players). Velocidade,
legenda, qualidade, Diagnóstico, Temporizador e tamanho de legenda ficam
fora da tela principal, na folha inferior dos 3 pontos (Velocidade, Faixa de
áudio, Legenda embutida/importar SRT/VTT/ASS + tamanho, Temporizador,
Repetir, PiP/janela flutuante, Ajustar/Preencher tela, Bloquear controles,
Girar e Diagnóstico só no final), fechando ao escolher. Arquivo local sem
seletor de qualidade e sem redução; qualidade só em vídeo online com opções
reais. Tela cheia de verdade (100%, sem status/navegação/menus); girar pelo
sensor (horizontal deita, vertical continua em pé sem esticar) e botão Girar
manual no menu; girar/tela cheia sem reiniciar, pausar ou perder o tempo.
Gestos: toque duplo ±10s com indicação -10/+10, arrastar para os lados busca
mostrando o tempo, vertical esquerda brilho e direita volume, pinça zoom.
Formatos: MP4, MKV, AVI, MOV, WEBM, TS, M2TS, FLV, WMV, 3GP, MPEG; vídeo
H.264, H.265/HEVC, VP9, AV1; áudio AAC, MP3, AC3, E-AC3, DTS, FLAC, Opus;
legenda embutida no MKV e externa SRT/VTT/ASS/SSA. Decodificação por
hardware primeiro (4K/8K sem travar/esquentar), software só sem suporte do
hardware. Vídeo grande e da nuvem por streaming, sem baixar inteiro, com
buffer, seek e continuar de onde parou.

Motor, em linguagem simples — decisão ativa: libVLC como motor principal
de vídeo no Android nativo, por ser o motor do VLC e dar a maior
compatibilidade de formatos/codecs/legendas, com decodificação por hardware
primeiro; Media3 para áudio em segundo plano (notificação, tela bloqueada,
fone, MediaSession/Android Auto). Alternativa registrada: Media3 ExoPlayer +
extensão FFmpeg como motor de vídeo; só trocar por teste real comprovado em
aparelho (libVLC falhando em 4K/HLS/DASH/PiP/calor/bateria e Media3 + FFmpeg
passando sem perder formatos, ou o inverso em AVI/FLV/WMV/M2TS/DTS/legenda),
registrando o resultado — sem decisões contraditórias ativas. No Space web o
motor é o do navegador (Shaka para HLS/DASH) e AVI/FLV/WMV podem não tocar
ali; diga isso sem prometer compatibilidade de VLC na web. Testes: vídeo
vertical de WhatsApp em pé/deitado, filme horizontal grande em tela cheia
girando, MKV, AVI e vídeo com legenda, girar sem reiniciar, controles
sumindo em 3 segundos e nenhum miniplayer de música aparecendo; entregue
resumo do que mudou, qual motor ficou e como testar.

Tela cheia, rotação e vídeo de câmera sem travar (investigar a causa, não
só o ícone; tela limpa; sem quebrar Músicas/Online/Rádio/Fotos):
requestFullscreen() no container do player (vídeo + controles), direto no
toque e com catch; se a API falhar/não existir/for bloqueada, plano B CSS
fixo 100dvw × 100dvh fundo preto escondendo navegação inferior e miniplayer;
Safari iPhone com webkitEnterFullscreen(); object-fit: contain sem cortar/
esticar; fullscreenchange atualiza o ícone e sair restaura sem reiniciar nem
perder o tempo. Sem trava só na vertical: deitar gira vídeo horizontal para
tela toda, levantar volta, vertical não força horizontal; em tela cheia
horizontal tentar screen.orientation.lock("landscape") só depois de abrir,
com catch, e unlock() ao sair; botão girar manual ao lado da tela cheia
funcionando com rotação automática desligada, com plano B CSS girando o
container inteiro (largura/altura trocadas, centralizado, tela toda) se a
trava falhar. Girar/tela cheia nunca remontam o player, recriam URL nem
recarregam: mesmo elemento, só muda a classe, tempo/estado mantidos. Vídeo
de câmera direto no player nativo com URL.createObjectURL(), sem converter/
comprimir/copiar; proibido canvas, base64, ler o arquivo inteiro para a
memória, filtro, desfoque, sombra animada ou backdrop-filter sobre o vídeo;
nativo com decodificação por hardware e não vídeo em WebView nesse caminho,
web com elemento de vídeo nativo. Lista com preload="metadata", só o player
aberto carrega, revogar URL só ao trocar/fechar; pausar música, outro vídeo
e miniaturas durante a reprodução; barra de progresso no máximo 4x por
segundo; playsInline e não reiniciar o src ao girar/controles/progresso.
Menu ⋮ com "Informações do vídeo": nome, formato, resolução, duração,
tamanho, bitrate estimado em Mbps, codec ou "não informado" (não inventar),
tela cheia suportada, orientação atual e frames perdidos via
getVideoPlaybackQuality() quando existir. Vídeo 4K/60fps/HEVC/HDR perdendo
muitos frames: aviso discreto "Vídeo pesado para este player" com "Modo
leve" (sem efeitos/animações, sem alterar o arquivo) e "Abrir no player do
celular", sem prometer conversão. Manter: sem autoplay, repetir ao
terminar, controles somindo em 3 segundos também em tela cheia/girado.
Testes: horizontal/vertical com rotação ligada e desligada, tela cheia,
girar manual, deitar/levantar; câmera de pelo menos 1 minuto em 1080p e na
maior qualidade, conferindo travamento e frames perdidos. Pronto só quando
tela cheia funcionar mesmo com API bloqueada, deitar girar o horizontal,
girar manual funcionar sem rotação automática, nada reiniciar ao girar e o
vídeo da câmera tocar sem travar ou o diagnóstico mostrar o motivo com
opção de abrir no player do celular.

## Decisão e contexto de partida (registrado em 26/12/2026)

Eu decidi seguir para a versão nativa. A tentativa de PWA/exportação do app
web atual foi recusada no ambiente anterior: o app tem servidor, o
comportamento não vive só na página e não há endereço público permanente —
não existe ZIP de PWA, link de instalação nem APK prontos; a reconstrução é
a partir deste pacote e do meu backup. O app de referência mostra
"Versão 1.0.0 · 26/12/2026" no Sobre, tem manifest com caminhos relativos e
detecção de atualização sem apagar dados; música, vídeo e foto do celular
são lidos localmente, sem upload, e isso deve continuar assim.

Próximo passo prático, sem pular etapa: eu exporto o backup pelo app atual
e guardo junto do ZIP; você trabalha na nuvem (eu só tenho celular, sem
computador); começamos **só pela fase 1** — prova mínima instalável: abrir,
tocar rádio e música local, notificação com capa e botões, tela bloqueada
por 5 minutos, pausar/trocar pelo fone Bluetooth, abrir outro app sem parar
e pausar ao desconectar o fone — com APK de teste para eu instalar. Só
avançamos às demais fases depois que essa prova passar no meu aparelho
real. Nenhum segredo no pacote nem no código: chaves e keystore somente
como secrets do CI.

## Segredos e dados

- Nenhuma senha, chave pessoal ou segredo no código nem no repositório.
  Keystore e senhas somente como secrets do CI; chaves de API, se um dia forem
  necessárias, via secret/variável de ambiente de build.
- Meus dados vêm do backup que vou enviar; importe playlists, favoritos,
  estações, configurações, fila e histórico sem perder nada e me mostre a
  conferência (quantidades antes/depois).
- Conta opcional (visitante usa tudo), sem anúncio, permissões mínimas.

## Testes e honestidade

- Não diga que testou Bluetooth, tela bloqueada ou notificação se não foi num
  aparelho real. Separe sempre: o que você testou aí (compilação, emulador,
  testes automatizados) e o que falta eu testar no meu celular e fone.
- A cada entrega: APK de teste instalável + lista curta do que mudou + roteiro
  de teste no celular em poucos passos + o que continua limitado e por quê.
- Se algo não for possível neste ambiente, diga o motivo exato e a alternativa,
  sem marcar como pronto.

Comece respondendo: (1) Java/Android SDK/Gradle disponíveis, com versões;
(2) confirmação de que leu o pacote e o backup; (3) plano da fase 1 com o
primeiro APK de teste. Não comece portando telas antes disso.

--- FIM DO PROMPT ---
