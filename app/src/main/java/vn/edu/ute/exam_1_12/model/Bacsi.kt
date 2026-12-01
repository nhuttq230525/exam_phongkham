package vn.edu.ute.exam_1_12.model

import java.io.Serializable
data class BacSi(
    val ma: String,
    val hoTen: String,
    val chuyenKhoa: String,
    val phiKham: Long,
    val dsKhungGio: List<String>,
    val hocVi: String = "Bác sĩ"
) : Serializable