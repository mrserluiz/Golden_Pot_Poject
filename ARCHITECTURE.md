# GoldenPot — arquitetura proposta

Um único JAR Paper 26.3 (Java 25), com módulos internos: Core (registros e UUID), Resources (packs), Generator (PNG/modelos/mappings), Bridge (transporte), Skin (UV e cache), Anatomy (morfologia), Wardrobe (roupas), Compatibility (adaptadores), Cache e Diagnostics.

Adaptadores opcionais: CraftEngine, BetterModel, Geyser, Floodgate, Terra2.0, AeternumSeasons, Magic, Skript, SkinsRestorer e Accessory. Detectar disponibilidade e versão; falhas devem desativar somente a integração afetada. Não substituir funções já atendidas por outro plugin.

Java: testar geração de texturas de equipamentos 3D CraftEngine, asset_id por hash e distribuição complementar. Bedrock: investigar geometria de skin nativa via Geyser e mappings de recursos previamente carregados. Não assumir recarga de PNG em sessão.

Anatomia: preservar skin, hitbox e animações; sem entidades adicionais como objetivo. Morfologia por UUID, independente de atributos de jogo. Prioridade visual do peito: armadura > roupa > corpo. Armadura oculta roupa apenas no slot correspondente; anatomia racial independente. Preservar inventário real.

Processamento sob demanda, cache por conteúdo, operações assíncronas de I/O, transporte no event loop apropriado, sem polling por tick desnecessário. Preservar packs de terceiros, detectar conflitos, validar antes de publicar e manter rollback. O aplicativo Python existente permanece disponível; eventual integração é futura.

## Persistência de skins — decisão 2026-12-08
UUID Bukkit estável (incluindo Floodgate), nunca nome. Uma PNG fonte por UUID e uma saída por variante necessária, substituídas em vez de acumular versões. SHA-256 dos pixels RGBA normalizados detecta mudanças a cada login; registrar também versão do modelo/UV. Falha de captura preserva último recurso válido. Primeiro acesso usa textura padrão explicitamente não personalizada. Java: publicar pack complementar e aguardar confirmação de carregamento de cada observador. Bedrock: disponibilizar no próximo login de cada observador, com manifesto/cache atualizado; novos registros de itens podem exigir reinício, a investigar. Não prometer que o relog do dono atualiza observadores já conectados. Geometria nativa Bedrock permanece investigação paralela. Não reter skins de jogadores sem necessidade; definir política de limpeza e acesso antes de ativar captura.
