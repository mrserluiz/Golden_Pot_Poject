# API Discovery — GoldenPot Rebirth

## Regra
GoldenPot orquestra; provedores gerenciam e renderizam. Preferir API pública, depois integração documentada; reflexão apenas como último recurso versionado.

## CraftEngine 26.11 — descoberta documental
https://ce.gtemc.cn/api
https://github.com/Xiao-MoMi/craft-engine/releases
https://xiao-momi.github.io/craft-engine-wiki/configuration/item/data/
API pública: CraftEngineItems, CraftEngineBlocks, CraftEngineFurniture, CraftEngineImages. Somente pacote api é declarado estável. Equipamento usa equippable.asset_id; client_bound_data pode personalizar componentes visuais, mas suporte à armadura virtual não validado. Release 26.11 oferece extensão Geyser e workflow generate_bedrock_pack (.cedata). Priorizar essa ponte em vez de duplicar conversão. Pendente: verificar extensão instalada, API exata da versão, atualização de PNG/asset e publicação sem reload global.

## Geyser — descoberta documental
https://geysermc.org/wiki/geyser/api/
https://geysermc.org/wiki/geyser/packs/
SessionSkinApplyEvent permite alterar skin/geometria/capa; SessionLoadResourcePacksEvent seleciona packs na conexão; GeyserDefineResourcePacksEvent define packs gerais. Custom Items v2 e eventos de registro complementam lacunas. Não duplicar registros CraftEngine. Pendente: verificar build instalado, disponibilidade do evento, geometria e observadores reais.

## Próximas auditorias
BetterModel (modelos/tracker/DynamicUV), Floodgate (identidade), SkinsRestorer (skin efetiva), Terra2.0 (blocos/biomas), AeternumSeasons (estado térmico), Magic (itens/efeitos), Skript (expressões/eventos), Accessory (slots), Theosis (recursos e interface, confirmar versão), NPC e plugins de GUI (confirmar inventário instalado).
Para cada provedor registrar versão, dependência, licença, classes e assinaturas públicas, eventos, thread, ciclo de vida, limitações Java/Bedrock, testes e fallback. Nenhum adaptador novo validado ou implementado nesta auditoria.
