# GoldenPot — relatório de continuidade AtherAnvil / Maestro
**Sessão:** 13/12/2026 (America/Sao_Paulo) · **ID:** K-20261213-maestro  
**Origem:** testes e decisões da sessão EtherCraft; artefatos JAR/PDN/log fornecidos em conversa.  
**Escopo:** relatório documental; **nenhuma alteração de código, plugin, resource pack ou servidor foi executada por este registro**.

> **Atenção à linhagem:** o `main` deste repositório apresenta **Rebirth 0.3.0 em desenvolvimento** e GoldenPotGen 0.2.1-preview; as builds **GoldenPot 0.8.0–0.8.5 AtherAnvil** foram construídas/testadas no contexto da conversa, mas **não estavam versionadas neste repositório** quando este relatório foi produzido. Não anunciar 0.8.5 como release oficial nem assumir código-fonte equivalente disponível no `main`.

## 1. Objetivo e fronteiras
GoldenPot é o **Maestro**: orquestrador universal, um único JAR Paper 26.3. **AtherAnvil é módulo interno** (não plugin separado), destinado a uma experiência integrada de bigorna para vanilla, CrazyEnchantments (CE), SuperEnchants (SE) e, conforme APIs reais, outros encantadores. Delegar registro e renderização visual a CraftEngine/BetterModel/Geyser; não substituir o motor dos plugins sem necessidade. Manter Java e Bedrock e preservar NBT/componentes, nomes, lore, encantamentos, durabilidade, atributos, gemas Theosis, XP, custos, consumo de materiais, compatibilidade, proteção contra duplicação e retorno de itens não utilizados. Priorizar bigorna nativa; GUI alternativa apenas se justificada por testes.

## 2. Ambiente e evidências técnicas
Paper 26.3; jogadores Java e Bedrock via Geyser/Floodgate. Relevantes: CraftEngine 26.11, CrazyEnchantments, SuperEnchants 5.0.0-B9, Theosis, Geyser-Spigot, extensão CraftEngine-Geyser EtherFix-05, BetterModel, Skript, outros menus Bedrock. Testes relatados em Bedrock incluíram jogador de controle e itens vanilla/CraftEngine. Log do AtherAnvil/Paper chegou a registrar **resultado Java válido no slot 2** para espada de diamante + Sharpness V (custo 5), mas a bigorna nativa Bedrock exibiu **X vermelho/resultado indisponível**. Topaz Sword original (item CraftEngine) aceitou ao menos uma combinação após ajustes; em Java a aplicação foi relatada como funcional. A divergência entre resultado Paper e interface/transação Bedrock permanece assunto de investigação — não atribuir causa definitiva a CMD, packs ou um plugin sem evidência de pacote/resposta.

### Cronologia consolidada (artefatos e resultados da conversa)
- **0.7.0/0.7.1**: tentativas de retirar/restaurar custom model data na exibição; não solucionaram o X vermelho vanilla. Revisar histórico técnico antes de reutilizar.
- **0.7.2/0.7.3**: agendamento por reflexão falhou em algumas chamadas; **0.7.4** corrigiu o caminho de inspeção. Servidor registrou slot 2 válido para combinações vanilla.
- **0.7.5**: livros com texturas restauradas; Java OK, Bedrock Topaz apresentou êxitos pontuais, mas espada vanilla + livro ainda falhou. Desabilitar GoldenPotScan antigo não resolveu isoladamente.
- **0.8.0 ALPHA**: GoldenPot com AtherAnvil interno e diagnóstico, sem comprovação de correção Bedrock.
- **Extensão CraftEngine-Geyser EtherFix-05**: correções de compatibilidade binária em `GeyserArmorTrimRecipes` (assinatura `DefaultDescriptor`) e nomenclatura de `isAssumeSymmetry`; após instalação, o usuário relatou inicialização/entrada Bedrock e Topaz + Disarm III OK. **Não prova solução geral da bigorna vanilla**.
- **0.8.1 ForceOutput**: reenviar resultado Geyser slot 50/container 124 mesmo com slot 2 válido; Bedrock continuou sem resultado visível/coletável. Não repetir como suposta solução.
- **0.8.2 DeepInspector**: snapshots de tradução Java/Bedrock e custos, sem concluir causalidade.
- **0.8.3 Forensics**: rastreio passivo de `ItemStackRequest`, `ItemStackResponse`, `InventorySlotPacket`, eventos Bukkit; itens colocados nas entradas e respostas de colocação foram observados, mas o diagnóstico não provou qual pacote impede a saída. Alguns testes tinham indícios de modo criativo; reproduzir em survival.
- **0.8.4 VanillaBridge**: tentativa de representação vanilla apenas na janela Bedrock, preservando o objeto real no Paper. Interface ainda falhou em teste relatado; sem validação de interceptação/restauração em todas as transações.
- **0.8.5 Stable-RC**: arquivo JAR disponibilizado na conversa; **status efetivo da correção vanilla não foi verificado integralmente neste relatório**. Preservar a referência, auditar e obter matriz de validação antes de promover.
- **GoldenClone**: clones CraftEngine de espada de diamante/ouro (inclusive com metadados semelhantes à Topaz) não eliminaram o X vermelho; proposta suspensa. Não migrar massivamente inventários.
- **Outros achados**: conflitos de registro de IDs CraftEngine/Bedrock, sobreposições de resource packs e erros de plugins adicionais apareceram nos logs; são hipóteses/questões separadas. Versões antigas de componentes de menu/scanner têm alertas de auditoria de segurança pendentes; não reintroduzir como dependências sem revisão.

