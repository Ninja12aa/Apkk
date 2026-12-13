package e8;

import java.util.Objects;
import u2.i;

/* loaded from: classes.dex */
public final class a extends i {

    /* renamed from: b, reason: collision with root package name */
    public final Object f11833b;

    public a(byte[] bArr) {
        Objects.requireNonNull(bArr, "origin");
        this.f11833b = bArr;
    }

    public final String toString() {
        return a.class.getSimpleName() + "[" + this.f11833b.toString() + "]";
    }
}
