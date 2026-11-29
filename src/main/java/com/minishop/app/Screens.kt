package com.minishop.app

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(go: (String) -> Unit) = Screen {
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(24.dp), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.fillMaxWidth()) { Title("Content de vous revoir") }
        Spacer(Modifier.height(32.dp))
        Field("E-mail", email, { email = it })
        Spacer(Modifier.height(12.dp))
        Field("Mot de passe", pass, { pass = it }, true)
        Spacer(Modifier.height(24.dp))
        Btn("Se connecter", { go("home") })
        Spacer(Modifier.height(8.dp))
        LinkText("Pas de compte ? Créer un compte") { go("register") }
    }
}

@Composable
fun RegisterScreen(s: ShopState, go: (String) -> Unit) = Screen {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var p1 by remember { mutableStateOf("") }
    var p2 by remember { mutableStateOf("") }
    val ok = name.isNotBlank() && email.contains("@") && p1.length >= 4 && p1 == p2
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Title("Nouveau compte")
        Text("Quelques secondes suffisent", fontSize = 12.sp, color = Color.Gray)
        Spacer(Modifier.height(20.dp))
        Field("Nom complet", name, { name = it }); Spacer(Modifier.height(10.dp))
        Field("E-mail", email, { email = it }); Spacer(Modifier.height(10.dp))
        Field("Mot de passe", p1, { p1 = it }, true); Spacer(Modifier.height(10.dp))
        Field("Confirmer le mot de passe", p2, { p2 = it }, true)
        if (p2.isNotEmpty() && p1 != p2) Text("Les mots de passe ne correspondent pas", color = Color.Red, fontSize = 12.sp)
        Spacer(Modifier.height(24.dp))
        Btn("Créer mon compte", { if (ok) { s.user = name.trim().substringBefore(" "); go("home") } }, modifier = Modifier.fillMaxWidth().alpha(if (ok) 1f else .5f))
        Spacer(Modifier.height(8.dp))
        Box(Modifier.fillMaxWidth(), Alignment.Center) { LinkText("Déjà inscrit ? Connexion") { go("login") } }
    }
}


@Composable
fun HomeScreen(s: ShopState, go: (String) -> Unit) {
    var q by remember { mutableStateOf("") }
    val list = products.filter { it.name.contains(q, ignoreCase = true) }
    Scaffold(containerColor = MaterialTheme.colorScheme.background, bottomBar = { ShopBar("home", s.count, go) }) { pad ->
        Column(Modifier.padding(bottom = pad.calculateBottomPadding())) {
            Column(Modifier.fillMaxWidth().background(Teal).statusBarsPadding().padding(20.dp)) {
                Text("Bonjour ${s.user}", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text("Que cherchez-vous aujourd’hui ?", color = Color.White, fontSize = 12.sp)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(q, { q = it }, Modifier.fillMaxWidth(), singleLine = true, shape = RoundedCornerShape(14.dp),
                    placeholder = { Text("Rechercher un produit") },
                    colors = OutlinedTextFieldDefaults.colors(focusedContainerColor = Color.White, unfocusedContainerColor = Color.White,
                        focusedBorderColor = Color.Transparent, unfocusedBorderColor = Color.Transparent))
            }
            LazyVerticalGrid(GridCells.Fixed(2), contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(list) { p -> ProductCard(p) { s.add(p.id) } }
            }
        }
    }
}

@Composable
fun ProductCard(p: Product, onAdd: () -> Unit) = Card(
    shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = Color.White)
) {
    Column(Modifier.padding(10.dp)) {
        Box(Modifier.fillMaxWidth().height(110.dp).background(AppBg, RoundedCornerShape(14.dp)), Alignment.Center) {
            Text(p.emoji, fontSize = 56.sp)
        }
        Spacer(Modifier.height(8.dp))
        Text(p.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Text(p.desc, fontSize = 11.sp, color = Color.Gray, maxLines = 1)
        Text(money(p.price), color = Teal, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        Spacer(Modifier.height(6.dp))
        Button(onAdd, Modifier.fillMaxWidth().height(40.dp), shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Amber), contentPadding = PaddingValues(0.dp)) {
            Text("Ajouter", color = Color(0xFF0F2E2A), fontWeight = FontWeight.Bold, fontSize = 12.sp)
        }
    }
}

@Composable
fun CartScreen(s: ShopState, go: (String) -> Unit) {
    Scaffold(containerColor = MaterialTheme.colorScheme.background, bottomBar = { ShopBar("cart", s.count, go) }) { pad ->
        Column(Modifier.padding(pad).padding(20.dp)) {
            Title("Votre panier")
            Spacer(Modifier.height(12.dp))
            if (s.cart.isEmpty()) {
                Box(Modifier.weight(1f).fillMaxWidth(), Alignment.Center) { Text("Votre panier est vide 🛒", color = Color.Gray) }
            } else LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(s.cart.keys.sorted()) { id ->
                    val p = products.first { it.id == id }
                    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
                        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.size(52.dp).background(AppBg, RoundedCornerShape(12.dp)), Alignment.Center) { Text(p.emoji, fontSize = 28.sp) }
                            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                                Text(p.name, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                                Text(money(p.price), color = Teal, fontSize = 12.sp)
                            }
                            QtyBtn("−") { s.dec(id) }
                            Text("${s.cart[id] ?: 0}", Modifier.padding(horizontal = 10.dp), fontWeight = FontWeight.Bold)
                            QtyBtn("+") { s.add(id) }
                        }
                    }
                }
            }
            Text("Total : ${money(s.total)}", Modifier.fillMaxWidth().padding(vertical = 12.dp), textAlign = TextAlign.End,
                color = Teal, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Btn("Passer la commande", { if (s.cart.isNotEmpty()) go("checkout") })
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Btn("Vider", { s.cart.clear() }, true, Modifier.weight(1f))
                Btn("Boutique", { go("home") }, true, Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun QtyBtn(t: String, onClick: () -> Unit) =
    Box(Modifier.size(32.dp).background(Mint, RoundedCornerShape(10.dp)).clickable(onClick = onClick), Alignment.Center) {
        Text(t, color = Teal, fontWeight = FontWeight.Bold)
    }

@Composable
fun CheckoutScreen(s: ShopState, go: (String) -> Unit) = Screen {
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(20.dp).verticalScroll(rememberScrollState())) {
        Title("Finaliser la commande")
        Spacer(Modifier.height(12.dp))
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                s.cart.keys.sorted().forEach { id ->
                    val p = products.first { it.id == id }
                    Text("${p.name} × ${s.cart[id]} — ${money(p.price * (s.cart[id] ?: 0))}", fontSize = 12.sp)
                }
            }
        }
        Text("Total : ${money(s.total)}", Modifier.fillMaxWidth().padding(vertical = 8.dp), textAlign = TextAlign.End,
            color = Teal, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Text("Livraison", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TealDark)
        Spacer(Modifier.height(8.dp))
        Field("Nom du destinataire", s.recipient, { s.recipient = it }); Spacer(Modifier.height(10.dp))
        Field("Téléphone (test)", s.phone, { s.phone = it }); Spacer(Modifier.height(10.dp))
        Field("Adresse (test)", s.address, { s.address = it })
        Spacer(Modifier.height(24.dp))
        Btn("Continuer vers le paiement", { go("payment") })
        Spacer(Modifier.height(8.dp))
        Btn("Retour au panier", { go("cart") }, true)
    }
}

