package O5;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f3301a;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f3302b;

    static {
        Charset forName = Charset.forName("UTF-8");
        G5.i.e("forName(...)", forName);
        f3301a = forName;
        G5.i.e("forName(...)", Charset.forName("UTF-16"));
        G5.i.e("forName(...)", Charset.forName("UTF-16BE"));
        G5.i.e("forName(...)", Charset.forName("UTF-16LE"));
        Charset forName2 = Charset.forName("US-ASCII");
        G5.i.e("forName(...)", forName2);
        f3302b = forName2;
        G5.i.e("forName(...)", Charset.forName("ISO-8859-1"));
    }
}
