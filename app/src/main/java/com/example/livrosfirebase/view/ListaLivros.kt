package com.example.livrosfirebase.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.livrosfirebase.datasource.Authentication
import com.example.livrosfirebase.datasource.DataSource
import com.example.livrosfirebase.ui.theme.Purple400
import com.example.livrosfirebase.ui.theme.WHITE
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaLivros(navController: NavController){

    val dataSource = DataSource()
    var ListaLivros by remember { mutableStateOf(listOf<Map<String, Any>>()) }
    var mensagem by remember { mutableStateOf("") }

    val Auth = Authentication()

    //Carregar lista ao abrir a tela
    LaunchedEffect(Unit) {
        dataSource.listarLivros(
            onResult = { Livros -> ListaLivros = Livros },
            onFailure = { e -> mensagem = "Erro: ${e.message}" }
        )
    }

    val DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    var scope = rememberCoroutineScope()

    //Menu de navegação
    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                NavigationDrawerItem(
                    label = { Text("Usuário", fontWeight = FontWeight.Bold) },
                    selected = false,
                    onClick = { }
                )
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text(Auth.user?.email.toString()) },
                    selected = false,
                    onClick = { }
                )
                NavigationDrawerItem(
                    label = { Text( "Logout") },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "")} ,
                    onClick = {
                        Auth.logout()
                        navController.navigate("Login")
                    }
                )

                Text("Menu do App Livros", modifier = Modifier.padding(16.dp))
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text(text = "Lista de Livros") },
                    selected = false,
                    onClick = {navController.navigate("ListaLivros")}
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastrar Livros") },
                    selected = false,
                    onClick = {navController.navigate("CadastroLivro")}
                )
            }
        }
    ) {

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Lista de Livros") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple400,
                        titleContentColor = WHITE
                    ),
                    navigationIcon = {
                        IconButton(
                            onClick = {
                                scope.launch {
                                    DrawerState.apply {
                                        if (isClosed) open() else close()
                                    }
                                }
                            }
                        ) {
                            Icon(
                                Icons.Default.Menu, contentDescription = "Icone do Menu",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                )
            },
        ) { innerPadding ->

            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(ListaLivros) { Titulo ->
                        val t = Titulo["Titulo"] as? String ?: "Sem título"
                        val a = Titulo["Autor"] as? String ?: "Sem autor"
                        val d = Titulo["Genero"] as? String ?: "Sem genero"

                        Column(modifier = Modifier.clickable {
                            navController.navigate("informacaoLivros/$t/$a/$d")
                        }) {
                            Row(
                                modifier = Modifier.padding(
                                    start = 10.dp,
                                    top = 10.dp,
                                    end = 10.dp
                                )
                            ) {
                                Text("📌 $t", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                                Icon(Icons.Default.Delete,
                                    contentDescription = "Icone para apagar uma tarefa",
                                    tint = Color.Red,
                                    modifier = Modifier.size(30.dp).clickable {
                                        dataSource.deletarTarefa(Titulo["Titulo"].toString())
                                        navController.navigate("ListaLivros")
                                    }
                                )
                            }
                            Row(
                                modifier = Modifier.padding(10.dp)
                            ) {
                                Text("👤 $a")
                            }
                            Row(
                                modifier = Modifier.padding(10.dp)
                            ) {
                                Text("✏ $d")
                            }
                            HorizontalDivider(color = Color.Black)
                        }
                        Text(text = mensagem, modifier = Modifier.padding(8.dp))
                    }
                }
            }
        }
    }
}