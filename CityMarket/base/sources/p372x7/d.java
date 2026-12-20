package p372x7;

/* JADX INFO: compiled from: AutoValue_StaticSessionData_OsData.java */
/* JADX INFO: loaded from: classes.dex */
public final class d extends e.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37400c;

    public d(String str, String str2, boolean z10) {
        if (str == null) {
            throw new NullPointerException("Null osRelease");
        }
        this.f37398a = str;
        if (str2 == null) {
            throw new NullPointerException("Null osCodeName");
        }
        this.f37399b = str2;
        this.f37400c = z10;
    }

    @Override // x7.e.c
    public final boolean a() {
        return this.f37400c;
    }

    @Override // x7.e.c
    public final String b() {
        return this.f37399b;
    }

    @Override // x7.e.c
    public final String c() {
        return this.f37398a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e.c)) {
            return false;
        }
        e.c cVar = (e.c) obj;
        return this.f37398a.equals(cVar.c()) && this.f37399b.equals(cVar.b()) && this.f37400c == cVar.a();
    }

    public final int hashCode() {
        return ((((this.f37398a.hashCode() ^ 1000003) * 1000003) ^ this.f37399b.hashCode()) * 1000003) ^ (this.f37400c ? 1231 : 1237);
    }

    public final String toString() {
        return "OsData{osRelease=" + this.f37398a + ", osCodeName=" + this.f37399b + ", isRooted=" + this.f37400c + "}";
    }
}
