package com.nano

// Сон -> Проснуться -> Поесть или Плотно поесть -> Учиться или усердно учиться -> Поужинать -> Сон
class StudentState(
    override val name: String,
) : State {
    companion object {
        val Sleep = StudentState("Sleep")
        val Awake = StudentState("Awake")
        val Eat = StudentState("Eat")
        val Study = StudentState("Study")
        val StudyHard = StudentState("StudyHard")
        val ListKotikiOnInstagram = StudentState("Kotiki")
        val Dinner = StudentState("Dinner")
    }
}

class Student(
    initialState: State = StudentState.Sleep,
    transitionList: List<Transition> = emptyList(),
) : FSM() {
    override var state: State = initialState
    override val transitions: List<Transition> = transitionList

    override fun runTransition(t: Transition) {
        println("${state.name} -> ${t.to.name}")
        super.runTransition(t)
    }

    var kotiki = false
    var studyHard = false
}

class StudentBuilder : FSMBuilder<Student>() {
    override fun build(initialState: State): Student = Student(initialState, transitions)
}

fun Student(
    initialState: State = StudentState.Sleep,
    block: StudentBuilder.() -> Unit,
): Student {
    val builder = StudentBuilder()
    builder.block()
    return builder.finalizeBuild(initialState)
}
