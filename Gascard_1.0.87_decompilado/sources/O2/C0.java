package O2;

import H.C0079i;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class C0 {

    /* renamed from: a, reason: collision with root package name */
    public final EnumC0251j6 f2321a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f2322b;

    /* renamed from: c, reason: collision with root package name */
    public final C0352t8 f2323c;

    /* renamed from: d, reason: collision with root package name */
    public final K f2324d;

    /* renamed from: e, reason: collision with root package name */
    public final K f2325e;

    public /* synthetic */ C0(C0079i c0079i) {
        this.f2321a = (EnumC0251j6) c0079i.f1326H;
        this.f2322b = (Boolean) c0079i.f1327L;
        this.f2323c = (C0352t8) c0079i.f1328M;
        this.f2324d = (K) c0079i.f1329Q;
        this.f2325e = (K) c0079i.f1330X;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0) {
                C0 c02 = (C0) obj;
                if (v2.v.k(this.f2321a, c02.f2321a) && v2.v.k(null, null) && v2.v.k(this.f2322b, c02.f2322b) && v2.v.k(null, null) && v2.v.k(this.f2323c, c02.f2323c) && v2.v.k(this.f2324d, c02.f2324d) && v2.v.k(this.f2325e, c02.f2325e)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2321a, null, this.f2322b, null, this.f2323c, this.f2324d, this.f2325e});
    }
}
