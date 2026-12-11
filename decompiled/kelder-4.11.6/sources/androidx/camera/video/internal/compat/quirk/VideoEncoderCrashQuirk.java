package androidx.camera.video.internal.compat.quirk;

import D.D;
import V.C0192h;
import android.os.Build;

/* loaded from: classes.dex */
public class VideoEncoderCrashQuirk implements VideoQualityQuirk {
    @Override // androidx.camera.video.internal.compat.quirk.VideoQualityQuirk
    public final boolean d(D d4, C0192h c0192h) {
        return ("positivo".equalsIgnoreCase(Build.BRAND) && "twist 2 pro".equalsIgnoreCase(Build.MODEL)) && d4.c() == 0 && c0192h == C0192h.f3344d;
    }
}
