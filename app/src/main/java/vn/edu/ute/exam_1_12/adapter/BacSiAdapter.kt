package vn.edu.ute.exam_1_12.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import vn.edu.ute.exam_1_12.R
import vn.edu.ute.exam_1_12.model.BacSi


class BacSiAdapter(
    private var ds: List<BacSi>,
    private val onClick: (BacSi) -> Unit
) : RecyclerView.Adapter<BacSiAdapter.BacSiViewHolder>() {
    class BacSiViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val txtTenBacSi: TextView =
            itemView.findViewById(R.id.txtTenBacSi)
        val txtChuyenKhoa: TextView =
            itemView.findViewById(R.id.txtChuyenKhoa)

        val txtPhiKham: TextView =
            itemView.findViewById(R.id.txtPhiKham)
        val txtSoKhungGio: TextView =
            itemView.findViewById(R.id.txtSoKhungGio)
}
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BacSiViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.itembacsi, parent, false)

        return BacSiViewHolder(view)
    }
    override fun onBindViewHolder(
        holder: BacSiViewHolder,
        position: Int
    ) {

        val bs = ds[position]
        holder.txtTenBacSi.text = bs.hoTen
        holder.txtChuyenKhoa.text = bs.chuyenKhoa
        holder.txtPhiKham.text = "${bs.phiKham} VNĐ"
        holder.txtSoKhungGio.text =
            "Số khung giờ: ${bs.dsKhungGio.size}"
        holder.itemView.setOnClickListener {
            onClick(bs)
        }
    }
    override fun getItemCount(): Int = ds.size

    fun capNhatDuLieu(dsMoi: List<BacSi>) {
        ds = dsMoi
        notifyDataSetChanged()
    }
}