package W6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmSivParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class t extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9125b;

    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f9126a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f9127b;

        private a() {
            this.f9126a = null;
            this.f9127b = b.f9130d;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final t a() {
            Integer num = this.f9126a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f9127b != null) {
                return new t(num.intValue(), this.f9127b, 0);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        public final void b(int i10) {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f9126a = Integer.valueOf(i10);
        }
    }

    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f9128b = new b("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f9129c = new b("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f9130d = new b("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9131a;

        private b(String str) {
            this.f9131a = str;
        }

        public final String toString() {
            return this.f9131a;
        }
    }

    private t(int i10, b bVar) {
        this.f9124a = i10;
        this.f9125b = bVar;
    }

    public /* synthetic */ t(int i10, b bVar, int i11) {
        this(i10, bVar);
    }

    public static a b() {
        return new a(0);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f9125b != b.f9130d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return tVar.f9124a == this.f9124a && tVar.f9125b == this.f9125b;
    }

    public final int hashCode() {
        return Objects.hash(t.class, Integer.valueOf(this.f9124a), this.f9125b);
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.f9125b) + ", " + this.f9124a + "-byte key)";
    }
}
