package p174kotlin.reflect.jvm.internal.impl.types;

import Bd.X;
import org.jetbrains.annotations.NotNull;
import p125he.f;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.checker.i;
import p174kotlin.reflect.jvm.internal.impl.types.checker.q;
import p174kotlin.reflect.jvm.internal.impl.types.checker.r;
import p394yd.InterfaceC3366d;
import p394yd.Y;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpecialTypes.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3064w extends AbstractC3066y implements InterfaceC3062u, f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f32849d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y f32850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f32851c;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.types.w$a */
    /* JADX INFO: compiled from: SpecialTypes.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static C3064w a(a aVar, F0 type, boolean z10) {
            boolean zG;
            aVar.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            if (type instanceof C3064w) {
                return (C3064w) type;
            }
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (!(type.M0() instanceof q) && !(type.M0().q() instanceof Y) && !(type instanceof i) && !(type instanceof i0)) {
                zG = false;
            } else if (type instanceof i0) {
                zG = D0.g(type);
            } else {
                InterfaceC3366d interfaceC3366dQ = type.M0().q();
                X x10 = interfaceC3366dQ instanceof X ? (X) interfaceC3366dQ : null;
                if (x10 != null && !x10.f722m) {
                    zG = true;
                } else if (z10 && (type.M0().q() instanceof Y)) {
                    zG = D0.g(type);
                } else {
                    r.f32780a.getClass();
                    zG = !r.a(type);
                }
            }
            if (!zG) {
                return null;
            }
            if (type instanceof G) {
                G g10 = (G) type;
                Intrinsics.a(g10.f32697b.M0(), g10.f32698c.M0());
            }
            return new C3064w(J.b(type).Q0(false), z10, defaultConstructorMarker);
        }
    }

    private C3064w(Y y10, boolean z10) {
        this.f32850b = y10;
        this.f32851c = z10;
    }

    public /* synthetic */ C3064w(Y y10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(y10, z10);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.InterfaceC3062u
    public final boolean A0() {
        Y y10 = this.f32850b;
        return (y10.M0() instanceof q) || (y10.M0().q() instanceof Y);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.InterfaceC3062u
    @NotNull
    public final F0 K(@NotNull P replacement) {
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        return C3040c0.a(replacement.P0(), this.f32851c);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y, p174kotlin.reflect.jvm.internal.impl.types.P
    public final boolean N0() {
        return false;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: T0 */
    public final Y Q0(boolean z10) {
        return z10 ? this.f32850b.Q0(z10) : this;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    /* JADX INFO: renamed from: U0 */
    public final Y S0(@NotNull o0 newAttributes) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        return new C3064w(this.f32850b.S0(newAttributes), this.f32851c);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    @NotNull
    public final Y V0() {
        return this.f32850b;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.AbstractC3066y
    public final AbstractC3066y X0(Y delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        return new C3064w(delegate, this.f32851c);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.types.Y
    @NotNull
    public final String toString() {
        return this.f32850b + " & Any";
    }
}
