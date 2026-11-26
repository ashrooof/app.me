package com.coursesfree.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF090A12)
private val Panel = Color(0xFF141624)
private val Muted = Color(0xFF9699AE)
private val Violet = Color(0xFF9274FF)
private val Mint = Color(0xFF78E3C2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CoursesApp() }
    }
}

private data class Course(
    val title: String,
    val subtitle: String,
    val category: String,
    val duration: String,
    val lessons: Int,
    val mark: String,
    val colors: List<Color>,
    val featured: Boolean = false
)

private val courses = listOf(
    Course("اتقن التصميم الرقمي", "من الفكرة إلى هوية بصرية متكاملة", "تصميم", "6 ساعات", 24, "✳", listOf(Color(0xFF6D50D8), Color(0xFF28214D)), true),
    Course("أساسيات البرمجة", "ابدأ رحلتك في عالم الأكواد", "برمجة", "8 ساعات", 32, "</>", listOf(Color(0xFF087F83), Color(0xFF123B4C))),
    Course("التسويق الذكي", "ابنِ استراتيجية تصنع الفرق", "أعمال", "4 ساعات", 18, "↗", listOf(Color(0xFFB66B39), Color(0xFF51304D))),
    Course("اللغة الإنجليزية", "طوّر مهاراتك بثقة", "لغات", "5 ساعات", 20, "Aa", listOf(Color(0xFF3863A8), Color(0xFF252B58)))
)

@Composable
private fun CoursesApp() {
    var selectedTab by remember { mutableStateOf(0) }
    var selectedCategory by remember { mutableStateOf("الكل") }
    var search by remember { mutableStateOf("") }
    var selectedCourse by remember { mutableStateOf<Course?>(null) }
    val categories = listOf("الكل", "برمجة", "تصميم", "أعمال", "لغات")
    val filtered = courses.filter {
        (selectedCategory == "الكل" || it.category == selectedCategory) &&
            (search.isBlank() || it.title.contains(search) || it.subtitle.contains(search))
    }

    MaterialTheme(colorScheme = darkColorScheme(
        background = Ink, surface = Panel, primary = Violet,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            if (selectedCourse != null) {
                CourseDetails(selectedCourse!!) { selectedCourse = null }
            } else {
                Scaffold(
                    containerColor = Ink,
                    bottomBar = { BottomBar(selectedTab) { selectedTab = it } }
                ) { padding ->
                    when (selectedTab) {
                        0 -> HomeScreen(
                            padding, search, { search = it }, categories,
                            selectedCategory, { selectedCategory = it }, filtered,
                            { selectedCourse = it }
                        )
                        1 -> ExploreScreen(padding, filtered) { selectedCourse = it }
                        else -> ProfileScreen(padding)
                    }
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(
    padding: PaddingValues,
    search: String,
    onSearch: (String) -> Unit,
    categories: List<String>,
    selectedCategory: String,
    onCategory: (String) -> Unit,
    filtered: List<Course>,
    onCourse: (Course) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(padding),
        contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 22.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("COURSES  /  FREE", color = Violet, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Spacer(Modifier.height(7.dp))
                    Text("اتعلم. تطوّر. انطلق.", fontSize = 25.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Text("مساحتك لاكتشاف مهارات جديدة", color = Muted, fontSize = 13.sp)
                }
                Box(Modifier.size(46.dp).clip(CircleShape).background(Brush.linearGradient(listOf(Violet, Color(0xFF40336F)))), contentAlignment = Alignment.Center) {
                    Icon(Icons.Rounded.AutoAwesome, null, tint = Color.White)
                }
            }
        }
        item {
            HeroCard()
        }
        item {
            OutlinedTextField(
                value = search, onValueChange = onSearch,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("ابحث عن دورة أو مهارة...", color = Muted, fontSize = 13.sp) },
                leadingIcon = { Icon(Icons.Rounded.Search, null, tint = Muted) },
                trailingIcon = { if (search.isNotEmpty()) IconButton(onClick = { onSearch("") }) { Icon(Icons.Rounded.Close, null) } },
                singleLine = true,
                shape = RoundedCornerShape(17.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Violet, unfocusedBorderColor = Color(0xFF292C3D),
                    focusedContainerColor = Panel, unfocusedContainerColor = Panel,
                    focusedTextColor = Color.White, unfocusedTextColor = Color.White
                )
            )
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("استكشف المجالات", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("عرض الكل", color = Violet, fontSize = 12.sp)
            }
            Spacer(Modifier.height(12.dp))
            Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(9.dp)) {
                categories.forEach { category ->
                    val active = category == selectedCategory
                    val bg by animateColorAsState(if (active) Violet else Panel, label = "category")
                    Box(Modifier.clip(RoundedCornerShape(30.dp)).background(bg).clickable { onCategory(category) }.padding(horizontal = 18.dp, vertical = 10.dp)) {
                        Text(category, color = Color.White, fontSize = 12.sp, fontWeight = if (active) FontWeight.Bold else FontWeight.Medium)
                    }
                }
            }
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("دورات مختارة لك", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Icon(Icons.Rounded.Tune, null, tint = Muted, modifier = Modifier.size(19.dp))
            }
        }
        items(filtered) { course -> CourseCard(course) { onCourse(course) } }
        if (filtered.isEmpty()) item { EmptyState() }
        item { Text("صُمم بشغف للتعلّم المستمر  ✦", color = Color(0xFF65697D), fontSize = 11.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center) }
    }
}

@Composable
private fun HeroCard() {
    Box(
        Modifier.fillMaxWidth().height(190.dp).clip(RoundedCornerShape(26.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF30245F), Color(0xFF171B32), Color(0xFF102C37))))
    ) {
        Box(Modifier.align(Alignment.CenterEnd).offset(x = 24.dp, y = 20.dp).size(160.dp).clip(CircleShape).background(Color.White.copy(alpha = .045f)))
        Box(Modifier.align(Alignment.CenterEnd).offset(x = (-18).dp, y = 20.dp).size(112.dp).clip(CircleShape).background(Color.White.copy(alpha = .045f)))
        Column(Modifier.align(Alignment.CenterStart).padding(horizontal = 22.dp).fillMaxWidth(.78f)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.AutoAwesome, null, tint = Mint, modifier = Modifier.size(15.dp))
                Spacer(Modifier.width(6.dp))
                Text("مسار تعلّم جديد", color = Mint, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(12.dp))
            Text("استثمر في نفسك،\nفالمعرفة تصنع مستقبلك.", color = Color.White, fontSize = 20.sp, lineHeight = 29.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(12.dp))
            Text("اكتشف دورات مختارة وابدأ اليوم  ←", color = Color(0xFFD7D1FF), fontSize = 11.sp)
        }
        Text("✦", modifier = Modifier.align(Alignment.TopEnd).padding(20.dp), color = Color(0xFFB6A7FF), fontSize = 24.sp)
    }
}

