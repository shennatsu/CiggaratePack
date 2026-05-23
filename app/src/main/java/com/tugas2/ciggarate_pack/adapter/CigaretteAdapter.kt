package com.tugas2.ciggarate_pack.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.tugas2.ciggarate_pack.databinding.ItemCigaretteBinding
import com.tugas2.ciggarate_pack.model.CigarettePack

class CigaretteAdapter(
    private val packs: List<CigarettePack>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<CigaretteAdapter.ViewHolder>() {

    inner class ViewHolder(private val binding: ItemCigaretteBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(pack: CigarettePack) {
            val (name, brand, origin, year, description, imageRes) = pack

            binding.tvName.text = name
            binding.tvBrand.text = brand
            binding.tvOrigin.text = origin.name
            binding.tvYear.text = "Since $year"
            binding.tvDescription.text = description
            binding.imgPack.setImageResource(imageRes)

            // Klik → pindah ke DetailFragment
            binding.root.setOnClickListener {
                onItemClick(adapterPosition)
            }

            // Long press → Bottom Sheet
            binding.root.setOnLongClickListener {
                val bottomSheet = com.google.android.material.bottomsheet.BottomSheetDialog(it.context)
                val message = android.widget.TextView(it.context).apply {
                    text = "🗂️ $name\n\n🏭 Brand: $brand\n🌏 Origin: ${origin.name}\n📅 Since: $year\n\n$description"
                    setPadding(60, 60, 60, 60)
                    textSize = 14f
                    setTextColor(android.graphics.Color.parseColor("#FFDDDD"))
                }
                val container = android.widget.LinearLayout(it.context).apply {
                    orientation = android.widget.LinearLayout.VERTICAL
                    setBackgroundColor(android.graphics.Color.parseColor("#7F0000"))
                    addView(message)
                }
                bottomSheet.setContentView(container)
                bottomSheet.show()
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCigaretteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(packs[position])
    }

    override fun getItemCount() = packs.size
}