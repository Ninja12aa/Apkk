package He;

import Ee.g;
import Ie.Y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;

/* JADX INFO: compiled from: AbstractDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LHe/a;", "LHe/e;", "LHe/c;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class a implements e, c {
    @Override // He.e
    public short A() {
        D();
        throw null;
    }

    @Override // He.e
    public float B() {
        D();
        throw null;
    }

    @Override // He.e
    public double C() {
        D();
        throw null;
    }

    @NotNull
    public final void D() {
        throw new g(J.f31221a.b(getClass()) + " can't retrieve untyped values");
    }

    @Override // He.e
    @NotNull
    public c a(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // He.c
    public void c(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // He.c
    public <T> T d(@NotNull Ge.f descriptor, int i10, @NotNull Ee.a<? extends T> deserializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) p(deserializer);
    }

    @Override // He.c
    public final char e(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return h();
    }

    @Override // He.e
    public boolean f() {
        D();
        throw null;
    }

    @Override // He.c
    @Nullable
    public final <T> T g(@NotNull Ge.f descriptor, int i10, @NotNull Ee.a<? extends T> deserializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        if (!deserializer.a().h() && !v()) {
            return null;
        }
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return (T) p(deserializer);
    }

    @Override // He.e
    public char h() {
        D();
        throw null;
    }

    @Override // He.c
    public final byte i(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return y();
    }

    @Override // He.c
    public final boolean j(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return f();
    }

    @Override // He.c
    @NotNull
    public final e k(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return w(descriptor.m(i10));
    }

    @Override // He.c
    public final double m(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return C();
    }

    @Override // He.e
    public int o() {
        D();
        throw null;
    }

    @Override // He.c
    public final long q(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return u();
    }

    @Override // He.e
    @NotNull
    public String r() {
        D();
        throw null;
    }

    @Override // He.c
    public final short s(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return A();
    }

    @Override // He.c
    public final float t(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return B();
    }

    @Override // He.e
    public long u() {
        D();
        throw null;
    }

    @Override // He.e
    public boolean v() {
        return true;
    }

    @Override // He.e
    @NotNull
    public e w(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // He.c
    @NotNull
    public final String x(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return r();
    }

    @Override // He.e
    public byte y() {
        D();
        throw null;
    }

    @Override // He.c
    public final int z(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return o();
    }
}
