package com.psg.herelog.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.psg.herelog.ui.theme.HereLogTheme

// 1. ViewModel 연결 담당 ( 실제 앱에서 쓰이는 진입점)
// ViewModel 연결하고 상태 넘겨주는 얇은 wrapper
@Composable
fun LoginScreen (
    onLoginSuccess : () -> Unit,
    viewModel : LoginViewModel = hiltViewModel()
){
    val uiState by viewModel.uiState.collectAsState()

    // 로그인 성공 시 화면 전환
    LaunchedEffect(uiState.isLoginSuccess) {
        if(uiState.isLoginSuccess){
            onLoginSuccess()
        }
    }

    LoginScreenContent(
        uiState = uiState,
        onLoginClick = { email, password -> viewModel.login(email, password) },
        onGoogleLoginClick = { /* TODO: 구글 로그인 연결 */ }
    )
}

// 2. 순수 UI만 담당
// uiState, 콜백 2개만 파라미터로 받고 ViewModel은 전혀 몰라도 됨.
@Composable
private fun LoginScreenContent(
    uiState: LoginUiState,
    onLoginClick: (email: String, password: String) -> Unit,
    onGoogleLoginClick: () -> Unit
){
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("")}

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "HereLog", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            label = {Text("이메일")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer (modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = {Text("비밀번호")},
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        if(uiState.errorMessage != null){
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = uiState.errorMessage ?: "",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { onLoginClick(email, password)},
            modifier = Modifier.fillMaxWidth(),
            enabled = !uiState.isLoading
        ){
            Text(if (uiState.isLoading) "로그인 중..." else "로그인")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = { /*TODO: 구글 로그인 연걸*/},
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("구글로 로그인")
        }

        // TODO: 카카오 로그인 버튼 (나중에 추가)
    }
}

// 3. Preview 3종 - 기본 상태/ 로딩 중/ 에러 상태
// 가짜 LoginUiState로 만들어서 확인 가능
@Preview(showBackground = true, name ="기본 상태")
@Composable
private fun LoginScreenPriview(){
    HereLogTheme {
        LoginScreenContent(
            uiState = LoginUiState(),
            onLoginClick = {_,_ ->},
            onGoogleLoginClick = {}
        )
    }
}

@Preview(showBackground = true, name = "로딩 중")
@Composable
private fun LoginScreenLoadingPreview(){
    HereLogTheme {
        LoginScreenContent(
            uiState = LoginUiState(isLoading = true),
            onLoginClick = {_,_ ->},
            onGoogleLoginClick = {}
        )
    }
}

@Preview(showBackground = true, name = "에러 상태")
@Composable
private fun LoginScreenErrorPreview(){
    HereLogTheme {
        LoginScreenContent(
            uiState = LoginUiState(errorMessage = "이메일 또는 비밀번호가 올바르지 않습니다."),
            onLoginClick = {_,_ ->},
            onGoogleLoginClick = {}
        )
    }
}