package d4;

/* loaded from: classes.dex */
public class n {

    /* renamed from: c, reason: collision with root package name */
    public static final n f26143c = new n(a.IMPLICIT, true);

    /* renamed from: d, reason: collision with root package name */
    public static final n f26144d = new n(a.AUTOMATIC_TIMED, true);

    /* renamed from: a, reason: collision with root package name */
    public final a f26145a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f26146b;

    public enum a {
        IMPLICIT,
        AUTOMATIC_TIMED,
        MANUAL,
        SEARCH,
        FILTER,
        RESET_SEARCH_OR_FILTER
    }

    public n(a aVar, boolean z10) {
        this.f26145a = aVar;
        this.f26146b = z10;
    }

    public boolean a() {
        a aVar = this.f26145a;
        return aVar == a.SEARCH || aVar == a.FILTER || aVar == a.RESET_SEARCH_OR_FILTER;
    }
}
