package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p093fe.i;
import p141ie.d;
import p174kotlin.collections.C2979o;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p378xd.j;
import p378xd.p;
import p394yd.C3379q;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s extends g<b> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f32651b = new a(null);

    /* JADX INFO: compiled from: constantValues.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: constantValues.kt */
    public static abstract class b {

        /* JADX INFO: compiled from: constantValues.kt */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final P f32652a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull P type) {
                super(null);
                Intrinsics.checkNotNullParameter(type, "type");
                this.f32652a = type;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.a(this.f32652a, ((a) obj).f32652a);
            }

            public final int hashCode() {
                return this.f32652a.hashCode();
            }

            @NotNull
            public final String toString() {
                return "LocalClass(type=" + this.f32652a + ')';
            }
        }

        /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.s$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: constantValues.kt */
        public static final class C0410b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public final f f32653a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0410b(@NotNull f value) {
                super(null);
                Intrinsics.checkNotNullParameter(value, "value");
                this.f32653a = value;
            }

            public final boolean equals(@Nullable Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0410b) && Intrinsics.a(this.f32653a, ((C0410b) obj).f32653a);
            }

            public final int hashCode() {
                return this.f32653a.hashCode();
            }

            @NotNull
            public final String toString() {
                return "NormalClass(value=" + this.f32653a + ')';
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(@NotNull p174kotlin.reflect.jvm.internal.impl.name.b classId, int i10) {
        this(new f(classId, i10));
        Intrinsics.checkNotNullParameter(classId, "classId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(@NotNull f value) {
        this(new b.C0410b(value));
        Intrinsics.checkNotNullParameter(value, "value");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull b value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.constants.g
    @NotNull
    public final P a(@NotNull InterfaceC3385x module) {
        P pC;
        Intrinsics.checkNotNullParameter(module, "module");
        o0.f32825b.getClass();
        o0 o0Var = o0.f32826c;
        j jVarP = module.p();
        jVarP.getClass();
        InterfaceC3364b interfaceC3364bJ = jVarP.j(p.a.f37479R.g());
        Intrinsics.checkNotNullExpressionValue(interfaceC3364bJ, "getKClass(...)");
        Intrinsics.checkNotNullParameter(module, "module");
        T t10 = this.f32642a;
        b bVar = (b) t10;
        if (bVar instanceof b.a) {
            pC = ((b.a) t10).f32652a;
        } else {
            if (!(bVar instanceof b.C0410b)) {
                throw new NoWhenBranchMatchedException();
            }
            f fVar = ((b.C0410b) t10).f32653a;
            p174kotlin.reflect.jvm.internal.impl.name.b bVar2 = fVar.f32640a;
            InterfaceC3364b interfaceC3364bA = C3379q.a(module, bVar2);
            int i10 = fVar.f32641b;
            if (interfaceC3364bA == null) {
                pC = i.c(ErrorTypeKind.UNRESOLVED_KCLASS_CONSTANT_VALUE, bVar2.toString(), String.valueOf(i10));
            } else {
                Y yU = interfaceC3364bA.u();
                Intrinsics.checkNotNullExpressionValue(yU, "getDefaultType(...)");
                F0 f0L = d.l(yU);
                for (int i11 = 0; i11 < i10; i11++) {
                    f0L = module.p().i(Variance.INVARIANT, f0L);
                }
                pC = f0L;
            }
        }
        return T.d(o0Var, interfaceC3364bJ, C2979o.c(new y0(pC)));
    }
}
