package Oe;

/* JADX INFO: compiled from: ServicesFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile b f5560d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5563c;

    private b(String str, String str2, String str3) {
        this.f5561a = str;
        this.f5562b = str2;
        this.f5563c = str3;
    }

    public static b a(String str, String str2, String str3) {
        if (f5560d == null) {
            synchronized (b.class) {
                try {
                    if (f5560d == null) {
                        f5560d = new b(str, str2, str3);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5560d;
    }
}
