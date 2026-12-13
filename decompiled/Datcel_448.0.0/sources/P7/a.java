package P7;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f5348a;

    /* renamed from: b, reason: collision with root package name */
    public static final Charset f5349b;

    static {
        Charset forName = Charset.forName("UTF-8");
        kotlin.jvm.internal.k.e(forName, "forName(...)");
        f5348a = forName;
        kotlin.jvm.internal.k.e(Charset.forName("UTF-16"), "forName(...)");
        kotlin.jvm.internal.k.e(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.k.e(Charset.forName("UTF-16LE"), "forName(...)");
        Charset forName2 = Charset.forName("US-ASCII");
        kotlin.jvm.internal.k.e(forName2, "forName(...)");
        f5349b = forName2;
        kotlin.jvm.internal.k.e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
