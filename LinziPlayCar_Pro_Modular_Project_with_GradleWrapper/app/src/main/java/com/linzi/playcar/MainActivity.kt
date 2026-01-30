
package com.linzi.playcar

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnAppManager).setOnClickListener {
            startActivity(Intent(this, com.linzi.playcar.appmanager.AppManagerActivity::class.java))
        }

        findViewById<Button>(R.id.btnWallpaper).setOnClickListener {
            startActivity(Intent(this, com.linzi.playcar.wallpaper.WallpaperActivity::class.java))
        }

        findViewById<Button>(R.id.btnAdbTool).setOnClickListener {
            startActivity(Intent(this, com.linzi.playcar.adbtool.AdbToolActivity::class.java))
        }
    }
}
