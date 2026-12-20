package p174kotlin.reflect.jvm.internal;

import Dd.f;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p078ee.u;
import p078ee.v;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.TypeParameterReference;
import p174kotlin.reflect.KVariance;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.s;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.n;
import p174kotlin.reflect.o;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.Y;

/* JADX INFO: compiled from: KTypeParameterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lkotlin/reflect/jvm/internal/U0;", "Lkotlin/reflect/o;", "Lkotlin/reflect/jvm/internal/Y;", "Lkotlin/reflect/jvm/internal/V0;", "container", "Lyd/Y;", "descriptor", "<init>", "(Lkotlin/reflect/jvm/internal/V0;Lorg/jetbrains/kotlin/descriptors/TypeParameterDescriptor;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U0 implements o, Y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f31366d = {J.f31221a.f(new B(U0.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Y f31367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y0.a f31368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final V0 f31369c;

    /* JADX INFO: compiled from: KTypeParameterImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31370a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31370a = iArr;
        }
    }

    public U0(@Nullable V0 v10, @NotNull Y descriptor) {
        Class<?> cls;
        W wB;
        Object objX;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.f31367a = descriptor;
        this.f31368b = Y0.a(null, new T0(this));
        if (v10 == null) {
            InterfaceC3369g interfaceC3369gE = descriptor.e();
            Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
            if (interfaceC3369gE instanceof InterfaceC3364b) {
                objX = b((InterfaceC3364b) interfaceC3369gE);
            } else {
                if (!(interfaceC3369gE instanceof CallableMemberDescriptor)) {
                    throw new W0("Unknown type parameter container: " + interfaceC3369gE);
                }
                InterfaceC3369g interfaceC3369gE2 = ((CallableMemberDescriptor) interfaceC3369gE).e();
                Intrinsics.checkNotNullExpressionValue(interfaceC3369gE2, "getContainingDeclaration(...)");
                if (interfaceC3369gE2 instanceof InterfaceC3364b) {
                    wB = b((InterfaceC3364b) interfaceC3369gE2);
                } else {
                    v vVar = interfaceC3369gE instanceof v ? (v) interfaceC3369gE : null;
                    if (vVar == null) {
                        throw new W0("Non-class callable descriptor must be deserialized: " + interfaceC3369gE);
                    }
                    u uVarD0 = vVar.d0();
                    s sVar = uVarD0 instanceof s ? (s) uVarD0 : null;
                    x xVar = sVar != null ? sVar.f31817d : null;
                    f fVar = xVar instanceof f ? (f) xVar : null;
                    if (fVar == null || (cls = fVar.f1304a) == null) {
                        throw new W0("Container of deserialized member is not resolved: " + vVar);
                    }
                    wB = (W) p188ld.a.e(cls);
                }
                objX = interfaceC3369gE.x(new C3068j(wB), Unit.f31176a);
            }
            v10 = (V0) objX;
        }
        this.f31369c = v10;
    }

    public static W b(InterfaceC3364b interfaceC3364b) {
        Class<?> clsK = f1.k(interfaceC3364b);
        W w10 = (W) (clsK != null ? p188ld.a.e(clsK) : null);
        if (w10 != null) {
            return w10;
        }
        throw new W0("Type parameter container is not resolved: " + interfaceC3364b.e());
    }

    @Override // p174kotlin.reflect.jvm.internal.Y
    public final InterfaceC3366d a() {
        return this.f31367a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof U0) {
            U0 u10 = (U0) obj;
            if (Intrinsics.a(this.f31369c, u10.f31369c) && Intrinsics.a(getF31228b(), u10.getF31228b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p174kotlin.reflect.o
    @NotNull
    /* JADX INFO: renamed from: getName */
    public final String getF31228b() {
        String strC = this.f31367a.getName().c();
        Intrinsics.checkNotNullExpressionValue(strC, "asString(...)");
        return strC;
    }

    @Override // p174kotlin.reflect.o
    @NotNull
    public final List<n> getUpperBounds() {
        j<Object> jVar = f31366d[0];
        Object objInvoke = this.f31368b.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final int hashCode() {
        return getF31228b().hashCode() + (this.f31369c.hashCode() * 31);
    }

    @Override // p174kotlin.reflect.o
    @NotNull
    /* JADX INFO: renamed from: o */
    public final KVariance getF31229c() {
        int i10 = a.f31370a[this.f31367a.o().ordinal()];
        if (i10 == 1) {
            return KVariance.INVARIANT;
        }
        if (i10 == 2) {
            return KVariance.IN;
        }
        if (i10 == 3) {
            return KVariance.OUT;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final String toString() {
        TypeParameterReference.f31226e.getClass();
        return TypeParameterReference.a.a(this);
    }
}