## 3. Nova diretriz aprovada: Maestro de encantamentos
**Decisão do usuário:** trazer o CrazyEnchantments para a experiência de bigorna e harmonizar CE + SE + vanilla, com regras/compatibilidade centralizadas pelo GoldenPot, sem apagar a história dos encantamentos. Encantamentos mecanicamente semelhantes podem ser descobertas de civilizações diferentes — não são automaticamente 'duplicatas'. Quando mecanismos produzirem o mesmo efeito, controlar empilhamento/duplicação de eventos e custo; diferenças reais entre mecânicas devem ser preservadas e documentadas.

### 3.1 Comparação estática dos JARs fornecidos
- CE `CrazyEnchantments-26.3-b3d45a2.jar`: catálogo default `Enchantments.yml` com **105 entradas**.
- SE `SuperEnchants-5.0.0-B9.jar`: **130** YAMLs de encantamento `enchants/*.yml`.
- **18 nomes/IDs homônimos** identificados na comparação dos defaults; não inferir que todos estão ativos no servidor.
- Exemplo importante: **Berserk CE** (machado; força e fadiga de mineração por chance) não equivale a **Berserk SE** (peitoral; força ao sofrer dano). **Ninja**, **Adrenaline**, **Enlightened** e **Shockwave** também têm diferenças materiais entre descrições/itens. Evitar política de incompatibilidade baseada apenas no nome.

### 3.2 Nomes **aprovados** para exibição do SuperEnchants
**Manter identificadores internos e mecânicas quando possível; mudar nome visível após validar config e persistência. CE preserva seus nomes.**

| SE original | Novo nome visível |
| --- | --- |
| Berserk | Bloodrage |
| Overload | Soulguard |
| Ninja | **Shipudem** |
| Lightweight | Windstep |
| Enlightened | Wisdom |
| Freeze | Cryostasis |
| Fortify | Ironwill |
| Adrenaline | Desperation |
| Shockwave | Repulsion |
| Harvester | Abundance |
| Venom | Toxic Blade |
| Blindness | Darkveil |
| AutoSmelt | Pyroforge |
| Lightning | Thunderstrike |
| Decapitation | Headhunter |
| Confusion | Mindwarp |
| VeinMiner | Earthpulse |
| Tiller | Earthshaper |

**Status:** nomenclatura **aprovada**, ainda **não aplicada** nos YAMLs instalados nem nos JARs. Verificar colisões com os demais nomes, uso do campo `name:`, lore, IDs, anvil, comandos, migração reversível dos equipamentos existentes e futuras recompensas/dungeons. **Shipudem** é a escolha final explícita do usuário, não corrigir.

### 3.3 VeinMiner: três fontes, um motor
O usuário informa **três formas/origens de VeinMiner**: CrazyEnchantments, SuperEnchants (nome narrativo Earthpulse) e um **plugin independente dedicado** cujo JAR/nome exato ainda não foi identificado nesta sessão.

