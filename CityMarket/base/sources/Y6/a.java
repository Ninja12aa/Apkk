package Y6;

import V6.p;
import W6.r;
import W6.t;
import X6.e;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import p150j7.i;
import p166k7.b;

/* JADX INFO: compiled from: AesGcmSiv.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements V6.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0137a f9906b = new C0137a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V6.a f9907a;

    /* JADX INFO: renamed from: Y6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesGcmSiv.java */
    public class C0137a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        public final Cipher initialValue() {
            try {
                Cipher cipherA = i.f30617b.f30620a.a("AES/GCM-SIV/NoPadding");
                if (e.d(cipherA)) {
                    return cipherA;
                }
                return null;
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    private a(V6.a aVar) {
        this.f9907a = aVar;
    }

    public a(byte[] bArr) {
        r.a aVar = new r.a(0);
        aVar.f9118b = b.a(bArr, p.f8546a);
        t.a aVarB = t.b();
        aVarB.b(bArr.length);
        aVarB.f9127b = t.b.f9130d;
        aVar.f9117a = aVarB.a();
        this(e.c(aVar.a(), new Dc.a(28)));
    }

    public static Cipher c() throws GeneralSecurityException {
        try {
            Cipher cipher = f9906b.get();
            if (cipher != null) {
                return cipher;
            }
            throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
        } catch (IllegalStateException e10) {
            throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e10);
        }
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        return this.f9907a.a(bArr, bArr2);
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        return this.f9907a.b(bArr, bArr2);
    }
}
