package com.tugas2.ciggarate_pack.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.tugas2.ciggarate_pack.databinding.FragmentDetailBinding
import com.tugas2.ciggarate_pack.model.CigaretteData

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil index pack yang dikirim dari HomeFragment
        val index = arguments?.getInt("pack_index") ?: 0
        val pack = CigaretteData.packs[index]

        binding.detailImage.setImageResource(pack.imageRes)
        binding.detailName.text = pack.name
        binding.detailOrigin.text = "${pack.origin.name}"
        binding.detailBrand.text = "🏭 Brand: ${pack.brand}"
        binding.detailYear.text = "📅 Since ${pack.year}"
        binding.detailDescription.text = pack.description
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}