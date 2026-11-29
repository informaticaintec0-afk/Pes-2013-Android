# PES 2013 Android — protótipo 0.1

Projeto Android inicial para validar a compilação e a tela cheia no aparelho.

## Estado atual
- Estrutura Android em Java criada.
- Activity em tela cheia imersiva.
- Área de referência 240x320 escalada proporcionalmente, sem deformação.
- JAR original guardado em `app/src/main/assets/original/` para análise posterior.
- GitHub Actions gera um APK de depuração.

**Importante:** este protótipo ainda NÃO executa o PES original. O motor Java ME ainda precisa ser analisado e adaptado; o JAR não é executável diretamente como aplicativo Android.

## Compilação
O workflow `.github/workflows/android.yml` executa `gradle assembleDebug` e publica o APK como artefato da execução do GitHub Actions.
