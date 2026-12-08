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

## Decisão de escopo — inventário expandido (2026-12-08)
Um único GoldenPot.jar. Inventory, Backpack, Accessories, Wardrobe, Anatomy, Wallet e Warps são módulos internos, não plugins separados. GoldenPot mantém dados e regras dos slots complementares e orquestra provedores; CraftEngine continua responsável pelos modelos e recursos visuais. Equipamento virtual significa slot lógico persistente por UUID, não entidade seguindo jogador. Renderização nativa sem entidades acompanhantes é objetivo ainda não validado.
Reservar um slot real do inventário vanilla para acesso ao menu EtherCraft e oferecer cinco slots extras de mochila persistente (ganho líquido de quatro). Posição e ícone ainda não definidos. Proteger acesso contra drop, transferência, morte, duplicação e conflitos com inventários por mundo; preservar item anterior na migração. Definir regras de morte, acesso e isolamento por mundo antes de implementar. Carteira e warps devem delegar aos provedores existentes. Investigar recuperação do Accessory 4.0.1, licença, código e migração antes de incorporar funcionalidades. Não criar plugins separados para roupas, acessórios ou menus. Prioridade imediata permanece POC morfologia e investigação de APIs; inventário expandido é escopo futuro. Nenhum código implementado nesta decisão.
