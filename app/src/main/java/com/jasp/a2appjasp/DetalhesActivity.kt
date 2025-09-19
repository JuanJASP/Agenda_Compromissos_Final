package com.jasp.a2appjasp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class DetalhesActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val index = intent.getIntExtra("compromissoIndex", 0)
        val compromisso = Rep.compromissos[index]

        setContent {
            Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                CompromissoDetalhes(compromisso = compromisso)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CompromissoDetalhes(compromisso: Compromisso) {
    val context = LocalContext.current
    var isImportant by remember { mutableStateOf(compromisso.importante) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do Compromisso") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF2196F3),
                    titleContentColor = Color.White
                )
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.imagem_exemplo),
                        contentDescription = "Imagem do compromisso",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = compromisso.titulo,
                            style = MaterialTheme.typography.titleLarge,
                            color = Color(0xFF333333)
                        )
                        Text(
                            text = "Local: ${compromisso.local}",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color(0xFF555555)
                        )
                        Text(
                            text = "Descrição: ${compromisso.descricao}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF666666)
                        )
                    }

                    Button(
                        onClick = {
                            isImportant = !isImportant
                            compromisso.importante = isImportant
                            Toast.makeText(
                                context,
                                if (isImportant) "Marcado como Importante!" else "Desmarcado!",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
                    ) {
                        Text(
                            text = if (isImportant) "Remover" else "Marcar",
                            color = Color.White
                        )
                    }
                }

                if (compromisso.importante) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Importante",
                            tint = Color.Red,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Importante",
                            color = Color.Red,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    )
}
