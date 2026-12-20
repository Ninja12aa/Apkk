package X6;

import W6.C1252e;
import W6.C1256i;
import com.google.crypto.tink.proto.HashType;
import java.security.GeneralSecurityException;
import p055d7.C2684f;
import p055d7.C2686h;
import p055d7.y;
import p055d7.z;

/* JADX INFO: compiled from: AesCtrHmacAeadProtoSerialization.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f9532a = z.a(new B.l(16), C1256i.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p055d7.w f9533b = new p055d7.w("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new E.z(16));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C2686h f9534c = new C2686h(C1252e.class, new Dc.a(19));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2684f f9535d = new C2684f("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new B.l(17));

    /* JADX INFO: renamed from: X6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AesCtrHmacAeadProtoSerialization.java */
    public static /* synthetic */ class C0129a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9536a;

        static {
            int[] iArr = new int[HashType.values().length];
            f9536a = iArr;
            try {
                iArr[HashType.SHA1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9536a[HashType.SHA224.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9536a[HashType.SHA256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9536a[HashType.SHA384.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9536a[HashType.SHA512.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private a() {
    }

    public static p134i7.w a(C1256i c1256i) {
        HashType hashType;
        i7.w.b bVarN = p134i7.w.N();
        int i10 = c1256i.f9046d;
        bVarN.r();
        p134i7.w.I((p134i7.w) bVarN.f21196b, i10);
        C1256i.b bVar = C1256i.b.f9055b;
        C1256i.b bVar2 = c1256i.f9048f;
        if (bVar2.equals(bVar)) {
            hashType = HashType.SHA1;
        } else if (bVar2.equals(C1256i.b.f9056c)) {
            hashType = HashType.SHA224;
        } else if (bVar2.equals(C1256i.b.f9057d)) {
            hashType = HashType.SHA256;
        } else if (bVar2.equals(C1256i.b.f9058e)) {
            hashType = HashType.SHA384;
        } else {
            if (!bVar2.equals(C1256i.b.f9059f)) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(bVar2)));
            }
            hashType = HashType.SHA512;
        }
        bVarN.r();
        p134i7.w.H((p134i7.w) bVarN.f21196b, hashType);
        return bVarN.b();
    }

    public static C1256i.b b(HashType hashType) throws GeneralSecurityException {
        int i10 = C0129a.f9536a[hashType.ordinal()];
        if (i10 == 1) {
            return C1256i.b.f9055b;
        }
        if (i10 == 2) {
            return C1256i.b.f9056c;
        }
        if (i10 == 3) {
            return C1256i.b.f9057d;
        }
        if (i10 == 4) {
            return C1256i.b.f9058e;
        }
        if (i10 == 5) {
            return C1256i.b.f9059f;
        }
        throw new GeneralSecurityException(Dc.a.k(hashType.getNumber(), "Unable to parse HashType: "));
    }

    public static com.google.crypto.tink.c.b c(C1256i.c cVar) {
        if (cVar.equals(C1256i.c.f9061b)) {
            return com.google.crypto.tink.c.b.f21130c;
        }
        if (cVar.equals(C1256i.c.f9062c)) {
            return com.google.crypto.tink.c.b.f21133f;
        }
        if (cVar.equals(C1256i.c.f9063d)) {
            return com.google.crypto.tink.c.b.f21132e;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(cVar)));
    }

    public static C1256i.c d(com.google.crypto.tink.c.b bVar) throws GeneralSecurityException {
        if (bVar == com.google.crypto.tink.c.b.f21130c) {
            return C1256i.c.f9061b;
        }
        if (bVar != com.google.crypto.tink.c.b.f21133f && bVar != com.google.crypto.tink.c.b.f21131d) {
            if (bVar == com.google.crypto.tink.c.b.f21132e) {
                return C1256i.c.f9063d;
            }
            throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(bVar)));
        }
        return C1256i.c.f9062c;
    }
}
