package com.nano

interface State {
    val name: String
}

object AnyState : State {
    override val name: String = "*"
}

open class Transition(
    val from: State,
    val to: State,
    val condition: FSM.() -> Boolean = { true },
    val onExitAction: (FSM.() -> Unit)? = null,
    val onEnterAction: (FSM.() -> Unit)? = null,
)

abstract class FSM {
    abstract var state: State
    abstract val transitions: List<Transition>

    fun getAvailableTransitions(): List<Transition> = transitions.filter { (it.from == state || it.from == AnyState) && it.condition(this) }

    fun navigateTo(to: State) {
        val transition =
            getAvailableTransitions().find { it.to == to }
                ?: throw IllegalStateException("No transition from ${state.name} to ${to.name} is available")
        runTransition(transition)
    }

    open fun runTransition(t: Transition) {
        if (t.from != AnyState && state != t.from) {
            throw IllegalStateException("Current state is ${state.name}, expected ${t.from.name}")
        }
        if (t.condition(this)) {
            t.onExitAction?.invoke(this)
            state = t.to
            t.onEnterAction?.invoke(this)
        } else {
            throw IllegalStateException("Transition from ${t.from.name} to ${t.to.name} is not allowed in state ${state.name}")
        }
    }
}