@Composable
fun PaymentScreen(s: ShopState, go: (String) -> Unit) = Screen {
    var method by remember { mutableStateOf(0) }
    var done by remember { mutableStateOf(false) }
    Column(Modifier.fillMaxSize().systemBarsPadding().padding(20.dp)) {
        Title("Paiement")
        Spacer(Modifier.height(16.dp))
        Box(Modifier.fillMaxWidth().background(Mint, RoundedCornerShape(18.dp)).padding(18.dp), Alignment.Center) {
            Text("À payer : ${money(s.total)}", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = TealDark)
        }
        Spacer(Modifier.height(16.dp))
        Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
            listOf("Paiement à la livraison", "Carte bancaire").forEachIndexed { i, l ->
                Row(Modifier.fillMaxWidth().clickable { method = i }.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(method == i, { method = i }, colors = RadioButtonDefaults.colors(selectedColor = Teal))
                    Text(l, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        Btn("Confirmer", { done = true })
        Spacer(Modifier.height(8.dp))
        Btn("Retour", { go("checkout") }, true)
    }
    if (done) AlertDialog(
        onDismissRequest = {}, title = { Text("Commande confirmée ✅") },
        text = { Text("Merci ${s.user} ! Livraison à ${s.address}.") },
        confirmButton = { TextButton({ s.cart.clear(); done = false; go("home") }) { Text("OK", color = Teal) } }
    )
}

@Composable
fun ProfileScreen(s: ShopState, go: (String) -> Unit) {
    Scaffold(containerColor = MaterialTheme.colorScheme.background, bottomBar = { ShopBar("profile", s.count, go) }) { pad ->
        Column(Modifier.padding(pad).padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Spacer(Modifier.height(40.dp))
            Box(Modifier.size(96.dp).background(Teal, androidx.compose.foundation.shape.CircleShape), Alignment.Center) {
                Text(s.user.take(1).uppercase(), color = Color.White, fontSize = 40.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(12.dp))
            Title(s.user)
            Spacer(Modifier.height(32.dp))
            Btn("Se déconnecter", { go("login") }, true)
        }
    }
}
