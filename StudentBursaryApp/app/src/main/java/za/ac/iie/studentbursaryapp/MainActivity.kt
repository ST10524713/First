package za.ac.iie.studentbursaryapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.jar.Attributes

class MainActivity : AppCompatActivity() {

    enum class Programme {
        IT, Education, Nursing, Engineering, Business, Journalism
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val etName = findViewById<EditText>(R.id.Name)
        val NumAge = findViewById<EditText>(R.id.Age)
        val NumMark = findViewById<EditText>(R.id.AvgMark)
        val spProgramme = findViewById<Spinner>(R.id.Programme)
            spProgramme.adapter = ArrayAdapter<MainActivity.Programme>(
                this,android.R.layout.simple_list_item_1, Programme.values()
            )
        val Switch = findViewById<Switch>(R.id.switch1)
        val Check = findViewById<CheckBox>(R.id.checkBox)
        val Btn = findViewById<Button>(R.id.btn)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        Btn.setOnClickListener {
            if(etName.text.toString().isEmpty() || NumAge.text.toString().isEmpty() ||
                NumMark.text.toString().isEmpty()){
                tvResult.text = "Please complete all fields"
            } else {

                val name = etName.text.toString()
                val age = NumAge.text.toString().toInt()
                val mark = NumMark.text.toString().toDouble()
                val program = spProgramme.selectedItem as Programme
                val returning = Switch.isChecked
                val terms = Check.isChecked

                if (!terms) {
                    tvResult.text = "You must accept the bursary rules before you can continue "
                }else {
                    if (age >= 18 && (mark >= 70 ||
                                (mark == 65.0 && returning))){

                        if(returning) {
                            tvResult.text = "Congratulation $name! Your quality for the bursary as a returing student."

                        }else {
                            tvResult.text = "Congratulations $name! You qualify for the bursary."

                        }


                    }
                }
            }

        }
    }
}