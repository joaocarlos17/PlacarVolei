# Placar de Vôlei (Android)

App simples de placar de vôlei, em tela cheia na horizontal.

## Como usar
- Toque no card **azul (Casa)** ou **vermelho (Visitantes)** para somar 1 ponto.
- Toque em **⋮ Ajustar** dentro de cada time para:
  - Diminuir 1 ponto
  - Diminuir 1 set
  - Zerar pontos deste time
- **Novo jogo** zera tudo (pede confirmação).

## Regras automáticas
- Set vai até 25 pontos com diferença de 2.
- 5º set vai até 15 pontos com diferença de 2.
- Partida termina com 3 sets vencidos.

## Gerar o APK
1. Instale o Android Studio (já traz o JDK e o Android SDK).
2. Abra a pasta `PlacarVolei` com **File > Open**.
3. Aguarde o Gradle sincronizar (na primeira vez baixa tudo, pode demorar).
4. Menu **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. O arquivo fica em `app/build/outputs/apk/debug/app-debug.apk`.
6. Copie o APK para o celular e instale (ative "instalar apps desconhecidos").

Sem dependências externas: só o framework Android e Kotlin.
