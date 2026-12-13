package zw.co.ilsa.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF173C56)
private val Teal = Color(0xFF23866B)
private val Pale = Color(0xFFF3F7FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { IlsaApp() }
    }
}

@Composable
fun IlsaApp() {
    var page by remember { mutableStateOf("Home") }
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Navy,
            secondary = Teal,
            background = Pale,
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Pale,
            topBar = {
                Column(
                    Modifier.fillMaxWidth().background(Navy).padding(18.dp)
                ) {
                    Text("ILSA", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("Inclusive Learning Support Assistant", color = Color.White.copy(alpha = .88f), fontSize = 12.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Every Learner Can Learn", color = Color.White, fontWeight = FontWeight.SemiBold)
                }
            },
            bottomBar = {
                NavigationBar {
                    listOf("Home", "Learners", "Screening", "IEP", "Progress").forEach { item ->
                        NavigationBarItem(
                            selected = page == item,
                            onClick = { page = item },
                            icon = {
                                Icon(
                                    imageVector = when(item) {
                                        "Home" -> Icons.Default.Home
                                        "Learners" -> Icons.Default.People
                                        "Screening" -> Icons.Default.Assignment
                                        "IEP" -> Icons.Default.TrackChanges
                                        else -> Icons.Default.ShowChart
                                    },
                                    contentDescription = item
                                )
                            },
                            label = { Text(item) }
                        )
                    }
                }
            }
        ) { padding ->
            Column(
                Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                when(page) {
                    "Home" -> HomeScreen(onOpen = { page = it })
                    "Learners" -> LearnersScreen()
                    "Screening" -> ScreeningScreen()
                    "IEP" -> IepScreen()
                    "Progress" -> ProgressScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen(onOpen: (String) -> Unit) {
    Text("Welcome to ILSA", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Navy)
    Text("Inclusive learning support for ECD A/B and Grades 1–7.")
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        SummaryCard("Learners", "0", Modifier.weight(1f))
        SummaryCard("Assessments", "0", Modifier.weight(1f))
    }
    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        SummaryCard("Active IEPs", "0", Modifier.weight(1f))
        SummaryCard("Reviews due", "0", Modifier.weight(1f))
    }
    Text("Main activities", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    ActionCard("Register a learner", "Create an individual learner profile", Icons.Default.PersonAdd) { onOpen("Learners") }
    ActionCard("Start screening", "Record literacy and numeracy observations", Icons.Default.Assignment) { onOpen("Screening") }
    ActionCard("Manage learning plans", "Prepare individualised learning goals", Icons.Default.TrackChanges) { onOpen("IEP") }
    ActionCard("Monitor progress", "Review learning progress over time", Icons.Default.ShowChart) { onOpen("Progress") }
    InfoNote("Offline-first design: learner records will be stored on this device in a protected local database.")
}

@Composable
fun SummaryCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier, shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text(value, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Navy)
            Text(title, color = Color.DarkGray)
        }
    }
}

@Composable
fun ActionCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = Teal, modifier = Modifier.size(30.dp))
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.SemiBold, color = Navy)
                Text(subtitle, fontSize = 12.sp, color = Color.DarkGray)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null)
        }
    }
}

@Composable
fun InfoNote(message: String) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE6F2ED))) {
        Text(message, Modifier.padding(14.dp), color = Color(0xFF245D4B), fontSize = 13.sp)
    }
}

@Composable
fun LearnersScreen() {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var grade by remember { mutableStateOf("ECD A") }
    var school by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("") }

    Text("Learner registration", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Navy)
    Text("Register one learner at a time. This first interface is a screen prototype; permanent database storage will be added in the next development step.")
    OutlinedTextField(name, { name = it; notice = "" }, label = { Text("Learner full name") }, modifier = Modifier.fillMaxWidth())
    OutlinedTextField(age, { age = it; notice = "" }, label = { Text("Age in years") }, modifier = Modifier.fillMaxWidth())
    var expanded by remember { mutableStateOf(false) }
    Box {
        OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
            Text("Grade: $grade")
        }
        DropdownMenu(expanded, onDismissRequest = { expanded = false }) {
            listOf("ECD A", "ECD B", "Grade 1", "Grade 2", "Grade 3", "Grade 4", "Grade 5", "Grade 6", "Grade 7").forEach {
                DropdownMenuItem(text = { Text(it) }, onClick = { grade = it; expanded = false })
            }
        }
    }
    OutlinedTextField(school, { school = it }, label = { Text("School") }, modifier = Modifier.fillMaxWidth())
    Button(
        onClick = { notice = if(name.isBlank() || age.toIntOrNull() == null) "Enter the learner's name and a valid age." else "Profile details captured for the next save step." },
        modifier = Modifier.fillMaxWidth()
    ) { Text("Review learner details") }
    if(notice.isNotBlank()) InfoNote(notice)
}

@Composable
fun ScreeningScreen() {
    Text("Learning screening", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Navy)
    Text("Screening explores possible indicators. It does not provide a medical or clinical diagnosis.")
    InfoNote("Literacy: possible dyslexia indicators")
    listOf("Letter and sound recognition", "Sound blending", "Word reading", "Spelling", "Reading fluency and comprehension").forEach { BulletLine(it) }
    InfoNote("Numeracy: possible dyscalculia indicators")
    listOf("Number recognition", "Counting and quantity", "Number relationships", "Basic operations", "Mathematical reasoning").forEach { BulletLine(it) }
    Text("Classroom performance scale", fontWeight = FontWeight.Bold)
    Text("2 – Independent     1 – With support     0 – Not yet demonstrated")
    Text("Not attempted – unscored. These are descriptive classroom ratings, not diagnostic cut-offs.")
}

@Composable
fun BulletLine(text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("•", color = Teal, fontSize = 20.sp, modifier = Modifier.padding(end = 8.dp))
        Text(text)
    }
}

@Composable
fun IepScreen() {
    var goal by remember { mutableStateOf("") }
    var strategy by remember { mutableStateOf("") }
    Text("Individualised Education Plan", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Navy)
    Text("IEP goals should reflect the learner's strengths, assessed needs and classroom evidence.")
    OutlinedTextField(goal, { goal = it }, label = { Text("Learning goal") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
    OutlinedTextField(strategy, { strategy = it }, label = { Text("Teaching strategy / support") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
    InfoNote("The complete IEP will include baseline performance, responsible persons, resources, review dates and evidence of progress.")
}

@Composable
fun ProgressScreen() {
    Text("Learner progress", fontSize = 23.sp, fontWeight = FontWeight.Bold, color = Navy)
    Text("Progress will be measured by comparing dated assessment records and IEP goal evidence.")
    InfoNote("No progress scores are shown until real assessment records have been entered.")
    listOf("Baseline assessment", "Intervention period", "Follow-up assessment", "IEP review and next steps").forEachIndexed { index, item ->
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Teal, shape = RoundedCornerShape(50)) {
                Text("${index + 1}", color = Color.White, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
            }
            Spacer(Modifier.width(10.dp))
            Text(item)
        }
    }
}
