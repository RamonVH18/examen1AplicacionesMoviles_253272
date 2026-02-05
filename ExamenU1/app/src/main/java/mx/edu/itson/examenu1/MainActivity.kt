package mx.edu.itson.examenu1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val gradosC=findViewById<EditText>(R.id.etC)
        val gradosF=findViewById<EditText>(R.id.etF)
        val gradosK=findViewById<EditText>(R.id.etK)
        val btnCelsius=findViewById<Button>(R.id.btnGC)
        val btnFahrenheit=findViewById<Button>(R.id.btnGF)
        val btnKelvin=findViewById<Button>(R.id.btnGK)

        btnCelsius.setOnClickListener {
            val f=gradosF.text.toString().toDoubleOrNull()
            val k=gradosK.text.toString().toDoubleOrNull()

            if(f!=null){
                val c=(f-32)/1.8
                gradosC.setText(c.toString())
            } else if (k!=null) {
                val c=k-273.15
                gradosC.setText(c.toString())
            }
        }

        btnFahrenheit.setOnClickListener {
            val c=gradosC.text.toString().toDoubleOrNull()
            val k=gradosK.text.toString().toDoubleOrNull()

            if(c!=null){
                val f=(c*1.8)+32
                gradosF.setText(f.toString())
            } else if (k!=null) {
                val f=((9*(k-273.15))/5)+32
                gradosF.setText(f.toString())
            }
        }

        btnKelvin.setOnClickListener {
            val c=gradosC.text.toString().toDoubleOrNull()
            val f=gradosF.text.toString().toDoubleOrNull()

            if(c!=null){
                val k=c+273.15
                gradosK.setText(k.toString())
            } else if (f!=null) {
                val k=((5*(f-32))/9)+273.15
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }
}