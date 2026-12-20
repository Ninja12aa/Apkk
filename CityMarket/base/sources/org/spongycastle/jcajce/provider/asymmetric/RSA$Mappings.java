package org.spongycastle.jcajce.provider.asymmetric;

import Xe.a;
import android.support.v4.media.session.c;
import androidx.camera.camera2.pipe.internal.j;
import p107gc.C2701a0;
import p107gc.InterfaceC2745h2;

/* JADX INFO: loaded from: classes3.dex */
public class RSA$Mappings extends a {
    private void addPSSSignature(InterfaceC2745h2 interfaceC2745h2, String str, String str2) {
        C2701a0 c2701a0 = (C2701a0) interfaceC2745h2;
        c2701a0.d(c.k("Alg.Alias.Signature.", str, "withRSA/PSS"), j.l(str, "WITHRSAANDMGF1"));
        c2701a0.d("Alg.Alias.Signature." + str + "WithRSA/PSS", str + "WITHRSAANDMGF1");
        c2701a0.d(p246p8.a.h(str, "withRSAandMGF1", new StringBuilder("Alg.Alias.Signature.")), str + "WITHRSAANDMGF1");
        c2701a0.d(p246p8.a.h(str, "WithRSAAndMGF1", new StringBuilder("Alg.Alias.Signature.")), str + "WITHRSAANDMGF1");
        c2701a0.d("Signature." + str + "WITHRSAANDMGF1", str2);
    }

    @Override // p107gc.AbstractC2731f0
    public void configure(InterfaceC2745h2 interfaceC2745h2) {
        C2701a0 c2701a0 = (C2701a0) interfaceC2745h2;
        c2701a0.d("Alg.Alias.AlgorithmParameters.SHA256WITHRSAANDMGF1", "PSS");
        addPSSSignature(c2701a0, "SHA256", "org.spongycastle.jcajce.provider.asymmetric.rsa.PSSSignatureSpi$SHA256withRSA");
    }
}
