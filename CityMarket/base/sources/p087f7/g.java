package p087f7;

import V6.l;
import V6.p;
import com.google.crypto.tink.c;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p055d7.C2683e;
import p055d7.F;
import p055d7.k;
import p150j7.f;

/* JADX INFO: compiled from: LegacyFullMac.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f27290d = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f27291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OutputPrefixType f27292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f27293c;

    private g(l lVar, OutputPrefixType outputPrefixType, byte[] bArr) {
        this.f27291a = lVar;
        this.f27292b = outputPrefixType;
        this.f27293c = bArr;
    }

    public static g c(k kVar) {
        p pVar = p.f8546a;
        c cVar = kVar.f26536a;
        k.d(cVar, pVar);
        l lVar = (l) C2683e.f26525d.a(l.class, cVar.f21118a).c(cVar.f21119b);
        c.b bVar = cVar.f21121d;
        return new g(lVar, F.e(bVar), F.c(bVar, kVar.f26536a.f21122e).c());
    }

    @Override // V6.l
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 10) {
            throw new GeneralSecurityException("tag too short");
        }
        OutputPrefixType outputPrefixType = OutputPrefixType.LEGACY;
        OutputPrefixType outputPrefixType2 = this.f27292b;
        if (outputPrefixType2.equals(outputPrefixType)) {
            bArr2 = f.a(bArr2, f27290d);
        }
        byte[] bArr3 = new byte[0];
        if (!outputPrefixType2.equals(OutputPrefixType.RAW)) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            bArr = Arrays.copyOfRange(bArr, 5, bArr.length);
            bArr3 = bArrCopyOf;
        }
        if (!Arrays.equals(this.f27293c, bArr3)) {
            throw new GeneralSecurityException("wrong prefix");
        }
        this.f27291a.a(bArr, bArr2);
    }

    @Override // V6.l
    public final byte[] b(byte[] bArr) throws GeneralSecurityException {
        if (this.f27292b.equals(OutputPrefixType.LEGACY)) {
            bArr = f.a(bArr, f27290d);
        }
        return f.a(this.f27293c, this.f27291a.b(bArr));
    }
}
