package p071e7;

import B.l;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: HmacParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f26791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f26792d;

    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f26793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f26794b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f26795c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public c f26796d;

        private a() {
            this.f26793a = null;
            this.f26794b = null;
            this.f26795c = null;
            this.f26796d = c.f26806e;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final h a() {
            Integer num = this.f26793a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f26794b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f26795c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f26796d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f26793a));
            }
            Integer num2 = this.f26794b;
            int iIntValue = num2.intValue();
            b bVar = this.f26795c;
            if (iIntValue < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
            }
            if (bVar == b.f26797b) {
                if (iIntValue > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
                }
            } else if (bVar == b.f26798c) {
                if (iIntValue > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
                }
            } else if (bVar == b.f26799d) {
                if (iIntValue > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
                }
            } else if (bVar == b.f26800e) {
                if (iIntValue > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
                }
            } else {
                if (bVar != b.f26801f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (iIntValue > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
                }
            }
            return new h(this.f26793a.intValue(), this.f26794b.intValue(), this.f26796d, this.f26795c, 0);
        }
    }

    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f26797b = new b("SHA1");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f26798c = new b("SHA224");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f26799d = new b("SHA256");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f26800e = new b("SHA384");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f26801f = new b("SHA512");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26802a;

        private b(String str) {
            this.f26802a = str;
        }

        public final String toString() {
            return this.f26802a;
        }
    }

    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f26803b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f26804c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f26805d = new c("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final c f26806e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26807a;

        private c(String str) {
            this.f26807a = str;
        }

        public final String toString() {
            return this.f26807a;
        }
    }

    private h(int i10, int i11, c cVar, b bVar) {
        this.f26789a = i10;
        this.f26790b = i11;
        this.f26791c = cVar;
        this.f26792d = bVar;
    }

    public /* synthetic */ h(int i10, int i11, c cVar, b bVar, int i12) {
        this(i10, i11, cVar, bVar);
    }

    public static a b() {
        return new a(0);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f26791c != c.f26806e;
    }

    public final int c() {
        c cVar = c.f26806e;
        int i10 = this.f26790b;
        c cVar2 = this.f26791c;
        if (cVar2 == cVar) {
            return i10;
        }
        if (cVar2 != c.f26803b && cVar2 != c.f26804c && cVar2 != c.f26805d) {
            throw new IllegalStateException("Unknown variant");
        }
        return i10 + 5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return hVar.f26789a == this.f26789a && hVar.c() == c() && hVar.f26791c == this.f26791c && hVar.f26792d == this.f26792d;
    }

    public final int hashCode() {
        return Objects.hash(h.class, Integer.valueOf(this.f26789a), Integer.valueOf(this.f26790b), this.f26791c, this.f26792d);
    }

    public final String toString() {
        StringBuilder sbM = l.m("HMAC Parameters (variant: ", String.valueOf(this.f26791c), ", hashType: ", String.valueOf(this.f26792d), ", ");
        sbM.append(this.f26790b);
        sbM.append("-byte tags, and ");
        return p183l7.h.g(sbM, this.f26789a, "-byte key)");
    }
}
