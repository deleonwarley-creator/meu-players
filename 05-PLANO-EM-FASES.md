# Plano em fases — do Space ao app Android instalável

Premissa: Warley só tem celular. Desenvolvimento e compilação na nuvem (agente
+ CI), APK de teste instalado no celular a cada fase, AAB assinado só na
publicação. Keystore e senhas como secrets do CI, nunca no repositório.
Antes de tudo: **exportar o backup pelo próprio Meu Player** e guardar o
arquivo junto com este pacote.

## Fase 0 — Preparação (sem código de tela)

- Confirmar no novo ambiente: Java, Android SDK e Gradle, com versões, e
  capacidade de gerar APK e AAB na nuvem.
- Importar este pacote e o backup; conferir o schema real do backup.
- Criar o projeto Kotlin + Jetpack Compose + Media3, pipeline de CI gerando APK
  de teste instalável e estrutura de assinatura por secrets.
- Congelar a referência: visual, fluxos e regras do documento de migração.

## Fase 1 — Prova mínima instalável (obrigatória antes do resto)

**Requisito principal da fase 1**: continuar tocando com a tela bloqueada, ao
abrir outro app e pelos botões do fone Bluetooth, com Media3,
`MediaSessionService` e serviço em primeiro plano do tipo `mediaPlayback`.
Contexto: em 2026-12-26 o Warley relatou que, no Space atual, ao bloquear a
tela do celular a música pausava. A causa era o Web Audio do
equalizador/visualizador no caminho do som (suspenso pelo Android com a tela
bloqueada); o Space foi corrigido para tocar direto no elemento de áudio em
segundo plano, mas nenhum resultado em aparelho real é afirmado aqui, porque o
aplicativo que contém o Space pode pausar a página — é exatamente por isso que
este requisito é da fase 1 nativa. O YouTube continua fora desse requisito:
player oficial visível, podendo pausar ao bloquear a tela.

**Teste de aceite da fase 1** (aparelho real do Warley): tocar rádio e música
local, bloquear por 5 minutos, pausar e retomar pela tela bloqueada e pelo
fone, trocar de faixa pelo fone e abrir outro app sem a música parar. Sem
passar nesse teste, a fase 1 não está pronta.

Escopo fechado, nada além disto:

1. Abrir o app no celular.
2. Tocar uma rádio (SomaFM Groove Salad) e uma música local do aparelho, pelo
   serviço nativo Media3/`MediaSessionService` (`mediaPlayback`).
3. Notificação de mídia com capa, título, artista ou estação e botões
   anterior, play/pause e próxima; tocar na notificação abre o player.
4. Controles funcionando na tela bloqueada e no painel de mídia.
5. Fone Bluetooth: pausar/continuar e trocar de faixa (gestos e botões físicos
   quando o fone suporta).
6. Continuar tocando ao abrir outro app e com a tela bloqueada.
7. Pausar ao desconectar fone/Bluetooth; não dar play sozinho ao reconectar.
8. Permissão de notificação pedida na primeira reprodução, com caminho para os
   ajustes do app se negada. Sem permissão de Bluetooth desnecessária.
9. Rádio: pausar para a transmissão e retomar reconectando no ao vivo; sem
   barra de progresso falsa; “tocando” só quando o áudio começa.

Critério de saída: Warley aprova no aparelho real o teste de aceite acima
(rádio e música local, bloqueio por 5 minutos, pausar/retomar pela tela
bloqueada e pelo fone, trocar de faixa pelo fone, abrir outro app sem parar).
Sem essa prova, não avançar para portar telas — é exatamente o que o Space não
conseguia garantir.

## Fase 2 — Núcleo do player e biblioteca

- Player mini e expandido, fila profissional e várias filas, aleatório
  inteligente, repetir em 3 estados, retomar onde parou, loop A-B, velocidade,
  ±10 segundos, volume/mudo.
- Músicas: demos Web Audio recriadas ou substituídas por equivalente nativo
  (decisão registrada), arquivos do aparelho (MP3/AAC/OGG/Opus/FLAC/WAV,
  metadados/capa), música por link direto, duplicadas, editar informações.
- Playlists fixas/próprias/inteligentes, seções automáticas, favoritos, busca
  por aba, M3U importar/exportar, letras sincronizadas (LRC/colada).
- Importação completa do backup do Space, com conferência de quantidades.
- Equalizador nativo (10 bandas, presets, perfis por saída) e temporizador
  para qualquer reprodução, com fade; alarme avaliado já com capacidade nativa
  (declarar limites reais do Android).

## Fase 3 — Rádio completa e Online

- Radio Browser (de1/nl1/at1, `/stations/search` com os parâmetros
  documentados), Brasil/Mundo/Favoritas/Minhas estações, seleção de local
  exatamente como aprovada, gêneros, filtros, economia de dados, favoritas com
  cópia dos dados, nome da música quando a estação envia, erro honesto com
  código e alternativas.
