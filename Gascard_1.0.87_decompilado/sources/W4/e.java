package W4;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f4957a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4958b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4959c;

    public e(String str, int i6, String str2) {
        this(str, str2, "io.flutter.embedding.android.", false);
    }

    public e(String str, String str2) {
        this(str, str2, "io.flutter.embedding.android.", true);
    }

    public e(String str, String str2, String str3, boolean z3) {
        this.f4957a = str;
        this.f4958b = str3.concat(str2);
        this.f4959c = z3;
    }
}
