package com.example.witcher3guid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Witcher3GuideApp()
        }
    }
}

typealias Id = Int

sealed class Screen(val title: String) {
    object Home : Screen("Сюжет")
    object Guides : Screen("Гайды")
    object Gear : Screen("Доспехи и оружие")
    object Skills : Screen("Умения")
}

data class Guide(val id: Id, val title: String, val summary: String, val steps: List<String>)
enum class GearType { Доспех, Оружие }
data class Gear(
    val id: Id,
    val name: String,
    val type: GearType,
    val rarity: String,
    val location: String,
    val howToGet: String
)
data class Skill(
    val id: Id,
    val name: String,
    val category: String,
    val description: String
)

val sampleStory = listOf(
    "Ведьмак 3: Дикая Охота — ролевая игра с открытым миром, где вы играете за Геральта из Ривии."
)

val sampleGuides = listOf(
    Guide(
        id = 1,
        title = "Лут",
        summary = "Что собирать?",
        steps = listOf(
            "Всё и везде, где только это возможно.",
            "Обчищать можно и нужно всё в пределах видимости. На глазах у стражи в крупных городах обшаривать ящики не получится — сразу же получите по башке."
        )
    ),
    Guide(
        id = 2,
        title = "Торговля",
        summary = "Где продавать и что продавать",
        steps = listOf(
            "Куда сдаем: оружие — кузнецам, доспехи — бронникам, мусор — купцам-спонсорам, книги и записки — торговцу книгами в Новиграде.",
            "Что продавать: продаём ВСЁ КРОМЕ РЕЛИКТОВ. Из мусора — только обычный."
        )
    ),
    Guide(
        id = 3,
        title = "Крафт",
        summary = "Что разбирать и что создавать",
        steps = listOf(
            "Разбираем ВСЕ РЕЛИКТЫ, мусор — всё кроме обычного. Это даёт редкие и важные компоненты.",
            "Создаём ведьмачьи комплекты и улучшаем их. Под конец игры — ещё один комплект и самый сильный стальной меч."
        )
    ),
    Guide(
        id = 4,
        title = "Опыт и прохождение",
        summary = "Как играть эффективно",
        steps = listOf(
            "90% опыта мы получаем за выполнение квестов. Убийство мобов почти не даёт опыта.",
            "Обычное прохождение: идите по квестам как душе угодно.",
            "Прохождение маньяка: выполняйте квесты по порядку уровней (1-й, 2-й и т.д.), так не потеряете ни одного квеста."
        )
    )
)

val sampleGear = listOf(
    Gear(1,"Сет ведьмака: Школа Волка (мечи)", GearType.Оружие,"Редкий (комплект)","Чертежи: побочные квесты, сундуки в Новиграде и Оксенфурте","Выполните квесты, найдите чертежи и отнесите кузнецу."),
    Gear(2,"Шуба Нильфгаарда (доспех)", GearType.Доспех,"Обычный","Торговцы / крафт","Купить у торговцев или скрафтить по чертежу."),
    Gear(3,"Арбалет / Секира особая", GearType.Оружие,"Редкий","Секретные сундуки и награды за квесты","Выполните побочные квесты и исследуйте скрытые места."),
    Gear(4,"Панцирь из шкуры зверя", GearType.Доспех,"Необычный","Материалы — шкуры боссов","Убейте соответствующих монстров и создайте у кузнеца.")
)

val sampleSkills = listOf(
    Skill(1,"Мощный удар","Боевые","Увеличивает силу атаки на 20%"),
    Skill(2,"Отравляющие клинки","Боевые","Ваши клинки наносят дополнительный урон от яда"),
    Skill(3,"Знахарь","Алхимия","Позволяет создавать более мощные эликсиры"),
    Skill(4,"Акробат","Общие","Увеличивает скорость и ловкость Геральта")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Witcher3GuideApp() {
    var current by remember { mutableStateOf<Screen>(Screen.Home) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Ведьмак 3 — Справочник", fontWeight = FontWeight.Bold, fontSize = 22.sp) })
        },
        bottomBar = {
            BottomAppBar {
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { current = Screen.Home }) { Icon(Icons.Default.Home, contentDescription = "Сюжет") }
                    IconButton(onClick = { current = Screen.Guides }) { Icon(painterResource(id = R.drawable.ic_book), contentDescription = "Гайды") }
                    IconButton(onClick = { current = Screen.Gear }) { Icon(painterResource(id = R.drawable.ic_shield), contentDescription = "Экипировка") }
                    IconButton(onClick = { current = Screen.Skills }) { Icon(painterResource(id = R.drawable.ic_skills), contentDescription = "Умения") }
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (current) {
                is Screen.Home -> StoryScreen()
                is Screen.Guides -> GuidesScreen()
                is Screen.Gear -> GearScreen()
                is Screen.Skills -> SkillsScreen()
            }
        }
    }
}

