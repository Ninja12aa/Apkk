package O2;

import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class U5 {

    /* renamed from: a, reason: collision with root package name */
    public final T5 f2652a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f2653b;

    public /* synthetic */ U5(io.sentry.internal.debugmeta.b bVar) {
        this.f2652a = (T5) bVar.f9933L;
        this.f2653b = (Integer) bVar.f9934M;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof U5)) {
            return false;
        }
        U5 u52 = (U5) obj;
        if (v2.v.k(this.f2652a, u52.f2652a) && v2.v.k(this.f2653b, u52.f2653b) && v2.v.k(null, null) && v2.v.k(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2652a, this.f2653b, null, null});
    }
}
