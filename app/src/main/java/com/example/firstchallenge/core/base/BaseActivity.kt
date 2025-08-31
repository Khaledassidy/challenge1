package com.example.firstchallenge.core.base

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.firstchallenge.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
open class BaseActivity : AppCompatActivity() {

    private var progressDialog: Dialog? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    fun showProgress(show: Boolean) {
        if (show) {
            if (progressDialog == null) {
                progressDialog = Dialog(this).apply {
                    setContentView(R.layout.dialog_progress)
                    setCancelable(false)


                }
            }
            progressDialog?.show()
        } else {
            progressDialog?.dismiss()
        }
    }
}
