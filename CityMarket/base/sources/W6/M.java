package W6;

import java.util.Objects;

/* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class M extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9021a;

    /* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9022b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f9023c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f9024d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9025a;

        private a(String str) {
            this.f9025a = str;
        }

        public final String toString() {
            return this.f9025a;
        }
    }

    private M(a aVar) {
        this.f9021a = aVar;
    }

    public static M b(a aVar) {
        return new M(aVar);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f9021a != a.f9024d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof M) && ((M) obj).f9021a == this.f9021a;
    }

    public final int hashCode() {
        return Objects.hash(M.class, this.f9021a);
    }

    public final String toString() {
        return android.support.v4.media.session.c.k("XChaCha20Poly1305 Parameters (variant: ", String.valueOf(this.f9021a), ")");
    }
}
