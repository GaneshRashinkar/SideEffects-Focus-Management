package com.ganeshrashinkar.sideeffectsfocusmanagement

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.InputActive
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.InputInActive
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.TextPrimary
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.TextSecondary

enum class PasswordStatus{
    NONE,
    SUCCESS,
    FAIL
}


@Composable
fun PinView1(otpValue:String,
             modifier: Modifier= Modifier,
             onTextChange:(String)-> Unit){
    BasicTextField(value = otpValue, onValueChange = onTextChange,
        modifier=modifier,

        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.NumberPassword
        ),
        textStyle = MaterialTheme.typography.bodyLarge,

        decorationBox = {
            Row(horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
                )
            {
                repeat(4){
                    index->
                    val char= when{
                        index>=otpValue.length  -> "0"
                        else -> otpValue[index].toString()
                    }
                    val isFocused=otpValue.length==index
                    val textColor = if(index>otpValue.length-1) TextSecondary else TextPrimary
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .border(
                                1.dp,
                                color = if (isFocused) InputActive else InputInActive,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .background(
                                color = InputInActive,
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(1.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = char,
                            style = MaterialTheme.typography.bodyLarge,
                            color = textColor,
                            textAlign = TextAlign.Center
                        )
                    }
                    Spacer(Modifier.width(8.dp))
                }
            }
        }
        )

}