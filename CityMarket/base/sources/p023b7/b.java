package p023b7;

import V6.d;
import V6.p;
import com.google.crypto.tink.c;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p055d7.C2683e;
import p055d7.F;
import p055d7.J;
import p055d7.k;
import p150j7.f;

/* JADX INFO: compiled from: LegacyFullDeterministicAead.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f16290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OutputPrefixType f16291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f16292c;

    private b(d dVar, OutputPrefixType outputPrefixType, byte[] bArr) {
        this.f16290a = dVar;
        this.f16291b = outputPrefixType;
        this.f16292c = bArr;
    }

    public static b c(k kVar) {
        p pVar = p.f8546a;
        c cVar = kVar.f26536a;
        k.d(cVar, pVar);
        d dVar = (d) C2683e.f26525d.a(d.class, cVar.f21118a).c(cVar.f21119b);
        c.b bVar = cVar.f21121d;
        return new b(dVar, F.e(bVar), F.c(bVar, kVar.f26536a.f21122e).c());
    }

    @Override // V6.d
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        OutputPrefixType outputPrefixType = this.f16291b;
        OutputPrefixType outputPrefixType2 = OutputPrefixType.RAW;
        d dVar = this.f16290a;
        return outputPrefixType == outputPrefixType2 ? dVar.a(bArr, bArr2) : f.a(this.f16292c, dVar.a(bArr, bArr2));
    }

    @Override // V6.d
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        OutputPrefixType outputPrefixType = this.f16291b;
        OutputPrefixType outputPrefixType2 = OutputPrefixType.RAW;
        d dVar = this.f16290a;
        if (outputPrefixType == outputPrefixType2) {
            return dVar.b(bArr, bArr2);
        }
        if (J.a(this.f16292c, bArr)) {
            return dVar.b(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }
}