- Tarefa registrada: conferir cidade/UF das principais estações brasileiras em
  fonte confiável, sem inventar cidade para estação que não informa.
- Catálogo gratuito (Audius/Internet Archive) no player nativo.
- YouTube pelo player oficial incorporado e visível, busca/colar link,
  favoritos/histórico, fila de vídeos, pausa ao sair da tela, equalizador
  desativado com explicação. Nunca segundo plano/download/áudio separado.

## Fase 4 — Acabamento e diferenciais

- Navegação inferior Músicas/Online/Rádio/Mais e aba Mais completa; modo
  simples e modo carro; Surpreenda-me e mix de parecidas; histórico,
  estatísticas e retrospectiva; compartilhar playlist/estações; privacidade e
  apagar todos os dados; Testar reprodução com diagnóstico copiável.
- Crossfade/gapless/fades e normalização no caminho nativo, com testes
  ouvidos no aparelho.
- Acessibilidade: fonte ampliada sem corte, alvos de toque, rótulos.


## Fase 4.5 — Visitante e conta opcional (antes do lançamento público)

Ordem obrigatória: esta fase entra **depois** da prova do player com tela
bloqueada (fase 1) e de biblioteca, favoritos e playlists locais estáveis
(fases 2–3), e **antes** da publicação (fase 5). **Não atrasar a fase 1 por
causa da conta.** Conta é opcional e nunca bloqueia o uso; nenhuma função
básica escondida para forçar cadastro.

- Primeira abertura com **Continuar como visitante** como botão principal,
  além de Entrar e Criar conta; escolha de visitante lembrada, reabertura
  direta sem pedir cadastro; perfil do visitante avisando que os dados estão
  só neste aparelho e oferecendo Criar conta/Entrar. Visitante ouve rádio,
  música local, catálogo e YouTube, favorita, cria playlists e muda
  configurações. (No Space, isso existia só como protótipo visual, sem guardar
  senha nem fingir conta real.)
- Conta real nativa com **Firebase Authentication + Cloud Firestore** (Google
  AI Studio): Continuar com Google e email/senha com confirmação de email e
  recuperação de senha; sem login por SMS nesta fase.
- Sincronização: favoritos de rádio/catálogo/YouTube, playlists,
  configurações, tema, equalizador e seleção de local (estado/cidade ou país).
  Histórico só opt-in, **desligado por padrão**; nunca localização precisa;
  nunca enviar arquivos de música do aparelho (só referência/metadados, com
  “arquivo não está neste aparelho” e localizar/importar em outro aparelho).
- Migração visitante→conta com pergunta ao criar conta/entrar neste aparelho;
  merge sem apagar (dedupe de favoritos, playlists em conflito mantidas,
  configurações last-write-wins, exclusões via tombstones); IDs estáveis,
  `updatedAt` e marca de exclusão no modelo local; estado de sincronização
  visível; offline funcionando e enviando ao reconectar.
- Saída oferecendo manter ou apagar dados locais; perfil com conta com
  exportar backup, sair e excluir conta/dados da nuvem com confirmação clara.
- Regras do Firestore por usuário (só os próprios documentos) e nenhuma chave
  secreta no app.
- Preparar para a fase 5: política de privacidade, formulário de segurança de
  dados da Play Store, email de suporte e página web de exclusão de conta.

Critério de saída (testes de aceite): visitante usando sem cadastro;
fechar/reabrir sem pedir login; favorito e playlist criados como visitante;
criar conta importando esses dados; mesma conta em outro aparelho ou emulador
vendo favoritos e playlists; alteração offline sincronizando depois; sair
mantendo e saindo apagando dados locais; excluir conta confirmando que os
dados da nuvem somem.

## Fase 4.6 — Músicas salvas na nuvem (sem prometer o que cada serviço não permite)

Ordem interna obrigatória; nada aqui atrasa a fase 1 do player. No Space,
isto existia só como tela/fluxo visual da área Nuvem, sem login falso de
MEGA ou TeraBox.

1. **Base**: área **Nuvem** na Biblioteca com importar músicas/pasta pelo
   seletor de arquivos do Android, receber música compartilhada de outro
   aplicativo e adicionar link direto público de arquivo de áudio (só
   endereço público para o arquivo; página de download/login/captcha ou
   arquivo protegido = erro claro, sem contorno).
2. **Google Drive pelo seletor** do Android, pessoa escolhendo
   arquivos/pasta, sem pedir acesso à conta inteira nesta fase.
3. **Nextcloud/WebDAV** (servidor, usuário e senha de aplicativo) e
   integrações oficiais somente leitura de **OneDrive, Dropbox e pCloud**,
   com login do próprio serviço — conectar nuvem só onde houver integração
   oficial pronta.
