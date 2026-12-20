package d3;

/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final a f26074a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26075b;

    public enum a {
        EXACT,
        AMBIGUOUS,
        NOT_FOUND
    }

    public m(a aVar, String str) {
        this.f26074a = aVar;
        this.f26075b = str;
    }

    public static m a(String str) {
        return new m(a.EXACT, str);
    }
}
