package z5;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import q5.s0;
import u3.g0;

/* loaded from: classes.dex */
public final class y implements u3.s {

    /* renamed from: a, reason: collision with root package name */
    private final Context f36901a;

    /* renamed from: b, reason: collision with root package name */
    private x3.l f36902b = new x3.l();

    /* renamed from: c, reason: collision with root package name */
    private Map f36903c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    private Map f36904d = new LinkedHashMap();

    /* renamed from: e, reason: collision with root package name */
    private String f36905e;

    public y(Context context) {
        this.f36901a = context;
    }

    @Override // u3.s
    public i4.s a() {
        i4.s sVar;
        String k10 = k();
        if (x3.v.d(k10) && (sVar = (i4.s) this.f36902b.get(k10)) != null) {
            return sVar;
        }
        u3.q qVar = g0.f34465j;
        aa.x xVar = aa.x.f550a;
        String format = String.format("Unknown value for MapsApi '%s'", Arrays.copyOf(new Object[]{k10}, 1));
        aa.k.e(format, "format(format, *args)");
        qVar.c(format);
        return null;
    }

    @Override // u3.s
    public r3.b b(Activity activity, String str, String str2, List list, String str3, Boolean bool) {
        i4.s a10 = a();
        return a10 != null ? a10.b(activity, str, str2, list, str3, bool) : r3.d.e();
    }

    @Override // u3.s
    public i4.r c() {
        i4.s a10 = a();
        if (a10 == null) {
            return null;
        }
        i4.r rVar = (i4.r) this.f36903c.get(a10);
        if (rVar != null) {
            return rVar;
        }
        i4.r c10 = a10.c();
        if (c10 == null) {
            return null;
        }
        this.f36903c.put(a10, c10);
        return c10;
    }

    @Override // u3.s
    public i4.u d(h4.b bVar, d4.o oVar) {
        i4.s a10 = a();
        if (a10 != null) {
            return a10.d(bVar, oVar);
        }
        return null;
    }

    @Override // u3.s
    public Class e() {
        i4.s a10 = a();
        if (a10 != null) {
            return a10.e();
        }
        return null;
    }

    @Override // u3.s
    public i4.m f(double d10, double d11) {
        i4.s a10 = a();
        if (a10 != null) {
            return a10.f(d10, d11);
        }
        return null;
    }

    @Override // u3.s
    public i4.l g() {
        i4.s a10 = a();
        if (a10 == null) {
            return null;
        }
        i4.l lVar = (i4.l) this.f36904d.get(a10);
        if (lVar != null) {
            return lVar;
        }
        i4.l g10 = a10.g();
        if (g10 == null) {
            return null;
        }
        this.f36904d.put(a10, g10);
        return g10;
    }

    @Override // u3.s
    public String h(String str, int i10, int i11, String str2, int i12, String str3) {
        i4.s a10 = a();
        if (a10 != null) {
            return a10.h(str, i10, i11, str2, i12, str3);
        }
        return null;
    }

    @Override // u3.s
    public void i(i4.s sVar) {
        aa.k.f(sVar, "provider");
        this.f36902b.put(sVar.getId(), sVar);
    }

    @Override // u3.s
    public View j(String str, String str2, int i10) {
        i4.s a10 = a();
        if (a10 != null) {
            return a10.i(this.f36901a, str, str2, i10);
        }
        return null;
    }

    @Override // u3.s
    public String k() {
        Resources resources;
        if (x3.v.d(this.f36905e)) {
            return this.f36905e;
        }
        Context context = this.f36901a;
        if (context == null || (resources = context.getResources()) == null) {
            return null;
        }
        return resources.getString(s0.f32966n);
    }
}
