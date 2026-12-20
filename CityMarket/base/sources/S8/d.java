package S8;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f7865a = null;

    private d() {
    }

    public static d a(String str, String str2, String str3, String str4) {
        d dVar = new d();
        byte[] bArrB = c.b(str4);
        e.b("RootKeyUtil", "initRootKey: sha256");
        dVar.f7865a = a.a(str, str2, str3, bArrB, 16, true);
        return dVar;
    }
}
