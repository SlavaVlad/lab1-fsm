package com.nano

import com.nano.StudentState.Companion.Awake
import com.nano.StudentState.Companion.Dinner
import com.nano.StudentState.Companion.Eat
import com.nano.StudentState.Companion.ListKotikiOnInstagram
import com.nano.StudentState.Companion.Sleep
import com.nano.StudentState.Companion.Study
import com.nano.StudentState.Companion.StudyHard

fun main() {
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
}
