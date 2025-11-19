package com.example.crm.base_de_datos

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.crm.modelos.Cliente

class BaseDeDatosClientes(contexto: Context) :
    SQLiteOpenHelper(contexto, "ClientesDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase?) {
        val crearTabla = """
            CREATE TABLE clientes (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT NOT NULL,
                correo TEXT NOT NULL,
                telefono TEXT NOT NULL
            )
        """
        db?.execSQL(crearTabla)
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS clientes")
        onCreate(db)
    }

    fun insertarCliente(cliente: Cliente): Long {
        val db = writableDatabase
        val valores = ContentValues()

        valores.put("nombre", cliente.nombreCompleto)
        valores.put("correo", cliente.correoElectronico)
        valores.put("telefono", cliente.numeroTelefono)

        return db.insert("clientes", null, valores)
    }

    fun actualizarCliente(cliente: Cliente): Int {
        val db = writableDatabase
        val valores = ContentValues()

        valores.put("nombre", cliente.nombreCompleto)
        valores.put("correo", cliente.correoElectronico)
        valores.put("telefono", cliente.numeroTelefono)

        return db.update(
            "clientes",
            valores,
            "id = ?",
            arrayOf(cliente.idCliente.toString())
        )
    }

    fun eliminarCliente(idCliente: Int): Int {
        val db = writableDatabase
        return db.delete("clientes", "id = ?", arrayOf(idCliente.toString()))
    }

    fun obtenerTodosLosClientes(): MutableList<Cliente> {
        val lista = mutableListOf<Cliente>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM clientes", null)

        if (cursor.moveToFirst()) {
            do {
                val cliente = Cliente(
                    idCliente = cursor.getInt(0),
                    nombreCompleto = cursor.getString(1),
                    correoElectronico = cursor.getString(2),
                    numeroTelefono = cursor.getString(3)
                )
                lista.add(cliente)
            } while (cursor.moveToNext())
        }

        cursor.close()
        return lista
    }
}