@Composable
private fun CourseCard(course: Course, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(22.dp)).background(Panel)
            .clickable(onClick = onClick).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(102.dp, 112.dp).clip(RoundedCornerShape(17.dp))
                .background(Brush.linearGradient(course.colors)),
            contentAlignment = Alignment.Center
        ) {
            Text(course.mark, color = Color.White.copy(alpha = .92f), fontSize = 30.sp, fontWeight = FontWeight.Black)
            Text("MASTERCLASS", color = Color.White.copy(alpha = .6f), fontSize = 7.sp, letterSpacing = 1.5.sp, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 10.dp))
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(course.category.uppercase(), color = Mint, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.2.sp)
            Text(course.title, color = Color.White, fontSize = 15.sp, fontWeight = FontWeight.Bold)
            Text(course.subtitle, color = Muted, fontSize = 10.sp, lineHeight = 16.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.PlayCircleOutline, null, tint = Muted, modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text("${course.lessons} درس", color = Muted, fontSize = 10.sp)
                Spacer(Modifier.width(12.dp))
                Icon(Icons.Rounded.Schedule, null, tint = Muted, modifier = Modifier.size(13.dp))
                Spacer(Modifier.width(4.dp))
                Text(course.duration, color = Muted, fontSize = 10.sp)
            }
        }
        Icon(Icons.Rounded.ChevronLeft, null, tint = Violet)
    }
}

