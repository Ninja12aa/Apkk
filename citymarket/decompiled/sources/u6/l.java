package u6;

import java.io.InputStream;

/* loaded from: classes.dex */
public class l implements l6.k {
    @Override // l6.k
    public InputStream a(String str) {
        String lowerCase = "Images.txt".replace(".", "_").toLowerCase();
        int p10 = b2.a.f5233a.p(lowerCase, "raw");
        return p10 != 0 ? b2.a.f5233a.o(p10) : b2.a.f5233a.r(lowerCase, "raw");
    }
}
