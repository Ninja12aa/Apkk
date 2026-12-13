package h8;

import java.util.Objects;

/* loaded from: classes.dex */
public final class g extends e8.d {

    /* renamed from: c, reason: collision with root package name */
    public int f12406c;

    public final h H() {
        e8.a aVar = this.f11834b;
        if (aVar != null) {
            return new h((byte[]) aVar.f11833b, this.f12406c);
        }
        throw new IllegalStateException("origin == null");
    }

    public final void I(byte[] bArr) {
        Objects.requireNonNull(bArr, "origin");
        this.f12406c = bArr.length;
        this.f11834b = new e8.a(bArr);
    }
}
