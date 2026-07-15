package com.psg.herelog

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.psg.herelog.navigation.Screen
import com.psg.herelog.ui.login.LoginScreen
import com.psg.herelog.ui.main.MainScreen
import com.psg.herelog.ui.theme.HereLogTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.MainScope

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { // setContent - 구성 가능한 함수가 호출되는 활동의 레이아웃을 정의함
             // 구성가능한 함수는 다른 구성 가능한 함수에서만 호출 할 수 있음
            HereLogTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Screen.Login.route,
                        modifier = Modifier.padding(innerPadding)
                    ){
                        composable(Screen.Login.route){
                            LoginScreen(
                                onLoginSuccess = {
                                    navController.navigate(Screen.Main.route){
                                        popUpTo(Screen.Login.route) { inclusive = true } // 로그인 화면을 백스택에서 지워서 로그인 후 뒤로가기 눌러도 로그인 화면으로 안돌아가게 하기 위함
                                    }
                                }
                            )
                        }
                        composable(Screen.Main.route){
                            MainScreen()
                        }
                    }
                }
            }
        }
    }
}