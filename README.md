# Meus Workflows n8n

App instalável (PWA), sem anúncios, para acompanhar os workflows do meu n8n
self-hosted pelo celular: lista com ligado/desligado, últimas execuções e
interruptor para ligar/desligar.

## Como usar

1. No n8n, crie uma chave em **Configurações > API n8n**.
2. Abra o app, cole o endereço do n8n e a chave. A chave fica guardada só no
   aparelho (localStorage), nunca neste repositório.
3. No Chrome do celular: menu ⋮ > **Instalar app** (ou Adicionar à tela
   inicial). Vira um ícone e abre em tela cheia.

## Hospedagem

O app é servido pelo próprio n8n (webhooks `app-workflows`,
`app-workflows/manifest.webmanifest`, `app-workflows/sw.js` e
`app-workflows/icon.svg`), no mesmo domínio da API — assim não há bloqueio de
CORS e nada de chave trafega para terceiros. Este repositório guarda o
código-fonte (`index.html`, `manifest.webmanifest`, `sw.js`, `icon.svg`).

Executar workflow manualmente pela API pública do n8n não é possível para
gatilhos agendados; nesses casos o botão abre o workflow no n8n.

## APK Android

A pasta `android/` tem uma casca nativa fina (WebView) que abre o app servido
pelo n8n. O GitHub Actions (`.github/workflows/build-apk.yml`) compila o APK a
cada mudança em `android/` e publica em **Releases > APK mais recente**
(`workflows-n8n.apk`). É um APK de debug, assinado com a chave de debug:
instala direto no celular (permitindo fontes desconhecidas), sem Play Store.
