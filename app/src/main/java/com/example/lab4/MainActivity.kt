package com.example.lab4

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import org.xmlpull.v1.XmlPullParser
import org.xmlpull.v1.XmlPullParserFactory

class MainActivity : AppCompatActivity() {
    private lateinit var btparse: Button
    private lateinit var tvres: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        btparse = findViewById(R.id.btnparse)
        tvres = findViewById(R.id.tvresult)
        btparse.setOnClickListener {
            parseXML()
        }
    }

    private fun parseXML() {
        try {
            val factory = XmlPullParserFactory.newInstance()
            factory.isNamespaceAware = true
            val parser = resources.getXml(R.xml.data)
            var eventType = parser.eventType
            val result = StringBuilder()
            var tagName = ""
            while (eventType != XmlPullParser.END_DOCUMENT) {
                when (eventType) {
                    XmlPullParser.START_TAG -> {
                        tagName = parser.name
                    }
                    XmlPullParser.TEXT -> {
                        val text = parser.text.trim()
                        if (text.isNotEmpty()) {
                            result.append("$tagName: $text\n")
                        }
                    }
                }
                eventType = parser.next()
            }
            tvres.text = result.toString()
        } catch (e: Exception) {
            e.printStackTrace()
            tvres.text = getString(R.string.error_parsing_xml)
        }
    }
}
