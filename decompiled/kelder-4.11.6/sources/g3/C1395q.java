package g3;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
import u.AbstractC1781v;

/* renamed from: g3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1395q {

    /* renamed from: a, reason: collision with root package name */
    public final String f9700a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9701b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9702c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9703d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9704e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9705f;

    /* renamed from: g, reason: collision with root package name */
    public final C1403t f9706g;

    public C1395q(C1396q0 c1396q0, String str, String str2, String str3, long j, long j6, long j7, Bundle bundle) {
        C1403t c1403t;
        F2.C.e(str2);
        F2.C.e(str3);
        this.f9700a = str2;
        this.f9701b = str3;
        this.f9702c = true == TextUtils.isEmpty(str) ? null : str;
        this.f9703d = j;
        this.f9704e = j6;
        this.f9705f = j7;
        if (j7 != 0 && j7 > j) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9398a0.b(X.K(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            c1403t = new C1403t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    X x7 = c1396q0.f9713X;
                    C1396q0.i(x7);
                    x7.f9395X.a("Param name can't be null");
                    it.remove();
                } else {
                    T1 t12 = c1396q0.f9716a0;
                    C1396q0.g(t12);
                    Object L5 = t12.L(bundle2.get(next), next);
                    if (L5 == null) {
                        X x8 = c1396q0.f9713X;
                        C1396q0.i(x8);
                        x8.f9398a0.b(c1396q0.f9717b0.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        T1 t13 = c1396q0.f9716a0;
                        C1396q0.g(t13);
                        t13.T(bundle2, next, L5);
                    }
                }
            }
            c1403t = new C1403t(bundle2);
        }
        this.f9706g = c1403t;
    }

    public final C1395q a(C1396q0 c1396q0, long j) {
        return new C1395q(c1396q0, this.f9702c, this.f9700a, this.f9701b, this.f9703d, this.f9704e, j, this.f9706g);
    }

    public final String toString() {
        String c1403t = this.f9706g.toString();
        String str = this.f9700a;
        int length = String.valueOf(str).length();
        String str2 = this.f9701b;
        StringBuilder sb = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + c1403t.length() + 1);
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        return AbstractC1781v.f(sb, "', params=", c1403t, "}");
    }

    public C1395q(C1396q0 c1396q0, String str, String str2, String str3, long j, long j6, long j7, C1403t c1403t) {
        F2.C.e(str2);
        F2.C.e(str3);
        F2.C.h(c1403t);
        this.f9700a = str2;
        this.f9701b = str3;
        this.f9702c = true == TextUtils.isEmpty(str) ? null : str;
        this.f9703d = j;
        this.f9704e = j6;
        this.f9705f = j7;
        if (j7 != 0 && j7 > j) {
            X x6 = c1396q0.f9713X;
            C1396q0.i(x6);
            x6.f9398a0.c(X.K(str2), "Event created with reverse previous/current timestamps. appId, name", X.K(str3));
        }
        this.f9706g = c1403t;
    }
}
