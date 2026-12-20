package W6;

import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: compiled from: XAesGcmParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class J extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9009b;

    /* JADX INFO: compiled from: XAesGcmParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9010b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f9011c = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9012a;

        private a(String str) {
            this.f9012a = str;
        }

        public final String toString() {
            return this.f9012a;
        }
    }

    private J(a aVar, int i10) {
        this.f9008a = aVar;
        this.f9009b = i10;
    }

    public static J b(a aVar, int i10) {
        if (i10 < 8 || i10 > 12) {
            throw new GeneralSecurityException("Salt size must be between 8 and 12 bytes");
        }
        return new J(aVar, i10);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f9008a != a.f9011c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return j10.f9008a == this.f9008a && j10.f9009b == this.f9009b;
    }

    public final int hashCode() {
        return Objects.hash(J.class, this.f9008a, Integer.valueOf(this.f9009b));
    }

    public final String toString() {
        return "X-AES-GCM Parameters (variant: " + String.valueOf(this.f9008a) + "salt_size_bytes: " + this.f9009b + ")";
    }
}
