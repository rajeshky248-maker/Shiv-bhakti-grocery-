package com.shivbhakti.grocery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

data class Product(val name: String, val category: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GroceryApp() }
    }
}

@Composable
fun GroceryApp() {
    val blue = Color(0xFF102B5C)
    val gold = Color(0xFFFFD700)

    val products = listOf(
        Product("आलू / Potato", "सब्जी / Vegetables"),
        Product("प्याज / Onion", "सब्जी / Vegetables"),
        Product("टमाटर / Tomato", "सब्जी / Vegetables"),
        Product("गोभी / Cauliflower", "सब्जी / Vegetables"),
        Product("सेब / Apple", "फल / Fruits"),
        Product("केला / Banana", "फल / Fruits"),
        Product("आम / Mango", "फल / Fruits"),
        Product("चावल / Rice", "किराना / Grocery"),
        Product("आटा / Wheat Flour", "किराना / Grocery"),
        Product("दाल / Lentils", "किराना / Grocery")
    )

    var search by remember { mutableStateOf("") }
    var cart by remember { mutableIntStateOf(0) }

    MaterialTheme {
        Scaffold(
            topBar = {
                Surface(color = blue) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            "SHIV BHAKTI GROCERY",
                            color = gold,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            "Gorwa • Subhanpura • Vadodara",
                            color = Color.White
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier.padding(padding).padding(16.dp)
            ) {
                Text("सब्जी • फल • किराना", color = blue)
                Text("શાકભાજી • ફળ • કરિયાણા", color = blue)

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    label = { Text("उत्पाद खोजें / Search") },
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    "कार्ट / Cart: $cart",
                    color = blue,
                    modifier = Modifier.padding(12.dp)
                )

                LazyColumn {
                    items(products.filter {
                        it.name.contains(search, ignoreCase = true) ||
                        it.category.contains(search, ignoreCase = true)
                    }) { product ->
                        Card(
                            Modifier.fillMaxWidth().padding(vertical = 5.dp)
                        ) {
                            Row(
                                Modifier.padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(Modifier.weight(1f)) {
                                    Text(product.name)
                                    Text(product.category)
                                    Text("कीमत: Admin द्वारा भरी जाएगी")
                                }
                                Button(
                                    onClick = { cart++ },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = blue
                                    )
                                ) {
                                    Text("जोड़ें")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
