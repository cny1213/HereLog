package com.psg.herelog.ui.main

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.psg.herelog.ui.theme.HereLogTheme

// 1. ViewModel 연결 담당 (실제 앱 진입점)
@Composable
fun MainScreen(
    viewModel : MainViewModel = hiltViewModel()
){
    val uiState by viewModel.uiState.collectAsState()

    MainScreenContent(
        uiState = uiState,
        onSearchQueryChange = viewModel::onSearchQueryChange,
        onFilterClick = viewModel::onFilterClick,
        onFilterDismiss = viewModel::onFilterDismiss
    )
}

// 2. 순수 UI 담당 (Preview 기능)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MainScreenContent(
    uiState: MainUiState,
    onSearchQueryChange: (String) -> Unit,
    onFilterClick: () -> Unit,
    onFilterDismiss: () -> Unit
){
    Box(modifier = Modifier.fillMaxSize()){
        // TODO: 여기 네이버맵 AndroidView로 교체 예정
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("지도 영역 (네이버맵 연동 예쩡")
        }

        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {


        }

        // 상단 검색창 + 필터 버튼
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = {Text("상호명, 지번으로 검색")},
                leadingIcon = {Icon(Icons.Default.Search, contentDescription = "검색")},
                singleLine = true,
                modifier = Modifier
                    .weight(1f)
                    .background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.height(8.dp))

            IconButton(
                onClick = onFilterClick,
                modifier = Modifier.background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp))
            ) {
                Icon(Icons.Default.Build, contentDescription = "필터")
            }
        }
    }

    // 필터 바텀시트
    if(uiState.showFilterSheet){
        ModalBottomSheet(onDismissRequest = onFilterDismiss) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("필터", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))
                Text("카테고리, 평점 등 필터 옵션 (추후 구현)")
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

// 3. Preview 2종 - 기본 상태/ 필터 시트 열린 상태
@Preview(showBackground = true, name = "기본 상태")
@Composable
private fun MainScreenPreview(){
    HereLogTheme {
        MainScreenContent(
            uiState = MainUiState(),
            onSearchQueryChange = {},
            onFilterClick = {},
            onFilterDismiss = {}
        )
    }
}

@Preview(showBackground = true, name = "검색어 입력 상태")
@Composable
private fun MainScreenSearchingPreiview(){
    HereLogTheme {
        MainScreenContent(
            uiState = MainUiState(searchQuery = "위례 마라탕"),
            onSearchQueryChange = {},
            onFilterClick = {},
            onFilterDismiss = {}
        )
    }
}

@Preview(showBackground = true, name = "필터 시트 열림")
@Composable
private fun MainScreenFilterOpenPreview(){
    HereLogTheme {
        MainScreenContent(
            uiState = MainUiState(showFilterSheet = true),
            onSearchQueryChange = {},
            onFilterClick = {},
            onFilterDismiss = {}
        )
    }
}