package com.tugas2.ciggarate_pack.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.tugas2.ciggarate_pack.R
import com.tugas2.ciggarate_pack.adapter.CigaretteAdapter
import com.tugas2.ciggarate_pack.databinding.FragmentHomeBinding
import com.tugas2.ciggarate_pack.model.CigaretteData

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Option Menu di toolbar
        binding.toolbar.inflateMenu(R.menu.menu_home)
        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_about -> {
                    MaterialAlertDialogBuilder(requireContext())
                        .setTitle("About App")
                        .setMessage("Cigarette Pack Collection\n\nA curated catalog of iconic Chinese and Japanese cigarette pack designs.")
                        .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                        .show()
                    true
                }
                R.id.action_share -> {
                    MaterialAlertDialogBuilder(requireContext())
                        .setTitle("Share")
                        .setMessage("Share feature coming soon!")
                        .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
                        .show()
                    true
                }
                else -> false
            }
        }

        // RecyclerView + navigasi ke Detail
        val adapter = CigaretteAdapter(CigaretteData.packs) { index ->
            val bundle = Bundle().apply { putInt("pack_index", index) }
            findNavController().navigate(R.id.action_homeFragment_to_detailFragment, bundle)
        }

        val recyclerView: RecyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}