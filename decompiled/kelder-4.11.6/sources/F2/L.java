package F2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public final String f1508a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1509b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1510c;

    public L(String str, boolean z2) {
        C.e(str);
        this.f1508a = str;
        C.e("com.google.android.gms");
        this.f1509b = "com.google.android.gms";
        this.f1510c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l6 = (L) obj;
        return C.l(this.f1508a, l6.f1508a) && C.l(this.f1509b, l6.f1509b) && C.l(null, null) && this.f1510c == l6.f1510c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1508a, this.f1509b, null, 4225, Boolean.valueOf(this.f1510c)});
    }

    public final String toString() {
        String str = this.f1508a;
        if (str != null) {
            return str;
        }
        C.h(null);
        throw null;
    }
}
