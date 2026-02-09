package com.nano

@DslMarker
annotation class FSMDslMarker

@FSMDslMarker
abstract class FSMBuilder<T : FSM> {
    protected val transitions = mutableListOf<Transition>()
    private var lastBuilder: TransitionBuilder<T>? = null

    infix fun State.transitionTo(to: State): TransitionBuilder<T> {
        lastBuilder?.finishIfNeeded()
        val builder = TransitionBuilder(this, to, this@FSMBuilder)
        lastBuilder = builder
        return builder
    }

    internal fun addTransition(transition: Transition) {
        transitions.add(transition)
    }

    abstract fun build(initialState: State): T

    fun finalizeBuild(initialState: State): T {
        lastBuilder?.finishIfNeeded()
        return build(initialState)
    }
}

@FSMDslMarker
class TransitionBuilder<T : FSM>(
    internal val from: State,
    private val to: State,
    private val fsmBuilder: FSMBuilder<T>,
) {
    private var condition: (FSM.() -> Boolean)? = null
    private var onExitAction: (FSM.() -> Unit)? = null
    private var onEnterAction: (FSM.() -> Unit)? = null
    private var finished = false

    @Suppress("UNCHECKED_CAST")
    infix fun onCondition(condition: T.() -> Boolean): TransitionBuilder<T> {
        this.condition = { (this as T).condition() }
        return this
    }

    @Suppress("UNCHECKED_CAST")
    infix fun onExit(action: T.() -> Unit): TransitionBuilder<T> {
        this.onExitAction = { (this as T).action() }
        return this
    }

    @Suppress("UNCHECKED_CAST")
    infix fun onEnter(action: T.() -> Unit): TransitionBuilder<T> {
        this.onEnterAction = { (this as T).action() }
        return this
    }

    internal fun finishIfNeeded() {
        if (!finished) {
            fsmBuilder.addTransition(
                Transition(
                    from = from,
                    to = to,
                    condition = condition ?: { true },
                    onExitAction = onExitAction,
                    onEnterAction = onEnterAction,
                ),
            )
            finished = true
        }
    }
}
