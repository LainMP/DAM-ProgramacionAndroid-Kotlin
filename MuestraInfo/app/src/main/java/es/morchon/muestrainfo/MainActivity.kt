package es.morchon.muestrainfo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val et1: EditText =  findViewById(R.id.et1)
        val et2: EditText = findViewById(R.id.et2)
        val et3: EditText = findViewById(R.id.et3)

        var btn1: Button = findViewById(R.id.btn1)

        //añadir el listener de click al boton
        btn1.setOnClickListener {
            val nombre = et1.text.toString()
            val ciudad = et2.text.toString()
            val cp = et3.text.toString()

            //crear el Intent para ir a la pantalla 2.
            val intent = Intent(this, MainActivity2::class.java)

            //Empaquetar los datos en el Intent (sistema clave-valor)
            intent.putExtra("CLAVE_NOMBRE", nombre)
            intent.putExtra("CLAVE_CIUDAD", ciudad)
            intent.putExtra("CLAVE_CP", cp)

            //Iniciar la nueva Activity
            startActivity(intent)
        }

    }
}