package com.example.livrosfirebase.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.livrosfirebase.datasource.Authentication
import com.example.livrosfirebase.datasource.DataSource
import com.example.livrosfirebase.ui.theme.Purple400
import com.example.livrosfirebase.ui.theme.WHITE
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroLivro(navController: NavController){

    var Titulo by remember { mutableStateOf(" ") }
    var Autor by remember { mutableStateOf(" ") }
    var Genero by remember { mutableStateOf(" ") }
    var mensagem by remember { mutableStateOf("") }

    val Auth = Authentication()
    var scope = rememberCoroutineScope()
    //Instanciando banco de dados
    val dataSource = DataSource()

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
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

        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Cadastro do  Livro") },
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
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = Titulo,
                    onValueChange = { novoLivro ->
                        Titulo = novoLivro
                    },
                    label = { Text(text = "Lívro:")
                    }
                )
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = Autor,
                    onValueChange = { novoAutor ->
                        Autor = novoAutor
                    },
                    label = { Text(text = "Autor:")
                    }
                )
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = Genero,
                    onValueChange = { novoGenero ->
                        Genero = novoGenero
                    },
                    label = { Text(text = "Gênero:") }
                )
                Spacer(modifier = Modifier.height(25.dp))
                Button(
                    onClick = {
                        if (Titulo.isNotBlank() && Autor.isNotBlank() && Genero.isNotBlank()) {
                            dataSource.salvarTarefa(
                                Titulo,
                                Autor,
                                Genero,
                                onSuccess = {
                                    mensagem = "✅ Livro Cadastrado !"
                                },
                                onFailure = { erro ->
                                    mensagem = "❌ Erro no Cadastro !"
                                },
                            )
                            Titulo = ""
                            Autor = ""
                            Genero = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple400
                    )
                ) {
                    Text(text = "Cadastrar livro")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Text(text = mensagem)
            }
        }
    }
}
