package O7;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5518c;

    /* JADX INFO: compiled from: AutoValue_InstallationTokenResult.java */
    public static final class b extends h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5519a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f5520b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte f5521c;

        public b() {
        }

        public b(h hVar) {
            this.f5519a = hVar.a();
            this.f5520b = hVar.c();
            this.f5521c = (byte) 3;
        }
    }

    private a(String str, long j10, long j11) {
        this.f5516a = str;
        this.f5517b = j10;
        this.f5518c = j11;
    }

    @Override // O7.h
    @NonNull
    public final String a() {
        return this.f5516a;
    }

    @Override // O7.h
    @NonNull
    public final long b() {
        return this.f5518c;
    }

    @Override // O7.h
    @NonNull
    public final long c() {
        return this.f5517b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f5516a.equals(hVar.a()) && this.f5517b == hVar.c() && this.f5518c == hVar.b();
    }

    public final int hashCode() {
        int iHashCode = (this.f5516a.hashCode() ^ 1000003) * 1000003;
        long j10 = this.f5517b;
        long j11 = this.f5518c;
        return ((iHashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallationTokenResult{token=");
        sb2.append(this.f5516a);
        sb2.append(", tokenExpirationTimestamp=");
        sb2.append(this.f5517b);
        sb2.append(", tokenCreationTimestamp=");
        return android.support.v4.media.session.c.l(sb2, this.f5518c, "}");
    }
}
