package es.morchon.muestrainfo

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        //Inicializar los TextView

        var tvNombre: TextView = findViewById(R.id.tvNombre)
        var tvCiudad: TextView = findViewById(R.id.tvCiudad)
        var tvCp: TextView = findViewById(R.id.tvCp)
        var tvTitulo: TextView = findViewById(R.id.tvTitulo)

        //Recoger los datos que llegan en el Intent
        val extras = intent.extras

        //se comprueba que extras no es nulo para evitar errores
        if(extras != null){
            //extraer los datos usando las mismas llaves
            val nombreRecibido = extras.getString("CLAVE_NOMBRE")
            val ciudadRecibida = extras.getString("CLAVE_CIUDAD")
            val cpRecibido = extras.getString("CLAVE_CP")

            //Mostrar los datos en los TextView
            tvNombre.text = nombreRecibido
            tvCiudad.text = ciudadRecibida
            tvCp.text = cpRecibido

        }

    }
}