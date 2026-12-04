# Compose Tetris – Lefutott JUnit-esetek

**Futás:** 2026.11.01. · **Eredmény:** 87 PASS, 0 FAIL, 0 ERROR, 0 SKIP.

A táblázatok a megőrzött XML-ekből készültek. Minden parametrizált sor külön futás; az időértékek gépidőt jelentenek. A tesztek nem Androidos UI-végrehajtások.

## ExampleUnitTest

**Időpont (UTC):** 2026-11-01T16:57:49 · **Futás:** 1 · **XML:** [com.jetgame.tetris.ExampleUnitTest](xml/TEST-com.jetgame.tetris.ExampleUnitTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `addition_isCorrect` | PASS | 0.002 |

## BrickTest

**Időpont (UTC):** 2026-11-01T16:57:49 · **Futás:** 5 · **XML:** [com.jetgame.tetris.logic.BrickTest](xml/TEST-com.jetgame.tetris.logic.BrickTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `rectangleContainsEveryCoordinateOnce` | PASS | 0.031 |
| `emptyXRangeProducesNoBricks` | PASS | 0.0 |
| `conversionFromCoordinatesPreservesTheirOrder` | PASS | 0.001 |
| `emptyYRangeProducesNoBricks` | PASS | 0.0 |
| `shiftingABrickPreservesTheOriginal` | PASS | 0.0 |

## GameActionIntegrationTest

**Időpont (UTC):** 2026-11-01T16:57:49 · **Futás:** 13 · **XML:** [com.jetgame.tetris.logic.GameActionIntegrationTest](xml/TEST-com.jetgame.tetris.logic.GameActionIntegrationTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `rotationChangesTheActivePiece` | PASS | 0.084 |
| `moveRightUsesTheMovementAndCollisionComponents` | PASS | 0.008 |
| `lockingAPieceAddsItsCellsAndAwardsThePlacementBonusOnce` | PASS | 0.006 |
| `moveLeftUsesTheMovementAndCollisionComponents` | PASS | 0.006 |
| `moveDownUsesTheMovementAndCollisionComponents` | PASS | 0.006 |
| `completingARowUpdatesBoardScoreLineAndLevelTogether` | PASS | 0.514 |
| `pausePreservesBoardAndCounters` | PASS | 0.001 |
| `resumePreservesThePausedGame` | PASS | 0.0 |
| `resetFromGameOverClearsCountersAndTheBoard` | PASS | 0.001 |
| `dropFindsTheLastValidPositionWithoutChangingTheScore` | PASS | 0.008 |
| `muteTogglesWithoutChangingTheBoard` | PASS | 0.0 |
| `resetFromWelcomeStartsTheGameAndPreservesMute` | PASS | 0.0 |
| `tickMovesAnUnblockedPieceDownOneCell` | PASS | 0.0 |

## LineClearingIntegrationTest

**Időpont (UTC):** 2026-11-01T16:57:50 · **Futás:** 9 · **XML:** [com.jetgame.tetris.logic.LineClearingIntegrationTest](xml/TEST-com.jetgame.tetris.logic.LineClearingIntegrationTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `aFallingPieceCompletesOneRow` | PASS | 0.0 |
| `incompleteRowIsPreserved` | PASS | 0.0 |
| `twoCompleteRowsAreRemoved` | PASS | 0.0 |
| `separatedFullRowsApplyTheCorrectNumberOfShifts` | PASS | 0.0 |
| `fourCompleteRowsAreRemoved` | PASS | 0.0 |
| `threeCompleteRowsAreRemoved` | PASS | 0.0 |
| `aCompleteTopRowCanBeRemoved` | PASS | 0.0 |
| `emptyBoardClearsNoRows` | PASS | 0.0 |
| `cellsAboveTheClearedRowMoveDownAndCellsBelowStay` | PASS | 0.0 |

## ScoreTest

**Időpont (UTC):** 2026-11-01T16:57:50 · **Futás:** 5 · **XML:** [com.jetgame.tetris.logic.ScoreTest](xml/TEST-com.jetgame.tetris.logic.ScoreTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `lineScoreMatchesThePublishedGameRules[0 lines -> 0 points]` | PASS | 0.001 |
| `lineScoreMatchesThePublishedGameRules[1 lines -> 100 points]` | PASS | 0.0 |
| `lineScoreMatchesThePublishedGameRules[2 lines -> 300 points]` | PASS | 0.0 |
| `lineScoreMatchesThePublishedGameRules[3 lines -> 700 points]` | PASS | 0.0 |
| `lineScoreMatchesThePublishedGameRules[4 lines -> 1,500 points]` | PASS | 0.0 |

## ShapeContractTest

**Időpont (UTC):** 2026-11-01T16:57:50 · **Futás:** 28 · **XML:** [com.jetgame.tetris.logic.ShapeContractTest](xml/TEST-com.jetgame.tetris.logic.ShapeContractTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `conversionToBricksPreservesAllAbsoluteCells[Z]` | PASS | 0.001 |
| `shapeHasFourDifferentCells[Z]` | PASS | 0.0 |
| `fourRotationsRestoreThePieceExactly[Z]` | PASS | 0.0 |
| `everyOrientationFitsOnAnEmptyBoard[Z]` | PASS | 0.0 |
| `conversionToBricksPreservesAllAbsoluteCells[S]` | PASS | 0.0 |
| `shapeHasFourDifferentCells[S]` | PASS | 0.0 |
| `fourRotationsRestoreThePieceExactly[S]` | PASS | 0.0 |
| `everyOrientationFitsOnAnEmptyBoard[S]` | PASS | 0.0 |
| `conversionToBricksPreservesAllAbsoluteCells[I]` | PASS | 0.0 |
| `shapeHasFourDifferentCells[I]` | PASS | 0.0 |
| `fourRotationsRestoreThePieceExactly[I]` | PASS | 0.0 |
| `everyOrientationFitsOnAnEmptyBoard[I]` | PASS | 0.0 |
| `conversionToBricksPreservesAllAbsoluteCells[T]` | PASS | 0.0 |
| `shapeHasFourDifferentCells[T]` | PASS | 0.0 |
| `fourRotationsRestoreThePieceExactly[T]` | PASS | 0.001 |
| `everyOrientationFitsOnAnEmptyBoard[T]` | PASS | 0.0 |
| `conversionToBricksPreservesAllAbsoluteCells[O]` | PASS | 0.0 |
| `shapeHasFourDifferentCells[O]` | PASS | 0.0 |
| `fourRotationsRestoreThePieceExactly[O]` | PASS | 0.0 |
| `everyOrientationFitsOnAnEmptyBoard[O]` | PASS | 0.0 |
| `conversionToBricksPreservesAllAbsoluteCells[L]` | PASS | 0.001 |
| `shapeHasFourDifferentCells[L]` | PASS | 0.0 |
| `fourRotationsRestoreThePieceExactly[L]` | PASS | 0.0 |
| `everyOrientationFitsOnAnEmptyBoard[L]` | PASS | 0.0 |
| `conversionToBricksPreservesAllAbsoluteCells[J]` | PASS | 0.0 |
| `shapeHasFourDifferentCells[J]` | PASS | 0.0 |
| `fourRotationsRestoreThePieceExactly[J]` | PASS | 0.0 |
| `everyOrientationFitsOnAnEmptyBoard[J]` | PASS | 0.0 |

## SpiritTest

**Időpont (UTC):** 2026-11-01T16:57:50 · **Futás:** 11 · **XML:** [com.jetgame.tetris.logic.SpiritTest](xml/TEST-com.jetgame.tetris.logic.SpiritTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `adjacentOccupiedCellsAllowMovement` | PASS | 0.0 |
| `reserveContainsEveryShapeExactlyOnceAndFitsHorizontally` | PASS | 0.002 |
| `collisionWithOneOccupiedCellRejectsTheEntirePiece` | PASS | 0.0 |
| `locationIncludesTheOriginOffset` | PASS | 0.0 |
| `emptyPieceDoesNotOccupyAnyCells` | PASS | 0.0 |
| `spawnAdjustmentCanPreserveCellsAboveTheBoard` | PASS | 0.0 |
| `rightWallAdjustmentPlacesTheRightmostCellAtEleven` | PASS | 0.0 |
| `movementDoesNotMutateTheOriginalPiece` | PASS | 0.0 |
| `floorAdjustmentPlacesTheLowestCellAtTwentyThree` | PASS | 0.0 |
| `leftWallAdjustmentPlacesTheLeftmostCellAtZero` | PASS | 0.001 |
| `rotationKeepsTheOriginAndDoesNotMutateTheOriginal` | PASS | 0.0 |

## ViewStateLevelTest

**Időpont (UTC):** 2026-11-01T16:57:50 · **Futás:** 11 · **XML:** [com.jetgame.tetris.logic.ViewStateLevelTest](xml/TEST-com.jetgame.tetris.logic.ViewStateLevelTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[0 lines -> level 1]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[19 lines -> level 1]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[20 lines -> level 2]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[21 lines -> level 2]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[39 lines -> level 2]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[40 lines -> level 3]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[179 lines -> level 9]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[180 lines -> level 10]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[199 lines -> level 10]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[200 lines -> level 10]` | PASS | 0.0 |
| `levelChangesAtTwentyLineBoundariesAndStopsAtTen[999 lines -> level 10]` | PASS | 0.0 |

## ViewStateTest

**Időpont (UTC):** 2026-11-01T16:57:50 · **Futás:** 4 · **XML:** [com.jetgame.tetris.logic.ViewStateTest](xml/TEST-com.jetgame.tetris.logic.ViewStateTest.xml)

| Teszt / paraméter | Eredmény | Idő (s) |
|---|---|---:|
| `statusFlagsDistinguishEveryGameState` | PASS | 0.0 |
| `initialStateHasEmptyBoardAndZeroCounters` | PASS | 0.0 |
| `emptyReserveExposesAnEmptyNextPiece` | PASS | 0.0 |
| `nextPieceIsTheFirstReserveEntry` | PASS | 0.0 |
