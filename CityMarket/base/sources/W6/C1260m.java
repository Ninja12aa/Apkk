package W6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: renamed from: W6.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AesEaxParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1260m extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f9079d;

    /* JADX INFO: renamed from: W6.m$a */
    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f9080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f9081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Integer f9082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public b f9083d;

        private a() {
            this.f9080a = null;
            this.f9081b = null;
            this.f9082c = null;
            this.f9083d = b.f9086d;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final C1260m a() throws GeneralSecurityException {
            Integer num = this.f9080a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f9081b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f9083d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f9082c != null) {
                return new C1260m(num.intValue(), this.f9081b.intValue(), this.f9082c.intValue(), this.f9083d, 0);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        public final void b(int i10) {
            if (i10 != 12 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f9081b = Integer.valueOf(i10);
        }

        public final void c(int i10) {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f9080a = Integer.valueOf(i10);
        }

        public final void d() {
            this.f9082c = 16;
        }
    }

    /* JADX INFO: renamed from: W6.m$b */
    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f9084b = new b("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f9085c = new b("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f9086d = new b("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9087a;

        private b(String str) {
            this.f9087a = str;
        }

        public final String toString() {
            return this.f9087a;
        }
    }

    private C1260m(int i10, int i11, int i12, b bVar) {
        this.f9076a = i10;
        this.f9077b = i11;
        this.f9078c = i12;
        this.f9079d = bVar;
    }

    public /* synthetic */ C1260m(int i10, int i11, int i12, b bVar, int i13) {
        this(i10, i11, i12, bVar);
    }

    public static a b() {
        return new a(0);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f9079d != b.f9086d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1260m)) {
            return false;
        }
        C1260m c1260m = (C1260m) obj;
        return c1260m.f9076a == this.f9076a && c1260m.f9077b == this.f9077b && c1260m.f9078c == this.f9078c && c1260m.f9079d == this.f9079d;
    }

    public final int hashCode() {
        return Objects.hash(C1260m.class, Integer.valueOf(this.f9076a), Integer.valueOf(this.f9077b), Integer.valueOf(this.f9078c), this.f9079d);
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.f9079d) + ", " + this.f9077b + "-byte IV, " + this.f9078c + "-byte tag, and " + this.f9076a + "-byte key)";
    }
}
