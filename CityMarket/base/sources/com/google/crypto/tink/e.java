package com.google.crypto.tink;

import V6.m;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import java.io.IOException;
import java.security.GeneralSecurityException;
import p055d7.F;
import p055d7.l;
import p055d7.u;
import p134i7.x;

/* JADX INFO: compiled from: TinkProtoParametersFormat.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private e() {
    }

    public static m a(byte[] bArr) {
        try {
            x xVarS = x.S(bArr, C2424q.a());
            u uVar = u.f26554b;
            d dVarA = d.a(xVarS.O(), xVarS.N(), F.b(xVarS.M()));
            return !uVar.f26555a.get().f26510d.containsKey(dVarA.f21139b) ? new l(dVarA) : uVar.b(dVarA);
        } catch (IOException e10) {
            throw new GeneralSecurityException("Failed to parse proto", e10);
        }
    }

    public static byte[] b(m mVar) {
        d dVarH = mVar instanceof l ? ((l) mVar).f26539a : u.f26554b.h(mVar);
        x.b bVarP = x.P();
        String str = dVarH.f21139b;
        bVarP.r();
        x.I((x) bVarP.f21196b, str);
        bVarP.r();
        x.J((x) bVarP.f21196b, dVarH.f21138a);
        OutputPrefixType outputPrefixTypeE = F.e(dVarH.f21140c);
        bVarP.r();
        x.H((x) bVarP.f21196b, outputPrefixTypeE);
        return bVarP.b().n();
    }
}
