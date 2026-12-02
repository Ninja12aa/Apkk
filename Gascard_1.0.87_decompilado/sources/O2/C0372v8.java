package O2;

import B.AbstractC0025m0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.v8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0372v8 {

    /* renamed from: a, reason: collision with root package name */
    public final String f3102a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3103b;

    public C0372v8(String str, int i6) {
        this.f3102a = str;
        this.f3103b = i6;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C0372v8) {
                C0372v8 c0372v8 = (C0372v8) obj;
                if (this.f3102a.equals(c0372v8.f3102a) && this.f3103b == c0372v8.f3103b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f3102a.hashCode() ^ 1000003) * 1000003) ^ 1231) * 1000003) ^ this.f3103b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MLKitLoggingOptions{libraryName=");
        sb.append(this.f3102a);
        sb.append(", enableFirelog=true, firelogEventType=");
        return AbstractC0025m0.n(sb, this.f3103b, "}");
    }
}
