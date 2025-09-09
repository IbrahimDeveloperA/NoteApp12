package com.ru.app.kubik.lesson3_m12.ui.detail

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.ru.app.kubik.lesson3_m12.App
import com.ru.app.kubik.lesson3_m12.data.models.TaskModel
import com.ru.app.kubik.lesson3_m12.databinding.FragmentDetailBinding
import java.time.LocalDate

class DetailFragment : Fragment() {

    private lateinit var binding: FragmentDetailBinding
    private val args: DetailFragmentArgs by navArgs<DetailFragmentArgs>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val currentDate = LocalDate.now()
        binding.tvDate.text = currentDate.toString()
        val taskModel: TaskModel? = args.taskModel
        if (taskModel != null) {
            binding.etValue.setText(taskModel.title)
            binding.etDesc.setText(taskModel.desc)
            binding.btnSave.setOnClickListener {
                val model = TaskModel(
                    id = taskModel.id,
                    title = binding.etValue.text.toString(),
                    desc = binding.etDesc.text.toString()
                )
                App.db.taskDao().updateTask(model)
                findNavController().navigateUp()
            }
        } else {
            binding.btnSave.setOnClickListener {
                val model = TaskModel(
                    title = binding.etValue.text.toString(),
                    desc = binding.etDesc.text.toString()
                )
                App.db.taskDao().insertTask(model)

                findNavController().navigateUp()
            }
        }


    }

}