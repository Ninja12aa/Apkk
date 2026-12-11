package Y2;

import java.util.Arrays;

/* renamed from: Y2.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0590z0 {

    /* renamed from: a, reason: collision with root package name */
    public final A5 f5049a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f5050b;

    /* renamed from: c, reason: collision with root package name */
    public final C0400d7 f5051c;

    public /* synthetic */ C0590z0(M m6) {
        this.f5049a = (A5) m6.f4529S;
        this.f5050b = (Boolean) m6.f4530T;
        this.f5051c = (C0400d7) m6.f4531U;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0590z0)) {
            return false;
        }
        C0590z0 c0590z0 = (C0590z0) obj;
        return F2.C.l(this.f5049a, c0590z0.f5049a) && F2.C.l(null, null) && F2.C.l(this.f5050b, c0590z0.f5050b) && F2.C.l(null, null) && F2.C.l(this.f5051c, c0590z0.f5051c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5049a, null, this.f5050b, null, this.f5051c});
    }
}
