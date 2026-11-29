package com.minishop.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Screen(content: @Composable () -> Unit) =
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) { content() }

@Composable
fun Title(text: String) = Text(text, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TealDark)

@Composable
fun Btn(text: String, onClick: () -> Unit, outlined: Boolean = false, modifier: Modifier = Modifier.fillMaxWidth()) {
    val m = modifier.heightIn(min = 52.dp)
    if (outlined) OutlinedButton(onClick, m, shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, Teal)) {
        Text(text, color = Teal, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    } else Button(onClick, m, shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = Teal)) {
        Text(text, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Composable
fun Field(label: String, value: String, onChange: (String) -> Unit, password: Boolean = false) =
    OutlinedTextField(
        value, onChange, Modifier.fillMaxWidth(), label = { Text(label) }, singleLine = true,
        shape = RoundedCornerShape(14.dp),
        visualTransformation = if (password) PasswordVisualTransformation() else VisualTransformation.None,
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White, unfocusedContainerColor = Color.White,
            focusedBorderColor = Teal, unfocusedBorderColor = MaterialTheme.colorScheme.outline)
    )

@Composable
fun LinkText(text: String, onClick: () -> Unit) =
    Text(text, color = Teal, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.clickable(onClick = onClick).padding(8.dp))

@Composable
fun ShopBar(current: String, count: Int, go: (String) -> Unit) =
    Surface(color = Color.White, shadowElevation = 6.dp) {
        Row(Modifier.fillMaxWidth().navigationBarsPadding().height(56.dp), horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically) {
            listOf("home" to "Boutique", "cart" to "Panier ($count)", "profile" to "Profil").forEach { (r, l) ->
                TextButton({ go(r) }) {
                    Text(l, fontWeight = FontWeight.Bold, fontSize = 13.sp,
                        color = if (r == current) Teal else Color(0xFF0F2E2A))
                }
            }
        }
    }
