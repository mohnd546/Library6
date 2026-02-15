package edu.moh.library6

import LibDatabase
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import kotlinx.android.synthetic.main.activity_list.*

class ListActivity : AppCompatActivity() {
    lateinit var Lib:LibDatabase
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)
        Lib=LibDatabase(this)
        print()
    }
    fun print(){
       var db= Lib.ShowDatabase()
        val adapter=ArrayAdapter<String>(this,android.R.layout.simple_expandable_list_item_1,db)
        list.adapter=adapter

    }
}