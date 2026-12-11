package X2;

import android.os.Build;
import android.view.ViewGroup;

/* renamed from: X2.g4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0251g4 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f3839a = true;

    public static void a(ViewGroup viewGroup, boolean z2) {
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z2);
        } else if (f3839a) {
            try {
                viewGroup.suppressLayout(z2);
            } catch (NoSuchMethodError unused) {
                f3839a = false;
            }
        }
    }
}
