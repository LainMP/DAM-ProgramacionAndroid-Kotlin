package es.morchon.ejerciciointent

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        val txt1: EditText = findViewById(R.id.txt1)
        val txtN: EditText = findViewById(R.id.txtN)
        val checkBox: CheckBox = findViewById(R.id.checkBox)
        val btn1: Button = findViewById(R.id.btn1)
        
        btn1.setOnClickListener { 
            var nombre = txt1.text.toString()
            var numero = txtN.text.toString().toInt()
            
            val intent = Intent(this, Second::class.java)
            intent.putExtra("CLAVE_NOMBRE", nombre)
            intent.putExtra("CLAVE_EDAD", numero)
            startActivity(intent)            
        }
        
        
    }
}