@Composable
fun StoryScreen() {
    Column(Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState())) {
        Text("Кратко о сюжете", fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))
        sampleStory.forEach { BodyText(it) }

        Divider(Modifier.padding(vertical = 12.dp))
        SectionTitle("Пролог")
        BodyText("В начале ролика показано, как Йеннифэр спасается бегством от Чёрной Дикой Охоты. Геральт и Весемир отправляются по её следу. По пути они оказываются в Белом Саду, где им предстоит помочь местным жителям и столкнуться с грифоном. Геральт встречает императора Эмгыра, который поручает найти Цири — приёмную дочь Геральта.")

        Divider(Modifier.padding(vertical = 12.dp))
        SectionTitle("Акт I")
        BodyText("Геральт в одиночку отправляется в путь по Ничейной земле и Новиграду. В Велене встречает Кровавого Барона и узнаёт о его семье, в Новиграде — с Трисс и Йеннифэр. Постепенно выходит на след Цири, переплетаясь с интригами чародеек Ложи и подпольем Новиграда.")

        Divider(Modifier.padding(vertical = 12.dp))
        SectionTitle("Акт II")
        BodyText("Геральту предстоит собрать союзников для противостояния Дикой Охоте. Вместе с Цири исследуют Каэр Морхен. Друзья: Весемир, Ламберт, Эскель, Трисс, Йеннифэр и другие. Дикая Охота нападает на крепость — в битве погибает Весемир. Это становится переломным моментом для Цири.")

        Divider(Modifier.padding(vertical = 12.dp))
        SectionTitle("Акт III")
        BodyText("Геральт и Цири готовятся к финальной схватке. Отправляются в Скеллиге, где Цири сражается с Эредином, предводителем Дикой Охоты. Судьба мира зависит от решений Геральта и выбора по отношению к Цири. Концовка может быть разной: Цири станет ведьмачкой, императрицей Нильфгаарда или погибнет.")
    }
}

@Composable
fun GuidesScreen() {
    var selectedGuide by remember { mutableStateOf<Guide?>(null) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Гайды", fontSize = 24.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 12.dp))


        sampleGuides.forEach { guide ->
            Card(Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { selectedGuide = guide }) {
                Column(Modifier.padding(12.dp)) {
                    Text(guide.title, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                    Spacer(Modifier.height(4.dp))
                    Text(guide.summary, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }

    if (selectedGuide != null) {
        AlertDialog(
            onDismissRequest = { selectedGuide = null },
            confirmButton = { TextButton(onClick = { selectedGuide = null }) { Text("Закрыть") } },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    Text(selectedGuide!!.title, fontWeight = FontWeight.Bold, fontSize = 20.sp, modifier = Modifier.padding(bottom = 8.dp))
                    selectedGuide!!.steps.forEachIndexed { i, step ->
                        Text("${i + 1}. $step", fontSize = 16.sp, modifier = Modifier.padding(bottom = 6.dp))
                    }
                }
            }
        )
    }
}

@Composable
fun GearScreen() {
    var selectedGear by remember { mutableStateOf<Gear?>(null) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Доспехи и оружие", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))

        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
            sampleGear.forEach { gear ->
                Card(Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { selectedGear = gear }) {
                    Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(gear.name, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                            Text("${gear.type} • ${gear.rarity}", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text("Где: ${gear.location}", fontSize = 12.sp)
                    }
                }
            }
        }
    }

    if (selectedGear != null) {
        AlertDialog(
            onDismissRequest = { selectedGear = null },
            confirmButton = { TextButton(onClick = { selectedGear = null }) { Text("ОК") } },
            title = { Text(selectedGear!!.name, fontSize = 20.sp, fontWeight = FontWeight.Bold) },
            text = {
                Column(Modifier.verticalScroll(rememberScrollState())) {
                    Text("Тип: ${selectedGear!!.type}", fontSize = 16.sp)
                    Text("Редкость: ${selectedGear!!.rarity}", fontSize = 16.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("Где найти: ${selectedGear!!.location}", fontSize = 15.sp)
                    Spacer(Modifier.height(6.dp))
                    Text("Как получить:", fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                    Text(selectedGear!!.howToGet, fontSize = 15.sp)
                }
            }
        )
    }
}

@Composable
fun SkillsScreen() {
    var selectedSkill by remember { mutableStateOf<Skill?>(null) }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Умения", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))

        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState())) {
            sampleSkills.forEach { skill ->
                Card(Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { selectedSkill = skill }) {
                    Column(Modifier.padding(12.dp)) {
                        Text(skill.name, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
                        Text("Категория: ${skill.category}", fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }

    if (selectedSkill != null) {
        AlertDialog(
            onDismissRequest = { selectedSkill = null },
            confirmButton = { TextButton(onClick = { selectedSkill = null }) { Text("ОК") } },
            title = { Text(selectedSkill!!.name, fontSize = 20.sp, fontWeight = FontWeight.Bold) },
            text = { Text(selectedSkill!!.description, fontSize = 16.sp) }
        )
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(text, fontSize = 20.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(bottom = 6.dp))
}

@Composable
fun BodyText(text: String) {
    Text(text, fontSize = 16.sp, lineHeight = 22.sp, textAlign = TextAlign.Justify, modifier = Modifier.padding(bottom = 10.dp))
}