package cl.practica.android.kotlin.xml.appdescargasimulada

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import cl.practica.android.kotlin.xml.appdescargasimulada.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var progressBarStatus = 0
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        binding.tvMB.text = "5.0 MB"

        binding.btnAbrir.setOnClickListener {
            startDownload()
        }
    }

    private fun startDownload() {
        progressBarStatus = 0
        val mbTotal = 5.0
        binding.btnAbrir.isEnabled = false
        binding.tvDescargaCompleta.text = ""

        Thread{
            for (i in 1..100){
                Thread.sleep(100)
                var mbDescargado = i*mbTotal/100
                handler.post {
                    binding.progressBar.progress = i
                    binding.tvDescargando.text = "Descargando: $i%"
                    binding.tvMB.text = "$mbDescargado MB/$mbTotal MB"
                }
            }
            handler.post{
                binding.tvDescargaCompleta.text = "¡Descarga completa!"
                binding.btnAbrir.isEnabled = true
            }
        }.start()

    }
}