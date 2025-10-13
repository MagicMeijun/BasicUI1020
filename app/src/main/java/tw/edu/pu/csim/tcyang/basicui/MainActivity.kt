package tw.edu.pu.csim.tcyang.basicui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import tw.edu.pu.csim.tcyang.basicui.ui.theme.BasicUITheme
import androidx.compose.foundation.background // for .background()
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.Alignment // for Alignment.CenterHorizontally
import androidx.compose.ui.graphics.Color // for Color(...)
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp

import androidx.compose.foundation.layout.size
import androidx.compose.ui.unit.dp

import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.Font
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.foundation.lazy.LazyColumn


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BasicUITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Main(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Main(name: String, modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize() // 1. 設定為全螢幕
            .background(Color(0x8aE0BBE4)), // 2. 設定淺紫色背景 (這是一個淺紫色的例子)
        horizontalAlignment = Alignment.CenterHorizontally, // 3. 設定水平置中
        verticalArrangement = Arrangement.Top // 4. 設定垂直靠上
    ) {
        // Your content here, for example:
        Text(
            text = "411300467",
            modifier = modifier
        )

        Text(
            text = stringResource(R.string.app_title),
            fontSize = 25.sp,
            color = Color.Blue,
            fontFamily = FontFamily(Font(R.font.kai))
        )

        Spacer(modifier = Modifier.size(20.dp))

        Text(
            text = stringResource(R.string.app_author),
            fontSize = 20.sp,
            color = Color(0xFF654321)
        )

        //圖片
        Row {
            Image(
                painter = painterResource(id = R.drawable.android),
                contentDescription = "compose icon",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Yellow),
                alpha = 0.6f,
            )

            Image(
                painter = painterResource(id = R.drawable.compose),
                contentDescription = "animal514 icon",
                modifier = Modifier.size(100.dp)
            )

            Image(
                painter = painterResource(id = R.drawable.firebase),
                contentDescription = "Firebase icon",
                modifier = Modifier.size(100.dp)
            )
        }

        var Animals = listOf(
            R.drawable.animal0, R.drawable.animal1,
            R.drawable.animal2, R.drawable.animal3,
            R.drawable.animal4, R.drawable.animal5,
            R.drawable.animal6, R.drawable.animal7,
            R.drawable.animal8, R.drawable.animal9
        )

        var AnimalsName = arrayListOf(
            "鴨子", "企鵝",
            "青蛙", "貓頭鷹", "海豚", "牛", "無尾熊", "獅子", "狐狸", "小雞"
        )

        LazyRow {
            items(50) { index ->
                Text(text = AnimalsName[index % 10])
                Image(
                    painter = painterResource(id = Animals[index % 10]),
                    contentDescription = "可愛動物圖片",
                    modifier = Modifier.size(60.dp)
                )
                Spacer(modifier = Modifier.size(10.dp))
            }
        }

        //按鈕
        Spacer(modifier = Modifier.size(10.dp))
        Row {
            Button(onClick = {
            }) {
                Text(text = "歡迎修課")
            }

            Spacer(modifier = Modifier.size(10.dp))

            Button(onClick = {
            }) {
                Text(text = "展翅飛翔")
            }

            Spacer(modifier = Modifier.size(10.dp))

            Button(onClick = {
            }) {
                Text(text = "結束App")
            }
        }

        // 假設 robots 列表已宣告
        val robots = listOf(
            R.drawable.aminal514, R.drawable.robot1,
            R.drawable.robot2, R.drawable.robot3,
            R.drawable.robot4,
        )
        val listSize = robots.size // 列表長度為 5

        // 修正 LazyColum -> LazyColumn
        LazyColumn {
            items(20) { index ->
                val itemIndex = index % listSize

                // ★ 關鍵：使用 Column 確保 Text 和 Image 垂直堆疊 ★
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(horizontal = 4.dp)
                ) {
                    // 1. 顯示索引（Text）
                    Text(text = "$index")

                    // 2. 顯示圖片（Image）
                    Image(
                        painter = painterResource(id = robots[itemIndex]),
                        contentDescription = "機器人圖片",
                        modifier = Modifier.size(60.dp)
                    )
                }

                // 3. 項目之間的間隔
                Spacer(modifier = Modifier.size(10.dp))
            }
        }
    }
}