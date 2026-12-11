package androidx.core.os;

import android.os.Build;
import androidx.media3.extractor.AacUtil;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class BuildCompat$$ExternalSyntheticBackportWithForwarding0 {
    public static /* synthetic */ int m() {
        return Build.VERSION.SDK_INT < 36 ? Build.VERSION.SDK_INT * AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND : Build.VERSION.SDK_INT_FULL;
    }
}
