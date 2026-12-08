# Checkpoint — GoldenPot Rebirth — 2026-12-08

## Identidade e decisões
GoldenPot é o maestro/general de recursos: Universal Resource Orchestrator & Compatibility Bridge. Um JAR com adaptadores opcionais. Decide o que, onde, quando, para quem e por quê; CraftEngine gerencia modelos/equipamentos, BetterModel animações, Geyser tradução. Não duplicar motores, registros ou pipelines. Preservar Python Golden Pot v0.3 e GoldenPotGen 0.2.1-preview. Rebirth 0.3.0 ainda em desenvolvimento.

## Raciocínio e evolução
1. POC Zio: armadura 3D Toolbox CraftEngine com breasts e breasts Layer, UV vanilla 64x64; movimento e NPC Java relatados como satisfatórios; textura fixa Zio, não skin individual. Shader de equipamento não tem acesso comprovado à textura original do jogador. CMD sozinho não seleciona modelo de armadura equipada; investigar equippable.asset_id.
2. BetterModel DynamicUV usa regiões e camadas RGB/COMPLEX_ARGB para itens transformados; não implica suporte a tint em armadura vestida. Preferir PNG derivada e provedor especializado.
3. Terra2.0: cache, PNG, manifesto, transporte por sessão e reenvio de chunks; não comprova download de novos PNGs Bedrock durante sessão.
4. Geyser: SerializedSkin e SessionSkinApplyEvent oferecem alternativa experimental de geometria; não substituir corpo inteiro nem presumir compatibilidade com armadura/animações. Priorizar extensão oficial CraftEngine.
5. Decisão do usuário: primeira entrada usa textura padrão; guardar PNG por UUID, comparar pixels SHA-256 a cada login, substituir arquivo somente se mudou. Java pode receber pack complementar em sessão; Bedrock no próximo login de cada observador. Manter último recurso válido em caso de falha. GoldenPot prepara dados e solicita aplicação; provedor visual gerencia recursos.
6. SkinsRestorer fornece URL de skin Java; Geyser fornece dados Bedrock quando disponíveis; Floodgate identifica UUID/plataforma. BetterModel não precisa ser dependência obrigatória de captura.

## Regras de morfologia
Preservar skin, hitbox, animações, inventário e atributos. Sem entidade extra como objetivo. UUID female; volume apenas tórax, sem diferença de gameplay. Estados mutuamente exclusivos: female_armor > female_clothing > female_body. Corpo visual sem proteção/desgaste e ícone invisível. Cada armadura feminina é autorada manualmente; anatomia racial independente, roupa ocultada apenas no slot ocupado por armadura. Cabeça: orelhas/chifres; peito: asas; cintura/pernas: cauda; pés reservados. Não alterar equipamento real sem mecanismo seguro de restauração.

## Estado do código
SkinCache.java criado, isolado, PNG por UUID e hash de pixels, escrita atômica. Não compilado, não conectado ao login. Nenhum novo adaptador validado, JAR ou release gerado; servidor não alterado. Auditorias anteriores são estáticas/relatadas, não testes de execução. Ver [API Discovery](API_DISCOVERY.md), [pesquisa](REBIRTH_RESEARCH.md), [arquitetura](../ARCHITECTURE.md), [roadmap](../ROADMAP.md).

## Próxima sessão — ordem obrigatória
- Confirmar APIs exatas do CraftEngine 26.11 e extensão Geyser: registro/validação de asset, atualização de PNG, publicação pelo provedor, suporte a equipamento virtual por observador; verificar se extensão está ativa.
- Compilar/testar SkinCache, tratar falhas e concorrência; definir retenção de skins, captura assíncrona e identidade Floodgate.
- Implementar núcleo e adaptadores opcionais SkinsRestorer/Floodgate/Geyser; validar duas skins e mudanças no login.
- Implementar ponte CraftEngine apenas após identificar contrato suportado; fallback padrão, revisão de modelo e disponibilidade por cliente.
- Testar Bedrock no próximo login, inclusive observadores, animações, armaduras, inventário e mobile. Geometria nativa é alternativa experimental.
- Command Center proposto: /gp status, adapters, resources, skin status/refresh, anatomy female/reset, diagnose, reload. Integração Skript posterior; nenhuma sintaxe implementada.

## Critério de continuidade
Não avançar para pipeline próprio se provedor já atende. Registrar versão, assinatura, thread, lifecycle, limitações, licença, testes e fallback por adaptador. Atualizar este checkpoint a cada decisão/teste relevante.

## Decisão de escopo — inventário expandido (2026-12-08)
Um único GoldenPot.jar. Inventory, Backpack, Accessories, Wardrobe, Anatomy, Wallet e Warps são módulos internos, não plugins separados. GoldenPot mantém dados e regras dos slots complementares e orquestra provedores; CraftEngine continua responsável pelos modelos e recursos visuais. Equipamento virtual significa slot lógico persistente por UUID, não entidade seguindo jogador. Renderização nativa sem entidades acompanhantes é objetivo ainda não validado.
Reservar um slot real do inventário vanilla para acesso ao menu EtherCraft e oferecer cinco slots extras de mochila persistente (ganho líquido de quatro). Posição e ícone ainda não definidos. Proteger acesso contra drop, transferência, morte, duplicação e conflitos com inventários por mundo; preservar item anterior na migração. Definir regras de morte, acesso e isolamento por mundo antes de implementar. Carteira e warps devem delegar aos provedores existentes. Investigar recuperação do Accessory 4.0.1, licença, código e migração antes de incorporar funcionalidades. Não criar plugins separados para roupas, acessórios ou menus. Prioridade imediata permanece POC morfologia e investigação de APIs; inventário expandido é escopo futuro. Nenhum código implementado nesta decisão.

## Core preview
New source entrypoint RebirthPlugin and provider-independent lifecycle registry added; /gp status and adapters diagnostic only. Legacy source and dist preserved; no pack generation or inventory changes in new entrypoint. Standalone smoke test added, not yet executed in this commit. Build and runtime validation pending. See CORE.md.
