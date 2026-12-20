package p055d7;

import V6.f;
import V6.p;
import com.google.crypto.tink.c;
import com.google.crypto.tink.d;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.a0;
import java.security.GeneralSecurityException;

/* JADX INFO: renamed from: d7.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LegacyKeyManagerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class C2688j<P> implements f<P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<P> f26533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final KeyData.KeyMaterialType f26534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0<? extends Q> f26535d;

    public C2688j(String str, Class<P> cls, KeyData.KeyMaterialType keyMaterialType, a0<? extends Q> a0Var) {
        this.f26535d = a0Var;
        this.f26532a = str;
        this.f26533b = cls;
        this.f26534c = keyMaterialType;
    }

    @Override // V6.f
    public final Class<P> a() {
        return this.f26533b;
    }

    @Override // V6.f
    public final KeyData b(AbstractC2416i abstractC2416i) throws GeneralSecurityException {
        d dVarA = d.a(abstractC2416i, this.f26532a, c.b.f21132e);
        u uVar = u.f26554b;
        c cVarG = uVar.g(p.f26543b.b(uVar.b(dVarA), null), p.f8546a);
        KeyData.b bVarP = KeyData.P();
        String str = cVarG.f21118a;
        bVarP.r();
        KeyData.I((KeyData) bVarP.f21196b, str);
        bVarP.r();
        KeyData.J((KeyData) bVarP.f21196b, cVarG.f21119b);
        KeyData.KeyMaterialType keyMaterialTypeD = F.d(cVarG.f21120c);
        bVarP.r();
        KeyData.H((KeyData) bVarP.f21196b, keyMaterialTypeD);
        return bVarP.b();
    }

    @Override // V6.f
    public final P c(AbstractC2416i abstractC2416i) throws GeneralSecurityException {
        return (P) t.f26552b.a(u.f26554b.a(c.a(this.f26532a, abstractC2416i, F.a(this.f26534c), F.b(OutputPrefixType.RAW), null), p.f8546a), this.f26533b);
    }
}