4. **MEGA via SDK oficial** apenas como fase posterior separada, após estudo
   de login, verificação em duas etapas, descriptografia, cache e limites
   de transferência; até lá, importar arquivo baixado ou receber pelo
   compartilhamento do app oficial, nunca tratar link compartilhado como
   MP3 direto. **TeraBox nunca conecta**: sem conta, senha, cookie de
   navegador, extrator de link ou contorno de limites; só orientar baixar
   pelo app oficial e importar.

Funcionamento em todas as etapas: origem identificada na
biblioteca/playlists; streaming baixando em partes com cache temporário,
seek, tela bloqueada e botões do fone pelo player nativo; botão separado
**Baixar para ouvir sem internet**, mostrando tamanho, espaço usado pelo
cache e opção de limpar cache; aviso antes de usar dados móveis para
arquivo grande conforme configuração; título/artista/álbum/capa dos
metadados; arquivo sumido, conta desconectada ou permissão encerrada marca
a faixa como **indisponível** sem apagar a playlist. Visitante pode
conectar nuvem neste aparelho; a conta do Meu Player não guarda senha nem
token de nuvem — token só no aparelho, protegido, com botão **Desconectar**.
Não enviar músicas do usuário para servidor nosso nem copiar arquivo de
nuvem para nossa conta.

Critério de saída (testes de aceite): importar MP3 baixado do MEGA e do
TeraBox; receber arquivo compartilhado; tocar link direto e ver erro claro
em link protegido; avançar e voltar na faixa; bloquear a tela continuando
a ouvir; baixar para offline, conferir cache e limpar; desconectar a nuvem
e abrir playlist com faixa indisponível sem perder a playlist.

## Fase 4.7 — Player de vídeo (aba Vídeos)

Sem quebrar música, rádio e YouTube. Fontes: arquivo de vídeo do celular,
link direto MP4/WebM, HLS `.m3u8`, DASH `.mpd` e YouTube somente pelo
player oficial incorporado.

- Referência web: elemento de vídeo do navegador para local/link direto,
  Shaka Player carregado sob demanda para HLS/DASH adaptativos e HLS nativo
  como reserva quando mais estável. Na nativa: Media3 ExoPlayer com
  qualidade adaptativa, legendas, janela flutuante e controles do sistema,
  reaproveitando favoritos, posição, fila e preferência de qualidade.
- Vídeo local nunca enviado nem comprimido (toca o original). MP4
  (H.264 + AAC) e WebM (VP9 + Opus) principais; MOV/MKV tentados, com
  mensagem clara em português e abrir no player do aparelho quando possível
  se o codec for incompatível. Link direto só HTTPS, tipo detectado, erros
  de CORS/avanço/codec em mensagens simples sem código técnico.
- Qualidade Automática (padrão), Alta, Economia e Manual somente com
  qualidades reais; resolução/bitrate/codec/fps exibidos quando a fonte
  informar; nenhum selo 4K/HDR/Full HD inventado; preferência separada
  Wi-Fi/dados móveis e aviso de qualidade muito alta nos dados móveis.
- Controles completos: play/pause, ±10 s, barra com carregado, tempos,
  velocidade 0,5x–2x, tela cheia com orientação do vídeo, janela flutuante
  quando suportada, bloquear controles, gestos sem conflitar com rolagem
  (brilho web só visual), legendas VTT/SRT convertidas localmente, faixas de
  áudio/legenda HLS/DASH, repetir, próximo e fila.
- Biblioteca: Recentes, Favoritos, Continuar assistindo com posição salva,
  metadados e miniatura local quando der, links com nome editável, sem
  cópia pesada do vídeo local.
- Nunca dois áudios juntos: vídeo pausa música/rádio/YouTube e vice-versa;
  Media Session quando disponível.
- YouTube só oficial, sem extrair stream nem prometer qualidade forçada,
  tela bloqueada, download ou sem anúncio. Conteúdo só próprio, público,
  autorizado ou link da pessoa; nada de pirataria, IPTV ilegal ou DRM
  fechado.

Critério de saída (testes de aceite): MP4 local 1080p original; link direto
MP4 com avanço/retorno; HLS com 3+ qualidades em
Automática/Alta/Economia/Manual; DASH com legenda/áudio quando houver;
YouTube oficial sem botão falso de qualidade; tela cheia horizontal e
vertical; janela flutuante quando suportada; continuar assistindo após
fechar e reabrir; erros de link sem permissão e codec incompatível claros;
vídeo, música e rádio nunca juntos.

## Fase 4.8 — Foto de perfil (visitante e conta)

