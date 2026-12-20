package X4;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: compiled from: AutoValue_TransportContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f9391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Priority f9392c;

    /* JADX INFO: compiled from: AutoValue_TransportContext.java */
    public static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f9393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f9394b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Priority f9395c;

        public final d a() {
            String strConcat = this.f9393a == null ? " backendName" : "";
            if (this.f9395c == null) {
                strConcat = strConcat.concat(" priority");
            }
            if (strConcat.isEmpty()) {
                return new d(this.f9393a, this.f9394b, this.f9395c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        public final b b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f9393a = str;
            return this;
        }

        public final b c(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f9395c = priority;
            return this;
        }
    }

    private d(String str, byte[] bArr, Priority priority) {
        this.f9390a = str;
        this.f9391b = bArr;
        this.f9392c = priority;
    }

    @Override // X4.n
    public final String b() {
        return this.f9390a;
    }

    @Override // X4.n
    public final byte[] c() {
        return this.f9391b;
    }

    @Override // X4.n
    public final Priority d() {
        return this.f9392c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f9390a.equals(nVar.b())) {
            if (Arrays.equals(this.f9391b, nVar instanceof d ? ((d) nVar).f9391b : nVar.c()) && this.f9392c.equals(nVar.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f9390a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f9391b)) * 1000003) ^ this.f9392c.hashCode();
    }
}
