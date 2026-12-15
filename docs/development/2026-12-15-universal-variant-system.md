# GoldenPot — Universal Variant System
Data: 2026-12-15 | Estado: proposta de arquitetura, não implementada.

## Diretriz
GoldenPot é o maestro: coordena onde, quando e qual representação usar. CraftEngine e BetterModel continuam responsáveis pelos recursos visuais; plugins de origem mantêm a autoridade funcional. A conversão manual item por item deixa de ser o objetivo central quando o workflow CraftEngine/Geyser já consegue automatizá-la.

## Variantes
Separar identidade funcional de identidade visual. Uma espada, móvel, bloco ou criatura pode ter múltiplas aparências sem duplicar sua lógica.
- ItemAdapter: preferir minecraft:item_model quando compatível; CMD como alternativa. Preservar PDC, atributos, encantamentos, durabilidade, componentes e identificação do plugin. Não alterar CMD ou item_model se o plugin os usar como identidade sem adaptador validado.
- BlockAdapter: CraftEngine registra variantes de estados/modelos com comportamento compartilhado. Preservar colisão, hitbox, resistência, interação, inventários e persistência. Para móveis, investigar troca visual sem recriar a instância funcional.
- EntityAdapter: BetterModel representa variantes de mobs; plugin de origem controla IA, vida, habilidades e loot. Seleção por bioma, dimensão, estação, raridade ou escolha do jogador; integração futura Terra2/AeternumSeasons.
- VariantSystem: seleção, persistência e aplicação por adaptadores; fallback original, validação de compatibilidade e reversibilidade. Nome e interfaces são propostas.

## Packs
EtherTexture/assets é biblioteca de origem; CraftEngine importa a pasta EtherTexture via merge-external-folders, mantendo BetterModel e CustomNameplates como ZIPs externos. Java recuperado após corrigir a importação e indentação. /ce reload all para fluxo Java; /ce workflow ethercraft-bedrock para conversão sob demanda. Variantes já registradas podem ser alternadas sem regenerar pack se o protocolo e o adaptador suportarem a troca; novos recursos exigem geração e distribuição. Bedrock requer mapeamentos prévios e testes de sessão/reconexão.

## Histórico e pendências
EtherFix-03 recuperou renderização geral Bedrock; FloraFix-01 recuperou Fairy Flower segundo teste do usuário. Catálogos EtherMóveis, Natal e EtherUI reorganizados. DecorFix-01 restringiu candelabros e cestas a encaixes centrais e rotações fixas; Java normal. Bedrock apresenta fantasmas após remoção, desaparecendo ao reconectar: investigar despawn/RemoveEntityPacket e IDs na extensão, sem regenerar pack como primeira medida. Theosis 1.3 usa ItemDisplay BASE e CRYSTAL animado na bigorna arcana; Bedrock mostra bigorna flutuante não coletável. Investigar tradução e futura ponte visual GoldenPot/CraftEngine sem alterar durabilidade, receitas ou mecânicas Theosis. Causas exatas ainda não confirmadas.

## Ordem de implementação
1. Auditar APIs e identificação funcional dos itens; protótipo de duas variantes de um item, teste Java/Bedrock e persistência.
2. Móveis: troca de acabamento preservando instância e interações; resolver fantasmas antes de ampliar.
3. Blocos sólidos: estados e migração segura, sem perda de dados.
4. Mobs animados: troca de modelo preservando entidade e animação.
5. Integrar seleção contextual e registrar testes de regressão.
Não há build nova nem alteração de servidor neste registro. Reobter JARs expirados quando necessário.
