package o1;

import java.util.Arrays;
import u7.AbstractC1330t;

/* renamed from: o1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1024b extends j {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f14501b;

    public C1024b(String str, byte[] bArr) {
        super(str);
        this.f14501b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1024b.class == obj.getClass()) {
            C1024b c1024b = (C1024b) obj;
            if (this.f14525a.equals(c1024b.f14525a) && Arrays.equals(this.f14501b, c1024b.f14501b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14501b) + AbstractC1330t.a(527, 31, this.f14525a);
    }
}
