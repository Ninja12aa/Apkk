package q3;

import q3.f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class d extends f.c {

    /* renamed from: a, reason: collision with root package name */
    private final String f14401a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14402b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f14403c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, String str2, boolean z6) {
        if (str != null) {
            this.f14401a = str;
            if (str2 != null) {
                this.f14402b = str2;
                this.f14403c = z6;
                return;
            }
            throw new NullPointerException("Null osCodeName");
        }
        throw new NullPointerException("Null osRelease");
    }

    @Override // q3.f.c
    public boolean b() {
        return this.f14403c;
    }

    @Override // q3.f.c
    public String c() {
        return this.f14402b;
    }

    @Override // q3.f.c
    public String d() {
        return this.f14401a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.c) {
            f.c cVar = (f.c) obj;
            if (this.f14401a.equals(cVar.d()) && this.f14402b.equals(cVar.c()) && this.f14403c == cVar.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i6;
        int hashCode = (((this.f14401a.hashCode() ^ 1000003) * 1000003) ^ this.f14402b.hashCode()) * 1000003;
        if (this.f14403c) {
            i6 = 1231;
        } else {
            i6 = 1237;
        }
        return hashCode ^ i6;
    }

    public String toString() {
        return "OsData{osRelease=" + this.f14401a + ", osCodeName=" + this.f14402b + ", isRooted=" + this.f14403c + "}";
    }
}
