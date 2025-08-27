package com.ru.app.kubik.lesson3_m12.ui.main

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.navigation.fragment.findNavController
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.ru.app.kubik.lesson3_m12.App
import com.ru.app.kubik.lesson3_m12.R
import com.ru.app.kubik.lesson3_m12.data.local.Pref
import com.ru.app.kubik.lesson3_m12.data.models.TaskModel
import com.ru.app.kubik.lesson3_m12.databinding.FragmentMainBinding
import com.ru.app.kubik.lesson3_m12.ui.main.adapter.NotesAdapter

class MainFragment : Fragment() {

    private lateinit var binding: FragmentMainBinding
    private lateinit var pref: Pref
    private val notesAdapter = NotesAdapter(::onLongClick, ::onClick)

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMainBinding.inflate(inflater, container, false)
        pref = Pref(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.notesRv.adapter = notesAdapter
        getList()

        binding.btnSave.setOnClickListener {
            val auth : FirebaseAuth = Firebase.auth;
            auth.signOut();
//            findNavController().navigate(R.id.detailFragment2)
        }
    }

    private fun getList() {
        val list = App.db.taskDao().getAll()
        notesAdapter.addAllData(list)
    }


    private fun onLongClick(taskModel: TaskModel) {
        val alerts = AlertDialog.Builder(requireContext())
        alerts.setTitle("Удалить ?")
        alerts.setPositiveButton("Да") { dialog, id ->
            App.db.taskDao().deleteTask(taskModel)
            getList()
        }.setNegativeButton("Нет") { dialog, id ->
        }
        alerts.show()
        alerts.create()


    }

    private fun onClick(taskModel: TaskModel) {
        val bundle = Bundle()
        bundle.putSerializable("key", taskModel)
        findNavController().navigate(R.id.detailFragment2, bundle)
    }
}