# Comparação de caminhos para virar app Android instalável

Contexto decisivo: **o Warley só tem celular**, sem computador ou notebook.
Portanto, qualquer caminho precisa funcionar com desenvolvimento e compilação
na nuvem: o agente/ambiente novo escreve o código, um serviço de CI compila e
gera um **APK de teste** para instalar no celular e, depois, um **AAB assinado**
para a Google Play. Sem Android Studio local. A assinatura (keystore e senhas)
fica como secret do CI, nunca no repositório nem neste pacote.

Objetivo inegociável da migração: aparecer como os outros apps de música na
tela bloqueada, no painel de mídia e na notificação; continuar tocando ao
abrir outro app; responder ao fone Bluetooth. Isso exige player nativo com
Media3/ExoPlayer e `MediaSessionService` + serviço em primeiro plano do tipo
`mediaPlayback`, nos dois caminhos abaixo. A diferença é onde moram as telas.

## Caminho A — Casca Android reaproveitando telas web + player nativo Media3

As telas atuais (HTML/CSS/JS) rodam dentro de uma WebView no app Android, e um
serviço nativo Media3/ExoPlayer toca música local, rádio e catálogo, expondo
notificação, tela bloqueada e comandos de fone. Uma ponte (bridge) liga os
botões da tela ao controlador nativo e devolve estado (tocando, posição,
buffering, metadados) para a interface.

- **Reaproveitamento**: alto nas telas e regras já aprovadas — mas atenção: o
  código-fonte do Space **não foi exportável** (ver arquivo 01). Sem o código,
  “reaproveitar as telas” significa recriar as telas web a partir da
  documentação, o que reduz bastante a vantagem. Se um dia o código aparecer,
  este caminho ganha força.
- **Qualidade do player**: o áudio em si pode ser tão bom quanto o nativo
  (Media3), desde que **toda** reprodução passe pelo serviço nativo e nada
  toque dentro da WebView. Riscos: sincronização tela↔serviço, equalizador/
  visualizador (precisam migrar para o lado nativo ou virar ponte), arquivos
  locais (acesso a arquivos e permissões pelo lado nativo), YouTube (player
  oficial continua web e visível, fora do serviço de mídia).
- **Esforço**: menor para chegar a algo instalável se o código web existir;
  sem código, esforço parecido com reescrever, mais a complexidade permanente
  da ponte.
- **Manutenção**: duas camadas para sempre (web + nativo + ponte). Cada função
  nova de áudio precisa atravessar a ponte. Atualizações de WebView/Android
  podem quebrar comportamentos de fundo.
- **Risco Google Play**: médio. App que é “só um site dentro de WebView” pode
  enfrentar questionamento de qualidade/funcionalidade mínima; com player
  nativo real, notificações e uso offline de arquivos locais, o risco cai, mas
  continua existindo a percepção de casca. Políticas atuais devem ser
  confirmadas na publicação.

## Caminho B — Reescrever em Kotlin com Jetpack Compose + Media3

App Android nativo de verdade: telas em Jetpack Compose seguindo o visual e os
fluxos documentados, player Media3/ExoPlayer com `MediaSessionService`,
notificação de mídia, foco de áudio, pausa ao desconectar fone/Bluetooth,
dados locais (banco do app) e importação do backup exportado do Space.
YouTube continua pelo player oficial incorporado e visível, fora do serviço de
mídia, pausando ao sair da tela.

- **Reaproveitamento**: não reaproveita código de tela, mas reaproveita tudo o
  que realmente importa e está neste pacote: decisões, fluxos, regras, visual,
  dados via backup e estações iniciais. Como o código do Space não saiu, a
  perda prática é pequena.
- **Qualidade do player**: máxima e mais simples de garantir — uma única
  sessão de mídia nativa para música local, rádio e catálogo; comandos de
  fone/notificação/tela bloqueada chamando o mesmo controlador; equalizador e
  efeitos no caminho nativo quando aplicável.
- **Esforço**: maior no início para recriar todas as telas — por isso o plano
  em fases manda provar primeiro o mínimo instalável (fase 1) e só depois
  portar o resto, sem tentar clonar o app inteiro de uma vez.
- **Manutenção**: uma camada só, ferramentas oficiais, evolução mais limpa
  (widgets, Android Auto no futuro, etc., se um dia quiser).
- **Risco Google Play**: menor. É o formato esperado de um app de música:
  serviço `mediaPlayback` declarado, permissão de notificação pedida na
  primeira reprodução, sem permissão de Bluetooth desnecessária. Continuam
  valendo as regras de conteúdo: só transmissões públicas, YouTube oficial sem
  segundo plano/download, licenças do catálogo respeitadas.

## Comparação resumida

| Critério | A: Casca web + Media3 | B: Kotlin/Compose + Media3 |
|---|---|---|
| Reaproveitamento | Alto **se** houver código web; hoje o código não foi exportável | Reaproveita decisões/dados/documentação, não código |
| Qualidade do player | Boa no áudio, frágil na sincronização tela↔serviço | Melhor e mais previsível |
| Esforço inicial | Menor com código; parecido sem código, + ponte | Maior, mitigado pelo plano em fases |
| Manutenção | Duas camadas + ponte para sempre | Uma camada nativa |
| Risco Google Play | Médio (percepção de casca) | Menor |
| Só com celular (CI na nuvem) | Funciona: CI gera APK/AAB | Funciona: CI gera APK/AAB |
| Bluetooth/tela bloqueada | Depende de nada tocar na WebView | Caminho natural do Media3 |

## Recomendação

**Recomendo o caminho B: Kotlin com Jetpack Compose + Media3, desenvolvido e
compilado na nuvem, com APK de teste instalado no celular do Warley a cada
fase e AAB assinado só na publicação.**

Motivo: o ponto que motivou a saída do Space é justamente o comportamento de
app de música nativo (tela bloqueada, notificação, fone Bluetooth, continuar
tocando ao abrir outro app). Esse comportamento é o caminho natural do Media3
nativo e o ponto frágil de uma casca web. Como o código-fonte do Space não
pôde ser exportado, a casca perderia sua maior vantagem (reaproveitar telas
prontas) e manteria seu maior custo (ponte e manutenção dupla). Não é a escolha
“mais fácil” no curto prazo; é a que não trava fone, tela bloqueada nem
publicação. O esforço é controlado pelo plano em fases: primeiro a prova
mínima instalável, depois o restante das telas.

Condição para rever: se um dia o código-fonte completo do Space for obtido e
estiver limpo, vale reavaliar a casca para acelerar telas secundárias — mas o
player continuaria obrigatoriamente nativo Media3, com nada tocando na WebView
(exceto o YouTube oficial visível).
