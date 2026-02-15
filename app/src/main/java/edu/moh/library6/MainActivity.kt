package edu.moh.library6

import LibDatabase
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import kotlinx.android.synthetic.main.activity_main.*

class MainActivity : AppCompatActivity() {

    lateinit var Lib: LibDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Lib=LibDatabase(this)
        button2.setOnClickListener {
            val int=Intent(this, ListActivity::class.java)
            startActivity(int)

        }
    }
        fun button(view: View){
            val member=editTextTextPersonName.text.toString()
            val namebook=editTextTextPersonName2.text.toString()
            val date=editTextTextPersonName3.text.toString()
            editTextTextPersonName.text.clear()
            editTextTextPersonName2.text.clear()
            editTextTextPersonName3.text.clear()

            if (member.isNotEmpty() || namebook.isNotEmpty() || date.isNotEmpty()) {
                Lib.addProduct(member, namebook, date)

                Toast.makeText(this, "تمت الاضافة بنجاح ", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "الرجاء ادخال البيانات المطلوبة", Toast.LENGTH_SHORT).show()

            }
        }
    }