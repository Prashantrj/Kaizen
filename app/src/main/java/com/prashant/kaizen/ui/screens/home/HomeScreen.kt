package com.prashant.kaizen.ui.screens.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.prashant.kaizen.data.local.Skill
import com.prashant.kaizen.ui.components.FloatingButton
import com.prashant.kaizen.ui.components.KaizenTopAppBar
import com.prashant.kaizen.ui.components.SkillCard

@Composable
fun HomeScreen() {

    var showDialog by remember { mutableStateOf(false) }

    val dummySkills = remember {
        listOf(
            Skill(1, "Java", 0L, 10_000),
            Skill(2, "Jetpack Compose", 30 * 60_000L, 10_000),
            Skill(3, "Kotlin", 0L, 10_000)
        )
    }


    Scaffold(topBar = {
        KaizenTopAppBar()
    }, floatingActionButton = {
        FloatingButton(onClick = {showDialog=true })
    }) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            items(dummySkills) { skill ->

                SkillCard(
                    name = skill.name,
                    millisPracticed = skill.millisPracticed,
                    goalMinutes = skill.goalMinutes,
                    onClick = {

                    }
                )
            }
        }

        if(showDialog) {
            AddSkillDialog(
                onDismissRequest = { showDialog = false },
                onAddNewSkill={ skillname ->
                    showDialog=false

                }

            )
        }

    }
}









val dummySkills = listOf(
    Skill(
        id = 1,
        name = "Java",
        millisPracticed = 0L,
        goalMinutes = 10_000
    ),
    Skill(
        id = 2,
        name = "Jetpack Compose",
        millisPracticed = 30 * 60_000L,
        goalMinutes = 10_000
    ),
    Skill(
        id = 3,
        name = "Kotlin",
        millisPracticed = 0L,
        goalMinutes = 10_000
    )
)

