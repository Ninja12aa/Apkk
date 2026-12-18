package com.mycompany.plugins.example;

import android.content.Context;
import android.media.AudioManager;
import android.media.SoundPool;

/* loaded from: classes3.dex */
public class SoundPoolManager {
    private static SoundPoolManager instance;
    private int disconnectSoundId;
    private int ringingSoundId;
    private int ringingStreamId;
    private SoundPool soundPool;
    private float volume;
    private boolean playing = false;
    private boolean loaded = false;
    private boolean playingCalled = false;

    private SoundPoolManager(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        this.volume = audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        SoundPool build = new SoundPool.Builder().setMaxStreams(1).build();
        this.soundPool = build;
        build.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() { // from class: com.mycompany.plugins.example.SoundPoolManager.1
            @Override // android.media.SoundPool.OnLoadCompleteListener
            public void onLoadComplete(SoundPool soundPool, int i, int i2) {
                SoundPoolManager.this.loaded = true;
                if (SoundPoolManager.this.playingCalled) {
                    SoundPoolManager.this.playRinging();
                    SoundPoolManager.this.playingCalled = false;
                }
            }
        });
        this.ringingSoundId = this.soundPool.load(context, R.raw.incoming, 1);
        this.disconnectSoundId = this.soundPool.load(context, R.raw.disconnected, 1);
    }

    public static SoundPoolManager getInstance(Context context) {
        if (instance == null) {
            instance = new SoundPoolManager(context);
        }
        return instance;
    }

    public void playRinging() {
        if (this.loaded && !this.playing) {
            SoundPool soundPool = this.soundPool;
            int i = this.ringingSoundId;
            float f = this.volume;
            this.ringingStreamId = soundPool.play(i, f, f, 1, -1, 1.0f);
            this.playing = true;
            return;
        }
        this.playingCalled = true;
    }

    public void stopRinging() {
        if (this.playing) {
            this.soundPool.stop(this.ringingStreamId);
            this.playing = false;
        }
    }

    public void playDisconnect() {
        if (!this.loaded || this.playing) {
            return;
        }
        SoundPool soundPool = this.soundPool;
        int i = this.disconnectSoundId;
        float f = this.volume;
        soundPool.play(i, f, f, 1, 0, 1.0f);
        this.playing = false;
    }

    public void release() {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.unload(this.ringingSoundId);
            this.soundPool.unload(this.disconnectSoundId);
            this.soundPool.release();
            this.soundPool = null;
        }
        instance = null;
    }
}
