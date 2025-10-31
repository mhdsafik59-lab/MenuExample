package id.ac.polbeng.mhdsafic.menuexample

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import id.ac.polbeng.mhdsafic.menuexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set toolbar sebagai ActionBar
        setSupportActionBar(binding.myToolbar)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        // Inflate menu dari res/menu/main_menu.xml
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.menuFile -> showMessage("File menu")
            R.id.menuEdit -> showMessage("Edit menu")
            R.id.menuHelp -> showMessage("Help menu")
            R.id.menuExit -> showMessage("Exit")
            else -> return super.onOptionsItemSelected(item)
        }
        return true
    }

    private fun showMessage(msg: String) {
        Snackbar.make(binding.rootLayout, msg, Snackbar.LENGTH_LONG).show()
    }
}
