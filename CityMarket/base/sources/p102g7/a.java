package p102g7;

import V6.m;
import java.security.GeneralSecurityException;
import p166k7.b;

/* JADX INFO: compiled from: AesCmacPrfKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f27529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f27530b;

    private a(b bVar, b bVar2) {
        this.f27529a = bVar;
        this.f27530b = bVar2;
    }

    public static a d(b bVar, b bVar2) throws GeneralSecurityException {
        if (bVar.f27531a == bVar2.f31070a.f31069a.length) {
            return new a(bVar, bVar2);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // V6.e
    public final Integer a() {
        return null;
    }

    @Override // p102g7.d, V6.e
    public final m b() {
        return this.f27529a;
    }

    @Override // p102g7.d
    /* JADX INFO: renamed from: c */
    public final b b() {
        return this.f27529a;
    }
}
