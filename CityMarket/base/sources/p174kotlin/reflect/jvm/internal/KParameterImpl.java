package p174kotlin.reflect.jvm.internal;

import Wd.e;
import android.support.v4.media.session.c;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.jvm.internal.K;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.M;
import p394yd.f0;

/* JADX INFO: compiled from: KParameterImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB1\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlin/reflect/jvm/internal/KParameterImpl;", "Lkotlin/reflect/KParameter;", "Lkotlin/reflect/jvm/internal/z;", "callable", "", "index", "Lkotlin/reflect/KParameter$Kind;", "kind", "Lkotlin/Function0;", "Lyd/K;", "computeDescriptor", "<init>", "(Lkotlin/reflect/jvm/internal/z;ILkotlin/reflect/KParameter$Kind;Lkotlin/jvm/functions/Function0;)V", "CompoundTypeImpl", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KParameterImpl implements KParameter {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j<Object>[] f31330e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AbstractC3099z<?> f31331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final KParameter.Kind f31333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Y0.a f31334d;

    /* JADX INFO: compiled from: KParameterImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lkotlin/reflect/jvm/internal/KParameterImpl$CompoundTypeImpl;", "Ljava/lang/reflect/Type;", "", "types", "<init>", "([Ljava/lang/reflect/Type;)V", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CompoundTypeImpl implements Type {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Type[] f31335a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f31336b;

        public CompoundTypeImpl(@NotNull Type[] types) {
            Intrinsics.checkNotNullParameter(types, "types");
            this.f31335a = types;
            this.f31336b = Arrays.hashCode(types);
        }

        public final boolean equals(@Nullable Object obj) {
            if (obj instanceof CompoundTypeImpl) {
                if (Arrays.equals(this.f31335a, ((CompoundTypeImpl) obj).f31335a)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.lang.reflect.Type
        @NotNull
        public final String getTypeName() {
            return C2978n.B(this.f31335a, ", ", "[", "]", null, 56);
        }

        /* JADX INFO: renamed from: hashCode, reason: from getter */
        public final int getF31336b() {
            return this.f31336b;
        }

        @NotNull
        public final String toString() {
            return getTypeName();
        }
    }

    static {
        B b10 = new B(KParameterImpl.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        K k10 = J.f31221a;
        f31330e = new j[]{k10.f(b10), c.p(KParameterImpl.class, "annotations", "getAnnotations()Ljava/util/List;", 0, k10)};
    }

    public KParameterImpl(@NotNull AbstractC3099z<?> callable, int i10, @NotNull KParameter.Kind kind, @NotNull Function0<? extends p394yd.K> computeDescriptor) {
        Intrinsics.checkNotNullParameter(callable, "callable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(computeDescriptor, "computeDescriptor");
        this.f31331a = callable;
        this.f31332b = i10;
        this.f31333c = kind;
        if (computeDescriptor == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties.lazySoft must not be null");
        }
        this.f31334d = Y0.a(null, computeDescriptor);
        Y0.a(null, new C3092v0(this));
    }

    public final p394yd.K a() {
        j<Object> jVar = f31330e[0];
        Object objInvoke = this.f31334d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "getValue(...)");
        return (p394yd.K) objInvoke;
    }

    @Override // p174kotlin.reflect.KParameter
    public final boolean b() {
        p394yd.K kA = a();
        return (kA instanceof f0) && ((f0) kA).k0() != null;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof KParameterImpl) {
            KParameterImpl kParameterImpl = (KParameterImpl) obj;
            if (Intrinsics.a(this.f31331a, kParameterImpl.f31331a)) {
                if (this.f31332b == kParameterImpl.f31332b) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p174kotlin.reflect.KParameter
    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final KParameter.Kind getF31333c() {
        return this.f31333c;
    }

    @Override // p174kotlin.reflect.KParameter
    @Nullable
    public final String getName() {
        p394yd.K kA = a();
        f0 f0Var = kA instanceof f0 ? (f0) kA : null;
        if (f0Var == null || f0Var.e().G()) {
            return null;
        }
        f name = f0Var.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (name.f32400b) {
            return null;
        }
        return name.c();
    }

    @Override // p174kotlin.reflect.KParameter
    @NotNull
    public final S0 getType() {
        P type = a().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return new S0(type, new C3094w0(this));
    }

    public final int hashCode() {
        return Integer.hashCode(this.f31332b) + (this.f31331a.hashCode() * 31);
    }

    @Override // p174kotlin.reflect.KParameter
    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getF31332b() {
        return this.f31332b;
    }

    @Override // p174kotlin.reflect.KParameter
    public final boolean m() {
        p394yd.K kA = a();
        f0 f0Var = kA instanceof f0 ? (f0) kA : null;
        if (f0Var != null) {
            return e.a(f0Var);
        }
        return false;
    }

    @NotNull
    public final String toString() {
        String strB;
        c1.f31399a.getClass();
        Intrinsics.checkNotNullParameter(this, "parameter");
        StringBuilder sb2 = new StringBuilder();
        int i10 = c1.a.f31401a[this.f31333c.ordinal()];
        if (i10 == 1) {
            sb2.append("extension receiver parameter");
        } else if (i10 == 2) {
            sb2.append("instance parameter");
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            sb2.append("parameter #" + this.f31332b + ' ' + getName());
        }
        sb2.append(" of ");
        CallableMemberDescriptor callableMemberDescriptorW = this.f31331a.w();
        if (callableMemberDescriptorW instanceof M) {
            strB = c1.c((M) callableMemberDescriptorW);
        } else {
            if (!(callableMemberDescriptorW instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e)) {
                throw new IllegalStateException(("Illegal callable: " + callableMemberDescriptorW).toString());
            }
            strB = c1.b((p174kotlin.reflect.jvm.internal.impl.descriptors.e) callableMemberDescriptorW);
        }
        sb2.append(strB);
        return sb2.toString();
    }
}
