package io.sentry.android.replay;

import O2.N0;
import android.content.Context;
import io.sentry.SentryReplayOptions;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class ScreenshotRecorderConfig {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);
    private final int bitRate;
    private final int frameRate;
    private final int recordingHeight;
    private final int recordingWidth;
    private final float scaleFactorX;
    private final float scaleFactorY;

    /* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int adjustToBlockSize(int i6) {
            int i7 = i6 % 16;
            if (i7 <= 8) {
                return Math.max(16, i6 - i7);
            }
            return (16 - i7) + i6;
        }

        public final ScreenshotRecorderConfig fromSize(Context context, SentryReplayOptions sentryReplayOptions, int i6, int i7) {
            G5.i.f("context", context);
            G5.i.f("sessionReplay", sentryReplayOptions);
            float f2 = i7;
            Integer valueOf = Integer.valueOf(adjustToBlockSize(N0.a((f2 / context.getResources().getDisplayMetrics().density) * sentryReplayOptions.getQuality().sizeScale)));
            float f6 = i6;
            Integer valueOf2 = Integer.valueOf(adjustToBlockSize(N0.a((f6 / context.getResources().getDisplayMetrics().density) * sentryReplayOptions.getQuality().sizeScale)));
            int intValue = valueOf.intValue();
            int intValue2 = valueOf2.intValue();
            return new ScreenshotRecorderConfig(intValue2, intValue, intValue2 / f6, intValue / f2, sentryReplayOptions.getFrameRate(), sentryReplayOptions.getQuality().bitRate);
        }

        private Companion() {
        }
    }

    public ScreenshotRecorderConfig(int i6, int i7, float f2, float f6, int i8, int i9) {
        this.recordingWidth = i6;
        this.recordingHeight = i7;
        this.scaleFactorX = f2;
        this.scaleFactorY = f6;
        this.frameRate = i8;
        this.bitRate = i9;
    }

    public static /* synthetic */ ScreenshotRecorderConfig copy$default(ScreenshotRecorderConfig screenshotRecorderConfig, int i6, int i7, float f2, float f6, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i6 = screenshotRecorderConfig.recordingWidth;
        }
        if ((i10 & 2) != 0) {
            i7 = screenshotRecorderConfig.recordingHeight;
        }
        if ((i10 & 4) != 0) {
            f2 = screenshotRecorderConfig.scaleFactorX;
        }
        if ((i10 & 8) != 0) {
            f6 = screenshotRecorderConfig.scaleFactorY;
        }
        if ((i10 & 16) != 0) {
            i8 = screenshotRecorderConfig.frameRate;
        }
        if ((i10 & 32) != 0) {
            i9 = screenshotRecorderConfig.bitRate;
        }
        int i11 = i8;
        int i12 = i9;
        return screenshotRecorderConfig.copy(i6, i7, f2, f6, i11, i12);
    }

    public final int component1() {
        return this.recordingWidth;
    }

    public final int component2() {
        return this.recordingHeight;
    }

    public final float component3() {
        return this.scaleFactorX;
    }

    public final float component4() {
        return this.scaleFactorY;
    }

    public final int component5() {
        return this.frameRate;
    }

    public final int component6() {
        return this.bitRate;
    }

    public final ScreenshotRecorderConfig copy(int i6, int i7, float f2, float f6, int i8, int i9) {
        return new ScreenshotRecorderConfig(i6, i7, f2, f6, i8, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenshotRecorderConfig)) {
            return false;
        }
        ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) obj;
        if (this.recordingWidth == screenshotRecorderConfig.recordingWidth && this.recordingHeight == screenshotRecorderConfig.recordingHeight && Float.compare(this.scaleFactorX, screenshotRecorderConfig.scaleFactorX) == 0 && Float.compare(this.scaleFactorY, screenshotRecorderConfig.scaleFactorY) == 0 && this.frameRate == screenshotRecorderConfig.frameRate && this.bitRate == screenshotRecorderConfig.bitRate) {
            return true;
        }
        return false;
    }

    public final int getBitRate() {
        return this.bitRate;
    }

    public final int getFrameRate() {
        return this.frameRate;
    }

    public final int getRecordingHeight() {
        return this.recordingHeight;
    }

    public final int getRecordingWidth() {
        return this.recordingWidth;
    }

    public final float getScaleFactorX() {
        return this.scaleFactorX;
    }

    public final float getScaleFactorY() {
        return this.scaleFactorY;
    }

    public int hashCode() {
        return Integer.hashCode(this.bitRate) + ((Integer.hashCode(this.frameRate) + ((Float.hashCode(this.scaleFactorY) + ((Float.hashCode(this.scaleFactorX) + ((Integer.hashCode(this.recordingHeight) + (Integer.hashCode(this.recordingWidth) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "ScreenshotRecorderConfig(recordingWidth=" + this.recordingWidth + ", recordingHeight=" + this.recordingHeight + ", scaleFactorX=" + this.scaleFactorX + ", scaleFactorY=" + this.scaleFactorY + ", frameRate=" + this.frameRate + ", bitRate=" + this.bitRate + ')';
    }

    public ScreenshotRecorderConfig(float f2, float f6) {
        this(0, 0, f2, f6, 0, 0);
    }
}
