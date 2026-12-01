package vn.edu.ute.exam_1_12.viewmodel


import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import vn.edu.ute.exam_1_12.model.LichHen

class LichHenViewModel : ViewModel() {

    val dsLichHen = MutableLiveData<List<LichHen>>(emptyList())

    fun themLich(lh: LichHen) {
        val danhSach = dsLichHen.value.orEmpty().toMutableList()
        danhSach.add(lh)
        dsLichHen.value = danhSach
    }
    fun capNhat(ds: List<LichHen>) {
        dsLichHen.value = ds
    }
}