package vn.edu.ute.exam_1_12.view


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup
import vn.edu.ute.exam_1_12.R
import vn.edu.ute.exam_1_12.adapter.BacSiAdapter
import vn.edu.ute.exam_1_12.data.DuLieuMau
import vn.edu.ute.exam_1_12.helper.LichHenHelper
class BacSiFragment : Fragment() {

    private lateinit var adapter: BacSiAdapter
    private lateinit var chipGroup: ChipGroup

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragmentbacsi,
            container,
            false
        )
    }
    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        chipGroup = view.findViewById(R.id.chipGroupChuyenKhoa)

        val rv = view.findViewById<RecyclerView>(
            R.id.rvBacSi
        )
        rv.layoutManager = LinearLayoutManager(requireContext())

        adapter = BacSiAdapter(
            DuLieuMau.dsBacSi
        ) { bs ->
            // Sẽ bổ sung sự kiện đặt lịch ở Câu 3
        }

        rv.adapter = adapter

        taoChip()
    }
    private fun taoChip() {

        val dsChuyenKhoa = listOf(
            "Tất cả",
            "Tim mạch",
            "Nhi khoa",
            "Da liễu"
        )
        chipGroup.isSingleSelection = true

        dsChuyenKhoa.forEach { ten ->

            val chip = Chip(requireContext())

            chip.text = ten
            chip.isCheckable = true
            chipGroup.addView(chip)

            chip.setOnClickListener {

                val ketQua = LichHenHelper.locBacSi(
                    DuLieuMau.dsBacSi,
                    ten
                )

                adapter.capNhatDuLieu(ketQua)
            }

            if (ten == "Tất cả") {
                chip.isChecked = true
            }
        }
    }
}