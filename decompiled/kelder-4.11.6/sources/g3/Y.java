package g3;

import B.AbstractC0020i;
import android.os.Bundle;

/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public final String f9404a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9405b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9406c;

    /* renamed from: d, reason: collision with root package name */
    public final long f9407d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f9408e;

    public Y(String str, String str2, Bundle bundle, long j, long j6) {
        this.f9404a = str;
        this.f9405b = str2;
        this.f9408e = bundle;
        this.f9406c = j;
        this.f9407d = j6;
    }

    public static Y a(C1406u c1406u) {
        Bundle f6 = c1406u.f9774T.f();
        long j = c1406u.f9777W;
        return new Y(c1406u.f9773S, c1406u.f9775U, f6, c1406u.f9776V, j);
    }

    public final C1406u b() {
        C1403t c1403t = new C1403t(new Bundle(this.f9408e));
        return new C1406u(this.f9404a, c1403t, this.f9405b, this.f9406c, this.f9407d);
    }

    public final String toString() {
        String obj = this.f9408e.toString();
        String str = this.f9405b;
        int length = String.valueOf(str).length();
        String str2 = this.f9404a;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + obj.length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        return AbstractC0020i.m(sb, ",params=", obj);
    }
}