- Interface: avatar redondo no topo abrindo o perfil (foto grande, nome de
  exibição, Visitante ou Conta, favoritos, playlists, configurações);
  Editar perfil com câmera/lápis; trocar/remover foto e alterar nome; sem
  foto, iniciais em círculo; visitante sem nome, ícone de pessoa e nome
  Visitante.
- Escolha e recorte: seletor de imagens sem acesso total à galeria;
  JPG/PNG/WebP e HEIC quando suportado; recusar SVG/não-imagem; limite de
  10 MB; recorte quadrado com máscara redonda, arrastar, zoom pinça/slider,
  girar 90°, prévias pequena/grande, Cancelar e Salvar foto.
- Processamento: corrigir orientação; 512×512 WebP (JPG reserva) e
  miniatura 128×128; comprimir sem borrar; remover EXIF/localização/
  metadados; não guardar o original.
- Visitante só no aparelho (web: IndexedDB Blob, sem base64 grande em
  localStorage), persistência ao reabrir com aviso honesto se não persistir
  e aviso “Perfil salvo neste aparelho. Crie uma conta para sincronizar.”
- Conta/nuvem: camada de perfil separada; banco só URL/miniatura/
  `updatedAt` com cache-busting por versão/data; só o dono altera/apaga;
  remover apaga o arquivo da nuvem; excluir conta apaga foto/miniatura;
  foto privada por padrão. Migração visitante→conta com pergunta e sem
  apagar local sem confirmação; foto do Google só com permissão e sem
  substituir foto manual sem avisar. Nativo: Photo Picker do sistema,
  câmera só em Tirar foto.

Critério de saída (testes de aceite): visitante põe foto e reabre; foto
grande reduzida e rápida; foto deitada corrigida; recorte com zoom/arrasto;
trocar foto; remover e voltar às iniciais; nome no perfil e no topo;
visitante cria conta e leva a foto; mesma conta em outro navegador/aparelho
com a mesma foto quando a nuvem estiver ligada; sem acesso total à galeria.

## Fase 4.9 — Compartilhamento do que está tocando

- Botão **Compartilhar** em Tocando agora, no menu do miniplayer e em cada
  música/estação/vídeo/playlist, com ícone acessível; folha inferior com
  prévia, cartão com capa, texto e link, copiar, salvar imagem, formato
  Quadrado/Stories e **Mostrar meu perfil** desligado por padrão.
- Cartão 1080×1080 e 1080×1920 com capa, fundo desfocado, título, artista,
  álbum ou estação e logo; reserva com iniciais sem capa; truncar textos
  longos; link curto/QR só com página pública válida; CORS com capa reserva.
- Textos por origem sem dados pessoais; web com `navigator.share`/
  `canShare` e reservas em cascata, cancelar sem erro, sem fileira falsa de
  apps, WhatsApp só texto e Facebook só link público.
- Regras: local sem MP3 nem link inventado; rádio só metadado confiável;
  YouTube só link oficial; nuvem privada sem token/senha/endereço privado;
  catálogo futuro com link direto. Página pública futura com Open Graph,
  deep link e página simples; música local sem tocar salvo direito/
  autorização.
- Nativo: share sheet do Android, arquivo temporário seguro com permissão
  temporária, Stories oficiais só se instalados com reserva para a folha
  normal, sem permissão de galeria.

Critério de saída (testes de aceite): música local com capa para WhatsApp;
cartão vertical para Status/Stories quando o destino oferecer; Instagram
com Direct/Feed/Stories; Facebook com prévia de capa e título; rádio com e
sem música atual; YouTube com link oficial e tempo; música sem capa;
título/artista muito longos; copiar texto sem compartilhamento direto;
salvar imagem; nuvem privada sem vazar token; cancelar sem erro.

## Fase 4.10 — Localização, navegação e Modo carro

- Privacidade: localização nunca ao abrir; só em Perto de mim, Rádios da
  minha cidade ou Eventos perto de mim, com explicação prévia e três
  caminhos (usar localização, escolher manualmente, agora não); negar abre
  o manual sem insistir. Guardar só cidade/estado/país; coordenada só para
  cidade aproximada/ordenar rádios, sem trilha nem segundo plano; nunca em
  perfil público, cartão de compartilhamento ou para outros usuários.
  Configurações: Cidade atual, Alterar cidade, Apagar localização salva.
  Bloqueio web de geolocalização com mensagem simples e manual funcionando.
- Manual: Brasil Estado→Cidade, Mundo com países das estações/eventos,
  busca de cidade por nome, salvar visitante local e conta na nuvem se
  existir, origem manual vs. aproximada clara.
- Rádios perto: seções Rádios da minha cidade/Perto de mim, ordem cidade →
  estado → país, selo Local, fallback para o estado sem tela vazia, sem
  inventar cidade da estação.
- Lugares/eventos: estrutura completa de lugar; eventos só com fonte real,
  sem shows inventados; favoritar evento; sem venda de ingresso sem
  parceiro, só link oficial externo.
