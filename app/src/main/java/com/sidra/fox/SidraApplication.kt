package com.sidra.fox

import android.app.Application
import com.sidra.fox.data.SidraDatabase
import com.sidra.fox.data.SidraRepository
import com.tom_roush.pdfbox.android.PDFBoxResourceLoader

class SidraApplication : Application() {
    val database by lazy { SidraDatabase.get(this) }
    val repository by lazy { SidraRepository(this, database.dao()) }
    val agentRuntime by lazy { com.sidra.fox.data.AgentRuntime(database.dao()) }
    val projectMemoryStore by lazy { com.sidra.fox.data.ProjectMemoryStore(database.dao()) }
    val knowledgeRetriever by lazy { com.sidra.fox.data.LocalKnowledgeRetriever(database.dao()) }

    override fun onCreate() {
        super.onCreate()
        PDFBoxResourceLoader.init(applicationContext)
    }
}
