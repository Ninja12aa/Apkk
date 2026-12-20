package W6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesGcmParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class q extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f9104d;

    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f9105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f9106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f9107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f9108d;

        private a() {
            this.f9105a = null;
            this.f9106b = null;
            this.f9107c = null;
            this.f9108d = b.f9111d;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final q a() {
            Integer num = this.f9105a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f9108d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f9106b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f9107c != null) {
                return new q(num.intValue(), this.f9106b.intValue(), this.f9107c.intValue(), this.f9108d, 0);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public final void b() {
            this.f9106b = 12;
        }

        public final void c(int i10) {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f9105a = Integer.valueOf(i10);
        }

        public final void d() {
            this.f9107c = 16;
        }
    }

    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f9109b = new b("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f9110c = new b("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f9111d = new b("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9112a;

        private b(String str) {
            this.f9112a = str;
        }

        public final String toString() {
            return this.f9112a;
        }
    }

    private q(int i10, int i11, int i12, b bVar) {
        this.f9101a = i10;
        this.f9102b = i11;
        this.f9103c = i12;
        this.f9104d = bVar;
    }

    public /* synthetic */ q(int i10, int i11, int i12, b bVar, int i13) {
        this(i10, i11, i12, bVar);
    }

    public static a b() {
        return new a(0);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f9104d != b.f9111d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return qVar.f9101a == this.f9101a && qVar.f9102b == this.f9102b && qVar.f9103c == this.f9103c && qVar.f9104d == this.f9104d;
    }

    public final int hashCode() {
        return Objects.hash(q.class, Integer.valueOf(this.f9101a), Integer.valueOf(this.f9102b), Integer.valueOf(this.f9103c), this.f9104d);
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.f9104d) + ", " + this.f9102b + "-byte IV, " + this.f9103c + "-byte tag, and " + this.f9101a + "-byte key)";
    }
}
