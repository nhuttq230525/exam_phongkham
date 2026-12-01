package vn.edu.ute.exam_1_12.model

import java.io.Serializable
data class LichHen(
    val maBacSi: String,
    val hoTenBenhNhan: String,
    val sdt: String,
    val tuoi: Int,
    val ngayKham: String,
    val gioKham: String,
    val trangThai: String = "Chờ khám"
) : Serializable