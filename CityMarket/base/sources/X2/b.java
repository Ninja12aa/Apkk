package X2;

/* JADX INFO: compiled from: FilterByUrlPattern.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends C2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9332a;

    public b(String str) {
        p051d3.b.b(str, "Pattern must not be null!");
        this.f9332a = str;
    }

    @Override // C2.a, C2.d
    public final String c() {
        return "url LIKE ?";
    }

    @Override // C2.a, C2.d
    public final String[] f() {
        return new String[]{this.f9332a};
    }
}
