package id.ac.polbeng.mhdsafic.fragmenexample2

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.fragment.app.ListFragment

class BookTitle : ListFragment() {
    private lateinit var coordinator: Coordinator

    override fun onAttach(context: Context) {
        super.onAttach(context)
        coordinator = context as Coordinator
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val arrBookTitles = resources.getStringArray(R.array.book_titles)
        listAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, arrBookTitles)
    }

    override fun onListItemClick(l: android.widget.ListView, v: View, position: Int, id: Long) {
        coordinator.onBookChanged(position)
    }
}
