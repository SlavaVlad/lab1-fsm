Университет ИТМО\
Факультет программной инженерии и компьютерной техники\
Владимиров Владислав Александрович ст. гр. P3322

Программа на языке Kotlin написанная в стиле DSL для описания
конечного автомата (FSM) мура.

Вывод программы:
```bash
Sleep -> Awake
Awake -> Eat
Eat -> StudyHard
Kotiki true

StudyHard -> Kotiki
Kotiki false

Kotiki -> Dinner
Dinner -> Sleep

EOF
```

Диаграмма переходов:
```mermaid
stateDiagram-v2
  [*] --> Sleep
  Sleep --> Awake
  Awake --> Eat
  Eat --> Study
  Eat --> StudyHard
  Study --> Dinner
  StudyHard --> Dinner : [studyHard set true]
  AnyState --> ListKotikiOnInstagram : [!kotiki]
  ListKotikiOnInstagram --> Dinner : [kotiki set true]
  Dinner --> Sleep : [kotiki && studyHard]
```
