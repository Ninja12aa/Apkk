package com.google.firebase.platforminfo;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    private final String f11148a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11149b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(String str, String str2) {
        if (str != null) {
            this.f11148a = str;
            if (str2 != null) {
                this.f11149b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // com.google.firebase.platforminfo.d
    public String b() {
        return this.f11148a;
    }

    @Override // com.google.firebase.platforminfo.d
    public String c() {
        return this.f11149b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f11148a.equals(dVar.b()) && this.f11149b.equals(dVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f11148a.hashCode() ^ 1000003) * 1000003) ^ this.f11149b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f11148a + ", version=" + this.f11149b + "}";
    }
}
