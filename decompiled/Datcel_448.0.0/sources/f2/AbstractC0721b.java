package f2;

import android.app.ActivityManager;
import android.text.PrecomputedText;

/* renamed from: f2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0721b {
    public static /* synthetic */ ActivityManager.TaskDescription c(int i9, String str) {
        return new ActivityManager.TaskDescription(str, 0, i9);
    }

    public static /* bridge */ /* synthetic */ boolean l(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
