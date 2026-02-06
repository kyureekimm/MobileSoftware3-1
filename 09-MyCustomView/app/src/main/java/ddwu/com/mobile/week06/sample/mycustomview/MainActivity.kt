package ddwu.com.mobile.week06.sample.mycustomview

import android.graphics.Color
import android.os.Bundle
import android.view.ContextMenu
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import ddwu.com.mobile.week06.sample.mycustomview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    var contextSelected = 0;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        registerForContextMenu(binding.textView)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when(item.itemId) {
            R.id.item01 -> {
                binding.myCustomView.radius = binding.myCustomView.radius + 20f
            }
            R.id.item02 -> {
                binding.myCustomView.radius = binding.myCustomView.radius - 20f
            }
        }
        binding.myCustomView.invalidate()
        return true
    }

    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)

        menuInflater.inflate(R.menu.menu_context, menu)

        when(contextSelected) {
            0 -> {
                menu?.findItem(R.id.ctxitem01)?.setChecked(true)
            }
            1 -> {
                menu?.findItem(R.id.ctxitem02)?.setChecked(true)
            }
            2 -> {
                menu?.findItem(R.id.ctxitem03)?.setChecked(true)
            }
        }
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        when(item.itemId) {
            R.id.ctxitem01 -> {
                binding.myCustomView.paintColor = Color.RED
                contextSelected = 0;
            }
            R.id.ctxitem02 -> {
                binding.myCustomView.paintColor = Color.GREEN
                contextSelected = 1;
            }
            R.id.ctxitem03 -> {
                binding.myCustomView.paintColor = Color.BLUE
                contextSelected = 2;
            }
        }

        binding.myCustomView.invalidate()
        return true
    }
}