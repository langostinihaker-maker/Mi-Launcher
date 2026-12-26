# TOCINO OS ❄️

Mi propio launcher para Android.

Version: 1.0
Creador: Langostinihaker

## Características
- Reloj digital
- Fondo futurista
- Iconos personalizados
- Menú de aplicaciones
- Tema navideñopackage com.tocino.launcher

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.content.pm.PackageManager
import android.widget.*
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pantalla = LinearLayout(this)
        pantalla.orientation = LinearLayout.VERTICAL
        pantalla.gravity = Gravity.CENTER
        pantalla.setPadding(24, 24, 24, 24)
        pantalla.setBackgroundColor(Color.rgb(8, 11, 24))

        val titulo = TextView(this)
        titulo.text = "❄ TOCINO OS ❄"
        titulo.textSize = 30f
        titulo.setTextColor(Color.CYAN)
        titulo.gravity = Gravity.CENTER

        val reloj = TextView(this)
        reloj.text = "MERRY CHRISTMAS 🎄"
        reloj.textSize = 22f
        reloj.setTextColor(Color.WHITE)
        reloj.gravity = Gravity.CENTER

        val boton = Button(this)
        boton.text = "APLICACIONES"

        boton.setOnClickListener {
            val intent = Intent(Intent.ACTION_MAIN)
            intent.addCategory(Intent.CATEGORY_LAUNCHER)
            val apps = packageManager.queryIntentActivities(intent, 0)

            val nombres = apps.map {
                it.loadLabel(packageManager).toString()
            }

            val lista = AlertDialog.Builder(this)
                .setTitle("Mis aplicaciones")
                .setItems(nombres.toTypedArray()) { _, posicion ->
                    val actividad = apps[posicion].activityInfo
                    val abrir = Intent(Intent.ACTION_MAIN)
                    abrir.setClassName(
                        actividad.packageName,
                        actividad.name
                    )
                    startActivity(abrir)
                }
                .setNegativeButton("Cerrar", null)
                .create()

            lista.show()
        }

        pantalla.addView(titulo)
        pantalla.addView(reloj)
        pantalla.addView(boton)

        setContentView(pantalla)
    }
}pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TOCINO OS"
include(":app")
