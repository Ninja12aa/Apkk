package Y;

/* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9857d;

    /* JADX INFO: compiled from: AutoValue_GraphicDeviceInfo.java */
    public static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f9858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f9859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f9860c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f9861d;
    }

    private a(String str, String str2, String str3, String str4) {
        this.f9854a = str;
        this.f9855b = str2;
        this.f9856c = str3;
        this.f9857d = str4;
    }

    @Override // Y.d
    public final String a() {
        return this.f9857d;
    }

    @Override // Y.d
    public final String b() {
        return this.f9855b;
    }

    @Override // Y.d
    public final String c() {
        return this.f9856c;
    }

    @Override // Y.d
    public final String d() {
        return this.f9854a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9854a.equals(dVar.d()) && this.f9855b.equals(dVar.b()) && this.f9856c.equals(dVar.c()) && this.f9857d.equals(dVar.a());
    }

    public final int hashCode() {
        return ((((((this.f9854a.hashCode() ^ 1000003) * 1000003) ^ this.f9855b.hashCode()) * 1000003) ^ this.f9856c.hashCode()) * 1000003) ^ this.f9857d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicDeviceInfo{glVersion=");
        sb2.append(this.f9854a);
        sb2.append(", eglVersion=");
        sb2.append(this.f9855b);
        sb2.append(", glExtensions=");
        sb2.append(this.f9856c);
        sb2.append(", eglExtensions=");
        return p246p8.a.h(this.f9857d, "}", sb2);
    }
}
