package com.mastercoding.coroutineseqapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import kotlinx.coroutines.*

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        CoroutineScope(Dispatchers.IO).launch {
            Log.v("TAGY", "The App started")

            val one = async {
                doSomeThingUseful1()
            }
            val two = async {
                doSomeThingUseful2()
            }

            val result = one.await() + two.await()
            Log.v("TAGY", "The Result is: $result")

        }




    }

    suspend fun doSomeThingUseful1() : Int{
        delay(9000)
        Log.v("TAGY", "Fun1 is DONE")
        return 11
    }

    suspend fun doSomeThingUseful2() : Int{
        delay(7000)
        Log.v("TAGY", "Fun2 is DONE")
        return 8
    }


}