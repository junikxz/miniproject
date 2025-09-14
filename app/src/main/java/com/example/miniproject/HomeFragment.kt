package com.example.miniproject

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import java.text.NumberFormat
import java.util.Locale
import androidx.lifecycle.ViewModel

class SaldoViewModel : ViewModel() {
    var saldo: Double = 0.0
}
class HomeFragment : Fragment() {

    private lateinit var tvSaldo: TextView
    private lateinit var etTambahSaldo: EditText
    private lateinit var etTarikSaldo: EditText
    private lateinit var btnTambahSaldo: Button
    private lateinit var btnTarikSaldo: Button

    private val saldoViewModel: SaldoViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        tvSaldo = view.findViewById(R.id.tvSaldo)
        etTambahSaldo = view.findViewById(R.id.etTambahSaldo)
        etTarikSaldo = view.findViewById(R.id.etTarikSaldo)
        btnTambahSaldo = view.findViewById(R.id.btnTambahSaldo)
        btnTarikSaldo = view.findViewById(R.id.btnTarikSaldo)

        updateSaldo()

        btnTambahSaldo.setOnClickListener {
            tambahSaldo()
        }

        btnTarikSaldo.setOnClickListener {
            tarikSaldo()
        }

        return view
    }

    private fun updateSaldo() {
        val formatRupiah = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        tvSaldo.text = formatRupiah.format(saldoViewModel.saldo)
    }

    private fun tambahSaldo() {
        val input = etTambahSaldo.text.toString()
        if (input.isEmpty()) {
            Toast.makeText(requireContext(), "Masukkan jumlah saldo", Toast.LENGTH_SHORT).show()
            return
        }

        val jumlah = input.toDouble()
        if (jumlah <= 0) {
            Toast.makeText(requireContext(), "Jumlah harus lebih dari 0", Toast.LENGTH_SHORT).show()
            return
        }

        saldoViewModel.saldo += jumlah
        updateSaldo()
        etTambahSaldo.text.clear()
        Toast.makeText(requireContext(), "Saldo berhasil ditambahkan", Toast.LENGTH_SHORT).show()
    }

    private fun tarikSaldo() {
        val input = etTarikSaldo.text.toString()
        if (input.isEmpty()) {
            Toast.makeText(requireContext(), "Masukkan jumlah saldo", Toast.LENGTH_SHORT).show()
            return
        }

        val jumlah = input.toDouble()
        if (jumlah <= 0) {
            Toast.makeText(requireContext(), "Jumlah harus lebih dari 0", Toast.LENGTH_SHORT).show()
            return
        }

        if (jumlah > saldoViewModel.saldo) {
            Toast.makeText(requireContext(), "Saldo tidak mencukupi", Toast.LENGTH_SHORT).show()
            return
        }

        saldoViewModel.saldo -= jumlah
        updateSaldo()
        etTarikSaldo.text.clear()
        Toast.makeText(requireContext(), "Saldo berhasil ditarik", Toast.LENGTH_SHORT).show()
    }
}