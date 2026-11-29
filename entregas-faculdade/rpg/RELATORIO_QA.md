# Relatório de QA — RPG: A Jornada de Eldoria

Exercício 49. Os casos abaixo são executados automaticamente por `rpg/test/QATest01.java`
e os resultados obtidos são os impressos pela própria execução.

Como executar (a partir da pasta `entregas-faculdade`):

```powershell
javac -encoding UTF-8 -d out rpg/dominio/*.java rpg/test/*.java
java -Dstdout.encoding=UTF-8 -cp out rpg.test.QATest01
```

Resumo: **14 casos executados, 14 aprovados, 0 reprovados.**

| ID | Funcionalidade | Entrada | Resultado esperado | Resultado obtido | Status |
|----|----------------|---------|--------------------|------------------|--------|
| QA-001 | Cadastro do herói | Nome Arthur, vida 100, ataque 12, defesa 3 | Nível 1, ouro 30 e 2 poções | nível 1, ouro 30, poções 2 | Aprovado |
| QA-002 | Compra de poção | Herói com 30 de ouro compra Poção Pequena (10) | Ouro 20 e 3 poções | ouro 20, poções 3 | Aprovado |
| QA-003 | Compra de arma | Herói com 100 de ouro compra Espada de Ferro (80) | Ouro 20 e ataque total 20 | ouro 20, ataque 20 | Aprovado |
| QA-004 | Uso de poção | Herói com 50/100 de vida usa Poção Pequena | Vida 70 e 1 poção restante | vida 70, poções 1 | Aprovado |
| QA-005 | Vitória em batalha | Herói 100 de vida contra Goblin, ataca até vencer | Retorna `true` e o Goblin morre | retorno true, vida do Goblin 0 | Aprovado |
| QA-006 | Derrota em batalha | Herói com 2 de vida contra Goblin | Retorna `false`, herói morre sem vida negativa | retorno false, vida do herói 0 | Aprovado |
| QA-007 | Fuga do combate | Herói escolhe a opção 3 (Fugir) | Retorna `false`, monstro vivo, sem recompensa | retorno false, ouro 30, exp 0 | Aprovado |
| QA-008 | Subida de nível | Herói com 130 de experiência | Nível 2, ataque 15, vida máxima 110, experiência 30 | nível 2, ataque 15, vida máx 110, exp 30 | Aprovado |
| QA-009 | Entrada inválida no menu | `abc`, `@`, `100`, `-1` e depois `5` | Programa não quebra; só sai ao escolher 5 | encerrado normalmente | Aprovado |
| QA-010 | Vitória contra o chefe final | Partida completa: Floresta, Caverna e Castelo | `chefeDerrotado = true` e mensagem de vitória | chefeDerrotado true, mensagem exibida | Aprovado |
| QA-011 | Game over ao morrer | Herói com 1 de vida ataca o Goblin | Mensagem GAME OVER e jogo encerrado | mensagem exibida, jogo encerrado | Aprovado |
| QA-012 | Recompensa única por vitória | Pedir a recompensa do mesmo Goblin 3 vezes | Ouro 50 e experiência 50 | ouro 50, exp 50 | Aprovado |
| QA-013 | Compra sem ouro suficiente | Herói com 5 de ouro tenta comprar Espada de Ferro | Compra recusada, ouro continua 5 | retorno false, ouro 5 | Aprovado |
| QA-014 | Inventário sem arma | Imprimir inventário de herói sem arma | "Nenhuma arma equipada", sem `NullPointerException` | sem erro, texto exibido | Aprovado |

## Observações

- Nenhum caso reprovou na execução final. Os problemas de regra (dano negativo, vida abaixo de zero,
  ouro negativo, recompensa em duplicidade, `NullPointerException` com herói sem arma) já foram tratados
  no código e são cobertos por `HeroiTest02`, `MonstroTest02`, `BatalhaTest01`, `BatalhaTest02`,
  `LojaTest01`, `PocaoTest02` e `NivelTest01`.
- Entrada de menu inválida (texto) nunca encerra o programa: `Jogo.lerOpcao` usa `try-catch` e pede a
  opção novamente. Número inexistente (ex.: `100`) mostra "Opção inexistente".
- Se a entrada do terminal acabar (fim do arquivo/pipe), o jogo trata como "sair" e a batalha como "fuga",
  para não ficar preso em um laço infinito.

## Limitações conhecidas

- O inventário guarda apenas a quantidade de poções. A poção usada é a de maior cura já comprada
  (`Inventario.pocaoPreferida`); por isso, depois de comprar uma Poção Grande, as poções restantes
  também curam 50.
- Ao fugir de uma batalha, o monstro recupera a vida inicial (`Monstro.restaurarVida`).
