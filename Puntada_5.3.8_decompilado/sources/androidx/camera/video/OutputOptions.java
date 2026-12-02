package androidx.camera.video;

import android.location.Location;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public abstract class OutputOptions {
    @IntRange
    public long getFileSizeLimit() {
        throw null;
    }

    @Nullable
    public Location getLocation() {
        throw null;
    }

    @IntRange
    public long getDurationLimitMillis() {
        throw null;
    }
}
