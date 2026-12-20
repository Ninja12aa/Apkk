package W6;

import java.util.Objects;

/* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class w extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9139a;

    /* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f9140b = new a("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f9141c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final a f9142d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9143a;

        private a(String str) {
            this.f9143a = str;
        }

        public final String toString() {
            return this.f9143a;
        }
    }

    private w(a aVar) {
        this.f9139a = aVar;
    }

    public static w b(a aVar) {
        return new w(aVar);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f9139a != a.f9142d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w) && ((w) obj).f9139a == this.f9139a;
    }

    public final int hashCode() {
        return Objects.hash(w.class, this.f9139a);
    }

    public final String toString() {
        return android.support.v4.media.session.c.k("ChaCha20Poly1305 Parameters (variant: ", String.valueOf(this.f9139a), ")");
    }
}
