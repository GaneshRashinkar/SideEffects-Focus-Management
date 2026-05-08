package com.ganeshrashinkar.sideeffectsfocusmanagement

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.BG
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.SideEffectsFocusManagementTheme
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.TextError
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.TextSecondary
import com.ganeshrashinkar.sideeffectsfocusmanagement.ui.theme.TextSuccess


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            SideEffectsFocusManagementTheme {
                Scaffold(modifier = Modifier
                    .fillMaxSize()
                    ) { innerPadding ->
                    AppScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AppScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var pin1 by remember { mutableStateOf("") }
    var resultText by remember { mutableStateOf(context.getString(R.string.enter_pin)) }
    var passwordStatus: PasswordStatus by remember { mutableStateOf(PasswordStatus.NONE) }

    val item1 = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        item1.requestFocus()
    }
    Column(modifier=modifier
        .background(BG)
        .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
        ){
        Spacer(Modifier.height(160.dp))
        Text("Secure Vault",
            style = MaterialTheme.typography.titleLarge
            )
        Spacer(Modifier.height(8.dp))
        Text("Unlock you vault using your 4-digit PIN", style = MaterialTheme.typography.bodySmall)
        Spacer(Modifier.height(16.dp))
        // add pinview here
        PinView1(pin1,  modifier = modifier.focusRequester(item1)){
            if(it.length<=4){
                pin1=it
                if(it.length==4){
                    if(pin1=="2580"){
                        passwordStatus= PasswordStatus.SUCCESS
                        resultText= context.getString(R.string.unlocked_successfully)
                    }
                    else{
                        passwordStatus = PasswordStatus.FAIL
                        resultText = context.getString(R.string.wrong_pin)
                    }
                }
                else{
                    passwordStatus = PasswordStatus.NONE
                    resultText=context.getString(R.string.enter_pin)
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Row() {
            if(passwordStatus==PasswordStatus.SUCCESS){
                Icon(imageVector = Icons.Default.Done, null, tint = TextSuccess)
                Spacer(Modifier.width(4.dp))
            }
            if(passwordStatus==PasswordStatus.FAIL){
                Icon(imageVector = Icons.Default.Clear, null,tint = TextError)
                Spacer(Modifier.width(4.dp))
            }
            Text(resultText, style = MaterialTheme.typography.bodySmall,
                color = when(passwordStatus){
                    PasswordStatus.NONE -> TextSecondary
                    PasswordStatus.SUCCESS -> TextSuccess
                    PasswordStatus.FAIL -> TextError
                }
            )
        }

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    SideEffectsFocusManagementTheme {
        AppScreen()
    }
}