package o2;

import io.sentry.util.q;
import java.util.Arrays;
import t2.InterfaceC1706b;
import t2.InterfaceC1707c;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1497b implements InterfaceC1707c, InterfaceC1706b {

    /* renamed from: M, reason: collision with root package name */
    public static final C1497b f12185M;

    /* renamed from: H, reason: collision with root package name */
    public final boolean f12186H;

    /* renamed from: L, reason: collision with root package name */
    public final String f12187L;

    static {
        q qVar = new q(4, false);
        qVar.f10417L = Boolean.FALSE;
        f12185M = new C1497b(qVar);
    }

    public C1497b(q qVar) {
        this.f12186H = ((Boolean) qVar.f10417L).booleanValue();
        this.f12187L = (String) qVar.f10418M;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1497b)) {
            return false;
        }
        C1497b c1497b = (C1497b) obj;
        if (v.k(null, null) && this.f12186H == c1497b.f12186H && v.k(this.f12187L, c1497b.f12187L)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.f12186H), this.f12187L});
    }
}
