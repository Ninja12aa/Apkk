package com.freshchat.consumer.sdk.ui;

import android.app.Activity;
import android.content.Context;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import com.freshchat.consumer.sdk.R;
import com.freshchat.consumer.sdk.j.aq;
import com.freshchat.consumer.sdk.j.q;

/* loaded from: classes3.dex */
public class MediaSeekBar extends SeekBar {
    private Boolean hf;
    public Activity hg;

    public MediaSeekBar(Context context) {
        super(context);
        this.hf = true;
    }

    public MediaSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hf = true;
    }

    public MediaSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hf = true;
    }

    public void a(final View view, final MediaPlayer mediaPlayer) {
        new Thread() { // from class: com.freshchat.consumer.sdk.ui.MediaSeekBar.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    MediaSeekBar.this.hf = true;
                    MediaSeekBar.this.setMax(mediaPlayer.getDuration());
                    MediaSeekBar.this.hg.runOnUiThread(new Runnable() { // from class: com.freshchat.consumer.sdk.ui.MediaSeekBar.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            MediaSeekBar.this.setThumbOffset(1);
                            ((ImageView) view).setImageResource(aq.j(MediaSeekBar.this.hg, R.attr.freshchatStopIcon));
                        }
                    });
                    while (MediaSeekBar.this.hf.booleanValue() && mediaPlayer.isPlaying()) {
                        try {
                            MediaSeekBar.this.setProgress(mediaPlayer.getCurrentPosition());
                        } catch (Exception e) {
                            q.a(e);
                        }
                        sleep(100L);
                    }
                    MediaSeekBar.this.setProgress(0);
                    MediaSeekBar.this.hg.runOnUiThread(new Runnable() { // from class: com.freshchat.consumer.sdk.ui.MediaSeekBar.1.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MediaSeekBar.this.setThumbOffset(9999);
                            ((ImageView) view).setImageResource(aq.j(MediaSeekBar.this.hg, R.attr.freshchatPlayIcon));
                        }
                    });
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }.start();
    }

    public void dZ() {
        this.hf = false;
    }
}
