package com.capacitorjs.plugins.splashscreen;

import androidx.vectordrawable.graphics.drawable.PathInterpolatorCompat;

/* loaded from: classes.dex */
public class SplashScreenSettings {
    private Integer showDuration = Integer.valueOf(PathInterpolatorCompat.MAX_NUM_POINTS);
    private Integer fadeInDuration = 200;
    private Integer fadeOutDuration = 200;
    private boolean autoHide = true;

    public Integer getFadeInDuration() {
        return this.fadeInDuration;
    }

    public Integer getFadeOutDuration() {
        return this.fadeOutDuration;
    }

    public Integer getShowDuration() {
        return this.showDuration;
    }

    public boolean isAutoHide() {
        return this.autoHide;
    }

    public void setAutoHide(boolean z) {
        this.autoHide = z;
    }

    public void setFadeInDuration(Integer num) {
        this.fadeInDuration = num;
    }

    public void setFadeOutDuration(Integer num) {
        this.fadeOutDuration = num;
    }

    public void setShowDuration(Integer num) {
        this.showDuration = num;
    }
}
