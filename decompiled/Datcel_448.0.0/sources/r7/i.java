package r7;

import S0.C0272w;
import S0.C0273x;
import S0.I;
import X4.AbstractC0301a;
import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.apache.tika.utils.StringUtils;
import v0.C1338A;
import v0.C1376s;
import v0.C1377t;
import v0.C1378u;
import v0.C1379v;
import v0.C1381x;
import v0.X;
import x4.i0;

/* loaded from: classes.dex */
public final class i extends AbstractC0301a {

    /* renamed from: b, reason: collision with root package name */
    public final int f15783b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f15784c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15785d;

    public i(String str, int i9, HashMap hashMap, String str2) {
        super(str);
        this.f15783b = i9;
        this.f15784c = hashMap;
        this.f15785d = str2;
    }

    @Override // X4.AbstractC0301a
    public final C1381x b() {
        a1.u uVar = new a1.u();
        new X();
        List list = Collections.EMPTY_LIST;
        i0 i0Var = i0.f17552e;
        G0.t tVar = new G0.t();
        C1379v c1379v = C1379v.f17008a;
        Uri parse = Uri.parse(this.f7533a);
        int d4 = B.j.d(this.f15783b);
        String str = d4 != 1 ? d4 != 2 ? d4 != 3 ? null : "application/x-mpegURL" : "application/dash+xml" : "application/vnd.ms-sstr+xml";
        return new C1381x(StringUtils.EMPTY, new C1376s(uVar), parse != null ? new C1378u(parse, str != null ? str : null, null, list, i0Var, null, -9223372036854775807L) : null, new C1377t(tVar), C1338A.f16729B, c1379v);
    }

    @Override // X4.AbstractC0301a
    public final I c(Context context) {
        A0.n nVar = new A0.n(0);
        nVar.f67e = this.f15785d;
        nVar.f63a = true;
        HashMap hashMap = this.f15784c;
        if (!hashMap.isEmpty()) {
            nVar.c(hashMap);
        }
        A0.l lVar = new A0.l(context, nVar);
        C0273x c0273x = new C0273x(context);
        c0273x.f6192b = lVar;
        C0272w c0272w = c0273x.f6191a;
        if (lVar != ((A0.l) c0272w.f6189e)) {
            c0272w.f6189e = lVar;
            ((HashMap) c0272w.f6187c).clear();
            ((HashMap) c0272w.f6188d).clear();
        }
        return c0273x;
    }
}
