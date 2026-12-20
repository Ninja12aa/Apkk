package L4;

/* JADX INFO: compiled from: DefaultIndenter.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends b.C0057b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f4541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4542c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f4543a;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        f4541b = property;
        f4542c = new a("  ", property);
    }

    public a() {
        this("  ", f4541b);
    }

    public a(String str, String str2) {
        str.getClass();
        this.f4543a = new char[str.length() * 16];
        int length = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            str.getChars(0, str.length(), this.f4543a, length);
            length += str.length();
        }
    }
}
