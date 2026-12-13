package o1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class m extends j {

    /* renamed from: b, reason: collision with root package name */
    public final int f14530b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14531c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14532d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f14533e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f14534f;

    public m(int i9, int i10, int i11, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f14530b = i9;
        this.f14531c = i10;
        this.f14532d = i11;
        this.f14533e = iArr;
        this.f14534f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m.class == obj.getClass()) {
            m mVar = (m) obj;
            if (this.f14530b == mVar.f14530b && this.f14531c == mVar.f14531c && this.f14532d == mVar.f14532d && Arrays.equals(this.f14533e, mVar.f14533e) && Arrays.equals(this.f14534f, mVar.f14534f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f14534f) + ((Arrays.hashCode(this.f14533e) + ((((((527 + this.f14530b) * 31) + this.f14531c) * 31) + this.f14532d) * 31)) * 31);
    }
}
