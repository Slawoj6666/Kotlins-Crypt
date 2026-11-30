package com.kotlincrypt.android

import android.app.Activity
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView


class MainMenuActivity : Activity() {

    companion object {
        private const val PREFS_NAME = "game_settings"
        private const val KEY_MASTER_VOL = "master_vol"
        private const val KEY_MUSIC_VOL = "music_vol"

        private const val DEFAULT_MASTER_VOL = 80
        private const val DEFAULT_MUSIC_VOL = 70

    }

    private val layoutArr = intArrayOf(R.layout.activity_main_menu, R.layout.settings)
    private var currentLayoutIndex = 0

    private val prefs: SharedPreferences by lazy {
        getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setView(layoutArr[currentLayoutIndex])
    }

    private fun setView(layoutResId: Int) {
        setContentView(layoutResId)
        currentLayoutIndex = layoutArr.indexOf(layoutResId)
        setupViewEvents(layoutResId)
    }

    private fun setupViewEvents(layoutResId: Int) {
        when (layoutResId) {
            R.layout.activity_main_menu -> {
                val startButton = findViewById<Button>(R.id.startButton)
                val settingsButton = findViewById<Button>(R.id.settings)
                val exitButton = findViewById<Button>(R.id.exitButton)

                startButton?.setOnClickListener {
                    startActivity(Intent(this, GameActivity::class.java))
                }

                settingsButton?.setOnClickListener {
                    setView(layoutArr[1])
                }

                exitButton?.setOnClickListener {
                    finish()
                }
            }

            R.layout.settings -> {
                val tvMasterVol = findViewById<TextView>(R.id.tv_master_volume)
                val sbMasterVol = findViewById<SeekBar>(R.id.sb_master_volume)
                val tvMusicVol = findViewById<TextView>(R.id.tv_music_volume)
                val sbMusicVol = findViewById<SeekBar>(R.id.sb_music_volume)
                val backButton = findViewById<Button>(R.id.back_button)
                val resetButton = findViewById<Button>(R.id.reset_button)

                val savedMasterVol = prefs.getInt(KEY_MASTER_VOL, DEFAULT_MASTER_VOL)
                val savedMusicVol = prefs.getInt(KEY_MUSIC_VOL, DEFAULT_MUSIC_VOL)

                sbMasterVol?.progress = savedMasterVol
                tvMasterVol?.text = getString(R.string.master_volume, savedMasterVol)
                sbMusicVol?.progress = savedMusicVol
                tvMusicVol?.text = getString(R.string.music_volume, savedMusicVol)


                // Seekbar Listeners
                sbMasterVol?.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                    override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                        tvMasterVol?.text = getString(R.string.master_volume, progress)
                    }
                    override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                    override fun onStopTrackingTouch(seekBar: SeekBar?) {}
                })

                sbMusicVol?.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                    override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                        tvMusicVol?.text = getString(R.string.music_volume, progress)
                    }
                    override fun onStartTrackingTouch(seekBar: SeekBar?) {}
                    override fun onStopTrackingTouch(seekBar: SeekBar?) {}
                })


                backButton?.setOnClickListener {
                    saveSettings(
                        masterVol = sbMasterVol?.progress ?: DEFAULT_MASTER_VOL,
                        musicVol = sbMusicVol?.progress ?: DEFAULT_MUSIC_VOL,
                    )
                    setView(layoutArr[0])
                }


                resetButton?.setOnClickListener{
                    sbMasterVol?.progress = DEFAULT_MASTER_VOL
                    sbMusicVol?.progress = DEFAULT_MUSIC_VOL

                    saveSettings(
                        masterVol = DEFAULT_MASTER_VOL,
                        musicVol = DEFAULT_MUSIC_VOL,
                    )
                }
            }
        }
    }

    private fun saveSettings(
        masterVol: Int,
        musicVol: Int,
    )
    {
        prefs.edit()
            .putInt(KEY_MASTER_VOL, masterVol)
            .putInt(KEY_MUSIC_VOL, musicVol)
            .apply()
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed()
    {
        if (currentLayoutIndex == 1)
        {
            setView(layoutArr[0])
        } else
        {
            super.onBackPressed()
        }
    }
}
