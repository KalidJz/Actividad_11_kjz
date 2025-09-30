package com.example.mylogin5a

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelperUsuario(context: Context) : SQLiteOpenHelper(context, DB_NAME, null, DB_VERSION) {

    companion object {
        private const val DB_VERSION = 1
        private const val DB_NAME = "dbServicios"
        private const val TABLE_NAME = "usuarios"
        private const val KEY_ID = "id"
        private const val USER_LOGIN = "userLogin"
        private const val USER_PASS = "userPass"
        private const val USER_EMAIL = "userEmail"
        private const val USER_NOMBRE = "userNombre"
    }

    private val sqlCreate = """
        CREATE TABLE $TABLE_NAME (
            $KEY_ID INTEGER PRIMARY KEY AUTOINCREMENT,
            $USER_LOGIN TEXT,
            $USER_PASS TEXT,
            $USER_EMAIL TEXT,
            $USER_NOMBRE TEXT
        )
    """.trimIndent()

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(sqlCreate)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    override fun onDowngrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        onUpgrade(db, oldVersion, newVersion)
    }
}
