package u6;

import java.io.InputStream;

/* loaded from: classes.dex */
public class o implements l6.n {
    @Override // l6.n
    public InputStream a(String str) {
        return b2.a.f5233a.r(str.replace(".", "_").toLowerCase(), "raw");
    }
}
