package u1;

import M1.T;
import java.io.Serializable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1767b implements Serializable {

    /* renamed from: H, reason: collision with root package name */
    public final String f13433H;

    /* renamed from: L, reason: collision with root package name */
    public final String f13434L;

    public C1767b(String str, String str2) {
        this.f13433H = str2;
        this.f13434L = T.y(str) ? null : str;
    }

    private final Object writeReplace() {
        return new C1766a(this.f13434L, this.f13433H);
    }

    public final boolean equals(Object obj) {
        boolean equals;
        if (obj instanceof C1767b) {
            C1767b c1767b = (C1767b) obj;
            String str = c1767b.f13434L;
            String str2 = this.f13434L;
            if (str == null) {
                if (str2 == null) {
                    equals = true;
                } else {
                    equals = false;
                }
            } else {
                equals = str.equals(str2);
            }
            if (equals && c1767b.f13433H.equals(this.f13433H)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        String str = this.f13434L;
        if (str != null) {
            i6 = str.hashCode();
        } else {
            i6 = 0;
        }
        return i6 ^ this.f13433H.hashCode();
    }
}