- Como chegar: folha Maps/Waze/copiar/compartilhar; Maps URLs `api=1`
  preferindo coordenadas/place id; Waze universal `https://waze.com/ul`
  com `navigate=yes` e `utm_source=meuplayer`, nunca só `waze://`; sem
  endereço/coordenada, esconder/indisponível; navegação não para a música
  por decisão do app (pausa web registrada no teste).
- Modo carro seguro: botões grandes, atalhos Waze/Maps/Rádios locais/
  Favoritos/Recentes, destinos salvos privados, sem vídeo/digitação longa,
  voz só se suportada, alto contraste/texto grande, tela acesa só opt-in
  com aviso de bateria, sair visível e aviso de segurança ao dirigir.
- Nativo: foreground service + MediaSession, ducking para voz da
  navegação, Android Auto (`MediaLibraryService` + MediaSession,
  biblioteca simples), localização aproximada em primeiro plano, links
  oficiais/seletor de mapas, Waze Audio Kit só pós-publicação/parceria,
  sem prometer controles dentro do Google Maps.

Critério de saída (testes de aceite): abrir sem pedir localização; Perto
de mim com explicação antes da permissão; permitir e ver cidade
aproximada; negar e escolher manualmente; Brasil estado/cidade e Mundo com
países das estações; rádios da cidade primeiro com selo Local; apagar
localização salva; Como chegar no Google Maps com rota; Como chegar no
Waze com navegação; sem Waze instalado/reserva web; Modo carro com botões
grandes; abrir Waze/Maps pelo Modo carro relatando se a música continuou
ou pausou na web; localização fora do perfil e do cartão de
compartilhamento.

## Fase 4.11 — Capas de álbum e cor dinâmica da capa

- Menu da música e segurar a capa em Tocando agora: Buscar/Trocar/Salvar/
  Remover/Restaurar capa, origem da capa exibida e erro honesto com opção
  de imagem do aparelho.
- Capa embutida local por formato, reserva com iniciais, busca limpando
  nome sujo sem apagar remix/ao vivo/versão, grade de opções sem aplicar
  com dúvida, sugestão de correspondência forte, salvar ligada à
  música/álbum, aplicar ao álbum só com confirmação; web não altera o
  arquivo, nativo grava no arquivo só com permissão/backup/integridade.
- Buscar capas faltando em Biblioteca: contagem, fila sem travar,
  limites/pausas/retry, Aplicadas com certeza / Precisam de revisão / Não
  encontradas, pausar/cancelar/continuar, não refazer manual, cache.
- Fontes MusicBrainz + Cover Art Archive com ID do álbum; sem raspar
  Spotify/Deezer/YouTube/busca de imagem; termos e crédito respeitados.
- Regras de imagem para catálogo, rádio (logo; capa da música atual
  separada), YouTube (miniatura; capa do álbum separada), vídeo local e
  nuvem pessoal.
- Salvar capa JPG/PNG `Artista - Álbum/Música`, 500/1000/original, web em
  Downloads e Android em Pictures/Meu Player oficial, CORS/termos com
  aviso, sem marca d'água.
- Cor dinâmica Desligado/Só no player (padrão)/App inteiro, paleta de
  imagem pequena, degradê, mini discreto, destaques, transição/reduzir
  movimento, cache de paleta, contraste mínimo 4,5:1, CORS com reserva sem
  erro, Android Palette; desempenho por tamanho de contexto, cache
  limitado com limpeza, reserva sem quebrar, atualização imediata em
  lista/mini/Tocando agora/notificação/compartilhamento/Modo carro.

Critério de saída (testes de aceite): capa embutida; sem capa buscando e
escolhendo; nome sujo sem aplicar errado sozinho; aplicar ao álbum com
confirmação; trocar por imagem do aparelho; remover e restaurar original;
salvar capa mostrando nome do arquivo; buscar faltando pausando e
continuando; rádio com e sem logo; YouTube com miniatura e buscar capa do
álbum; capas vermelha/azul/amarela clara/branca/preta legíveis;
Desligado/Só no player/App inteiro; troca rápida sem travar nem piscar cor
errada; CORS na leitura de cor com fundo reserva sem erro.

## Fase 4.12 — Vídeo grande / filme longo (requisito principal nativo)

Com Media3 e ExoPlayer, decodificação por hardware, HLS, DASH, cache,
download para assistir depois, legendas, capítulos e continuar de onde
parou — sem prometer o que o aparelho não suporta.

- Meta: filme longo local ou online em até 4K sem travar com
  decodificação por hardware; 8K só com decodificador 8K por hardware,
  nunca para todo celular. Sem suporte: avisar antes do play, oferecer
  qualidade menor e nunca decodificar 8K por software como normal.
