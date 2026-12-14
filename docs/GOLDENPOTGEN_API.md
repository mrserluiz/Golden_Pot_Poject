# GoldenPotGen API — Maestro

> **AVISO DE SEGURANÇA — SOMENTE PARA ESTUDO (BK):** O JAR legado `GoldenPotGen-0.2.0-preview.jar` deve ser mantido exclusivamente como referência histórica para análise estática. **Não instalar, executar, distribuir como versão utilizável, nem incorporar ao Maestro**, devido aos riscos de segurança identificados. A futura API complementar deverá ser reconstruída a partir de código legítimo auditado, sem reutilizar o binário legado. A restrição aplica-se ao JAR antigo, não ao conceito da nova API.

Status: contrato proposto, não implementado. Decisão de 13/12/2026.
## Responsabilidade
Módulo interno do único GoldenPot.jar. CraftEngine e outros provedores especializados têm prioridade. GoldenPotGen complementa entregas não suportadas, sem duplicar registros ou substituir provedores indiscriminadamente.
## Contrato proposto
1. Receber solicitação de recurso com identidade estável, plataforma, tipo e requisitos.
2. Consultar capacidades do provedor especializado; distinguir indisponibilidade, incompatibilidade e falha transitória.
3. Se necessário, selecionar fallback GoldenPotGen; validar assets, mappings, conflitos, dependências e versão antes de publicar.
4. Preparar recursos Java e Bedrock separadamente, delegar publicação ao provedor quando possível, preservar pack acumulativo e permitir rollback.
5. Retornar estado, motivo, provedor escolhido e diagnóstico. Cache por conteúdo; I/O assíncrono, operações de servidor/event loop nas threads apropriadas. Não prometer atualização em sessão Bedrock.
## Integrações
CraftEngine, Geyser, Floodgate, BetterModel e demais adaptadores conforme contratos verificados. AtherAnvil e GuiBridge podem solicitar recursos pela API, sem dependência de outro JAR. Assinaturas Java, lifecycle, testes e compatibilidade Paper 26.3 ainda pendentes.
## BK — inventário histórico
Arquivo original: GoldenPotGen-0.2.0-preview.jar
Tamanho: 1726480 bytes
SHA-256: cfc9b6785d3ffb04d9e56712666f5eb1e3cbd2425d5f6b1b13ef9100fdf578a6
plugin.yml: API 1.21.11; main br.com.ethercraft.goldenpot.GoldenPotGen; comando gpg; softdepend Geyser-Spigot, floodgate, CraftEngine, Oraxen, Nexo.
Classes Resources e BedrockBridge presentes. Contém também com.thiccindustries.debugger (Debugger, Injector, DWeb). Não executar nem incorporar o binário sem auditoria. Recuperar fonte legítima e reconstruir limpa. A presença das classes não comprova comprometimento em execução.
**BK documental somente:** binário original não publicado neste commit; conector disponível aceita arquivos UTF-8, não upload de JAR. Manter original em armazenamento privado/quarentena. Não é release instalável.
Referência: [relatório Maestro](ATHERANVIL_MAESTRO_2026-12-13.md).
