package com.example.safwanintenapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.safwanintenapp.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    lateinit var binding: ActivitySecondBinding

    val launcher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
            result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data = result.data

            val address = data?.getStringExtra(MainActivity.EXTRA_ADDRESS)
            val age = data?.getStringExtra(MainActivity.EXTRA_AGE)


            binding.txtAddress.text = "Alamat: $address, Umur: $age Tahun"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        var name = intent.getStringExtra(MainActivity.EXTRA_NAME)
        var address = intent.getStringExtra(MainActivity.EXTRA_ADDRESS)

        // simulasi
        // Second -> Third (input data) -> Third kembali ke Second dengan result -> tampilkan di Second

        with(binding) {
            txtName.text = "Welcome To, $name Bio"
            txtAddress.text = "Data Anda belum dilengkapi."
            btnToThirdActivity.setOnClickListener {
                val intenToInputAddress = Intent(this@SecondActivity, InputAddressActivity::class.java)
                launcher.launch(intenToInputAddress)
            }

            //tombol selesai, keluar activity
            btnFinish.setOnClickListener {
                finish()
            }
        }
    }
}