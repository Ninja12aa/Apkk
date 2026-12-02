package androidx.camera.video;

import android.util.Range;
import androidx.camera.video.AutoValue_VideoSpec;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class VideoSpec {
    public static final QualitySelector QUALITY_SELECTOR_AUTO;
    public static final Range FRAME_RATE_RANGE_AUTO = new Range(0, Integer.MAX_VALUE);
    public static final Range BITRATE_RANGE_AUTO = new Range(0, Integer.MAX_VALUE);

    /* loaded from: classes.dex */
    public static abstract class Builder {
        public abstract VideoSpec build();

        /* JADX INFO: Access modifiers changed from: package-private */
        public abstract Builder setAspectRatio(int i);

        public abstract Builder setBitrate(Range range);

        public abstract Builder setFrameRate(Range range);

        public abstract Builder setQualitySelector(QualitySelector qualitySelector);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int getAspectRatio();

    public abstract Range getBitrate();

    public abstract Range getFrameRate();

    public abstract QualitySelector getQualitySelector();

    public abstract Builder toBuilder();

    static {
        Quality quality = Quality.FHD;
        QUALITY_SELECTOR_AUTO = QualitySelector.fromOrderedList(Arrays.asList(quality, Quality.HD, Quality.SD), FallbackStrategy.higherQualityOrLowerThan(quality));
    }

    public static Builder builder() {
        return new AutoValue_VideoSpec.Builder().setQualitySelector(QUALITY_SELECTOR_AUTO).setFrameRate(FRAME_RATE_RANGE_AUTO).setBitrate(BITRATE_RANGE_AUTO).setAspectRatio(-1);
    }
}