- Nunca carregar/copiar o arquivo inteiro nem miniatura de todos os
  quadros; local aos poucos com seek, online único por partes/range,
  HLS/DASH adaptativo, buffer inicial pequeno crescendo, cache em disco
  com limite/limpar, Preparar para assistir com
  tamanho/progresso/pausar/cancelar/apagar, aviso em rede móvel e só
  Wi-Fi opcional.
- Detecção de aparelho e vídeo antes do play, selos simples
  (4K/1080p/HDR/Original/Rede lenta), opções ao exceder a capacidade e
  aviso de decodificação por software/calor.
- Qualidade Automática padrão/Original/2160p/1440p/1080p/720p/480p só
  reais, limitada por tela/decodificador/rede, preferência
  Wi-Fi/móvel, sem 8K em tela menor salvo Original.
- MP4/MKV/WebM/MOV/TS; H.264/HEVC/VP9/AV1 por hardware; AAC/AC3/EAC3
  com aviso DTS/TrueHD; legendas SRT/WebVTT/ASS com estilo; capítulos
  e faixas lembrados por filme.
- Continuar de onde parou com Recomeçar, ±10 s, arrastar com prévia,
  capítulos, tela cheia/deitado, travar toque, gestos, janela
  flutuante, temporizador, pausar no fim sem repetir, tela acesa
  durante o filme e liberada ao pausar, calor/bateria sugerindo
  qualidade menor.
- YouTube oficial sem prometer 4K/8K; catálogo conforme o fornecedor;
  sem baixar/converter terceiros fora das regras; diagnóstico escondido
  de teste fora da tela do filme.

Critério de saída (testes de aceite): filme local 4K HEVC de 2 h+ por
15 min sem travar; seek para perto do fim e volta ao meio; pausar,
fechar, reabrir e continuar do ponto; MKV com legenda embutida e troca
de áudio; HLS/DASH com rede caindo baixando qualidade sem parar;
arquivo online grande por partes sem baixar tudo; Preparar para
assistir pausando e apagando; 8K sem suporte avisando antes; tela
bloqueada só onde a regra permitir, janela flutuante e temporizador;
relatório simples de onde tocou liso, onde travou e se foi rede, codec,
calor ou limite do ambiente web.

## Fase 4.13 — Apoio voluntário por Pix (antes da publicação, sem atrapalhar o uso)

Contribuição entre pessoas, sem benefício digital em troca, somente em Configurações > Sobre o Meu Player > Apoiar o desenvolvedor. Dados oficiais em um lugar só do código: chave `deleonwarley2017@gmail.com`, recebedor Deleon Warley da Silva, cidade IPATINGA. Nenhum aviso automático, nenhuma função presa, nada em troca, sem login/comprovante/identificar pagador, sem culpa/urgência/meta/progresso/ranking, tela abrindo sem internet e nunca interrompendo reprodução. Texto exato, valores Qualquer valor (padrão)/R$ 2/R$ 5/R$ 10, botões Copiar chave Pix, Copiar código Pix e Mostrar QR Code sob toque, conferência do recebedor e aviso antifraude conforme a seção 19 do documento de migração. Código e QR gerados no próprio app no padrão Banco Central, conferidos com os códigos esperados da seção 19. Visual limpo, ícone discreto, letra grande e leitor de tela. Plano pago, função liberada ou retirada de anúncio futuros são outra coisa e seguem a cobrança oficial da loja.

**Critério de saída:** os 7 testes de aceite da seção 19 do documento de migração, incluindo conferir chave e código de R$ 5 em banco de verdade sem concluir pagamento, ler o QR com outro celular e confirmar que nenhum pedido de Pix aparece no uso normal e nenhuma função muda para quem apoia ou não apoia.

## Fase 4.14 — Funções futuras e downloads por origem

Documento de funções futuras nesta ordem, com nomes próprios e sem copiar
nomes de outros apps: **Agora, sem catálogo famoso** (fila de verdade, Meu
Fluxo, aleatório inteligente, Descoberta da Semana, Meu Dia, Trechinhos, letra
sincronizada, karaokê local, sem pausa entre faixas, passagem suave, igualar
volume, equalizador, qualidade honesta, biblioteca inteligente, playlists
espertas, importar/exportar playlists, estatísticas, Meu Ano em Música,
downloads permitidos, downloads inteligentes, modo carro, modo simples,
temporizador, despertador); **Depois, com conta e servidor** (Ouvir Junto,
Mistura de Amigos, playlist colaborativa, perfil musical, sincronizar
aparelhos, avisos de lançamento, DJ do Meu Player); **Só com catálogo
licenciado ou fornecedor de dados** (catálogo famoso, baixar música famosa
para ouvir sem internet dentro do app, letra oficial, créditos completos,
capas oficiais, biografia, shows, áudio espacial de catálogo, reconhecimento
de música, paradas de sucesso); **Não copiar nomes** (Meu Fluxo, Descobrir
Ouvindo, Mistura de Amigos, Ouvir Junto, Capa Viva, Por Dentro da Música,
Trechinhos, Meu Dia, Descoberta da Semana, Meu Ano em Música, Karaokê).

