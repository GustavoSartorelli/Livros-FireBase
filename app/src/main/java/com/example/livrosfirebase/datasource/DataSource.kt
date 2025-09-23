package com.example.livrosfirebase.datasource

import com.google.firebase.firestore.FirebaseFirestore

//Comunicação com o db
class DataSource {

    private val db = FirebaseFirestore.getInstance()

    fun salvarTarefa(
        Titulo: String,
        Autor: String,
        Genero: String,
        onSuccess: () -> Unit,
        onFailure: (Any) -> Unit
    ) {

        val tarefaMap = hashMapOf(
            "Titulo" to Titulo,
            "Autor" to Autor,
            "Genero" to Genero
        )

        db.collection("Livros")
            .document(Titulo)
            .set(tarefaMap)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { erro ->
                onFailure(erro)
            }
    }

    fun listarLivros(onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) {
        db.collection("Livros")
            .get()
            .addOnSuccessListener { result ->
                val Titulo = result.mapNotNull { it.data }
                onResult(Titulo)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }

    fun deletarTarefa(Titulo: String){
        db.collection("Livros").document(Titulo).delete()
    }

}