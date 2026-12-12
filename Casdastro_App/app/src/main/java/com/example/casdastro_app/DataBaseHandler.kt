package com.example.casdastro_app

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DataBaseHandler(context: Context) : SQLiteOpenHelper(
    context,
    "bdAgenda",
    null,
    2
) {
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("CREATE TABLE agenda(" +
            "_id            INTEGER PRIMARY KEY AUTOINCREMENT," +
            "nome           TEXT, " +
            "telefone       TEXT, " +
            "email          TEXT, " +
            "dataCadastro   TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS agenda")
        onCreate(db)
    }

    fun incluirAgenda(age : Agenda) {
        val bd = this.writableDatabase
        val valores = ContentValues()
        valores.put("nome", age.nome)
        valores.put("telefone", age.telefone)
        valores.put("email", age.email)
        valores.put("datacadastro", age.dataCadastro)
        bd.insert("agenda", null, valores)
        bd.close()
    }

    fun alterarAgenda(age : Agenda) {
        val bd = writableDatabase
        val valores = ContentValues()
        valores.put("nome", age.nome)
        valores.put("telefone", age.telefone)
        valores.put("email", age.email)
        valores.put("datacadastro", age.dataCadastro)
        bd.update("agenda",
            valores,
            "_id = ${age.id}",
            null)
        bd.close()
    }

    fun excluirAgenda(id : Int) {
        val bd = writableDatabase
        bd.delete("agenda",
            "_id = ${ id }",
            null
        )
    }

    fun pesquisar(id : Int) : Agenda? {
        val bd = this.readableDatabase
        var resultadoConsulta = bd.query("agenda",
            null,
            "_id = ${id} ",
            null,
            null,
            null,
            null)

        if ( resultadoConsulta.moveToNext() ) {
            // Define e inicia o objeto agenda:
            var age = Agenda(
                resultadoConsulta.getInt(0),
                resultadoConsulta.getString(1),
                resultadoConsulta.getString(2),
                resultadoConsulta.getString(3),
                resultadoConsulta.getString(4)
            )
            return age
        }
        else {
            return null
        }
    }
}