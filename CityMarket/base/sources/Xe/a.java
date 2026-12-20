package Xe;

import B.l;
import com.medallia.digital.mobilesdk.W0;
import p107gc.AbstractC2731f0;
import p107gc.C0;
import p107gc.C2701a0;
import p107gc.C4;
import p107gc.InterfaceC2745h2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends AbstractC2731f0 {
    public void addSignatureAlgorithm(InterfaceC2745h2 interfaceC2745h2, String str, String str2, String str3, C4 c10) {
        String strL = Dc.a.l(str, "WITH", str2);
        String strL2 = Dc.a.l(str, "with", str2);
        String strL3 = Dc.a.l(str, "With", str2);
        String strL4 = Dc.a.l(str, W0.f24417c, str2);
        C2701a0 c2701a0 = (C2701a0) interfaceC2745h2;
        c2701a0.d(l.k("Signature.", strL), str3);
        c2701a0.d("Alg.Alias.Signature." + strL2, strL);
        c2701a0.d("Alg.Alias.Signature." + strL3, strL);
        c2701a0.d("Alg.Alias.Signature." + strL4, strL);
        c2701a0.d("Alg.Alias.Signature." + c10, strL);
        c2701a0.d("Alg.Alias.Signature.OID." + c10, strL);
    }

    public void registerOid(InterfaceC2745h2 interfaceC2745h2, C4 c10, String str, C0 c11) {
        C2701a0 c2701a0 = (C2701a0) interfaceC2745h2;
        c2701a0.d("Alg.Alias.KeyFactory." + c10, str);
        c2701a0.d("Alg.Alias.KeyPairGenerator." + c10, str);
        c2701a0.a(c10, c11);
    }

    public void registerOidAlgorithmParameterGenerator(InterfaceC2745h2 interfaceC2745h2, C4 c10, String str) {
        C2701a0 c2701a0 = (C2701a0) interfaceC2745h2;
        c2701a0.d("Alg.Alias.AlgorithmParameterGenerator." + c10, str);
        c2701a0.d("Alg.Alias.AlgorithmParameters." + c10, str);
    }

    public void registerOidAlgorithmParameters(InterfaceC2745h2 interfaceC2745h2, C4 c10, String str) {
        ((C2701a0) interfaceC2745h2).d("Alg.Alias.AlgorithmParameters." + c10, str);
    }
}
