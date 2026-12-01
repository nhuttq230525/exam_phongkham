package vn.edu.ute.exam_1_12.helper

import vn.edu.ute.exam_1_12.model.LichHen
import vn.edu.ute.exam_1_12.model.BacSi

object LichHenHelper {

    fun phiKham_23115141122114(
        bs: BacSi,
        tuoi: Int,
        coBaoHiem: Boolean
    ): Long {

        if (tuoi !in 0..120) {
            return 0L
        }

        var phi = bs.phiKham

        if (tuoi >= 60 || tuoi < 6) {
            phi = phi * 50 / 100
        }
        if (coBaoHiem) {
            phi = phi * 80 / 100
        }

        return phi
    }
    fun khungGioTrong(
        bs: BacSi,
        dsLich: List<LichHen>,
        ngay: String
    ): List<String> {

        val gioDaDat = dsLich.filter {
            it.maBacSi == bs.ma &&
                    it.ngayKham == ngay &&
                    it.trangThai != "Đã hủy"
        }.map {
            it.gioKham
        }
        return bs.dsKhungGio.filter {
            it !in gioDaDat
        }
    }
    fun locBacSi(
        ds: List<BacSi>,
        chuyenKhoa: String
    ): List<BacSi> {

        val ketQua = if (chuyenKhoa == "Tất cả") {
            ds
        } else {
            ds.filter {
                it.chuyenKhoa == chuyenKhoa
            }
        }
        return ketQua.sortedBy {
            it.phiKham
        }
    }
}