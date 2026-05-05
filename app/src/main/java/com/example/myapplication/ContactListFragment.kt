package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ContactListFragment : Fragment() {

    // Lista de contactos de ejemplo
    private val contacts = listOf(
        Contact(1, "Luis Capel",        "+34 600 000 001", "luis.capel@gmail.com",         "Calle Sierpes 12, Sevilla"),
        Contact(2, "Mario Sanchez",     "+34 600 000 002", "mario.sanchez@gmail.com",      "Av. de la Constitución 5, Sevilla"),
        Contact(3, "Ronnald Sebastian", "+34 600 000 003", "ronnald.sebastian@gmail.com",  "Calle Betis 8, Sevilla"),
        Contact(4, "Lorenzo Cruz",      "+34 600 000 004", "lorenzo.cruz@gmail.com",       "Paseo de Colón 3, Sevilla"),
        Contact(5, "Luis Matador",      "+34 600 000 005", "luis.matador@gmail.com",       "Calle San Fernando 17, Sevilla"),
        Contact(6, "Fran Espín",        "+34 600 000 006", "fran.espin@gmail.com",         "Av. de la Palmera 22, Sevilla"),
        Contact(7, "Alejandro Vela",    "+34 600 000 007", "alejandro.vela@gmail.com",     "Calle Feria 9, Sevilla"),
        Contact(8, "Prueba Prueba",     "+34 600 000 008", "prueba.prueba@gmail.com",      "Calle Amor de Dios 4, Sevilla")
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_contact_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = ContactAdapter(contacts) { contact ->
            val position = contacts.indexOf(contact)
            (activity as? MainActivity)?.showContactDetail(contact, position)
        }
    }
}
