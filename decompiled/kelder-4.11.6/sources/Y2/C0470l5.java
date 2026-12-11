package Y2;

import java.util.Arrays;

/* renamed from: Y2.l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0470l5 {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0461k5 f4798a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f4799b;

    public /* synthetic */ C0470l5(U.g gVar) {
        this.f4798a = (EnumC0461k5) gVar.f3121T;
        this.f4799b = (Integer) gVar.f3122U;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0470l5)) {
            return false;
        }
        C0470l5 c0470l5 = (C0470l5) obj;
        return F2.C.l(this.f4798a, c0470l5.f4798a) && F2.C.l(this.f4799b, c0470l5.f4799b) && F2.C.l(null, null) && F2.C.l(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4798a, this.f4799b, null, null});
    }
}