@Composable
private fun ExploreScreen(padding: PaddingValues, list: List<Course>, onCourse: (Course) -> Unit) {
    Column(Modifier.fillMaxSize().padding(padding).padding(20.dp)) {
        Text("اكتشف", fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
        Text("كل ما تحتاجه لتطوير مهاراتك", color = Muted, fontSize = 13.sp)
        Spacer(Modifier.height(20.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(list) { CourseCard(it) { onCourse(it) } }
        }
    }
}

@Composable
private fun CourseDetails(course: Course, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        IconButton(onClick = onBack) { Icon(Icons.Rounded.ArrowForward, "رجوع", tint = Color.White) }
        Spacer(Modifier.height(12.dp))
        Box(Modifier.fillMaxWidth().height(245.dp).clip(RoundedCornerShape(28.dp)).background(Brush.linearGradient(course.colors)), contentAlignment = Alignment.Center) {
            Text(course.mark, color = Color.White, fontSize = 72.sp, fontWeight = FontWeight.Black)
        }
        Spacer(Modifier.height(25.dp))
        Text(course.category.uppercase(), color = Mint, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
        Spacer(Modifier.height(8.dp))
        Text(course.title, color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.ExtraBold)
        Spacer(Modifier.height(8.dp))
        Text(course.subtitle, color = Muted, fontSize = 14.sp)
        Spacer(Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            DetailPill("${course.lessons} درس", Icons.Rounded.MenuBook)
            DetailPill(course.duration, Icons.Rounded.Schedule)
        }
        Spacer(Modifier.height(24.dp))
        Text("عن الدورة", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("مسار تعليمي مصمم لمساعدتك على اكتساب مهارات عملية خطوة بخطوة، مع محتوى منظم وتجربة تعلم واضحة.", color = Muted, lineHeight = 24.sp, fontSize = 13.sp)
        Spacer(Modifier.weight(1f))
        Button(onClick = { }, modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(17.dp), colors = ButtonDefaults.buttonColors(containerColor = Violet)) {
            Text("ابدأ التعلّم", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Spacer(Modifier.width(8.dp))
            Icon(Icons.Rounded.PlayArrow, null)
        }
    }
}

@Composable
private fun DetailPill(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(Modifier.clip(RoundedCornerShape(30.dp)).background(Panel).padding(horizontal = 14.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Violet, modifier = Modifier.size(15.dp))
        Spacer(Modifier.width(6.dp))
        Text(text, color = Color.White, fontSize = 11.sp)
    }
}

@Composable
private fun ProfileScreen(padding: PaddingValues) {
    Column(Modifier.fillMaxSize().padding(padding).padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(35.dp))
        Box(Modifier.size(88.dp).clip(CircleShape).background(Brush.linearGradient(listOf(Violet, Color(0xFF35305D)))), contentAlignment = Alignment.Center) {
            Icon(Icons.Rounded.Person, null, tint = Color.White, modifier = Modifier.size(42.dp))
        }
        Spacer(Modifier.height(15.dp))
        Text("مرحبًا بك", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
        Text("رحلتك التعليمية تبدأ من هنا", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(30.dp))
        listOf("دوراتي", "المحفوظات", "الإعدادات", "عن التطبيق").forEachIndexed { index, label ->
            Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).background(Panel).padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(listOf(Icons.Rounded.School, Icons.Rounded.BookmarkBorder, Icons.Rounded.Settings, Icons.Rounded.Info)[index], null, tint = Violet)
                Spacer(Modifier.width(13.dp))
                Text(label, modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
                Icon(Icons.Rounded.ChevronLeft, null, tint = Muted)
            }
            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
private fun EmptyState() {
    Column(Modifier.fillMaxWidth().padding(28.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Rounded.SearchOff, null, tint = Muted, modifier = Modifier.size(34.dp))
        Spacer(Modifier.height(8.dp))
        Text("مفيش نتائج مطابقة", color = Muted, fontSize = 13.sp)
    }
}

@Composable
private fun BottomBar(selected: Int, onSelect: (Int) -> Unit) {
    NavigationBar(containerColor = Color(0xFF10121D), contentColor = Color.White) {
        val items = listOf(
            Triple("الرئيسية", Icons.Rounded.Home, 0),
            Triple("استكشف", Icons.Rounded.Explore, 1),
            Triple("حسابي", Icons.Rounded.Person, 2)
        )
        items.forEach { (label, icon, index) ->
            NavigationBarItem(
                selected = selected == index,
                onClick = { onSelect(index) },
                icon = { Icon(icon, null) },
                label = { Text(label, fontSize = 10.sp) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Violet, selectedTextColor = Violet,
                    indicatorColor = Violet.copy(alpha = .14f),
                    unselectedIconColor = Muted, unselectedTextColor = Muted
                )
            )
        }
    }
}
