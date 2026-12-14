package com.example.dbp_mbg.pertemuan_10

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.dbp_mbg.databinding.FragmentTabCBinding

class TabCFragment : Fragment() {

    private var _binding: FragmentTabCBinding? = null
    private val binding get() = _binding!!

    private val productList = listOf(
        ProductModel("Nasi + Ayam Goreng Lengkuas & Sayur Bayam", "550 Kkal • Rp 15.000", "https://picsum.photos/seed/mbgfood1/400/300"),
        ProductModel("Nasi Merah + Telur Dadar & Capcay Kuah", "520 Kkal • Rp 12.000", "https://picsum.photos/seed/mbgfood2/400/300"),
        ProductModel("Nasi Putih + Ikan Kembung & Sayur Asam", "540 Kkal • Rp 14.000", "https://picsum.photos/seed/mbgfood3/400/300"),
        ProductModel("Nasi Putih + Semur Daging & Cah Brokoli", "580 Kkal • Rp 18.000", "https://picsum.photos/seed/mbgfood4/400/300"),
        ProductModel("Sup Ayam Makaroni + Perkedel & Susu", "600 Kkal • Rp 16.000", "https://picsum.photos/seed/mbgfood5/400/300"),
        ProductModel("Bubur Ayam Sehat & Buah Jeruk Segar", "480 Kkal • Rp 10.000", "https://picsum.photos/seed/mbgfood6/400/300"),
        ProductModel("Nasi Tim Telur Puyuh & Sup Wortel", "490 Kkal • Rp 11.000", "https://picsum.photos/seed/mbgfood7/400/300"),
        ProductModel("Paket Menu Ikan Tuna & Buah Pisang", "570 Kkal • Rp 17.000", "https://picsum.photos/seed/mbgfood8/400/300"),
        ProductModel("Nasi Kuning Mini + Abon Sapi & Telur", "560 Kkal • Rp 15.000", "https://picsum.photos/seed/mbgfood9/400/300"),
        ProductModel("Sup Sayur Komplit + Tempe & Semangka", "450 Kkal • Rp 10.000", "https://picsum.photos/seed/mbgfood10/400/300")
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTabCBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val adapter = ProductAdapter(productList) { selectedItem ->
            Toast.makeText(requireContext(), "Menu dipilih: ${selectedItem.name}", Toast.LENGTH_SHORT).show()
        }

        binding.rvProducts.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            this.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
