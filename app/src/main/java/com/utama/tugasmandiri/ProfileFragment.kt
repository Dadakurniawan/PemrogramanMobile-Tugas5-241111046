package com.utama.tugasmandiri

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.edit
import com.utama.tugasmandiri.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil nama user yang sedang login untuk ditampilkan di Profil
        val sharedPreferences = requireActivity().getSharedPreferences("UserData", Context.MODE_PRIVATE)
        val namaTersimpan = sharedPreferences.getString("NAMA_USER", "Pengguna")

        // Tampilkan nama di Header Profil
        binding.tvProfileName.text = namaTersimpan

        // Logika Logout (Menghapus data login & Kembali ke LoginActivity)
        binding.btnLogout.setOnClickListener {
            sharedPreferences.edit { clear() } // Menghapus session login

            Toast.makeText(context, "Berhasil Keluar", Toast.LENGTH_SHORT).show()

            // Menutup MainActivity agar user tidak bisa tekan Back kembali ke sini
            activity?.finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}