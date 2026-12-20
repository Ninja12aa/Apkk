package p174kotlin.reflect.jvm.internal;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.ranges.IntRange;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.calls.a;
import p174kotlin.reflect.jvm.internal.calls.e;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p188ld.b;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.K;
import p394yd.P;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3094w0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KParameterImpl f32916a;

    public C3094w0(KParameterImpl kParameterImpl) {
        this.f32916a = kParameterImpl;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        KParameterImpl.CompoundTypeImpl compoundTypeImpl;
        List listC0;
        j<Object>[] jVarArr = KParameterImpl.f31330e;
        KParameterImpl kParameterImpl = this.f32916a;
        K kA = kParameterImpl.a();
        boolean z10 = kA instanceof P;
        AbstractC3099z<?> abstractC3099z = kParameterImpl.f31331a;
        if (z10 && Intrinsics.a(f1.g(abstractC3099z.w()), kA) && abstractC3099z.w().f() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            InterfaceC3369g interfaceC3369gE = abstractC3099z.w().e();
            Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            Class<?> clsK = f1.k((InterfaceC3364b) interfaceC3369gE);
            if (clsK != null) {
                return clsK;
            }
            throw new W0("Cannot determine receiver Java type of inherited declaration: " + kA);
        }
        a<?> aVarT = abstractC3099z.t();
        boolean z11 = aVarT instanceof e;
        int i10 = kParameterImpl.f31332b;
        if (z11) {
            if (abstractC3099z.z()) {
                e eVar = (e) aVarT;
                IntRange intRangeD = eVar.d(i10 + 1);
                int i11 = eVar.d(0).f31264b + 1;
                listC0 = CollectionsKt.c0(eVar.f31430b.a(), new IntRange(intRangeD.f31263a - i11, intRangeD.f31264b - i11));
            } else {
                e eVar2 = (e) aVarT;
                listC0 = CollectionsKt.c0(eVar2.f31430b.a(), eVar2.d(i10));
            }
            Type[] typeArr = (Type[]) listC0.toArray(new Type[0]);
            Type[] typeArr2 = (Type[]) Arrays.copyOf(typeArr, typeArr.length);
            int length = typeArr2.length;
            if (length == 0) {
                throw new b("Expected at least 1 type for compound type");
            }
            if (length == 1) {
                return (Type) C2978n.E(typeArr2);
            }
            compoundTypeImpl = new KParameterImpl.CompoundTypeImpl(typeArr2);
        } else {
            if (!(aVarT instanceof e.b)) {
                return aVarT.a().get(i10);
            }
            Class[] clsArr = (Class[]) ((Collection) ((e.b) aVarT).f31441d.get(i10)).toArray(new Class[0]);
            Type[] typeArr3 = (Type[]) Arrays.copyOf(clsArr, clsArr.length);
            int length2 = typeArr3.length;
            if (length2 == 0) {
                throw new b("Expected at least 1 type for compound type");
            }
            if (length2 == 1) {
                return (Type) C2978n.E(typeArr3);
            }
            compoundTypeImpl = new KParameterImpl.CompoundTypeImpl(typeArr3);
        }
        return compoundTypeImpl;
    }
}
