package com.example.internship_tasks
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.internship_tasks.databinding.ActivityMainFragmentBinding
import com.example.internship_tasks.ui.login.LoginFragment

class MainActivityOfFragment : AppCompatActivity() {
    lateinit var binding : ActivityMainFragmentBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainFragmentBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.login.setOnClickListener {
replaceByFragment(LoginFragment())
        }
    }
    fun replaceByFragment(frag: Fragment) {
        val fragManager = supportFragmentManager
        val fragTrans =  fragManager.beginTransaction()
        fragTrans.replace(binding.fragmentContainer.id, frag)
        fragTrans.commit()
    }
}
