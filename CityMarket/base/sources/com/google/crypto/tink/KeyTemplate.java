package com.google.crypto.tink;

import V6.m;
import p055d7.F;
import p055d7.l;
import p055d7.u;
import p134i7.x;

/* JADX INFO: loaded from: classes.dex */
public final class KeyTemplate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f21092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f21093b;

    public enum OutputPrefixType {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    private KeyTemplate(m mVar) {
        this.f21092a = null;
        this.f21093b = mVar;
    }

    private KeyTemplate(x xVar) {
        this.f21092a = xVar;
        this.f21093b = null;
    }

    public static KeyTemplate a(m mVar) {
        return new KeyTemplate(mVar);
    }

    public final x b() {
        x xVar = this.f21092a;
        if (xVar != null) {
            return xVar;
        }
        m mVar = this.f21093b;
        d dVarH = mVar instanceof l ? ((l) mVar).f26539a : u.f26554b.h(mVar);
        x.b bVarP = x.P();
        String str = dVarH.f21139b;
        bVarP.r();
        x.I((x) bVarP.f21196b, str);
        bVarP.r();
        x.J((x) bVarP.f21196b, dVarH.f21138a);
        com.google.crypto.tink.proto.OutputPrefixType outputPrefixTypeE = F.e(dVarH.f21140c);
        bVarP.r();
        x.H((x) bVarP.f21196b, outputPrefixTypeE);
        return bVarP.b();
    }
}
