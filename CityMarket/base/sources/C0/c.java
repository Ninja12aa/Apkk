package C0;

import android.app.ActivityManager;
import android.app.Person;
import android.text.PrecomputedText;
import android.view.DisplayCutout;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c {
    public static /* bridge */ /* synthetic */ boolean B(Object obj) {
        return obj instanceof DisplayCutout;
    }

    public static /* synthetic */ ActivityManager.TaskDescription e(int i10, String str) {
        return new ActivityManager.TaskDescription(str, 0, i10);
    }

    public static /* bridge */ /* synthetic */ Person f(Object obj) {
        return (Person) obj;
    }

    public static /* bridge */ /* synthetic */ boolean x(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }

    public static /* bridge */ /* synthetic */ boolean y(Object obj) {
        return obj instanceof PrecomputedText;
    }
}
