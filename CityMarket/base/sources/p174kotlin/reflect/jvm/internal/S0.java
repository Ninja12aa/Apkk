package p174kotlin.reflect.jvm.internal;

import Ed.C0610f;
import android.support.v4.media.session.c;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.NotImplementedError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.jvm.internal.r;
import p174kotlin.reflect.KTypeProjection;
import p174kotlin.reflect.e;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p331ud.b;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.X;
import p394yd.Y;

/* JADX INFO: compiled from: KTypeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\u000b²\u0006\u0012\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/reflect/jvm/internal/S0;", "Lkotlin/jvm/internal/r;", "Lkotlin/reflect/jvm/internal/impl/types/P;", com.medallia.digital.mobilesdk.S0.f24292a, "Lkotlin/Function0;", "Ljava/lang/reflect/Type;", "computeJavaType", "<init>", "(Lorg/jetbrains/kotlin/types/KotlinType;Lkotlin/jvm/functions/Function0;)V", "", "parameterizedTypeArguments", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class S0 implements r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f31355e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final P f31356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Y0.a<Type> f31357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Y0.a f31358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Y0.a f31359d;

    /* JADX INFO: compiled from: KTypeImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31360a;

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
            f31360a = iArr;
        }
    }

    static {
        B b10 = new B(S0.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        K k10 = J.f31221a;
        f31355e = new j[]{k10.f(b10), c.p(S0.class, "arguments", "getArguments()Ljava/util/List;", 0, k10)};
    }

    public S0(@NotNull P type, @Nullable Function0<? extends Type> function0) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f31356a = type;
        Y0.a<Type> aVar = function0 instanceof Y0.a ? (Y0.a) function0 : null;
        this.f31357b = aVar == null ? function0 != null ? Y0.a(null, function0) : null : aVar;
        this.f31358c = Y0.a(null, new O0(this));
        this.f31359d = Y0.a(null, new P0(this, function0));
    }

    public /* synthetic */ S0(P p10, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(p10, (i10 & 2) != 0 ? null : function0);
    }

    public final e a(P p10) {
        P type;
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (!(interfaceC3366dQ instanceof InterfaceC3364b)) {
            if (interfaceC3366dQ instanceof Y) {
                return new U0(null, (Y) interfaceC3366dQ);
            }
            if (interfaceC3366dQ instanceof X) {
                throw new NotImplementedError("An operation is not implemented: Type alias classifiers are not yet supported");
            }
            return null;
        }
        Class<?> clsK = f1.k((InterfaceC3364b) interfaceC3366dQ);
        if (clsK == null) {
            return null;
        }
        if (!clsK.isArray()) {
            if (D0.g(p10)) {
                return new W(clsK);
            }
            List<p174kotlin.reflect.c<? extends Object>> list = C0610f.f1773a;
            Intrinsics.checkNotNullParameter(clsK, "<this>");
            Class<? extends Object> cls = C0610f.f1774b.get(clsK);
            if (cls != null) {
                clsK = cls;
            }
            return new W(clsK);
        }
        w0 w0Var = (w0) CollectionsKt.b0(p10.K0());
        if (w0Var == null || (type = w0Var.getType()) == null) {
            return new W(clsK);
        }
        e eVarA = a(type);
        if (eVarA != null) {
            Class clsB = p188ld.a.b(b.a(eVarA));
            Intrinsics.checkNotNullParameter(clsB, "<this>");
            return new W(Array.newInstance((Class<?>) clsB, 0).getClass());
        }
        throw new W0("Cannot determine classifier for array element type: " + this);
    }

    @Override // p174kotlin.reflect.n
    public final boolean d() {
        return this.f31356a.N0();
    }

    @Override // p174kotlin.reflect.n
    @NotNull
    public final List<KTypeProjection> e() {
        j<Object> jVar = f31355e[1];
        Object objInvoke = this.f31359d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (List) objInvoke;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof S0) {
            S0 s10 = (S0) obj;
            if (Intrinsics.a(this.f31356a, s10.f31356a) && Intrinsics.a(getF31233a(), s10.getF31233a()) && Intrinsics.a(e(), s10.e())) {
                return true;
            }
        }
        return false;
    }

    @Override // p174kotlin.jvm.internal.r
    @Nullable
    public final Type h() {
        Y0.a<Type> aVar = this.f31357b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode = this.f31356a.hashCode() * 31;
        e f31233a = getF31233a();
        return e().hashCode() + ((iHashCode + (f31233a != null ? f31233a.hashCode() : 0)) * 31);
    }

    @Override // p174kotlin.reflect.n
    @Nullable
    /* JADX INFO: renamed from: j */
    public final e getF31233a() {
        j<Object> jVar = f31355e[0];
        return (e) this.f31358c.invoke();
    }

    @NotNull
    public final String toString() {
        c1.f31399a.getClass();
        return c1.d(this.f31356a);
    }
}
