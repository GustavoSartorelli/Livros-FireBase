package com.example.livrosfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.livrosfirebase.ui.theme.LivrosFirebaseTheme
import com.example.livrosfirebase.view.Cadastro
import com.example.livrosfirebase.view.CadastroLivro
import com.example.livrosfirebase.view.ListaLivros
import com.example.livrosfirebase.view.Login
import com.example.livrosfirebase.view.informacaoLivros

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LivrosFirebaseTheme {

                val navController = rememberNavController()
                NavHost(navController, startDestination = "Login") {
                    composable(route = "Login") {
                        Login(navController)
                    }
                    composable(route = "Cadastro"){
                        Cadastro(navController)
                    }
                    composable(route = "CadastroLivro") {
                        CadastroLivro(navController)
                    }
                    composable(route = "ListaLivros") {
                        ListaLivros(navController)
                    }
                    composable(route = "informacaoLivros/{nome}/{genero}/{autor}") {resultado->
                        val nome = resultado.arguments?.getString("nome")
                        val genero = resultado.arguments?.getString("genero")
                        val autor = resultado.arguments?.getString("autor")
                        informacaoLivros(navController, nome, genero, autor)
                    }
                }
            }
        }
    }
}
