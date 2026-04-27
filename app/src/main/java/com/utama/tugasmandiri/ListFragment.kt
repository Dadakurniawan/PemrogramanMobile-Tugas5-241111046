package com.utama.tugasmandiri

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.utama.tugasmandiri.databinding.FragmentListBinding

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    private val binding get() = _binding!!

    data class LayananServis(val nama: String, val detail: String)

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dataServis = listOf(
            LayananServis("Servis AC & Kulkas", "Cuci AC, Isi Freon, Perbaikan Kompresor - Mulai Rp. 150.000"),
            LayananServis("Servis TV & Monitor", "Mati Total, Garis Layar, Ganti Panel - Mulai Rp. 200.000"),
            LayananServis("Servis Mesin Cuci", "Tidak Berputar, Bocor, Ganti Dinamo - Mulai Rp. 175.000")
        )

        binding.tvTitle1.text = dataServis[0].nama
        binding.tvDesc1.text = dataServis[0].detail
        binding.tvTitle2.text = dataServis[1].nama
        binding.tvDesc2.text = dataServis[1].detail
        binding.tvTitle3.text = dataServis[2].nama
        binding.tvDesc3.text = dataServis[2].detail

        binding.cardItem1.setOnClickListener { Toast.makeText(context, "Memilih: ${dataServis[0].nama}", Toast.LENGTH_SHORT).show() }
        binding.cardItem2.setOnClickListener { Toast.makeText(context, "Memilih: ${dataServis[1].nama}", Toast.LENGTH_SHORT).show() }
        binding.cardItem3.setOnClickListener { Toast.makeText(context, "Memilih: ${dataServis[2].nama}", Toast.LENGTH_SHORT).show() }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}