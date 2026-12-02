package u2;

import java.util.Arrays;
import t2.InterfaceC1707c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1803b {

    /* renamed from: a, reason: collision with root package name */
    public final int f13507a;

    /* renamed from: b, reason: collision with root package name */
    public final io.sentry.util.q f13508b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1707c f13509c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13510d;

    public C1803b(io.sentry.util.q qVar, InterfaceC1707c interfaceC1707c, String str) {
        this.f13508b = qVar;
        this.f13509c = interfaceC1707c;
        this.f13510d = str;
        this.f13507a = Arrays.hashCode(new Object[]{qVar, interfaceC1707c, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1803b)) {
            return false;
        }
        C1803b c1803b = (C1803b) obj;
        if (!v2.v.k(this.f13508b, c1803b.f13508b) || !v2.v.k(this.f13509c, c1803b.f13509c) || !v2.v.k(this.f13510d, c1803b.f13510d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f13507a;
    }
}
