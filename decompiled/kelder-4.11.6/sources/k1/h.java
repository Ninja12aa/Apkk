package k1;

import B.AbstractC0020i;
import C0.X;
import F4.l;
import X2.AbstractC0317s;
import a5.o;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigInteger;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class h implements Comparable {

    /* renamed from: X, reason: collision with root package name */
    public static final h f10473X;

    /* renamed from: S, reason: collision with root package name */
    public final int f10474S;

    /* renamed from: T, reason: collision with root package name */
    public final int f10475T;

    /* renamed from: U, reason: collision with root package name */
    public final int f10476U;

    /* renamed from: V, reason: collision with root package name */
    public final String f10477V;

    /* renamed from: W, reason: collision with root package name */
    public final l f10478W = AbstractC0317s.b(new X(4, this));

    static {
        new h(0, 0, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        f10473X = new h(0, 1, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
        new h(1, 0, 0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
    }

    public h(int i5, int i6, int i7, String str) {
        this.f10474S = i5;
        this.f10475T = i6;
        this.f10476U = i7;
        this.f10477V = str;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h other = (h) obj;
        kotlin.jvm.internal.l.f(other, "other");
        Object value = this.f10478W.getValue();
        kotlin.jvm.internal.l.e(value, "<get-bigInteger>(...)");
        Object value2 = other.f10478W.getValue();
        kotlin.jvm.internal.l.e(value2, "<get-bigInteger>(...)");
        return ((BigInteger) value).compareTo((BigInteger) value2);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f10474S == hVar.f10474S && this.f10475T == hVar.f10475T && this.f10476U == hVar.f10476U;
    }

    public final int hashCode() {
        return ((((527 + this.f10474S) * 31) + this.f10475T) * 31) + this.f10476U;
    }

    public final String toString() {
        String str = this.f10477V;
        String d4 = !o.h(str) ? AbstractC1781v.d("-", str) : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10474S);
        sb.append('.');
        sb.append(this.f10475T);
        sb.append('.');
        return AbstractC0020i.k(sb, this.f10476U, d4);
    }
}
