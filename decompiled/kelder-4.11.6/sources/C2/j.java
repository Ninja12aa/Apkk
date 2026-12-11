package C2;

import android.app.ActivityManager;
import android.text.PrecomputedText;
import android.view.DisplayCutout;

/* loaded from: classes.dex */
public abstract /* synthetic */ class j {
    public static /* synthetic */ ActivityManager.TaskDescription d(int i5, String str) {
        return new ActivityManager.TaskDescription(str, 0, i5);
    }

    public static /* bridge */ /* synthetic */ DisplayCutout m(Object obj) {
        return (DisplayCutout) obj;
    }

    public static /* bridge */ /* synthetic */ boolean y(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }

    public static /* bridge */ /* synthetic */ boolean z(Object obj) {
        return obj instanceof DisplayCutout;
    }
}
