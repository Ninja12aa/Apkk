package va;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f35091a = new o();

    private o() {
    }

    public static final String a(String str, String str2) {
        return c(str, str2, null, 4, null);
    }

    public static final String b(String str, String str2, Charset charset) {
        aa.k.f(str, "username");
        aa.k.f(str2, "password");
        aa.k.f(charset, "charset");
        return "Basic " + kb.i.f30244e.c(str + ':' + str2, charset).a();
    }

    public static /* synthetic */ String c(String str, String str2, Charset charset, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            charset = StandardCharsets.ISO_8859_1;
            aa.k.e(charset, "ISO_8859_1");
        }
        return b(str, str2, charset);
    }
}
