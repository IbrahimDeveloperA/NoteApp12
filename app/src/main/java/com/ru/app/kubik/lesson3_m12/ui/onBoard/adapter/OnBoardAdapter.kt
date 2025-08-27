package com.ru.app.kubik.lesson3_m12.ui.onBoard.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.ru.app.kubik.lesson3_m12.data.models.OnBoardModel
import com.ru.app.kubik.lesson3_m12.databinding.ItemOnBoardBinding

class OnBoardAdapter(val onSkip: () -> Unit, val onStart: () -> Unit) :
    Adapter<OnBoardAdapter.OnBoardViewHolder>() {

    private val onBoardList = arrayListOf(
        OnBoardModel(
            title = "Удобство",
            desc = "Создавайте заметки в два клика! Записывайте мысли, идеи и важные задачи мгновенно."
        ),
        OnBoardModel(
            title = "Организация",
            desc = "Организуйте заметки по папкам и тегам. Легко находите нужную информацию в любое время."
        ),
        OnBoardModel(
            title = "Синхронизация",
            desc = "Синхронизация на всех устройствах. Доступ к записям в любое время и в любом месте."
        ),
    );

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OnBoardViewHolder {
        return OnBoardViewHolder(
            ItemOnBoardBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return onBoardList.size
    }

    override fun onBindViewHolder(holder: OnBoardViewHolder, position: Int) {
        holder.onBind(onBoardList[position])
    }

    inner class OnBoardViewHolder(private val binding: ItemOnBoardBinding) :
        ViewHolder(binding.root) {
        fun onBind(onBoardModel: OnBoardModel) {
            binding.tvTitle.text = onBoardModel.title
            binding.tvDesc.text = onBoardModel.desc


            if (adapterPosition == onBoardList.size - 1) {
                binding.btnSkip.visibility = View.INVISIBLE
                binding.btnStart.setOnClickListener {
                    onStart()
                }
            } else {
                binding.btnStart.visibility = View.INVISIBLE
                binding.btnSkip.setOnClickListener {
                    onSkip()
                }
            }
        }
    }

}