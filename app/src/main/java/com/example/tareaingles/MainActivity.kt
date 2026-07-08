package com.example.tareaingles

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tareaingles.ui.theme.AprendiendoInglesTheme
import com.example.tareaingles.R

import androidx.room.Room

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java, "tarea-ingles-db"
        ).build()

        setContent {
            AprendiendoInglesTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    AppNavegacion(db)
                }
            }
        }
    }
}

data class ColorItem(
    val espanol: String,
    val ingles: String,
    val color: Color
)

data class Question(
    val question: String,
    val options: List<String>,
    val correctAnswer: String
)

data class VowelItem(
    val vowel: String,
    val examples: List<VowelExample>
)

data class VowelExample(
    val name: String,
    val imageRes: Int
)

val listaColores = listOf(

    ColorItem("Rojo", "Red", Color.Red),
    ColorItem("Azul", "Blue", Color.Blue),
    ColorItem("Amarillo", "Yellow", Color.Yellow),
    ColorItem("Verde", "Green", Color.Green),
    ColorItem("Negro", "Black", Color.Black),
    ColorItem("Blanco", "White", Color.White),
    ColorItem("Naranja", "Orange", Color(0xFFFF9800)),
    ColorItem("Morado", "Purple", Color(0xFF9C27B0)),
    ColorItem("Rosado", "Pink", Color(0xFFE91E63)),
    ColorItem("Marrón", "Brown", Color(0xFF795548))
)

val listaVocales = listOf(
    VowelItem("A", listOf(
        VowelExample("Apple", R.drawable.apple),
        VowelExample("Animal", R.drawable.animal)
    )),
    VowelItem("E", listOf(
        VowelExample("Egg", R.drawable.egg),
        VowelExample("Earth", R.drawable.earth)
    )),
    VowelItem("I", listOf(
        VowelExample("Insect", R.drawable.insect),
        VowelExample("Ice cream", R.drawable.ice_cream)
    )),
    VowelItem("O", listOf(
        VowelExample("Orange", R.drawable.orange),
        VowelExample("Ocean", R.drawable.ocean)
    )),
    VowelItem("U", listOf(
        VowelExample("Unicorn", R.drawable.unicorn),
        VowelExample("Umbrella", R.drawable.umbrella)
    ))
)

@Composable
fun AppNavegacion(db: AppDatabase) {

    var pantallaActual by rememberSaveable {
        mutableStateOf("login")
    }
    
    var usuarioLogueado by remember {
        mutableStateOf<User?>(null)
    }

    when (pantallaActual) {
        
        "login" -> {
            LoginScreen(
                db = db,
                onLoginSuccess = { user ->
                    usuarioLogueado = user
                    pantallaActual = "inicio"
                },
                onNavigateToRegister = { pantallaActual = "registro" },
                onNavigateToRecover = { pantallaActual = "recuperar" }
            )
        }
        
        "registro" -> {
            RegisterScreen(
                db = db,
                onRegisterSuccess = { pantallaActual = "login" },
                onBack = { pantallaActual = "login" }
            )
        }
        
        "recuperar" -> {
            RecoverPasswordScreen(
                db = db,
                onSuccess = { pantallaActual = "login" },
                onBack = { pantallaActual = "login" }
            )
        }

        "inicio" -> {
            PantallaInicio {
                pantallaActual = "menu"
            }
        }

        "menu" -> {
            PantallaMenu(
                usuario = usuarioLogueado,
                onColores = {
                    pantallaActual = "colores"
                },
                onNumeros = {
                    pantallaActual = "numeros"
                },
                onVocales = {
                    pantallaActual = "vocales"
                },
                onCuestionario = {
                    pantallaActual = "cuestionario"
                }
            )
        }

        "colores" -> {
            PantallaColores {
                pantallaActual = "menu"
            }
        }

        "numeros" -> {
            PantallaNumeros {
                pantallaActual = "menu"
            }
        }

        "vocales" -> {
            PantallaVocales {
                pantallaActual = "menu"
            }
        }

        "cuestionario" -> {
            PantallaCuestionario {
                pantallaActual = "menu"
            }
        }



    }
}

