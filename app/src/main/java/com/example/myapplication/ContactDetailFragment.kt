package com.example.myapplication

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment

class ContactDetailFragment : Fragment() {

    companion object {
        private const val ARG_ID       = "contact_id"
        private const val ARG_NAME     = "contact_name"
        private const val ARG_PHONE    = "contact_phone"
        private const val ARG_EMAIL    = "contact_email"
        private const val ARG_ADDRESS  = "contact_address"
        private const val ARG_COLOR    = "contact_color"

        private val avatarColors = listOf(
            "#E53935", "#8E24AA", "#1E88E5", "#00897B",
            "#F4511E", "#3949AB", "#039BE5", "#43A047"
        )

        /** Crea una instancia nueva pasando el contacto como argumentos (Bundle). */
        fun newInstance(contact: Contact, position: Int = 0): ContactDetailFragment {
            return ContactDetailFragment().apply {
                arguments = Bundle().apply {
                    putInt(ARG_ID, contact.id)
                    putString(ARG_NAME,    contact.name)
                    putString(ARG_PHONE,   contact.phone)
                    putString(ARG_EMAIL,   contact.email)
                    putString(ARG_ADDRESS, contact.address)
                    putString(ARG_COLOR,   avatarColors[position % avatarColors.size])
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_contact_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val name    = arguments?.getString(ARG_NAME)    ?: ""
        val phone   = arguments?.getString(ARG_PHONE)   ?: ""
        val email   = arguments?.getString(ARG_EMAIL)   ?: ""
        val address = arguments?.getString(ARG_ADDRESS) ?: ""
        val color   = arguments?.getString(ARG_COLOR)   ?: "#3700B3"

        // Avatar con inicial y color del contacto
        val tvAvatarDetail = view.findViewById<TextView>(R.id.tvAvatarDetail)
        tvAvatarDetail.text = name.firstOrNull()?.uppercaseChar()?.toString() ?: "?"
        (tvAvatarDetail.background as? android.graphics.drawable.GradientDrawable)
            ?.setColor(Color.parseColor(color))

        // Color del header igual al avatar
        view.findViewById<View>(R.id.headerLayout)
            .setBackgroundColor(Color.parseColor(color))

        view.findViewById<TextView>(R.id.tvName).text    = name
        view.findViewById<TextView>(R.id.tvPhone).text   = phone
        view.findViewById<TextView>(R.id.tvEmail).text   = email
        view.findViewById<TextView>(R.id.tvAddress).text = address

        // Botón "Volver": extrae el fragment de la pila trasera
        view.findViewById<Button>(R.id.btnBack).setOnClickListener {
            parentFragmentManager.popBackStack()
        }
    }
}
