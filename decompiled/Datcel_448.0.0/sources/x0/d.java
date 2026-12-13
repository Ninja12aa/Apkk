package x0;

import android.os.Bundle;
import android.text.Spanned;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f17421a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f17422b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f17423c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f17424d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f17425e;

    static {
        String str = AbstractC1527v.f17731a;
        f17421a = Integer.toString(0, 36);
        f17422b = Integer.toString(1, 36);
        f17423c = Integer.toString(2, 36);
        f17424d = Integer.toString(3, 36);
        f17425e = Integer.toString(4, 36);
    }

    public static Bundle a(Spanned spanned, Object obj, int i9, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f17421a, spanned.getSpanStart(obj));
        bundle2.putInt(f17422b, spanned.getSpanEnd(obj));
        bundle2.putInt(f17423c, spanned.getSpanFlags(obj));
        bundle2.putInt(f17424d, i9);
        if (bundle != null) {
            bundle2.putBundle(f17425e, bundle);
        }
        return bundle2;
    }
}
