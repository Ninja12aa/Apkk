package I0;

import android.os.Bundle;
import androidx.lifecycle.C0410v;
import androidx.lifecycle.EnumC0403n;
import g5.C0764g;
import g5.H;
import j5.InterfaceC0872j;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import p7.C1073K;
import s.C1223d;
import s.C1225f;

/* loaded from: classes.dex */
public final class f implements InterfaceC0872j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3029a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3030b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3031c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3032d;

    public /* synthetic */ f() {
        this.f3029a = 0;
    }

    public void a(double d4, double d7) {
        boolean z8 = this.f3030b;
        double[] dArr = (double[]) this.f3031c;
        double d9 = 1.0d;
        if (!z8) {
            d9 = 1.0d / (((dArr[7] * d7) + (dArr[3] * d4)) + dArr[15]);
        }
        double d10 = ((dArr[4] * d7) + (dArr[0] * d4) + dArr[12]) * d9;
        double d11 = ((dArr[5] * d7) + (dArr[1] * d4) + dArr[13]) * d9;
        double[] dArr2 = (double[]) this.f3032d;
        if (d10 < dArr2[0]) {
            dArr2[0] = d10;
        } else if (d10 > dArr2[1]) {
            dArr2[1] = d10;
        }
        if (d11 < dArr2[2]) {
            dArr2[2] = d11;
        } else if (d11 > dArr2[3]) {
            dArr2[3] = d11;
        }
    }

    public void b() {
        O1.f fVar = (O1.f) this.f3031c;
        C0410v k2 = fVar.k();
        if (k2.f9115c != EnumC0403n.f9105b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        k2.a(new O1.b(fVar, 0));
        O1.e eVar = (O1.e) this.f3032d;
        eVar.getClass();
        if (eVar.f4977a) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        k2.a(new f.f(eVar, 2));
        eVar.f4977a = true;
        this.f3030b = true;
    }

    public void c(Bundle bundle) {
        if (!this.f3030b) {
            b();
        }
        C0410v k2 = ((O1.f) this.f3031c).k();
        if (k2.f9115c.compareTo(EnumC0403n.f9107d) >= 0) {
            throw new IllegalStateException(("performRestore cannot be called when owner is " + k2.f9115c).toString());
        }
        O1.e eVar = (O1.e) this.f3032d;
        if (!eVar.f4977a) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (eVar.f4978b) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        eVar.f4981e = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        eVar.f4978b = true;
    }

    public void d(Bundle bundle) {
        O1.e eVar = (O1.e) this.f3032d;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = (Bundle) eVar.f4981e;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C1225f c1225f = (C1225f) eVar.f4980d;
        c1225f.getClass();
        C1223d c1223d = new C1223d(c1225f);
        c1225f.f15841c.put(c1223d, Boolean.FALSE);
        while (c1223d.hasNext()) {
            Map.Entry entry = (Map.Entry) c1223d.next();
            bundle2.putBundle((String) entry.getKey(), ((O1.d) entry.getValue()).a());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }

    @Override // j5.InterfaceC0872j
    public boolean g(Object obj) {
        H h9 = (H) obj;
        if (!h9.f12151e && !this.f3030b) {
            return false;
        }
        if (((List) this.f3031c).contains(Long.valueOf(h9.f12147a))) {
            return false;
        }
        C0764g c0764g = h9.f12148b;
        C0764g c0764g2 = (C0764g) this.f3032d;
        return c0764g.x(c0764g2) || c0764g2.x(c0764g);
    }

    public String toString() {
        switch (this.f3029a) {
            case 3:
                StringBuilder sb = new StringBuilder("http");
                sb.append(this.f3030b ? "s" : StringUtils.EMPTY);
                sb.append("://");
                sb.append((String) this.f3031c);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ f(int i9, Object obj, Object obj2, boolean z8) {
        this.f3029a = i9;
        this.f3030b = z8;
        this.f3031c = obj;
        this.f3032d = obj2;
    }

    public f(O1.f fVar) {
        this.f3029a = 1;
        this.f3031c = fVar;
        O1.e eVar = new O1.e();
        eVar.f4980d = new C1225f();
        eVar.f4979c = true;
        this.f3032d = eVar;
    }

    public f(String str, String str2, boolean z8) {
        this.f3029a = 3;
        this.f3031c = str;
        this.f3032d = str2;
        this.f3030b = z8;
    }

    public f(A0.g gVar) {
        this.f3029a = 2;
        this.f3031c = gVar;
        this.f3032d = new C1073K();
    }
}