Downloads com regra por origem conforme a seção 20 do documento de migração:
origem, permissões, licença e vencimento por item; permissão incerta não baixa
e não mostra botão; local com Salvar cópia do arquivo/Compartilhar arquivo;
nuvem da pessoa com Baixar para este aparelho; podcast RSS com Baixar episódio
e apagar depois de ouvir opcional; música livre com Baixar e licença guardada;
catálogo licenciado futuro com Ouvir sem internet só dentro do app, ligado à
conta, sem MP3 exportável e apagando ao fim da licença/assinatura; YouTube e
YouTube Music nunca baixar/extrair; rádio nunca gravar, com favoritar estação,
favoritar música identificada e Quero ouvir depois; catálogo atual sem licença
clara sem baixar. Área Baixados (Músicas, Podcasts e Vídeos permitidos) com
tamanho total, espaço livre, só Wi-Fi, qualidade, limite de espaço, pausar/
continuar/cancelar/tentar de novo/apagar, segundo plano quando permitir
avisando só fim/erro, downloads inteligentes opcionais só de fontes permitidas
com limite e só Wi-Fi por padrão e modo sem internet sem quebrar playlist
mista, marcando o que precisa de internet. Textos simples, sem pirataria/
atalho/site de download, e termos deixando claro que arquivo enviado pela
pessoa é responsabilidade dela e fica privado.

**Critério de saída:** os 10 testes de aceite da seção 20 do documento de
migração, incluindo YouTube sem botão de baixar em nenhum lugar, rádio sem
gravar/baixar, catálogo sem licença clara sem baixar e playlist misturada em
modo sem internet.

## Fase 4.15 — Tela do player de vídeo limpa e motor de vídeo

Somente a tela do player de vídeo, sem quebrar Músicas, Online e Rádio e sem
botão novo na tela principal: vídeo grande no topo, fundo preto, proporção
original sem cortar nem espremer; sem painel fixo; controles por cima com
degradê preto sumindo em 3 segundos (tocar mostra/esconde); só voltar, título
em 1 linha, play/pause no centro, ±10s, barra fina com tempos, tela cheia e
3 pontos; barra inferior e miniplayer escondidos com vídeo aberto.
Velocidade, legenda, qualidade, Diagnóstico, Temporizador e tamanho de
legenda na folha inferior dos 3 pontos (Velocidade, Faixa de áudio, Legenda
embutida/importar SRT/VTT/ASS + tamanho, Temporizador, Repetir, PiP,
Ajustar/Preencher, Bloquear controles, Girar, Diagnóstico no final),
fechando ao escolher; arquivo local sem seletor de qualidade, qualidade só
online com opções reais. Tela cheia 100% sem status/navegação/menus; girar
pelo sensor (horizontal deita, vertical em pé sem esticar) e Girar manual;
girar/tela cheia sem reiniciar/pausar/perder tempo. Gestos: toque duplo ±10s
com indicação, arrastar busca com tempo, vertical esquerda brilho/direita
volume, pinça zoom. Formatos MP4/MKV/AVI/MOV/WEBM/TS/M2TS/FLV/WMV/3GP/MPEG,
vídeo H.264/H.265/VP9/AV1, áudio AAC/MP3/AC3/E-AC3/DTS/FLAC/Opus, legenda
embutida MKV e externa SRT/VTT/ASS/SSA; hardware primeiro (4K/8K), software
só sem suporte; streaming sem baixar inteiro, buffer, seek e continuar de
onde parou.

Motor — decisão ativa: libVLC principal de vídeo no Android nativo (motor
do VLC, maior compatibilidade de formatos/codecs/legendas, hardware
primeiro), Media3 para áudio em segundo plano. Alternativa registrada:
Media3 ExoPlayer + extensão FFmpeg como motor de vídeo, com troca somente
por teste real comprovado em aparelho nos dois sentidos (4K/HLS/DASH/PiP/
calor/bateria versus AVI/FLV/WMV/M2TS/DTS/legenda embutida), resultado
registrado e sem decisões contraditórias ativas. No Space web o motor é o do
navegador e AVI/FLV/WMV podem não tocar ali.

**Critério de saída:** os testes da seção 21 do documento de migração —
vertical de WhatsApp em pé/deitado, filme horizontal em tela cheia girando,
MKV/AVI/legenda, girar sem reiniciar, controles em 3 segundos, sem
miniplayer — com resumo do que mudou, motor escolhido e como testar.

