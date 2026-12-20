package l3;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final int f30473a;

    /* renamed from: b, reason: collision with root package name */
    private final Throwable f30474b;

    /* renamed from: c, reason: collision with root package name */
    private final String f30475c;

    private f(int i10, Throwable th, String str) {
        this.f30473a = i10;
        this.f30474b = th;
        this.f30475c = str;
    }

    public static f a(Throwable th) {
        return new f(2, th, null);
    }

    public static f e(int i10) {
        return new f(i10, null, null);
    }

    public static f f(int i10, String str) {
        return new f(i10, null, str);
    }

    public int b() {
        return this.f30473a;
    }

    public String c() {
        return this.f30475c;
    }

    public String d() {
        Throwable th = this.f30474b;
        return th != null ? (th.getMessage() == null || this.f30474b.getMessage().length() <= 0) ? this.f30474b.toString() : this.f30474b.getMessage() : "";
    }
}
