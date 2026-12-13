package v0;

import android.net.Uri;
import java.util.List;
import org.apache.tika.utils.StringUtils;
import x4.AbstractC1451L;

/* renamed from: v0.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1374q {

    /* renamed from: a, reason: collision with root package name */
    public String f16985a;

    /* renamed from: b, reason: collision with root package name */
    public Uri f16986b;

    /* renamed from: c, reason: collision with root package name */
    public String f16987c;

    /* renamed from: d, reason: collision with root package name */
    public a1.u f16988d;

    /* renamed from: e, reason: collision with root package name */
    public X f16989e;

    /* renamed from: f, reason: collision with root package name */
    public List f16990f;

    /* renamed from: g, reason: collision with root package name */
    public AbstractC1451L f16991g;

    /* renamed from: h, reason: collision with root package name */
    public String f16992h;

    /* renamed from: i, reason: collision with root package name */
    public long f16993i;

    /* renamed from: j, reason: collision with root package name */
    public C1338A f16994j;

    /* renamed from: k, reason: collision with root package name */
    public G0.t f16995k;
    public C1379v l;

    public final C1381x a() {
        C1378u c1378u;
        this.f16989e.getClass();
        Uri uri = this.f16986b;
        if (uri != null) {
            String str = this.f16987c;
            this.f16989e.getClass();
            c1378u = new C1378u(uri, str, null, this.f16990f, this.f16991g, this.f16992h, this.f16993i);
        } else {
            c1378u = null;
        }
        String str2 = this.f16985a;
        if (str2 == null) {
            str2 = StringUtils.EMPTY;
        }
        String str3 = str2;
        a1.u uVar = this.f16988d;
        uVar.getClass();
        C1376s c1376s = new C1376s(uVar);
        G0.t tVar = this.f16995k;
        tVar.getClass();
        C1377t c1377t = new C1377t(tVar);
        C1338A c1338a = this.f16994j;
        if (c1338a == null) {
            c1338a = C1338A.f16729B;
        }
        return new C1381x(str3, c1376s, c1378u, c1377t, c1338a, this.l);
    }
}
