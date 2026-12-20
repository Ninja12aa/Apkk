package X6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p055d7.C2683e;
import p055d7.F;
import p055d7.J;

/* JADX INFO: compiled from: LegacyFullAead.java */
/* JADX INFO: loaded from: classes.dex */
public class q implements V6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V6.a f9577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9578b;

    private q(V6.a aVar, byte[] bArr) {
        this.f9577a = aVar;
        if (bArr.length != 0 && bArr.length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.f9578b = bArr;
    }

    public static q c(V6.a aVar, p166k7.a aVar2) {
        return new q(aVar, aVar2.c());
    }

    public static q d(p055d7.k kVar) {
        V6.p pVar = V6.p.f8546a;
        com.google.crypto.tink.c cVar = kVar.f26536a;
        p055d7.k.d(cVar, pVar);
        return new q((V6.a) C2683e.f26525d.a(V6.a.class, cVar.f21118a).c(cVar.f21119b), F.c(cVar.f21121d, kVar.f26536a.f21122e).c());
    }

    @Override // V6.a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f9578b;
        int length = bArr3.length;
        V6.a aVar = this.f9577a;
        return length == 0 ? aVar.a(bArr, bArr2) : p150j7.f.a(bArr3, aVar.a(bArr, bArr2));
    }

    @Override // V6.a
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f9578b;
        int length = bArr3.length;
        V6.a aVar = this.f9577a;
        if (length == 0) {
            return aVar.b(bArr, bArr2);
        }
        if (J.a(bArr3, bArr)) {
            return aVar.b(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }
}
