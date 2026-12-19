# GiftSystem — Natal 2026

Estado: núcleo de identidade em código, integração Paper ainda pendente. Não instalar como recurso funcional.

- Zio importa escolha, destinatário verificado por UUID Bukkit/Floodgate, nome e lore; campos vazios recebem nome do equipamento de Natal 26 e mensagem "Desejamos muitas felicidades, {jogador}, que seu Natal seja incrível." Sanitizar formatação de entrada.
- Variante, ID CraftEngine e modelo BetterModel definidos uma única vez. Mesma textura no inventário, chão, tampa e paredes animadas.
- Clique direito recolhe/coloca; agachar + clique direito na caixa abre exclusivamente pelo destinatário. Lore instrui. Proteger contra quebra, explosão, pistão, transferência e duplicação.
- Abertura: substituir caixa por modelo correspondente, tremor 0–0,4 s, tampa sobe, quatro paredes desmontam, recompensa surge do centro, limpeza em 2 s. Sem dano. Modelo Blockbench por variante ou textura compartilhada se API permitir.
- Display Para: {recipient}, altura editável; validar TextDisplay e alternativa Bedrock via Geyser sem duplicar texto.
- Persistência transacional com compare-and-set por UUID, localização, geração de token de transporte, registro de entrega e recuperação após crash. GiftRecord é somente máquina de estados; não é persistência nem garantia de entrega exatamente uma vez. CLAIM_PENDING deve ser reconciliado antes de qualquer nova emissão. Drop visual pode ser simulado; recompensa real protegida e recuperável se inventário cheio.
- Debug separado, permissão admin, presentes de teste novos e recompensa sem valor; nunca reabrir presente real.
- Próximos passos: verificar APIs e modelos reais CraftEngine/BetterModel, armazenamento durável, integração Zio, eventos Paper, testes Java/Bedrock e falhas de reinício. Nenhum comando de jogo ou adaptador registrado nesta etapa.
