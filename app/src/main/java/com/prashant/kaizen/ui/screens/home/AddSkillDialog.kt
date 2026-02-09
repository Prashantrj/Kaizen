package com.prashant.kaizen.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.prashant.kaizen.ui.theme.ElectricPurple

@Composable
fun AddSkillDialog(
    onDismissRequest :()-> Unit,
    onAddNewSkill:(name:String) -> Unit) {

    var skillName by remember { mutableStateOf("") }

    Dialog(onDismissRequest={onDismissRequest()}) {

        Surface(
            modifier = Modifier,
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFF111111)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = "Which Skill You Wish To Master ?",
                    style = MaterialTheme.typography.titleMedium,
                    color = ElectricPurple
                )
                TextField(
                    value = skillName,
                    onValueChange = { skillName=it },
                    label = {Text("Add New Skill")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors= TextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFF222222),
                        focusedContainerColor = Color(0xFF222222),
                        unfocusedTextColor = Color.White,
                        focusedTextColor = Color.White,
                        cursorColor = ElectricPurple
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = onDismissRequest,
                        colors= ButtonDefaults.buttonColors(containerColor=Color.Transparent)
                    ) {
                        Text("Cancel")
                    }
                    Button(
                        onClick = {
                            if(skillName.isNotBlank()){
                                onAddNewSkill(skillName.trim())
                            }
                        },
                        colors= ButtonDefaults.buttonColors(containerColor=Color.Transparent)
                    ) {
                        Text("Save")
                    }
                }
            }
        }

    }
}


//@Preview
//@Composable
//fun Prev1()
//{
//    AddSkillDialog(
//        onDismissRequest = {},
//        onAddNewSkill = TODO()
//    )
//}
