package W6;

import androidx.datastore.preferences.protobuf.C1443e;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
/* JADX INFO: loaded from: classes.dex */
public final class E extends AbstractC1250c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f8970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f8972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC1250c f8973d;

    /* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c f8974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public b f8976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public AbstractC1250c f8977d;

        private a() {
        }

        public /* synthetic */ a(int i10) {
            this();
        }
    }

    /* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f8978b = new b("ASSUME_AES_GCM");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f8979c = new b("ASSUME_XCHACHA20POLY1305");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final b f8980d = new b("ASSUME_CHACHA20POLY1305");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final b f8981e = new b("ASSUME_AES_CTR_HMAC");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f8982f = new b("ASSUME_AES_EAX");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final b f8983g = new b("ASSUME_AES_GCM_SIV");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8984a;

        private b(String str) {
            this.f8984a = str;
        }

        public final String toString() {
            return this.f8984a;
        }
    }

    /* JADX INFO: compiled from: LegacyKmsEnvelopeAeadParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f8985b = new c("TINK");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f8986c = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8987a;

        private c(String str) {
            this.f8987a = str;
        }

        public final String toString() {
            return this.f8987a;
        }
    }

    private E(c cVar, String str, b bVar, AbstractC1250c abstractC1250c) {
        this.f8970a = cVar;
        this.f8971b = str;
        this.f8972c = bVar;
        this.f8973d = abstractC1250c;
    }

    public /* synthetic */ E(c cVar, String str, b bVar, AbstractC1250c abstractC1250c, int i10) {
        this(cVar, str, bVar, abstractC1250c);
    }

    @Override // V6.m
    public final boolean a() {
        return this.f8970a != c.f8986c;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E)) {
            return false;
        }
        E e10 = (E) obj;
        return e10.f8972c.equals(this.f8972c) && e10.f8973d.equals(this.f8973d) && e10.f8971b.equals(this.f8971b) && e10.f8970a.equals(this.f8970a);
    }

    public final int hashCode() {
        return Objects.hash(E.class, this.f8971b, this.f8972c, this.f8973d, this.f8970a);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f8972c);
        String strValueOf2 = String.valueOf(this.f8973d);
        String strValueOf3 = String.valueOf(this.f8970a);
        StringBuilder sb2 = new StringBuilder("LegacyKmsEnvelopeAead Parameters (kekUri: ");
        Dc.a.q(sb2, this.f8971b, ", dekParsingStrategy: ", strValueOf, ", dekParametersForNewKeys: ");
        return C1443e.o(sb2, strValueOf2, ", variant: ", strValueOf3, ")");
    }
}
