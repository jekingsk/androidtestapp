package com.shoray.androidtestapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.shoray.androidtestapp.adapter.homeAdapter
import com.shoray.androidtestapp.databinding.FragmentHomeBinding
import com.shoray.androidtestapp.model.UserDetails

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

class homeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var adapter: homeAdapter

    private var param1: String? = null
    private var param2: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        binding = FragmentHomeBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userDetails = arrayListOf(
            UserDetails(
                "Himanshu",
                "himanshu@gmail.com",
                9876543210,
                "CSE"
            ),
            UserDetails(
                "Shoray",
                "jeking@gmail.com",
                1234567890,
                "ECE"
            ),
            UserDetails(
                "Nikhil",
                "nikhil@gmail.com",
                9876512340,
                "ME"
            ),
            UserDetails(
                "Naveen",
                "naveen@gmail.com",
                1234509876,
                "CS-AI"
            ),
            UserDetails(
                "Kiran",
                "kiran@gmail.com",
                9876543214,
                "SAP"
            )
        )

        adapter = homeAdapter(userDetails)

        binding.rvHomerecyclerview.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvHomerecyclerview.adapter = adapter
    }

    companion object {

        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            homeFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}