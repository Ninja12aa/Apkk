package V6;

import com.google.crypto.tink.shaded.protobuf.A;
import com.google.crypto.tink.shaded.protobuf.AbstractC2416i;
import com.google.crypto.tink.shaded.protobuf.C2424q;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import p134i7.t;
import p134i7.z;

/* JADX INFO: compiled from: LegacyKeysetSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    private k() {
    }

    public static com.google.crypto.tink.a a(c cVar, p039c7.c cVar2, byte[] bArr) throws GeneralSecurityException, IOException {
        InputStream inputStream = cVar.f8538a;
        try {
            t tVarM = t.M(inputStream, C2424q.a());
            inputStream.close();
            if (tVarM.K().size() == 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            try {
                com.google.crypto.tink.proto.a aVarR = com.google.crypto.tink.proto.a.R(cVar2.b(tVarM.K().p(), bArr), C2424q.a());
                if (aVarR == null || aVarR.L() <= 0) {
                    throw new GeneralSecurityException("empty keyset");
                }
                return com.google.crypto.tink.a.d(aVarR);
            } catch (A unused) {
                throw new GeneralSecurityException("invalid keyset, corrupted key material");
            }
        } catch (Throwable th) {
            inputStream.close();
            throw th;
        }
    }

    public static void b(com.google.crypto.tink.a aVar, p039c7.e eVar, p039c7.c cVar, byte[] bArr) {
        com.google.crypto.tink.proto.a aVarF = aVar.f();
        byte[] bArrA = cVar.a(aVarF.n(), bArr);
        t.b bVarL = t.L();
        AbstractC2416i.h hVarD = AbstractC2416i.d(0, bArrA.length, bArrA);
        bVarL.r();
        t.H((t) bVarL.f21196b, hVarD);
        z zVarA = q.a(aVarF);
        bVarL.r();
        t.I((t) bVarL.f21196b, zVarA);
        if (!eVar.f16535a.putString(eVar.f16536b, p150j7.k.b(bVarL.b().n())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    public static void c(com.google.crypto.tink.a aVar, p039c7.e eVar, p pVar) {
        if (pVar == null) {
            throw new NullPointerException("SecretKeyAccess cannot be null");
        }
        if (!eVar.f16535a.putString(eVar.f16536b, p150j7.k.b(aVar.f().n())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
