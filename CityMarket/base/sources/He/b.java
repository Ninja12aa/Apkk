package He;

import Ee.g;
import Ee.h;
import Ie.Y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;

/* JADX INFO: compiled from: AbstractEncoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LHe/b;", "LHe/f;", "LHe/d;", "<init>", "()V", "kotlinx-serialization-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class b implements f, d {
    @Override // He.f
    @NotNull
    public f A(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // He.d
    public final void B(@NotNull Y descriptor, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        j(z10);
    }

    @Override // He.f
    public void C(@NotNull String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        E(value);
    }

    public void D(@NotNull Ge.f descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    public void E(@NotNull Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb2 = new StringBuilder("Non-serializable ");
        Class<?> cls = value.getClass();
        K k10 = J.f31221a;
        sb2.append(k10.b(cls));
        sb2.append(" is not supported by ");
        sb2.append(k10.b(getClass()));
        sb2.append(" encoder");
        throw new g(sb2.toString());
    }

    @Override // He.f
    @NotNull
    public d a(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }

    @Override // He.d
    public void c(@NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }

    @Override // He.f
    public void d() {
        throw new g("'null' is not supported by default");
    }

    @Override // He.d
    public final void f(@NotNull Ge.f descriptor, int i10, @NotNull String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        D(descriptor, i10);
        C(value);
    }

    @Override // He.f
    public void g(double d10) {
        E(Double.valueOf(d10));
    }

    @Override // He.f
    public void h(short s10) {
        E(Short.valueOf(s10));
    }

    @Override // He.f
    public void i(byte b10) {
        E(Byte.valueOf(b10));
    }

    @Override // He.f
    public void j(boolean z10) {
        E(Boolean.valueOf(z10));
    }

    @Override // He.d
    public <T> void l(@NotNull Ge.f descriptor, int i10, @NotNull h<? super T> serializer, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        D(descriptor, i10);
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (serializer.a().h()) {
            k(serializer, t10);
        } else if (t10 == null) {
            d();
        } else {
            k(serializer, t10);
        }
    }

    @Override // He.d
    public final void m(@NotNull Y descriptor, int i10, float f10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        n(f10);
    }

    @Override // He.f
    public void n(float f10) {
        E(Float.valueOf(f10));
    }

    @Override // He.d
    public final void o(@NotNull Y descriptor, int i10, short s10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        h(s10);
    }

    @Override // He.f
    public void p(char c10) {
        E(Character.valueOf(c10));
    }

    @Override // He.d
    public final void q(@NotNull Y descriptor, int i10, char c10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        p(c10);
    }

    @Override // He.d
    public final void r(int i10, int i11, @NotNull Ge.f descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        x(i11);
    }

    @Override // He.d
    public final void s(@NotNull Ge.f descriptor, int i10, long j10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        z(j10);
    }

    @Override // He.d
    public final void t(@NotNull Y descriptor, int i10, double d10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        g(d10);
    }

    @Override // He.d
    @NotNull
    public final f u(@NotNull Y descriptor, int i10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        return A(descriptor.m(i10));
    }

    @Override // He.d
    public final <T> void v(@NotNull Ge.f descriptor, int i10, @NotNull h<? super T> serializer, T t10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        D(descriptor, i10);
        k(serializer, t10);
    }

    @Override // He.d
    public final void w(@NotNull Y descriptor, int i10, byte b10) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        D(descriptor, i10);
        i(b10);
    }

    @Override // He.f
    public void x(int i10) {
        E(Integer.valueOf(i10));
    }

    @Override // He.f
    public void z(long j10) {
        E(Long.valueOf(j10));
    }
}
