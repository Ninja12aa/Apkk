package com.google.firebase.platforminfo;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    private final String f11149a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11150b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2) {
        if (str != null) {
            this.f11149a = str;
            if (str2 != null) {
                this.f11150b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // com.google.firebase.platforminfo.d
    public String b() {
        return this.f11149a;
    }

    @Override // com.google.firebase.platforminfo.d
    public String c() {
        return this.f11150b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f11149a.equals(dVar.b()) && this.f11150b.equals(dVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f11149a.hashCode() ^ 1000003) * 1000003) ^ this.f11150b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f11149a + ", version=" + this.f11150b + "}";
    }
}
