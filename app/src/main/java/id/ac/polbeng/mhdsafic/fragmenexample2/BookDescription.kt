package id.ac.polbeng.mhdsafic.fragmenexample2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import id.ac.polbeng.mhdsafic.fragmenexample2.databinding.BookDescriptionBinding

class BookDescription : Fragment() {
    private var _binding: BookDescriptionBinding? = null
    private val binding get() = _binding!!

    private lateinit var arrBookDesc: Array<String>
    private var bookIndex = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BookDescriptionBinding.inflate(inflater, container, false)
        arrBookDesc = resources.getStringArray(R.array.book_descriptions)

        if (savedInstanceState != null) {
            bookIndex = savedInstanceState.getInt("bookIndex", 0)
        }
        binding.tvDescription.text = arrBookDesc[bookIndex]
        return binding.root
    }

    fun changeDescription(index: Int) {
        bookIndex = index
        binding.tvDescription.text = arrBookDesc[index]
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("bookIndex", bookIndex)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
