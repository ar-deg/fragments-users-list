package com.example.myapplication6

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication6.databinding.FragmentUsersListBinding


class FragmentUsersList : Fragment() {
    private val usersList = mutableListOf(
        User(R.drawable.outline_contacts_product_24, 1, "Mike", "Wazowski", "+357345678"),
        User(R.drawable.outline_contacts_product_24, 2, "Harry", "Potter", "+357454323"),
        User(R.drawable.outline_contacts_product_24, 3, "Ron", "Weasley", "+357898765"),
        User(R.drawable.outline_contacts_product_24, 4, "Hermione", "Granger", "+357987654")
    )
    private val adapter = UserAdapter({ user -> onUserClicked(user) })
    private var _binding: FragmentUsersListBinding? = null
    private val binding get() = _binding!!
    private var fragmentUsersNavigationListener: FragmentUsersNavigationListener? = null

    override fun onAttach(context: Context) {
        super.onAttach(context)
        if (context is FragmentUsersNavigationListener)
            fragmentUsersNavigationListener = context
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUsersListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerview: RecyclerView = binding.recyclerview
        recyclerview.layoutManager = LinearLayoutManager(requireContext())
        recyclerview.setHasFixedSize(true)
        adapter.setData(usersList)
        recyclerview.adapter = adapter

        parentFragmentManager.setFragmentResultListener(
            "requestKey",
            viewLifecycleOwner,
            { _, bundle ->
                val updateId = bundle.getInt(ID_TAG)
                val updateImage = bundle.getInt(IMAGE_TAG)
                val updateName = bundle.getString(NAME_TAG)
                val updateSurname = bundle.getString(SURNAME_TAG)
                val updateNumber = bundle.getString(NUMBER_TAG)

                for (i in usersList.indices) {
                    if (usersList[i].id == updateId) {
                        usersList[i] = User(
                            id = updateId,
                            image = updateImage,
                            name = updateName!!,
                            surname = updateSurname!!,
                            number = updateNumber!!,
                        )
                    }
                }
                adapter.setData(usersList)
            })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
        fragmentUsersNavigationListener = null
    }

    private fun onUserClicked(user: User) {
        fragmentUsersNavigationListener?.onClickUser(user)
    }

    companion object {
        const val IMAGE_TAG = "IMAGE_TAG"
        const val ID_TAG = "ID_TAG"
        const val NAME_TAG = "NAME_TAG"
        const val SURNAME_TAG = "SURNAME_TAG"
        const val NUMBER_TAG = "NUMBER_TAG"

        @JvmStatic
        fun newInstance() = FragmentUsersList()
    }
}







