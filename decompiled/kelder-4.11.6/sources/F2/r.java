package F2;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class r implements D2.b {

    /* renamed from: c, reason: collision with root package name */
    public static final r f1604c = new r(null);

    /* renamed from: b, reason: collision with root package name */
    public final String f1605b;

    public /* synthetic */ r(String str) {
        this.f1605b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r) {
            return C.l(this.f1605b, ((r) obj).f1605b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1605b});
    }
}
