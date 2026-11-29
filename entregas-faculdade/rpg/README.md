# RPG: A Jornada de Eldoria

Projeto Java com 50 exercícios de Programação Orientada a Objetos: um RPG de terminal em que um herói
enfrenta o Goblin, o Esqueleto e o Guardião Sombrio, compra itens na loja e sobe de nível.

- `dominio/`: classes do jogo (`Heroi`, `Monstro`, `Arma`, `Pocao`, `Inventario`, `Fase`, `Batalha`, `Loja`, `Jogo`, cadastros e impressora).
- `test/`: classes com `main` que testam cada parte. `JogoTest01` inicia o jogo completo.
- `RELATORIO_QA.md`: relatório de testes de QA (exercício 49).

## Executando

A partir da pasta `entregas-faculdade`:

```powershell
javac -encoding UTF-8 -d out rpg/dominio/*.java rpg/test/*.java
java -Dstdout.encoding=UTF-8 -cp out rpg.test.JogoTest01
```

## Onde está cada exercício

| Exercícios | Classe de teste |
|------------|-----------------|
| 1, 50 | `JogoTest01` (jogo completo) |
| 3 | `HeroiTest01` |
| 5 | `MonstroTest01` |
| 6 | `ArmaTest01` |
| 7 | `PocaoTest01` |
| 8 | `InventarioTest01` |
| 9 | `FaseTest01` |
| 10 | `JogoTest02` |
| 11, 13, 14, 16, 18, 19 | `HeroiTest02` |
| 12, 15, 17, 20 | `MonstroTest02` |
| 21 | `ImpressoraRPGTest01` |
| 22, 23, 43 | `CadastroTest01` |
| 24, 25, 26, 30, 38 | `BatalhaTest02` |
| 27, 44 | `PocaoTest02` |
| 28, 29, 45 | `LojaTest01` |
| 31, 48 | `NivelTest01` |
| 32 a 37, 39, 40, 42 | `JogoTest03` |
| 41 | `ImpressoraRPGTest01` / `JogoTest03` (inventário sem arma) |
| 46 | `ReferenciaTest01` |
| 47 | `BatalhaTest01` |
| 49 | `QATest01` + `RELATORIO_QA.md` |
