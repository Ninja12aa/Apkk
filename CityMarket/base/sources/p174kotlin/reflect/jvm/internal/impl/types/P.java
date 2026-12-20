package p174kotlin.reflect.jvm.internal.impl.types;

import Zd.l;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p125he.e;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.g;
import p174kotlin.reflect.jvm.internal.impl.types.checker.t;
import p174kotlin.reflect.jvm.internal.impl.types.checker.u;
import p409zd.a;

/* JADX INFO: compiled from: KotlinType.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class P implements a, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32711a;

    private P() {
    }

    public /* synthetic */ P(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract List<w0> K0();

    @NotNull
    public abstract o0 L0();

    @NotNull
    public abstract p0 M0();

    public abstract boolean N0();

    @NotNull
    public abstract P O0(@NotNull g gVar);

    @NotNull
    public abstract F0 P0();

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p10 = (P) obj;
        if (N0() == p10.N0()) {
            u uVar = u.f32782a;
            F0 a10 = P0();
            F0 b10 = p10.P0();
            uVar.getClass();
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(b10, "b");
            C3042d c3042d = C3042d.f32786a;
            t context = t.f32781a;
            c3042d.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(a10, "a");
            Intrinsics.checkNotNullParameter(b10, "b");
            if (C3042d.b(context, a10, b10)) {
                return true;
            }
        }
        return false;
    }

    @Override // p409zd.a
    @NotNull
    public final p409zd.g getAnnotations() {
        return r.a(L0());
    }

    public final int hashCode() {
        int iHashCode;
        int i10 = this.f32711a;
        if (i10 != 0) {
            return i10;
        }
        if (A.d(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (N0() ? 1 : 0) + ((K0().hashCode() + (M0().hashCode() * 31)) * 31);
        }
        this.f32711a = iHashCode;
        return iHashCode;
    }

    @NotNull
    public abstract l s();
}
