package C2;

/* loaded from: classes.dex */
public class v {

    /* renamed from: d, reason: collision with root package name */
    public static final v f859d = new v(true, null, null);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f860a;

    /* renamed from: b, reason: collision with root package name */
    public final String f861b;

    /* renamed from: c, reason: collision with root package name */
    public final Exception f862c;

    public v(boolean z2, String str, Exception exc) {
        this.f860a = z2;
        this.f861b = str;
        this.f862c = exc;
    }

    public static v b(String str) {
        return new v(false, str, null);
    }

    public static v c(String str, Exception exc) {
        return new v(false, str, exc);
    }

    public String a() {
        return this.f861b;
    }
}
