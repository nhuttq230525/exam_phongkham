package vn.edu.ute.exam_1_12

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.appbar.MaterialToolbar
import vn.edu.ute.exam_1_12.R
class MainActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        bottomNav = findViewById(R.id.bottomNav)

        toolbar.title = "Phòng khám"

        if (savedInstanceState == null) {
            bottomNav.selectedItemId = R.id.navbacsi
            moBacSi()
        }
        bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.navbacsi -> {
                    moBacSi()
                    true
                }
                R.id.navlichhen -> {
                    supportFragmentManager.commit {
                        replace(
                            R.id.fragmentContainer,
                            LichHenFragment()
                        )
                    }
                    true
                }
                else -> false
            }
        }
    }
    private fun moBacSi() {
        supportFragmentManager.commit {
            replace(
                R.id.fragmentContainer,
                BacSiFragment()
            )
        }
    }
}