## Fase 4.16 — Tela cheia, rotação e vídeo de câmera sem travar

Correção de comportamento investigando a causa, tela limpa, sem quebrar
Músicas/Online/Rádio/Fotos: requestFullscreen() no container (vídeo +
controles) direto no toque com catch e plano B CSS 100dvw × 100dvh fundo
preto escondendo navegação/miniplayer se a API falhar/for bloqueada;
webkitEnterFullscreen() no Safari iPhone; object-fit: contain;
fullscreenchange e sair sem reiniciar/perder tempo. Sem trava vertical;
deitar gira horizontal, levantar volta, vertical não força;
orientation.lock("landscape") só após tela cheia abrir, com catch, unlock()
ao sair; botão girar manual ao lado da tela cheia mesmo com rotação
automática desligada, plano B CSS girando o container inteiro. Nunca
remontar player/recriar URL/recarregar ao girar — mesmo elemento, só classe
CSS, tempo/estado mantidos. Câmera direto no player nativo com
createObjectURL, sem converter/comprimir/copiar; proibido canvas/base64/ler
inteiro/filtro/desfoque/sombra animada/backdrop-filter sobre o vídeo;
nativo hardware e não WebView nesse caminho, web elemento nativo; lista
preload="metadata", só player aberto carrega, revogar URL ao trocar/fechar;
pausar música/outro vídeo/miniaturas; progresso no máximo 4x/s; playsInline
e não reiniciar src. "Informações do vídeo" no menu ⋮ (nome, formato,
resolução, duração, tamanho, bitrate Mbps, codec ou "não informado", tela
cheia suportada, orientação, frames perdidos via getVideoPlaybackQuality);
aviso "Vídeo pesado para este player" com Modo leve e Abrir no player do
celular, sem prometer conversão. Manter sem autoplay, repetir ao terminar,
controles em 3 segundos.

**Critério de saída:** testes da seção 22 do documento de migração —
horizontal/vertical com rotação ligada/desligada, tela cheia, girar manual,
deitar/levantar, e câmera de pelo menos 1 minuto em 1080p e maior qualidade
com frames conferidos; tela cheia mesmo com API bloqueada e nada
reiniciando ao girar.

## Fase 5 — Publicação na Google Play

- Confirmar termos atuais das fontes (Radio Browser, Audius, Internet Archive,
  YouTube) e políticas da Play para serviço `mediaPlayback`, notificação e
  conteúdo de terceiros.
- Ícones/licenças conferidos (origem exata dos ícones atuais é a confirmar;
  trocar por conjunto com licença clara se necessário).
- AAB assinado gerado no CI com keystore em secret; ficha da loja, capturas,
  política de privacidade, formulário de segurança de dados (Data Safety)
  coerente com a conta/sincronização, email de suporte e página web de
  exclusão de conta publicados; trilha de teste fechado antes da produção, se
  aplicável à conta.
- Roteiro final de testes em aparelho real: rádio e música local, tela
  bloqueada, notificação, fone Bluetooth (gestos, botões, desconexão), abrir
  outro app, temporizador no prazo real, alarme, backup/restauração.

## Regras que valem para todas as fases

- Nada de segredo no código/repositório/pacote; só secrets do CI.
- Não afirmar teste em celular real do que foi testado só em emulador/CI.
- Cada fase entrega APK de teste + roteiro curto de teste no celular + lista do
  que continua limitado e por quê.
- Visual e regras aprovadas só mudam com motivo mostrado ao Warley.

## Decisão final registrada em 26/12/2026 — seguir para a versão nativa

Warley decidiu seguir para a versão nativa. PWA/exportação do Space foi
tentada e recusada neste ambiente (app com servidor, sem endereço público
permanente): não há ZIP de PWA, link nem APK daqui. Dentro do app ficaram
Versão 1.0.0 · 26/12/2026 no Sobre, manifest relativo e detecção de
atualização sem apagar playlists, histórico, favoritos nem configurações;
arquivos do celular são lidos localmente, sem upload, e a versão nativa
mantém essa regra.

**Próximo passo prático (antes da Fase 1):** exportar o backup pelo Meu
Player e guardar junto do ZIP; abrir o ambiente Android na nuvem (Google AI
Studio ou equivalente — Warley só tem celular); colar o prompt de
`04-PROMPT-NOVO-AMBIENTE.md` com pacote e backup; pedir **só a Fase 1**
(prova mínima instalável: abrir, rádio e música local, notificação com
capa/botões, tela bloqueada por 5 minutos, fone Bluetooth pausar/trocar,
abrir outro app sem parar, pausar ao desconectar o fone); gerar APK de
teste para instalar no celular; **só avançar às demais fases após a prova
passar no aparelho real**. Sem segredos no pacote; chaves/keystore como
secrets do CI.
