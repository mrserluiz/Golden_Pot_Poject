# Model & Skin System — decisões de 2026-12-15

Complementa [Universal Variant System](2026-12-15-universal-variant-system.md).

## Decisões
- Separar Model (geometria, UV, ossos, animações), Skin (textura), Behavior (mecânica original) e Variant (associação).
- Manter um único modelo-fonte Blockbench por família de geometria compatível, com múltiplas texturas PNG. Evitar duplicação manual de modelos e animações. Inspirado nas variantes de cavalos vanilla.
- Primeiro protótipo: entidade POLAR_BEAR e geometria do urso polar como base; variantes polar (vanilla), brown (marrom) e black (negro). Panda permanece espécie vanilla independente, não variante do urso polar.
- Preservar IA, vida, hitbox, movimentação e comportamento da entidade original. Preferir renderização vanilla para a variante polar, sem representação adicional quando possível.
- Selecionar variante no nascimento por bioma real Terra2 ou solicitação explícita; persistir a variante, sem mudar automaticamente ao cruzar biomas. Configurar spawn florestal separadamente. Floresta temperada para marrom e floresta densa para negro são regras iniciais propostas, configuráveis.
- GoldenPot coordena; BetterModel é candidato a renderizador de mobs. CraftEngine continua responsável pelos recursos de itens/blocos/móveis.

## Contrato conceitual
`GoldenPot.setVariant(entity, "bear:brown")`, `setModel` e `setSkin` são propostas, não APIs existentes.

## Validação e fallback
Investigar importação de múltiplas texturas do Blockbench, seleção de skin por instância e troca em execução no BetterModel, persistência e compatibilidade Java/Bedrock sem mods obrigatórios. Se o renderizador exigir registros separados, gerar automaticamente variantes a partir do modelo-fonte único durante build do pack; não duplicar manutenção autoral. Não presumir que troca dinâmica nativa de textura de POLAR_BEAR seja suportada pelo protocolo Java vanilla. Testar animações, hitbox, despawn, reconexão e coexistência de variantes. JARs expirados deverão ser reenviados para auditoria.

Estado: decisões de arquitetura registradas; implementação e compatibilidade ainda não validadas. Nenhuma alteração de servidor.
