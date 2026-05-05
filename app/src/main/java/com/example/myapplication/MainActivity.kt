package com.example.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Solo cargamos el fragmento inicial si es una creación nueva (no restauración de estado)
        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, ContactListFragment())
                .commit()
        }
    }

    /**
     * Navega al fragmento de detalle del contacto seleccionado.
     * Se añade a la pila trasera para poder volver con el botón "Atrás".
     */
    fun showContactDetail(contact: Contact, position: Int = 0) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                android.R.anim.slide_in_left,
                android.R.anim.fade_out,
                android.R.anim.fade_in,
                android.R.anim.slide_out_right
            )
            .replace(R.id.fragment_container, ContactDetailFragment.newInstance(contact, position))
            .addToBackStack(null)
            .commit()
    }
}