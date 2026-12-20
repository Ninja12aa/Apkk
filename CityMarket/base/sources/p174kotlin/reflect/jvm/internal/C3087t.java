package p174kotlin.reflect.jvm.internal;

import Td.j;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3087t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3099z f32900a;

    public C3087t(AbstractC3099z abstractC3099z) {
        this.f32900a = abstractC3099z;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [Zc.l, java.lang.Object] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iX;
        AbstractC3099z abstractC3099z = this.f32900a;
        List<KParameter> parameters = abstractC3099z.getParameters();
        int size = (abstractC3099z.isSuspend() ? 1 : 0) + parameters.size();
        if (((Boolean) abstractC3099z.f32927f.getValue()).booleanValue()) {
            iX = 0;
            for (KParameter kParameter : parameters) {
                iX += kParameter.getF31333c() == KParameter.Kind.VALUE ? abstractC3099z.x(kParameter) : 0;
            }
        } else {
            List<KParameter> list = parameters;
            if ((list instanceof Collection) && list.isEmpty()) {
                iX = 0;
            } else {
                Iterator<T> it = list.iterator();
                iX = 0;
                while (it.hasNext()) {
                    if (((KParameter) it.next()).getF31333c() == KParameter.Kind.VALUE && (iX = iX + 1) < 0) {
                        p.k();
                        throw null;
                    }
                }
            }
        }
        int i10 = (iX + 31) / 32;
        Object[] objArr = new Object[size + i10 + 1];
        for (KParameter kParameter2 : parameters) {
            if (kParameter2.m()) {
                S0 type = kParameter2.getType();
                c cVar = f1.f31453a;
                Intrinsics.checkNotNullParameter(type, "<this>");
                P p10 = type.f31356a;
                if (p10 == null || !j.c(p10)) {
                    int i11 = kParameter2.getF31332b();
                    S0 type2 = kParameter2.getType();
                    Intrinsics.checkNotNullParameter(type2, "<this>");
                    Type typeH = type2.h();
                    if (typeH == null) {
                        typeH = p174kotlin.reflect.p.d(type2);
                    }
                    objArr[i11] = f1.e(typeH);
                }
            }
            if (kParameter2.b()) {
                objArr[kParameter2.getF31332b()] = AbstractC3099z.s(kParameter2.getType());
            }
        }
        for (int i12 = 0; i12 < i10; i12++) {
            objArr[size + i12] = 0;
        }
        return objArr;
    }
}
