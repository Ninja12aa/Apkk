package a1;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final int f8267a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f8268b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8269c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8270d;

    public H(int i9, byte[] bArr, int i10, int i11) {
        this.f8267a = i9;
        this.f8268b = bArr;
        this.f8269c = i10;
        this.f8270d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H.class == obj.getClass()) {
            H h9 = (H) obj;
            if (this.f8267a == h9.f8267a && this.f8269c == h9.f8269c && this.f8270d == h9.f8270d && Arrays.equals(this.f8268b, h9.f8268b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f8268b) + (this.f8267a * 31)) * 31) + this.f8269c) * 31) + this.f8270d;
    }
}
