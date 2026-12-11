package v;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;

/* renamed from: v.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1806o {

    /* renamed from: a, reason: collision with root package name */
    public final n2.g f12234a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayMap f12235b = new ArrayMap(4);

    public C1806o(n2.g gVar) {
        this.f12234a = gVar;
    }

    public static C1806o a(Context context, Handler handler) {
        int i5 = Build.VERSION.SDK_INT;
        return new C1806o(i5 >= 30 ? new C1809r(context, null) : i5 >= 29 ? new C1808q(context, null) : i5 >= 28 ? new C1807p(context, null) : new n2.g(context, new n2.g(handler)));
    }

    public final C1800i b(String str) {
        C1800i c1800i;
        synchronized (this.f12235b) {
            c1800i = (C1800i) this.f12235b.get(str);
            if (c1800i == null) {
                try {
                    C1800i c1800i2 = new C1800i(this.f12234a.h(str), str);
                    this.f12235b.put(str, c1800i2);
                    c1800i = c1800i2;
                } catch (AssertionError e6) {
                    throw new C1792a(e6.getMessage(), e6);
                }
            }
        }
        return c1800i;
    }
}
