package p174kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import kotlin.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.LazyThreadSafetyMode;
import p174kotlin.Metadata;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.KVisibility;
import p174kotlin.reflect.b;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.types.B0;
import p174kotlin.reflect.n;
import p174kotlin.reflect.o;
import p347vd.i;
import p394yd.AbstractC3377o;
import p394yd.C3376n;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KCallableImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lkotlin/reflect/jvm/internal/z;", "R", "Lkotlin/reflect/b;", "Lkotlin/reflect/jvm/internal/V0;", "<init>", "()V", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/CallableMemberDescriptor;", "descriptor", "kotlin-reflection"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC3099z<R> implements b<R>, V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Y0.a<List<Annotation>> f32922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Y0.a<ArrayList<KParameter>> f32923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Y0.a<S0> f32924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Y0.a<List<U0>> f32925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Y0.a<Object[]> f32926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Object f32927f;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.z$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return p029bd.a.a(((KParameter) t10).getName(), ((KParameter) t11).getName());
        }
    }

    public AbstractC3099z() {
        Y0.a<List<Annotation>> aVarA = Y0.a(null, new C3080p(this));
        Intrinsics.checkNotNullExpressionValue(aVarA, "lazySoft(...)");
        this.f32922a = aVarA;
        Y0.a<ArrayList<KParameter>> aVarA2 = Y0.a(null, new C3082q(this));
        Intrinsics.checkNotNullExpressionValue(aVarA2, "lazySoft(...)");
        this.f32923b = aVarA2;
        Y0.a<S0> aVarA3 = Y0.a(null, new r(this));
        Intrinsics.checkNotNullExpressionValue(aVarA3, "lazySoft(...)");
        this.f32924c = aVarA3;
        Y0.a<List<U0>> aVarA4 = Y0.a(null, new C3085s(this));
        Intrinsics.checkNotNullExpressionValue(aVarA4, "lazySoft(...)");
        this.f32925d = aVarA4;
        Y0.a<Object[]> aVarA5 = Y0.a(null, new C3087t(this));
        Intrinsics.checkNotNullExpressionValue(aVarA5, "lazySoft(...)");
        this.f32926e = aVarA5;
        this.f32927f = m.a(LazyThreadSafetyMode.PUBLICATION, new C3089u(this));
    }

    public static Object s(n nVar) {
        Class clsB = p188ld.a.b(p331ud.b.b(nVar));
        if (clsB.isArray()) {
            Object objNewInstance = Array.newInstance(clsB.getComponentType(), 0);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new W0("Cannot instantiate the default empty array of type " + clsB.getSimpleName() + ", because it is not an array type");
    }

    @Override // p174kotlin.reflect.b
    public final R call(@NotNull Object... args) throws p315td.a {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return (R) t().call(args);
        } catch (IllegalAccessException e10) {
            throw new p315td.a(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.reflect.b
    public final R callBy(@NotNull Map<KParameter, ? extends Object> args) throws p315td.a {
        boolean z10;
        Object objS;
        Intrinsics.checkNotNullParameter(args, "args");
        boolean z11 = false;
        if (y()) {
            List<KParameter> parameters = getParameters();
            ArrayList arrayList = new ArrayList(q.m(parameters, 10));
            for (KParameter kParameter : parameters) {
                if (args.containsKey(kParameter)) {
                    objS = args.get(kParameter);
                    if (objS == null) {
                        throw new IllegalArgumentException("Annotation argument value cannot be null (" + kParameter + ')');
                    }
                } else if (kParameter.m()) {
                    objS = null;
                } else {
                    if (!kParameter.b()) {
                        throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter);
                    }
                    objS = s(kParameter.getType());
                }
                arrayList.add(objS);
            }
            p174kotlin.reflect.jvm.internal.calls.a<?> aVarV = v();
            if (aVarV != null) {
                try {
                    return (R) aVarV.call(arrayList.toArray(new Object[0]));
                } catch (IllegalAccessException e10) {
                    throw new p315td.a(e10);
                }
            }
            throw new W0("This callable does not support a default call: " + w());
        }
        Intrinsics.checkNotNullParameter(args, "args");
        List<KParameter> parameters2 = getParameters();
        if (parameters2.isEmpty()) {
            try {
                return (R) t().call(isSuspend() ? new p045cd.b[]{null} : new p045cd.b[0]);
            } catch (IllegalAccessException e11) {
                throw new p315td.a(e11);
            }
        }
        int size = (isSuspend() ? 1 : 0) + parameters2.size();
        Object[] objArr = (Object[]) this.f32926e.invoke().clone();
        if (isSuspend()) {
            objArr[parameters2.size()] = null;
        }
        boolean zBooleanValue = ((Boolean) this.f32927f.getValue()).booleanValue();
        int i10 = 0;
        for (KParameter kParameter2 : parameters2) {
            int iX = zBooleanValue ? x(kParameter2) : 1;
            if (args.containsKey(kParameter2)) {
                objArr[kParameter2.i()] = args.get(kParameter2);
            } else if (kParameter2.m()) {
                if (zBooleanValue) {
                    int i11 = i10 + iX;
                    for (int i12 = i10; i12 < i11; i12++) {
                        int i13 = (i12 / 32) + size;
                        Object obj = objArr[i13];
                        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArr[i13] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i12 % 32)));
                    }
                    z10 = true;
                } else {
                    int i14 = (i10 / 32) + size;
                    Object obj2 = objArr[i14];
                    Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Int");
                    z10 = true;
                    objArr[i14] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i10 % 32)));
                }
                z11 = z10;
            } else if (!kParameter2.b()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + kParameter2);
            }
            if (kParameter2.f() == KParameter.Kind.VALUE) {
                i10 += iX;
            }
        }
        if (!z11) {
            try {
                p174kotlin.reflect.jvm.internal.calls.a<?> aVarT = t();
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                return (R) aVarT.call(objArrCopyOf);
            } catch (IllegalAccessException e12) {
                throw new p315td.a(e12);
            }
        }
        p174kotlin.reflect.jvm.internal.calls.a<?> aVarV2 = v();
        if (aVarV2 != null) {
            try {
                return (R) aVarV2.call(objArr);
            } catch (IllegalAccessException e13) {
                throw new p315td.a(e13);
            }
        }
        throw new W0("This callable does not support a default call: " + w());
    }

    @Override // p174kotlin.reflect.a
    @NotNull
    public final List<Annotation> getAnnotations() {
        List<Annotation> listInvoke = this.f32922a.invoke();
        Intrinsics.checkNotNullExpressionValue(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p174kotlin.reflect.b
    @NotNull
    public final List<KParameter> getParameters() {
        ArrayList<KParameter> arrayListInvoke = this.f32923b.invoke();
        Intrinsics.checkNotNullExpressionValue(arrayListInvoke, "invoke(...)");
        return arrayListInvoke;
    }

    @Override // p174kotlin.reflect.b
    @NotNull
    public final n getReturnType() {
        S0 s0Invoke = this.f32924c.invoke();
        Intrinsics.checkNotNullExpressionValue(s0Invoke, "invoke(...)");
        return s0Invoke;
    }

    @Override // p174kotlin.reflect.b
    @NotNull
    public final List<o> getTypeParameters() {
        List<U0> listInvoke = this.f32925d.invoke();
        Intrinsics.checkNotNullExpressionValue(listInvoke, "invoke(...)");
        return listInvoke;
    }

    @Override // p174kotlin.reflect.b
    @Nullable
    public final KVisibility getVisibility() {
        AbstractC3377o visibility = w().getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        c cVar = f1.f31453a;
        Intrinsics.checkNotNullParameter(visibility, "<this>");
        if (Intrinsics.a(visibility, C3376n.f38046e)) {
            return KVisibility.PUBLIC;
        }
        if (Intrinsics.a(visibility, C3376n.f38044c)) {
            return KVisibility.PROTECTED;
        }
        if (Intrinsics.a(visibility, C3376n.f38045d)) {
            return KVisibility.INTERNAL;
        }
        if (Intrinsics.a(visibility, C3376n.f38042a) || Intrinsics.a(visibility, C3376n.f38043b)) {
            return KVisibility.PRIVATE;
        }
        return null;
    }

    @Override // p174kotlin.reflect.b
    public final boolean isAbstract() {
        return w().l() == Modality.ABSTRACT;
    }

    @Override // p174kotlin.reflect.b
    public final boolean isFinal() {
        return w().l() == Modality.FINAL;
    }

    @Override // p174kotlin.reflect.b
    public final boolean isOpen() {
        return w().l() == Modality.OPEN;
    }

    @NotNull
    public abstract p174kotlin.reflect.jvm.internal.calls.a<?> t();

    @NotNull
    /* JADX INFO: renamed from: u */
    public abstract KDeclarationContainerImpl getF31305g();

    @Nullable
    public abstract p174kotlin.reflect.jvm.internal.calls.a<?> v();

    @NotNull
    public abstract CallableMemberDescriptor w();

    /* JADX WARN: Type inference failed for: r0v0, types: [Zc.l, java.lang.Object] */
    public final int x(KParameter kParameter) {
        if (!((Boolean) this.f32927f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!f1.h(kParameter.getType())) {
            return 1;
        }
        ArrayList arrayListE = i.e(B0.a(kParameter.getType().f31356a));
        Intrinsics.c(arrayListE);
        return arrayListE.size();
    }

    public final boolean y() {
        return Intrinsics.a(getF31306h(), "<init>") && getF31305g().k().isAnnotation();
    }

    public abstract boolean z();
}
