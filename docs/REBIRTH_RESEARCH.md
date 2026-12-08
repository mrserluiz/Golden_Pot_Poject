# Investigação Rebirth — 2026-12-08

## Terra2.0
[Documentação Bedrock](https://github.com/mrserluiz/Terra2.0/blob/main/docs/BEDROCK_BIOMES.md). BedrockVisualPack gera PNGs e manifesto determinístico; GeyserPositionTransport usa connectionByUuid, executeInEventLoop e sendUpstreamPacket. A ponte nativa atualiza traduções de biomas por sessão e reenvia chunks. O pack é oferecido no login; não há comprovação de download de PNG novo durante sessão. Reaproveitar isolamento, cache, recuperação e validação de compatibilidade.

## BetterModel
[SkinManagerImpl.kt](https://github.com/toxicity188/BetterModel/blob/v3/core/src/main/kotlin/kr/toxicity/model/manager/SkinManagerImpl.kt). DynamicUV separa regiões anatômicas e camadas RGB/COMPLEX_ARGB. Adaptar o conceito de extração UV para PNG de equipamento; não presumir que tint de Item Display funcione no renderizador de armadura.

## Geyser
[SkinManager.java](https://github.com/GeyserMC/Geyser/blob/master/core/src/main/java/org/geysermc/geyser/skin/SkinManager.java). SerializedSkin transporta pixels e geometria; código atual usa atualização da lista de jogadores para contornar limitações de PlayerSkinPacket. [Tradutor de pack Java](https://github.com/GeyserMC/Geyser/blob/master/core/src/main/java/org/geysermc/geyser/translator/protocol/java/JavaClientboundResourcePackPushPacket.java) não converte push Java em download Bedrock. Validar versão instalada, visão própria, geometria personalizada, skins Persona, armaduras e animações no cliente real.

## CraftEngine
[Repositório](https://github.com/Xiao-MoMi/craft-engine). POC anterior de armadura 3D da Zio com textura fixa funcionou visualmente no Java conforme testes relatados. Investigar pipeline 26.11, asset_id, shader e distribuição incremental. Não assumir acesso à textura da skin no shader de equipamento.

## Limites
Arquitetura proposta, não implementação validada. Sem alterações no servidor. Respeitar licenças antes de reutilizar código.

## Auditoria inicial do legado
GoldenPotGen.java usa onLoad para gerar packs e instalar mappings, onEnable para eventos, e setResourcePack com SHA-1 no login. BedrockBridge.java registra pack e conteúdo em eventos de lifecycle Geyser; não há atualização de registros durante sessão demonstrada. Resources.java já tem ZIP determinístico, limites de leitura, detecção de conflitos e escrita temporária/atômica. Manifesto Bedrock está fixo em [0,2,1], precisa de política de revisão por conteúdo. Preservar o legado e não executar seu instalador de mappings em produção durante a POC. O novo cache é independente, ainda não ligado a eventos ou adaptadores.

## Limite de responsabilidade — decisão de projeto
GoldenPot é um orquestrador e ponte de interoperabilidade, não um gerenciador proprietário de modelos nem motor de renderização. Decide o que, onde, quando, para quem e por que utilizar recursos; delega registro, compilação, gerenciamento visual e renderização ao plugin especializado (CraftEngine para equipamentos/modelos, BetterModel para modelos animados, Geyser para tradução Bedrock). Pode preparar dados de entrada, cache de skins por UUID e PNGs derivados necessários à integração, mas não substituir o pipeline do provedor. Publicação de packs deve utilizar o provedor responsável sempre que possível. Recursos faltantes são adaptados somente quando não houver funcionalidade equivalente. Para morfologia feminina, GoldenPot seleciona o modelo/estado e fornece dados da skin; CraftEngine valida e gerencia o recurso visual. Investigar APIs antes de implementar qualquer pipeline paralelo. O gerador legado permanece preservado, não é a arquitetura padrão de Rebirth.
