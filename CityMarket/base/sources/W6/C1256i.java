package W6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: W6.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1256i extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f9047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f9048f;

    /* JADX INFO: renamed from: W6.i$a */
    /* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f9049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f9050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f9051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Integer f9052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b f9053e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f9054f;

        private a() {
            this.f9049a = null;
            this.f9050b = null;
            this.f9051c = null;
            this.f9052d = null;
            this.f9053e = null;
            this.f9054f = c.f9063d;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final C1256i a() {
            if (this.f9049a == null) {
                throw new GeneralSecurityException("AES key size is not set");
            }
            if (this.f9050b == null) {
                throw new GeneralSecurityException("HMAC key size is not set");
            }
            if (this.f9051c == null) {
                throw new GeneralSecurityException("iv size is not set");
            }
            Integer num = this.f9052d;
            if (num == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f9053e == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f9054f == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            int iIntValue = num.intValue();
            b bVar = this.f9053e;
            if (bVar == b.f9055b) {
                if (iIntValue > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
                }
            } else if (bVar == b.f9056c) {
                if (iIntValue > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
                }
            } else if (bVar == b.f9057d) {
                if (iIntValue > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
                }
            } else if (bVar == b.f9058e) {
                if (iIntValue > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
                }
            } else {
                if (bVar != b.f9059f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                }
                if (iIntValue > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
                }
            }
            return new C1256i(this.f9049a.intValue(), this.f9050b.intValue(), this.f9051c.intValue(), this.f9052d.intValue(), this.f9054f, this.f9053e, 0);
        }

        public final void b(int i10) {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f9049a = Integer.valueOf(i10);
        }

        public final void c(int i10) {
            if (i10 < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i10)));
            }
            this.f9050b = Integer.valueOf(i10);
        }

        public final void d(int i10) {
            if (i10 < 12 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i10)));
            }
            this.f9051c = Integer.valueOf(i10);
        }

        public final void e(int i10) {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            this.f9052d = Integer.valueOf(i10);
        }
    }

    /* JADX INFO: renamed from: W6.i$b */
    /* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f9055b = new b("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f9056c = new b("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f9057d = new b("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f9058e = new b("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f9059f = new b("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9060a;

        private b(String str) {
            this.f9060a = str;
        }

        public final String toString() {
            return this.f9060a;
        }
    }

    /* JADX INFO: renamed from: W6.i$c */
    /* JADX INFO: compiled from: AesCtrHmacAeadParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f9061b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f9062c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f9063d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9064a;

        private c(String str) {
            this.f9064a = str;
        }

        public final String toString() {
            return this.f9064a;
        }
    }

    private C1256i(int i10, int i11, int i12, int i13, c cVar, b bVar) {
        this.f9043a = i10;
        this.f9044b = i11;
        this.f9045c = i12;
        this.f9046d = i13;
        this.f9047e = cVar;
        this.f9048f = bVar;
    }

    public /* synthetic */ C1256i(int i10, int i11, int i12, int i13, c cVar, b bVar, int i14) {
        this(i10, i11, i12, i13, cVar, bVar);
    }

    public static a b() {
        return new a(0);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f9047e != c.f9063d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1256i)) {
            return false;
        }
        C1256i c1256i = (C1256i) obj;
        return c1256i.f9043a == this.f9043a && c1256i.f9044b == this.f9044b && c1256i.f9045c == this.f9045c && c1256i.f9046d == this.f9046d && c1256i.f9047e == this.f9047e && c1256i.f9048f == this.f9048f;
    }

    public final int hashCode() {
        return Objects.hash(C1256i.class, Integer.valueOf(this.f9043a), Integer.valueOf(this.f9044b), Integer.valueOf(this.f9045c), Integer.valueOf(this.f9046d), this.f9047e, this.f9048f);
    }

    public final String toString() {
        StringBuilder sbM = B.l.m("AesCtrHmacAead Parameters (variant: ", String.valueOf(this.f9047e), ", hashType: ", String.valueOf(this.f9048f), ", ");
        sbM.append(this.f9045c);
        sbM.append("-byte IV, and ");
        sbM.append(this.f9046d);
        sbM.append("-byte tags, and ");
        sbM.append(this.f9043a);
        sbM.append("-byte AES key, and ");
        return p183l7.h.g(sbM, this.f9044b, "-byte HMAC key)");
    }
}
