package p174kotlin.reflect.jvm.internal;

import java.util.ArrayList;
import p174kotlin.collections.t;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.KParameter;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.a;
import p394yd.P;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3082q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3099z f32893a;

    public C3082q(AbstractC3099z abstractC3099z) {
        this.f32893a = abstractC3099z;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10;
        AbstractC3099z abstractC3099z = this.f32893a;
        CallableMemberDescriptor callableMemberDescriptorW = abstractC3099z.w();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (abstractC3099z.z()) {
            i10 = 0;
        } else {
            P pG = f1.g(callableMemberDescriptorW);
            if (pG != null) {
                arrayList.add(new KParameterImpl(abstractC3099z, 0, KParameter.Kind.INSTANCE, new C3091v(pG)));
                i10 = 1;
            } else {
                i10 = 0;
            }
            P pL0 = callableMemberDescriptorW.l0();
            if (pL0 != null) {
                arrayList.add(new KParameterImpl(abstractC3099z, i10, KParameter.Kind.EXTENSION_RECEIVER, new C3093w(pL0)));
                i10++;
            }
        }
        int size = callableMemberDescriptorW.h().size();
        while (i11 < size) {
            arrayList.add(new KParameterImpl(abstractC3099z, i10, KParameter.Kind.VALUE, new C3095x(callableMemberDescriptorW, i11)));
            i11++;
            i10++;
        }
        if (abstractC3099z.y() && (callableMemberDescriptorW instanceof a) && arrayList.size() > 1) {
            t.p(arrayList, new AbstractC3099z.a());
        }
        arrayList.trimToSize();
        return arrayList;
    }
}
