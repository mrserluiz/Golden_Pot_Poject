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

## SkinsRestorer 15.12.6 — JAR auditado (2026-12-08)
Assinaturas públicas verificadas com javap no JAR fornecido. SkinsRestorerProvider.get(), SkinsRestorer.getPlayerStorage(), PlayerStorage.getSkinOfPlayer(UUID), getSkinForPlayer(UUID,String) retornam Optional<SkinProperty> (a última pode lançar DataRequestException). PropertyUtils.getSkinTextureUrl(SkinProperty), getSkinTextureHash(SkinProperty), getSkinVariant(SkinProperty). SkinApplyEvent.getPlayer(Class<P>), getProperty(), isCancelled(); EventBus.subscribe(Object,Class<E>,Consumer<E>). Softdepend floodgate confirmado em plugin.yml.
Priorizar SkinsRestorer para resolver skin Java; Geyser para pixels Bedrock quando disponíveis. BetterModel permanece provedor de modelos/animações, não dependência obrigatória de captura. Não alterar propriedades do evento. Confirmar momento da aplicação efetiva e thread; capturar dados necessários e realizar download/decodificação/hash fora da thread principal, com limites, HTTPS e validação de origem. Hash da URL não substitui hash dos pixels. Preservar última PNG válida por UUID; fallback quando indisponível. Não armazenar assinaturas ou propriedades completas sem necessidade. Testar skins customizadas, slim, offline, Bedrock e Persona. Nenhum teste em execução realizado.

## Consolidação das auditorias relatadas na sessão
Registro de continuidade das inspeções anteriores; assinaturas completas e comportamento em execução ainda precisam ser revalidados antes de implementar adaptadores.

| Artefato fornecido | Descobertas relatadas |
|---|---|
| bettermodel-3.8.0-SNAPSHOT-553-paper.jar | SkinManager.complete/fallback/removeCache; SkinData.chest/head retornam representação visual, não PNG; BetterModel.model/limb/registry/eventBus; integração opcional SkinsRestorer |
| Geyser-Spigot.jar (2.12.1-SNAPSHOT) | SessionSkinApplyEvent: originalSkin, uuid, slim, bedrock, skin, geometry; connectionByUuid; eventos de packs por conexão |
| floodgate-spigot.jar (2.2.5-SNAPSHOT b141) | isFloodgatePlayer(UUID), getPlayer(UUID), getCorrectUniqueId, getJavaUniqueId, getXuid, isLinked, getDeviceOs, getInputMode, sendForm; SkinApplyEvent |
| craft-engine-geyser-extension-26.11.jar | GeyserNativeModels, GeyserModelDisplayManager, GeyserTextDisplayManager, GeyserItemRuntime, GeyserItemTints, GeyserItemRegistrationAdapter, GeyserElytraEquipment, GeyserGuiMenus, InventoryRefresh, GeyserBlockManager; classes internas não constituem API estável |
| Skript-2.17.1.jar | registerAddon(Class,String), syntaxRegistry(), loadModules(AddonModule...); futura integração por expressões, condições, efeitos e eventos |
| GeyserModelEngine-1.0.9.jar.OFF | BetterModelListener, BetterModelHandler, BetterModelEntityData, BetterModelPropertyHandler, BetterModelTaskHandler; dependências relatadas GeyserUtils e PacketEvents |
| GeyserModelEngineExtension-1.0.9.jar.OFF | referência histórica, API Geyser 2.7.0 relatada; manter desativada |
| SkinsRestorer.jar | ver auditoria acima |

Priorizar extensão oficial CraftEngine 26.11 (API Geyser 2.12.1 relatada). Não presumir suporte a armadura 3D feminina, recarga de PNG ou correção de balões, GUI e NPCs apenas pela existência das classes. Não reativar extensões OFF. Não depender de prefixo de nome Floodgate.
