package a6;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
        return "Basic " + okio.f.f14174g.c(str + ':' + str2, charset).a();
    }
}
