Университет ИТМО\
Факультет программной инженерии и компьютерной техники\
Владимиров Владислав Александрович ст. гр. P3322

## Задание
Требуется спроектировать управляющий конечный автомат:
1. определить возможные состояния (не менее 5)  и переходы между ними,
2. определить входные события, инициирующие переходы, и выходные сигналы.
3. Построить диаграмму переходов автомата.

## Выполнение работы
Лично преподавателем мне было разрешено использовать для написания л. р. язык Kotlin.\
Я решил спроектировать автомат, моделирующий день студента, который состоит из учёбы, еды, отдыха и сна.
Состояния автомата:
1. Sleep
1. Awake
1. Eat
1. Study
1. StudyHard
1. ListKotikiOnInstagram
1. Dinner

Так выглядит декларативное описание автомата на языке Kotlin:
```kotlin
    val student =
        Student {
            Sleep transitionTo Awake
            Awake transitionTo Eat
            Eat transitionTo Study
            Eat transitionTo StudyHard onExit {
                studyHard = true
                println("Kotiki $studyHard\n")
            }
            Study transitionTo Dinner
            StudyHard transitionTo Dinner
            AnyState transitionTo ListKotikiOnInstagram onCondition {
                (state != ListKotikiOnInstagram) && !kotiki
            } onEnter {
                kotiki = true
            } onExit {
                println("Kotiki $kotiki\n")
            }
            Dinner transitionTo Sleep onCondition {
                kotiki && studyHard
            }
            ListKotikiOnInstagram transitionTo Dinner
        }

    student.navigateTo(Awake)
    student.navigateTo(Eat)
    student.navigateTo(StudyHard)
    student.navigateTo(ListKotikiOnInstagram)
    student.navigateTo(Dinner)
    student.navigateTo(Sleep)
```

Вывод программы:
```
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

## Вывод
Я молодец, что на третьем курсе столько всего узнал про конечные автоматы.\
Также попрактиковался в создании своего DSL на Kotlin, что было довольно увлекательно.