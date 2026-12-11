package a5;

import java.nio.charset.Charset;

/* renamed from: a5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0617a {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f5265a;

    static {
        Charset forName = Charset.forName("UTF-8");
        kotlin.jvm.internal.l.e(forName, "forName(...)");
        f5265a = forName;
        kotlin.jvm.internal.l.e(Charset.forName("UTF-16"), "forName(...)");
        kotlin.jvm.internal.l.e(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.l.e(Charset.forName("UTF-16LE"), "forName(...)");
        kotlin.jvm.internal.l.e(Charset.forName("US-ASCII"), "forName(...)");
        kotlin.jvm.internal.l.e(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
