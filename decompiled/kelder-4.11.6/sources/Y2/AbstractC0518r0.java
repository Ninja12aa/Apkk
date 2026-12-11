package Y2;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import g.C1330a;

/* renamed from: Y2.r0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0518r0 {
    public static Object a(Bundle bundle, String str) {
        if (Build.VERSION.SDK_INT >= 34) {
            return E.b.b(bundle, str);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (C1330a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }
}