@Composable
fun PantallaInicio(onAcceder: () -> Unit) {

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF4A00E0),
            Color(0xFF8E2DE2)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.9f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(32.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Image(
                    painter = painterResource(id = R.drawable.logoingles),
                    contentDescription = "Logo",
                    modifier = Modifier.size(150.dp),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = "Aprendiendo Inglés",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )

                Text(
                    text = "Aprende colores y números de forma sencilla.",
                    fontSize = 16.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(horizontal = 8.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )

                Button(
                    onClick = onAcceder,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                        .padding(top = 8.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4A00E0)
                    )
                ) {
                    Text(text = "Comenzar", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun PantallaMenu(
    usuario: User?,
    onColores: () -> Unit,
    onNumeros: () -> Unit,
    onVocales: () -> Unit,
    onCuestionario: () -> Unit
) {

    val context = LocalContext.current
    val activity = context as? Activity

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF4A00E0),
            Color(0xFF8E2DE2)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White.copy(alpha = 0.9f)
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = if (usuario != null) "Hola, ${usuario.username}" else "Modo Invitado",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFF4A00E0)
                )

                Text(
                    text = "Menú Principal",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF333333)
                )

                Image(
                    painter = painterResource(id = R.drawable.inglesmenu),
                    contentDescription = "Menu",
                    modifier = Modifier.size(150.dp),
                    contentScale = ContentScale.Crop
                )

                Button(
                    onClick = onColores,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A00E0))
                ) {
                    Text("Colores en Inglés", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onNumeros,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A00E0))
                ) {
                    Text("Números en Inglés", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onVocales,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A00E0))
                ) {
                    Text("Vocales en Inglés", fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onCuestionario,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A00E0))
                ) {
                    Text("Cuestionario", fontWeight = FontWeight.Bold)
                }

                TextButton(
                    onClick = { activity?.finish() },
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text("Salir de la App", color = Color.Red, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun PantallaVocales(onVolver: () -> Unit) {

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF4A00E0),
            Color(0xFF8E2DE2)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Vocales en Inglés",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(listaVocales) { vowelItem ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.9f)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = vowelItem.vowel,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF4A00E0)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                vowelItem.examples.forEach { example ->
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Image(
                                            painter = painterResource(id = example.imageRes),
                                            contentDescription = example.name,
                                            modifier = Modifier
                                                .size(80.dp)
                                                .background(Color.White, RoundedCornerShape(8.dp)),
                                            contentScale = ContentScale.Fit
                                        )
                                        Text(
                                            text = example.name,
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF333333)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onVolver,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("Volver al Menú", color = Color(0xFF4A00E0), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun PantallaColores(onVolver: () -> Unit) {

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF4A00E0),
            Color(0xFF8E2DE2)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Colores en Inglés",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(listaColores) { colorItem ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.9f)
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .background(colorItem.color, shape = RoundedCornerShape(8.dp))
                                    .padding(2.dp)
                                    .background(Color.White.copy(alpha = 0.3f), shape = RoundedCornerShape(8.dp))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .background(colorItem.color, shape = RoundedCornerShape(6.dp))
                                )
                            }

                            Spacer(modifier = Modifier.width(20.dp))

                            Column {
                                Text(
                                    text = colorItem.espanol,
                                    fontSize = 16.sp,
                                    color = Color.Gray
                                )
                                Text(
                                    text = colorItem.ingles,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF333333)
                                )
                            }
                        }
                    }
                }
            }

            Button(
                onClick = onVolver,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("Volver al Menú", color = Color(0xFF4A00E0), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun PantallaNumeros(onVolver: () -> Unit) {

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF4A00E0),
            Color(0xFF8E2DE2)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Números en Inglés",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items((1..100).toList()) { numero ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.9f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = numero.toString(),
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF4A00E0),
                                modifier = Modifier.width(60.dp)
                            )
                            Text(
                                text = numeroEnIngles(numero),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF333333)
                            )
                        }
                    }
                }
            }

            Button(
                onClick = onVolver,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("Volver al Menú", color = Color(0xFF4A00E0), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun PantallaCuestionario(
    onVolver: () -> Unit
) {

    val questions = listOf(
        // ... (las preguntas se mantienen iguales)
        Question(
            "¿Como se dice Rojo en ingles?",
            listOf("Red", "Blue", "Green", "Black"),
            "Red"
        ),
        Question(
            "¿Como se dice Azul en ingles?",
            listOf("Yellow", "Blue", "Pink", "Brown"),
            "Blue"
        ),
        Question(
            "¿Como se dice Verde en ingles?",
            listOf("Purple", "Orange", "Green", "White"),
            "Green"
        ),
        Question(
            "¿Como se dice Amarillo en ingles?",
            listOf("Yellow", "Black", "Blue", "Purple"),
            "Yellow"
        ),
        Question(
            "¿Como se escribe el numero 1 en ingles?",
            listOf("One", "Two", "Three", "Four"),
            "One"
        ),
        Question(
            "¿Como se escribe el numero 5 en ingles?",
            listOf("Six", "Seven", "Five", "Eight"),
            "Five"
        ),
        Question(
            "¿Como se escribe el numero 10 en ingles?",
            listOf("Nine", "Ten", "Eleven", "Twelve"),
            "Ten"
        ),
        Question(
            "¿Como se escribe el numero 20 en ingles?",
            listOf("Thirty", "Twenty", "Forty", "Ten"),
            "Twenty"
        ),
        Question(
            "¿Como se escribe el numero 50 en ingles?",
            listOf("Forty", "Sixty", "Seventy", "Fifty"),
            "Fifty"
        ),
        Question(
            "¿Como se escribe el número 100 en ingles?",
            listOf(
                "One Thousand",
                "One Hundred",
                "Hundred One",
                "Ten Hundred"
            ),
            "One Hundred"
        )
    )

    val answers = remember {
        mutableStateListOf<String?>().apply {
            repeat(questions.size) {
                add(null)
            }
        }
    }

    var resultado by remember { mutableStateOf("") }
    var detalles by remember { mutableStateOf(listOf<String>()) }

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF4A00E0),
            Color(0xFF8E2DE2)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush)
            .padding(16.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Cuestionario",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(questions.size) { index ->
                    val question = questions[index]
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White.copy(alpha = 0.9f)
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "${index + 1}. ${question.question}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color(0xFF333333)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            question.options.forEach { option ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                ) {
                                    RadioButton(
                                        selected = answers[index] == option,
                                        onClick = { answers[index] = option },
                                        colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF4A00E0))
                                    )
                                    Text(text = option, color = Color.DarkGray)
                                }
                            }
                        }
                    }
                }

                item {
                    if (resultado.isNotEmpty()) {
                        Card(
                            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = resultado,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color(0xFF4A00E0)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                detalles.forEach { detalle ->
                                    Text(text = detalle, color = if (detalle.contains("✓")) Color(0xFF4CAF50) else Color.Red)
                                }
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        var score = 0
                        val listaResultados = mutableListOf<String>()
                        questions.forEachIndexed { index, question ->
                            if (answers[index] == question.correctAnswer) {
                                score++
                                listaResultados.add("Pregunta ${index + 1}: Correcta ✓")
                            } else {
                                listaResultados.add("Pregunta ${index + 1}: Incorrecta ✗")
                            }
                        }
                        resultado = "Obtuviste $score de ${questions.size} correctas."
                        detalles = listaResultados
                    },
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Text("Calificar", color = Color(0xFF4A00E0), fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = onVolver,
                    modifier = Modifier.weight(1f).height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.5f))
                ) {
                    Text("Salir", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}




fun numeroEnIngles(numero: Int): String {

    val unidades = listOf(
        "",
        "One",
        "Two",
        "Three",
        "Four",
        "Five",
        "Six",
        "Seven",
        "Eight",
        "Nine"
    )

    val especiales = mapOf(
        10 to "Ten",
        11 to "Eleven",
        12 to "Twelve",
        13 to "Thirteen",
        14 to "Fourteen",
        15 to "Fifteen",
        16 to "Sixteen",
        17 to "Seventeen",
        18 to "Eighteen",
        19 to "Nineteen"
    )

    val decenas = listOf(
        "",
        "",
        "Twenty",
        "Thirty",
        "Forty",
        "Fifty",
        "Sixty",
        "Seventy",
        "Eighty",
        "Ninety"
    )

    return when {

        numero in 1..9 -> {
            unidades[numero]
        }

        numero in 10..19 -> {
            especiales[numero] ?: ""
        }

        numero in 20..99 -> {

            val decena = numero / 10
            val unidad = numero % 10

            if (unidad == 0) {
                decenas[decena]
            } else {
                "${decenas[decena]} ${unidades[unidad]}"
            }
        }

        numero == 100 -> {
            "One Hundred"
        }

        else -> {
            "Numero no valido"
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewInicio() {

    AprendiendoInglesTheme {
        PantallaInicio {}
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMenu() {

    AprendiendoInglesTheme {
        PantallaMenu(
            usuario = User(username = "Usuario Prueba", email = "", age = 20, passwordHash = ""),
            onColores = {},
            onNumeros = {},
            onVocales = {},
            onCuestionario = {}
        )
    }
}
