package O2;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import j0.AbstractC1353a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.e7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0202e7 {
    public static Object a(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC1353a.d(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }
}
