package Z5;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final String f8200a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f8201b;

    static {
        String name = Charset.defaultCharset().name();
        f8200a = name;
        f8201b = "SJIS".equalsIgnoreCase(name) || "EUC_JP".equalsIgnoreCase(name);
    }
}
