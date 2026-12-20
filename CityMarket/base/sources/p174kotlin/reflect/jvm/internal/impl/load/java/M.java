package p174kotlin.reflect.jvm.internal.impl.load.java;

import Wd.e;
import p174kotlin.collections.I;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C;
import p378xd.j;

/* JADX INFO: loaded from: classes3.dex */
public class M implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f31634a = new M();

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z10;
        CallableMemberDescriptor callableMemberDescriptorB;
        String builtinSignature;
        SpecialGenericSignatures.SpecialSignatureInfo specialSignatureInfo;
        CallableMemberDescriptor it = (CallableMemberDescriptor) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (j.A(it)) {
            C3012h c3012h = C3012h.f31671m;
            Intrinsics.checkNotNullParameter(it, "<this>");
            SpecialGenericSignatures.f31635a.getClass();
            SpecialGenericSignatures.SpecialSignatureInfo specialSignatureInfo2 = null;
            if (SpecialGenericSignatures.f31640f.contains(it.getName()) && (callableMemberDescriptorB = e.b(it, C3011g.f31670a)) != null && (builtinSignature = C.b(callableMemberDescriptorB)) != null) {
                Intrinsics.checkNotNullParameter(builtinSignature, "builtinSignature");
                if (SpecialGenericSignatures.f31637c.contains(builtinSignature)) {
                    specialSignatureInfo = SpecialGenericSignatures.SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
                } else {
                    specialSignatureInfo = ((SpecialGenericSignatures.TypeSafeBarrierDescription) I.g(SpecialGenericSignatures.f31639e, builtinSignature)) == SpecialGenericSignatures.TypeSafeBarrierDescription.NULL ? SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC : SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
                }
                specialSignatureInfo2 = specialSignatureInfo;
            }
            if (specialSignatureInfo2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
