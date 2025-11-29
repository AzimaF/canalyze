package com.dicoding.asclepius.view

import android.net.Uri
import android.os.Bundle
import com.dicoding.asclepius.databinding.ActivityResultBinding

class ResultActivity : BaseActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        intent.getStringExtra(EXTRA_IMAGE_URI)?.let {
            val selectedImage = Uri.parse(it)
            binding.resultImage.setImageURI(selectedImage)
        }

        val resultPrediction = intent.getStringExtra(EXTRA_RESULT) //?.toIntOrNull()
        resultPrediction?.let {
            binding.resultText.text = it
            // Memberikan saran berdasarkan hasil prediksi
            binding.saran.text = when {
                it <= 100.toString() && it >= 90.toString() -> "Tanaman Anda sangat sehat dan berada dalam kondisi optimal! Pertahankan pola perawatan seperti penyiraman, pencahayaan, dan pemberian nutrisi. Anda sudah melakukan perawatan yang luar biasa!"
                it <= 89.toString() && it >= 80.toString() -> "Tanaman Anda sehat dan berkembang baik. Pastikan untuk tetap memantau kelembapan tanah dan memastikan tanaman mendapatkan cukup cahaya. Jangan lupa untuk rutin membersihkan daun dari debu."
                it <= 79.toString() && it >= 70.toString() -> "Tanaman Anda kurang sehat. Periksa media tanam, tingkat kelembapan, dan kemungkinan hama."
                it <= 69.toString() && it >= 60.toString() -> "Tanaman Anda mulai menunjukkan tanda-tanda stres. Periksa media tanam dan pastikan drainase baik. Tingkatkan pemantauan kelembapan tanah dan perhatikan suhu lingkungan."
                it <= 59.toString() && it >= 50.toString() -> "Kesehatan tanaman Anda menurun. Periksa akar untuk memastikan tidak ada yang membusuk. Berikan pupuk cair sesuai dosis dan pastikan tidak ada hama yang menyerang."
                it <= 49.toString() && it >= 40.toString() -> "Tanaman Anda dalam kondisi kurang sehat. Periksa seluruh bagian tanaman untuk menemukan masalah, seperti daun menguning, hama, atau tanah yang terlalu kering atau basah. Segera lakukan langkah perbaikan seperti mengganti media tanam atau menyesuaikan penyiraman."
                it <= 39.toString() && it >= 30.toString() -> "Tanaman Anda berada dalam kondisi kritis. Segera periksa akarnya, ganti media tanam jika perlu, dan pangkas bagian yang rusak. Berikan pupuk dengan hati-hati dan jauhkan dari sinar matahari langsung."
                it <= 29.toString() && it >= 20.toString() -> "Tanaman Anda sangat lemah. Pastikan untuk memangkas bagian tanaman yang mati atau rusak. Rendam akar dalam larutan perangsang akar sebelum mengganti media tanam baru. Tempatkan di area yang terlindung dari angin dan cahaya terlalu terang."
                it <= 19.toString() && it >= 10.toString() -> "Tanaman Anda hampir mati. Coba lakukan langkah penyelamatan, seperti mengganti media tanam sepenuhnya, memeriksa kondisi akar, dan memberikan pupuk khusus perangsang tumbuh. Letakkan di tempat yang lembap dengan cahaya tidak langsung."
                it <= 9.toString() && it >= 0.toString() -> "Tanaman Anda dalam kondisi sangat buruk dan hampir tidak dapat diselamatkan. Anda bisa mencoba teknik propagasi dengan menyelamatkan bagian tanaman yang masih sehat untuk ditanam kembali. Jika akar dan batang sudah membusuk sepenuhnya, pertimbangkan untuk memulai dengan tanaman baru."
                else -> "Tanaman Anda dalam kondisi buruk. Segera ganti media tanam, periksa akarnya, dan berikan pupuk yang sesuai."
            }
        } ?: run {
            binding.resultText.text = "Hasil tidak tersedia"
            binding.saran.text = "Mohon ulangi analisis."
            }
        }


    companion object {
        const val EXTRA_IMAGE_URI = "extra_image_uri"
        const val EXTRA_RESULT = "extra_result"
    }

}