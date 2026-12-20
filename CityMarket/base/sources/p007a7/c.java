package p007a7;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: compiled from: AesSivParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f10589b;

    /* JADX INFO: compiled from: AesSivParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f10590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f10591b;

        private a() {
            this.f10590a = null;
            this.f10591b = b.f10594d;
        }

        public /* synthetic */ a(int i10) {
            this();
        }

        public final c a() throws GeneralSecurityException {
            Integer num = this.f10590a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f10591b != null) {
                return new c(num.intValue(), this.f10591b, 0);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        public final void b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 32 && i10 != 48 && i10 != 64) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(i10)));
            }
            this.f10590a = Integer.valueOf(i10);
        }
    }

    /* JADX INFO: compiled from: AesSivParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f10592b = new b("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f10593c = new b("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f10594d = new b("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f10595a;

        private b(String str) {
            this.f10595a = str;
        }

        public final String toString() {
            return this.f10595a;
        }
    }

    private c(int i10, b bVar) {
        this.f10588a = i10;
        this.f10589b = bVar;
    }

    public /* synthetic */ c(int i10, b bVar, int i11) {
        this(i10, bVar);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f10589b != b.f10594d;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f10588a == this.f10588a && cVar.f10589b == this.f10589b;
    }

    public final int hashCode() {
        return Objects.hash(c.class, Integer.valueOf(this.f10588a), this.f10589b);
    }

    public final String toString() {
        return "AesSiv Parameters (variant: " + String.valueOf(this.f10589b) + ", " + this.f10588a + "-byte key)";
    }
}
