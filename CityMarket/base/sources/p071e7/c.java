package p071e7;

import androidx.datastore.preferences.protobuf.C1443e;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import p183l7.h;

/* JADX INFO: compiled from: AesCmacParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f26766c;

    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f26767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f26768b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f26769c;

        private a() {
            this.f26767a = null;
            this.f26768b = null;
            this.f26769c = b.f26773e;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final c a() {
            Integer num = this.f26767a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f26768b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f26769c != null) {
                return new c(num.intValue(), this.f26768b.intValue(), this.f26769c, 0);
            }
            throw new GeneralSecurityException("variant not set");
        }

        public final void b(int i10) {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i10 * 8)));
            }
            this.f26767a = Integer.valueOf(i10);
        }

        public final void c(int i10) {
            if (i10 < 10 || 16 < i10) {
                throw new GeneralSecurityException(Dc.a.k(i10, "Invalid tag size for AesCmacParameters: "));
            }
            this.f26768b = Integer.valueOf(i10);
        }
    }

    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f26770b = new b("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f26771c = new b("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f26772d = new b("LEGACY");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f26773e = new b("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f26774a;

        private b(String str) {
            this.f26774a = str;
        }

        public final String toString() {
            return this.f26774a;
        }
    }

    private c(int i10, int i11, b bVar) {
        this.f26764a = i10;
        this.f26765b = i11;
        this.f26766c = bVar;
    }

    public /* synthetic */ c(int i10, int i11, b bVar, int i12) {
        this(i10, i11, bVar);
    }

    public static a b() {
        return new a(0);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f26766c != b.f26773e;
    }

    public final int c() {
        b bVar = b.f26773e;
        int i10 = this.f26765b;
        b bVar2 = this.f26766c;
        if (bVar2 == bVar) {
            return i10;
        }
        if (bVar2 != b.f26770b && bVar2 != b.f26771c && bVar2 != b.f26772d) {
            throw new IllegalStateException("Unknown variant");
        }
        return i10 + 5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f26764a == this.f26764a && cVar.c() == c() && cVar.f26766c == this.f26766c;
    }

    public final int hashCode() {
        return Objects.hash(c.class, Integer.valueOf(this.f26764a), Integer.valueOf(this.f26765b), this.f26766c);
    }

    public final String toString() {
        StringBuilder sbQ = C1443e.q("AES-CMAC Parameters (variant: ", String.valueOf(this.f26766c), ", ");
        sbQ.append(this.f26765b);
        sbQ.append("-byte tags, and ");
        return h.g(sbQ, this.f26764a, "-byte key)");
    }
}