**Proposta aceita pelo usuário:** livros/recompensas mantêm seu nome, textura, origem e lore; **ao aplicar** CE VeinMiner ou SE Earthpulse numa ferramenta, o Maestro converte o encantamento efetivo para o do plugin VeinMiner independente. O plugin independente passa a ser o **único motor de mineração de veios**. A conversão ocorre na bigorna, **não ao receber o livro**, para preservar colecionabilidade e lore; nenhuma execução duplicada dos três efeitos. Encantamentos históricos já aplicados necessitam migração opt-in, auditável, sem perda de NBT e sem conversões em massa.

**Pré-requisitos antes de codificar:** identificar versão/API/formato persistido do plugin independente, eventos de aplicação e mineração, limites de nível e durabilidade, conflitos, formas de desativar CE/SE sem efeitos paralelos, compatibilidade Java/Bedrock e rollback. Definir adaptação de níveis quando divergirem; nunca assumir equivalência automática. Possível roteador interno `EnchantRouter`, **não um JAR separado**.

## 4. Texturas PDN e resource pack
Arquivos recebidos: `CrazyEnchantments(1).pdn` (~59 KiB) e `SuperEnchants(1).pdn` (~38 KiB), Paint.NET. Inspeção do contêiner indicou **16×16**, com múltiplas camadas nomeadas; no SE foram observadas referências a berserk, fortify, deflecting, growth, glass_cannon, spotlight etc. **A extração integral/renderização das camadas não foi executada**. Não afirmar quais livros estão visualmente completos. O usuário esclareceu que outras instâncias conseguiam separar camadas PDN: **não exigir exportação manual de PNG** antes de tentar leitura/extração programática. Plano: exportar camadas preservando nome, transparência, tamanho e visibilidade; produzir catálogo, mapear textures aprovadas, usar livro genérico temporariamente para as incompletas, preservar trabalhos do CE. Não publicar packs antes de verificar mapeamentos Java/Bedrock e conflitos. Para a bigorna Bedrock, qualquer ponte de representação vanilla precisa preservar o estado/identidade originais fora da interface e ser comprovada funcional.

## 5. Próximas ações priorizadas
1. **Fechar bug de bigorna Bedrock** com matriz controlada em survival (vanilla espadas/livros, Topaz CE, SE, rename, reparo, incompatíveis, custos/XP, transações/retorno), comparar Paper slot 2, traduções Geyser, pacotes enviados e respostas; testar 0.8.5 RC sem pressupor êxito.
2. Inspecionar os **três JARs** (CE, SE e VeinMiner independente, este último ainda falta), config live e APIs; comparar gatilhos reais e conflitos. Definir `EnchantRouter` em módulo interno e política antiduplicação.
3. Implementar aliases aprovados de **18 encantamentos do SE** **sem renomear IDs internos** e com backup/migração/reversão; testar nomes em livros/itens antigos.
4. Extrair **camadas PDN de forma automática**, catalogar sprites 16×16 e alinhar nomes/texturas; livro genérico para lacunas.
5. Integrar CE/SE à bigorna com preservação de probabilidades, limites, custos, restrições, lore, proteções e compatibilidade Theosis; casos Java/Bedrock.
6. **Reconciliar a série 0.8.x com o código versionado** sem sobrescrever Rebirth/legado; documentar fonte, branch, hashes, builds e testes; criar PR/branch separado antes de tratar builds de conversa como código oficial.
7. Auditar extensões/menus antigos quanto a segurança e sobreposição de registros sem reativar componentes suspeitos.

## 6. Critérios de aceitação
- Sem X vermelho indevido Bedrock quando servidor permite combinação; resultado realmente coletável e somente com custos/XP corretos.
- Sem itens gratuitos, dupe, perda de textura/metadados ou consumo indevido; retorno de itens em fechamento/reconexão.
- CE/SE/vanilla aplicáveis pela experiência acordada; níveis, raridade, economia e incompatibilidades respeitados.
- Três livros VeinMiner colecionáveis, **um único efeito de mineração** após aplicação; fallback seguro se plugin independente não estiver instalado.
- Mudanças documentadas e reversíveis, mesmo jogador em Java e Bedrock, sem regressão em CraftEngine/BetterModel/Theosis/itens legados.

**Último estado seguro:** decisões e relatório documentados; a implementação do Maestro para CE/SE e VeinMiner **continua pendente**. Não confundir aprovação de design com patch instalado.
