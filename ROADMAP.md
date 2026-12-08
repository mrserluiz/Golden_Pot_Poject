# Roadmap

- 0.2.1-preview — Origins: GoldenPotGen existente.
- 0.3.0 — Rebirth: núcleo unificado, adaptadores, captura de skins Java/Bedrock, cache, prova de conceito feminina da Zio.
- 0.4.0 — Wardrobe: roupas, acessórios e armaduras.
- 0.5.0 — Heritage: orelhas, chifres, asas e caudas.
- 0.6.0 — Spectrum: expansão de adaptadores e gerenciamento universal.
- 1.0.0 — Rainbow: plataforma consolidada.

## Critérios de aceitação Rebirth

- [ ] Inspecionar código legado e CraftEngine 26.11.
- [ ] Confirmar compatibilidade com Geyser instalado.
- [ ] Capturar duas skins distintas, preservar UV e alpha.
- [ ] Gerar equipamento Java sem alterar inventário real.
- [ ] Testar geometria Bedrock em sessão, inclusive visão própria e de terceiros.
- [ ] Validar animações, armaduras, troca de mundo, reconexão e restauração.
- [ ] Medir desempenho mobile e evitar regressões nos packs existentes.

Versões futuras são metas, não releases publicadas.

## Ordem de execução revisada
1. Recuperar legado e criar cache de PNG por UUID (iniciado, isolado).
2. Captura de skin efetiva no login, incluindo Floodgate/SkinsRestorer; I/O assíncrono e deduplicação de tarefas.
3. Compilador de textura CraftEngine a partir do template Zio, preservando dados geométricos e alpha; validar duas skins.
4. Publicação transacional de packs e controle de disponibilidade por observador; fallback padrão.
5. Adaptador Bedrock: oferta no login, versão de manifesto e teste de registro de equipamento; investigar geometria nativa em paralelo.
6. Equipamento virtual, prioridade corpo/roupa/armadura, testes de inventário e desempenho.

## Limite de responsabilidade — decisão de projeto
GoldenPot é um orquestrador e ponte de interoperabilidade, não um gerenciador proprietário de modelos nem motor de renderização. Decide o que, onde, quando, para quem e por que utilizar recursos; delega registro, compilação, gerenciamento visual e renderização ao plugin especializado (CraftEngine para equipamentos/modelos, BetterModel para modelos animados, Geyser para tradução Bedrock). Pode preparar dados de entrada, cache de skins por UUID e PNGs derivados necessários à integração, mas não substituir o pipeline do provedor. Publicação de packs deve utilizar o provedor responsável sempre que possível. Recursos faltantes são adaptados somente quando não houver funcionalidade equivalente. Para morfologia feminina, GoldenPot seleciona o modelo/estado e fornece dados da skin; CraftEngine valida e gerencia o recurso visual. Investigar APIs antes de implementar qualquer pipeline paralelo. O gerador legado permanece preservado, não é a arquitetura padrão de Rebirth.
