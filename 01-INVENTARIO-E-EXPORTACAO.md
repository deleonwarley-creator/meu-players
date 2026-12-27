# Inventário e exportação — o que saiu do Space e o que não saiu

## Resultado da tentativa de exportação

O Meu Player roda hoje como **Space web fullstack** do Muse (página + ações de
servidor + banco de dados do próprio Space). Não é app Android instalável e não
há Java, Android SDK, adb nem Gradle neste ambiente.

Tentativas e limites encontrados:

- **Exportação para arquivo único (HTML)**: recusada pela plataforma. Motivo
  informado: um Space fullstack tem comportamento fora da página (servidor e
  dados), então não pode ser salvo como um único arquivo HTML autocontido.
  Essa exportação só existe para Spaces estáticos.
- **Código-fonte completo**: não foi possível baixar pelas ferramentas
  disponíveis. Não há botão de download do código do Space acessível aqui, e
  os arquivos internos do artifact não são lidos nem editados diretamente.
- **Ícones e imagens internos**: idem — não exportáveis pelas ferramentas
  disponíveis. O visual usa principalmente tiles coloridos gerados com
  iniciais/ícone musical (sem depender de imagens externas), então a perda
  prática é pequena: o padrão visual está descrito no documento de migração.
- **Dados iniciais exatos** (seed completo): não exportáveis. O que é conhecido
  e está registrado neste pacote: as 3 estações SomaFM pré-cadastradas a pedido
  do Warley e as 6 faixas demo geradas por Web Audio (nomes citados na
  conversa: Brisa da Manhã, Rio Calmo, Estrada Aberta, Mar Aberto; os demais
  nomes são **a confirmar no app**).

Conclusão honesta: **este ZIP não contém o código do app**. Ele contém a
documentação completa para reconstruir/migrar sem perder o trabalho de
decisão, mais o caminho para os dados (backup pelo app).

## Se um dia houver acesso ao código, peça/baixe nesta ordem

1. Código-fonte completo do cliente (telas, player, fila, equalizador,
   temporizador, visualizador) e do servidor (ações de busca de rádio,
   catálogo, YouTube, backup, nome da música na rádio).
2. Esquema do banco de dados e migrações (tabelas listadas no documento de
   migração) e o código de exportação/importação de backup.
3. Ícones, imagens e qualquer fonte embutida, com suas licenças.
4. Dados iniciais (seed): estações pré-cadastradas, playlists fixas e faixas
   demo.
5. Configuração de build e instruções de execução, sem segredos (segredos vão
   para variáveis de ambiente/secrets, nunca no pacote).
6. Um backup real exportado pelo app, para conferir o schema exato das chaves.

## Passo a passo: exportar o backup pelo próprio app (faça antes da troca)

1. Abra o **Meu Player** no app Muse.
2. Toque em **Mais** (navegação inferior) e abra **Configurações**.
3. Procure a área de **backup** (exportar backup / compartilhar) e toque em
   exportar.
4. Salve o arquivo gerado em lugar seguro: nuvem pessoal, e-mail para si mesmo
   ou outro aparelho. Não deixe só na pasta de downloads do celular.
5. Se possível, teste a restauração em seguida (importar o mesmo arquivo) para
   confirmar que o backup abre — o app já teve exportar → apagar item →
   restaurar testado no ambiente de desenvolvimento, mas a confirmação com os
   seus dados reais é sua.

Observação: arquivos de áudio importados do celular (MP3/WAV etc.) ficam
guardados **no próprio aparelho** (armazenamento local do navegador/app), sem
envio para a internet. O backup exportado guarda os dados do app (playlists,
favoritos, estações, ajustes, histórico etc.); se os arquivos de áudio em si
entram ou não no backup é **a confirmar a partir de um backup real** — por
segurança, mantenha também os arquivos originais no celular.

## Estações iniciais conhecidas (pré-cadastradas a pedido do Warley)

Em **Minhas estações**, já cadastradas para teste:

- SomaFM Groove Salad — https://ice5.somafm.com/groovesalad-128-mp3
- SomaFM Groove Salad 2 — https://ice5.somafm.com/groovesalad2-128-mp3
- SomaFM Groove Salad Classic — https://ice5.somafm.com/gsclassic-128-mp3

São transmissões públicas; o app não baixa, grava nem redistribui o conteúdo.

## Como rodar a versão web fora do Space (quando houver código)

Sem o código-fonte, não há como rodar a versão web fora do Space hoje. Quando
o código estiver disponível, o caminho esperado é:

1. Instalar as dependências do projeto (gerenciador de pacotes indicado no
   próprio código — **a confirmar no código**).
2. Configurar variáveis de ambiente (sem segredos no repositório): endereços
   das APIs públicas e, se houver, chaves via ambiente.
3. Subir o servidor de desenvolvimento e abrir a página no navegador do
   celular ou computador.
4. Importar o backup exportado do Space para recuperar playlists, favoritos,
   estações e ajustes.
5. Para publicar: hospedar cliente + servidor juntos (o app depende das ações
   de servidor para busca de rádio/catálogo/YouTube e backup), sempre em
   HTTPS, porque as transmissões aceitas são somente HTTPS.

Limites conhecidos da versão web que a migração Android deve resolver: sem
serviço nativo de mídia, tela bloqueada/painel de mídia/fone Bluetooth dependem
do Android e do app que abre o Space (a Media Session da web está correta como
reserva, mas não garante o comportamento de um app de música nativo); não há
proxy de streaming neste ambiente (as ações do Space retornam dados, não
repassam áudio), então estações que bloqueiam reprodução fora do site oficial
mostram erro honesto com “tentar novamente” e “abrir fora do app”.
