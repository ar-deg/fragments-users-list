package com.example.myapplication6

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.myapplication6.databinding.FragmentRedactorListBinding


class FragmentRedactorList : Fragment() {
    private var _binding: FragmentRedactorListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRedactorListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val id = requireArguments().getInt(ID_TAG)
        val image = requireArguments().getInt(IMAGE_TAG)

        binding.img.setImageResource(image)
        binding.name.setText(requireArguments().getString(NAME_TAG))
        binding.surname.setText(requireArguments().getString(SURNAME_TAG))
        binding.phoneNumber.setText(requireArguments().getString(NUMBER_TAG))

        binding.saveBtn.setOnClickListener {
            val newName = binding.name.text.toString()
            val newSurname = binding.surname.text.toString()
            val newNumber = binding.phoneNumber.text.toString()
            parentFragmentManager.setFragmentResult(
                "requestKey",
                Bundle().apply {
                    putInt(IMAGE_TAG, image)
                    putInt(ID_TAG, id)
                    putString(NAME_TAG, newName)
                    putString(SURNAME_TAG, newSurname)
                    putString(NUMBER_TAG, newNumber)
                })
            (requireActivity() as FragmentRedactorNavigationListener).backToFrUsListWithChanges()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val IMAGE_TAG = "IMAGE_TAG"
        const val ID_TAG = "ID_TAG"
        const val NAME_TAG = "NAME_TAG"
        const val SURNAME_TAG = "SURNAME_TAG"
        const val NUMBER_TAG = "NUMBER_TAG"
        const val FRAGMENT_REDACTOR_LIST_TAG = "FRAGMENT_REDACTOR_LIST_TAG"

        @JvmStatic
        fun newInstance(user: User) =
            FragmentRedactorList().apply {
                arguments = Bundle().apply {
                    putInt(IMAGE_TAG, user.image)
                    putInt(ID_TAG, user.id)
                    putString(NAME_TAG, user.name)
                    putString(SURNAME_TAG, user.surname)
                    putString(NUMBER_TAG, user.number)
                }
            }
    }
}