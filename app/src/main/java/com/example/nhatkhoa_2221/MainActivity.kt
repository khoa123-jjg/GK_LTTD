package com.example.nhatkhoa_2221

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.nhatkhoa_2221.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var SoThuTu = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate( layoutInflater)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


    }
    fun String.chuanHoaTen_2221():String{
        return this.trim()
    }
    object QuyTacThe_2221 {
        fun taoMaThe_2221(SoThuTu: Int): String{
            return "T$SoThuTu"
        }
    }
    fun String.vietTatTen_2221(){

    }
    fun phanLoai_2221(soLuong:Int): String{
        var trangthai: String
        if (soLuong in 1..3){
            trangthai = "Ít lượt"
        }else if (soLuong in 4..6) {
            trangthai = "Vừa lượt"
        }else if (soLuong in 7..9){
            trangthai = "Nhiều lượt"
        }else{
            trangthai="Không hợp lệ"
        }
        return trangthai
    }
    fun ThemThe_2221(){
        val ten = binding.edtHoTen.text.toString().chuanHoaTen_2221()
        val soluot = binding.edtSoLuot.text.toString().trim().toIntOrNull()
        var inValid = true
        if (ten.length !in 2..40){
            binding.edtHoTen.error="Tên phải tử 2.40 ký tự"
            inValid = false
        }else {
            binding.edtHoTen.error = null
        }
        if (soluot == null || soluot <=0 || soluot == 10){
            binding.edtSoLuot.error="Số lượt không hợp lệ"
            inValid = false
        }else
            binding.edtHoTen.error = null
    }
}