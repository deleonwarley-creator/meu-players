# Meu Player — Fase 1 (prova mínima instalável)

Este pacote é só a prova do player: rádio SomaFM, música local, notificação,
tela bloqueada e fone Bluetooth. Sem outras telas.

## Como subir no GitHub pelo celular

1. Baixe o ZIP e extraia no celular.
2. Abra o seu repositório do Meu Player no navegador.
3. Toque em **Add file > Upload files**.
4. Selecione **o conteúdo extraído** (pastas `app` e `.github` e os arquivos
   da raiz), não o ZIP fechado. Os arquivos precisam ficar na raiz do
   repositório, mantendo as pastas.
5. Confirme o envio (Commit changes).
6. Confira se existe `.github/workflows/android-debug.yml`. Se a pasta
   `.github` não subir pelo navegador do celular, crie o arquivo pelo
   GitHub em **Add file > Create new file**, com o nome
   `.github/workflows/android-debug.yml`, e cole o conteúdo dele.

Não suba seu backup pessoal nem nenhuma senha/chave para o GitHub.

## Como gerar e baixar o APK

1. No repositório, abra a aba **Actions**.
2. Abra a execução **Android Fase 1 (APK de teste)** mais recente. Se não
   houver nenhuma, toque em **Run workflow**.
3. Espere ficar verde. Se ficar vermelho, abra o passo que falhou, copie a
   mensagem de erro e mande para revisão antes de mudar qualquer coisa.
4. Na execução verde, em **Artifacts**, baixe **meu-player-fase1-apk**.
5. Extraia o ZIP baixado e toque em `app-debug.apk` para instalar. O
   Android pode pedir permissão para instalar apps do navegador/arquivos:
   permita só para esta instalação.

## Teste de aceite (só avance depois de passar)

1. Tocar a rádio SomaFM e uma música do celular.
2. Bloquear a tela por 5 minutos: continua tocando.
3. Pausar, retomar e trocar pelo fone Bluetooth e pela tela bloqueada.
4. Abrir outro aplicativo: a música não para.
5. Desconectar o fone/Bluetooth: pausa na hora e não retoma sozinho.
6. Na rádio, pausar e retomar volta para o ao vivo.
