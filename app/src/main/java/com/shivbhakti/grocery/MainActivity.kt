package com.shivbhakti.grocery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class Product(
    val name: String,
    val category: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GroceryApp() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroceryApp() {

    val blue = Color(0xFF102B5C)
    val gold = Color(0xFFFFD700)

    val products = listOf(
        Product("आलू / Potato", "सब्जी"),
        Product("प्याज / Onion", "सब्जी"),
        Product("टमाटर / Tomato", "सब्जी"),
        Product("गोभी / Cauliflower", "सब्जी"),
        Product("भिंडी / Lady Finger", "सब्जी"),
        Product("सेब / Apple", "फल"),
        Product("केला / Banana", "फल"),
        Product("आम / Mango", "फल"),
        Product("संतरा / Orange", "फल"),
        Product("चावल / Rice", "किराना"),
        Product("आटा / Wheat Flour", "किराना"),
        Product("दाल / Lentils", "किराना"),
        Product("चीनी / Sugar", "किराना"),
        Product("तेल / Oil", "किराना"),
        Product("दूध / Milk", "डेयरी")
    )

    var search by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("सभी") }
    var cartScreen by remember { mutableStateOf(false) }
    var checkoutScreen by remember { mutableStateOf(false) }

    val cart = remember {
        mutableStateMapOf<String, Int>()
    }

    val categories = listOf("सभी", "सब्जी", "फल", "किराना", "डेयरी")

    val totalItems = cart.values.sum()

    val visibleProducts = products.filter {
        (category == "सभी" || it.category == category) &&
        (it.name.contains(search, ignoreCase = true))
    }

    val cartProducts = products.filter {
        (cart[it.name] ?: 0) > 0
    }

    MaterialTheme {

        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                "SHIV BHAKTI GROCERY",
                                color = gold,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Gorwa • Subhanpura • Vadodara",
                                color = Color.White,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = blue
                    )
                )
            },
            bottomBar = {
                NavigationBar {
                    NavigationBarItem(
                        selected = !cartScreen && !checkoutScreen,
                        onClick = {
                            cartScreen = false
                            checkoutScreen = false
                        },
                        icon = { Text("🏠") },
                        label = { Text("Home") }
                    )

                    NavigationBarItem(
                        selected = cartScreen,
                        onClick = {
                            cartScreen = true
                            checkoutScreen = false
                        },
                        icon = { Text("🛒") },
                        label = { Text("Cart ($totalItems)") }
                    )

                    NavigationBarItem(
                        selected = checkoutScreen,
                        onClick = {
                            if (totalItems > 0) {
                                checkoutScreen = true
                                cartScreen = false
                            }
                        },
                        icon = { Text("📦") },
                        label = { Text("Checkout") }
                    )
                }
            }
        ) { padding ->

            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(12.dp)
            ) {

                when {
                    checkoutScreen -> {

                        Text(
                            "Checkout / ऑर्डर",
                            style = MaterialTheme.typography.headlineSmall,
                            color = blue
                        )

                        Spacer(Modifier.height(16.dp))

                        Text("आपके कार्ट में $totalItems सामान हैं।")

                        Text(
                            "अगले चरण में ग्राहक का पता, COD और UPI भुगतान जोड़ा जाएगा।",
                            modifier = Modifier.padding(vertical = 12.dp)
                        )

                        Button(
                            onClick = {
                                checkoutScreen = false
                                cartScreen = true
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = blue
                            )
                        ) {
                            Text("वापस कार्ट में जाएँ")
                        }
                    }

                    cartScreen -> {

                        Text(
                            "My Cart / मेरा कार्ट",
                            style = MaterialTheme.typography.headlineSmall,
                            color = blue
                        )

                        Spacer(Modifier.height(12.dp))

                        if (cartProducts.isEmpty()) {

                            Text("आपका कार्ट खाली है।")

                            Button(
                                onClick = { cartScreen = false }
                            ) {
                                Text("खरीदारी शुरू करें")
                            }

                        } else {

                            LazyColumn(
                                modifier = Modifier.weight(1f)
                            ) {
                                items(cartProducts) { product ->

                                    val quantity = cart[product.name] ?: 0

                                    Card(
                                        Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 5.dp)
                                    ) {
                                        Row(
                                            Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(
                                                Modifier.weight(1f)
                                            ) {
                                                Text(
                                                    product.name,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(product.category)
                                                Text("कीमत Admin द्वारा भरी जाएगी")
                                            }

                                            Row(
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                TextButton(
                                                    onClick = {
                                                        if (quantity <= 1) {
                                                            cart.remove(product.name)
                                                        } else {
                                                            cart[product.name] = quantity - 1
                                                        }
                                                    }
                                                ) {
                                                    Text("−")
                                                }

                                                Text("$quantity")

                                                TextButton(
                                                    onClick = {
                                                        cart[product.name] = quantity + 1
                                                    }
                                                ) {
                                                    Text("+")
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            Text(
                                "कुल सामान: $totalItems",
                                fontWeight = FontWeight.Bold
                            )

                            Button(
                                onClick = {
                                    checkoutScreen = true
                                    cartScreen = false
                                },
                                modifier = Modifier.fillMaxWidth(),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = blue
                                )
                            ) {
                                Text("आगे बढ़ें / Checkout")
                            }
                        }
                    }

                    else -> {

                        Text(
                            "हर घर की पहली पसंद",
                            color = blue,
                            fontWeight = FontWeight.Bold
                        )

                        Text("શાકભાજી • ફળ • કરિયાણા")

                        Spacer(Modifier.height(12.dp))

                        OutlinedTextField(
                            value = search,
                            onValueChange = { search = it },
                            label = {
                                Text("उत्पाद खोजें / Search")
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )

                        Spacer(Modifier.height(10.dp))

                        Text(
                            "Categories / कैटेगरी",
                            fontWeight = FontWeight.Bold
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            categories.forEach { item ->
                                FilterChip(
                                    selected = category == item,
                                    onClick = { category = item },
                                    label = { Text(item) }
                                )
                            }
                        }

                        Text(
                            "कार्ट में सामान: $totalItems",
                            color = blue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )

                        LazyColumn(
                            modifier = Modifier.weight(1f)
                        ) {
                            items(visibleProducts) { product ->

                                val quantity = cart[product.name] ?: 0

                                Card(
                                    Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 5.dp)
                                ) {
                                    Row(
                                        Modifier.padding(14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(
                                            Modifier.weight(1f)
                                        ) {
                                            Text(
                                                product.name,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(product.category)
                                            Text(
                                                "कीमत Admin द्वारा भरी जाएगी",
                                                style = MaterialTheme.typography.bodySmall
                                            )
                                        }

                                        Button(
                                            onClick = {
                                                cart[product.name] =
                                                    (cart[product.name] ?: 0) + 1
                                            },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = blue
                                            )
                                        ) {
                                            Text(
                                                if (quantity > 0) "+ $quantity"
                                                else "जोड़ें"
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
