package a6;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f312a = new m();

    private m() {
    }

    public static final String a(String str, String str2, Charset charset) {
        s5.h.f(str, "username");
        s5.h.f(str2, "password");
        s5.h.f(charset, "charset");
        return "Basic " + okio.f.f14177g.c(str + ':' + str2, charset).a();
    }
}
