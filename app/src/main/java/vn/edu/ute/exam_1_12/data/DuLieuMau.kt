package vn.edu.ute.exam_1_12.data

import vn.edu.ute.exam_1_12.model.BacSi

object DuLieuMau {

    val dsBacSi: List<BacSi> = listOf(
        BacSi(
            ma = "BS114",
            hoTen = "Nguyễn Văn Minh",
            chuyenKhoa = "Tim mạch",
            phiKham = 300000L,
            dsKhungGio = listOf("08:00", "09:00", "10:00"),
            hocVi = "Tiến sĩ"
        ),
        BacSi(
            ma = "BS115",
            hoTen = "Trần Thị Lan",
            chuyenKhoa = "Nhi khoa",
            phiKham = 200000L,
            dsKhungGio = listOf("08:30", "09:30", "14:00"),
            hocVi = "Thạc sĩ"
        ),
        BacSi(
            ma = "BS116",
            hoTen = "Lê Hoàng Nam",
            chuyenKhoa = "Da liễu",
            phiKham = 250000L,
            dsKhungGio = listOf("07:30", "10:30", "15:00"),
            hocVi = "Bác sĩ chuyên khoa I"
        ),
        BacSi(
            ma = "BS117",
            hoTen = "Phạm Thị Hương",
            chuyenKhoa = "Tim mạch",
            phiKham = 400000L,
            dsKhungGio = listOf("08:00", "13:00", "16:00"),
            hocVi = "Phó giáo sư"
        )
    )
    }