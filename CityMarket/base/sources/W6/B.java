package W6;

import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyKmsAeadParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class B extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8959b;

    /* JADX INFO: compiled from: LegacyKmsAeadParameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f8960b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f8961c = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8962a;

        private a(String str) {
            this.f8962a = str;
        }

        public final String toString() {
            return this.f8962a;
        }
    }

    private B(String str, a aVar) {
        this.f8958a = str;
        this.f8959b = aVar;
    }

    public static B b(String str, a aVar) {
        return new B(str, aVar);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f8959b != a.f8961c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return b10.f8958a.equals(this.f8958a) && b10.f8959b.equals(this.f8959b);
    }

    public final int hashCode() {
        return Objects.hash(B.class, this.f8958a, this.f8959b);
    }

    public final String toString() {
        return C1443e.o(new StringBuilder("LegacyKmsAead Parameters (keyUri: "), this.f8958a, ", variant: ", String.valueOf(this.f8959b), ")");
    }
}
