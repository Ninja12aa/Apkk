package q3;

import q3.f;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class d extends f.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f14404a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14405b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f14406c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, String str2, boolean z6) {
        if (str != null) {
            this.f14404a = str;
            if (str2 != null) {
                this.f14405b = str2;
                this.f14406c = z6;
                return;
            }
            throw new NullPointerException("Null osCodeName");
        }
        throw new NullPointerException("Null osRelease");
    }

    @Override // q3.f.c
    public boolean b() {
        return this.f14406c;
    }

    @Override // q3.f.c
    public String c() {
        return this.f14405b;
    }

    @Override // q3.f.c
    public String d() {
        return this.f14404a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.c) {
            f.c cVar = (f.c) obj;
            if (this.f14404a.equals(cVar.d()) && this.f14405b.equals(cVar.c()) && this.f14406c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((this.f14404a.hashCode() ^ 1000003) * 1000003) ^ this.f14405b.hashCode()) * 1000003;
        if (this.f14406c) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public String toString() {
        return "OsData{osRelease=" + this.f14404a + ", osCodeName=" + this.f14405b + ", isRooted=" + this.f14406c + "}";
    }
}
