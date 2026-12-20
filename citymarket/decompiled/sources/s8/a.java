package s8;

import aa.k;
import java.util.Arrays;
import m8.f;
import n9.r;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final f f33960a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f33961b;

    /* renamed from: c, reason: collision with root package name */
    private final int f33962c;

    public a(f fVar, byte[] bArr, int i10) {
        k.g(fVar, "size");
        k.g(bArr, "image");
        this.f33960a = fVar;
        this.f33961b = bArr;
        this.f33962c = i10;
    }

    public final byte[] a() {
        return this.f33961b;
    }

    public final int b() {
        return this.f33962c;
    }

    public final f c() {
        return this.f33960a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k.a(a.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new r("null cannot be cast to non-null type io.fotoapparat.preview.Frame");
        }
        a aVar = (a) obj;
        return !(k.a(this.f33960a, aVar.f33960a) ^ true) && Arrays.equals(this.f33961b, aVar.f33961b) && this.f33962c == aVar.f33962c;
    }

    public int hashCode() {
        return (((this.f33960a.hashCode() * 31) + Arrays.hashCode(this.f33961b)) * 31) + this.f33962c;
    }

    public String toString() {
        return "Frame{size=" + this.f33960a + ", image= array(" + this.f33961b.length + "), rotation=" + this.f33962c + '}';
    }
}
