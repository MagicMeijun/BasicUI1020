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
import android.app.Activity
import android.media.MediaPlayer
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ButtonDefaults.buttonColors
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height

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

        Row {

            val context = LocalContext.current

            // 宣告 MediaPlayer 狀態（記得要在 Composable 內）
            var mper: MediaPlayer? by remember { mutableStateOf(null) }

            //按鈕
            Button(
                onClick = {
                    mper?.release()  //釋放資源
                    mper = null // 清除舊引用
                    mper = MediaPlayer.create(context, R.raw.tcyang) //設定音樂
                    mper?.start()  } , //開始播放
                modifier = Modifier
                    .fillMaxWidth(0.33f)
                    .fillMaxHeight(0.5f),
                colors = buttonColors(Color.Green)
            ) {
                Text(text = "歡迎", color = Color.Blue)
                Text(text = "修課", color = Color.Red)
                Image(
                    painterResource(id = R.drawable.aminal514),
                    contentDescription ="aminal514 icon")
            }

            Text(" ")

            Button(
                onClick = {
                    mper?.release()  //釋放資源
                    mper = null // 清除舊引用
                    mper = MediaPlayer.create(context, R.raw.fly) //設定音樂
                    mper?.start()  },  //開始播放
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .fillMaxHeight(0.4f),
                colors = buttonColors(Color.Blue)
            ) {
                Text(text = "展翅飛翔", color = Color.White)
                Image(
                    painterResource(id = R.drawable.fly),
                    contentDescription ="fly icon")
            }

            Text(" ")

            Button(
                onClick = {
                    // 安全轉型為 Activity
                    val activity = context as? Activity
                    activity?.finish()
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00BFFF)),
                shape = CutCornerShape(10),
                border = BorderStroke(1.dp, Color.Blue),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp)
            ) {
                Text("結束 APP")
            }

            DisposableEffect(Unit) { // Unit 作為 key 表示這個 effect 只會執行一次
                onDispose {
                    // 釋放 MediaPlayer 資源，避免記憶體洩漏
                    mper?.release()
                    mper = null
                }
            }
        }

        //作業
        var currentImage by remember { mutableStateOf(R.drawable.aminal514) }

        Button(onClick = {
            // 依照當前顯示的圖片來切換
            currentImage = if (currentImage == R.drawable.aminal514) {
                R.drawable.android
            } else {
                R.drawable.aminal514
            }
        }) {
            Text("切換圖片")
        }

        // 顯示圖片
        Image(
            painter = painterResource(id = currentImage),
            contentDescription = "切換圖片",
            modifier = Modifier
                .width(1000.dp)
                .height(1200.dp)
        )
    }
}