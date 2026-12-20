package m5;

import android.content.Context;
import com.genexus.android.core.controls.g1;
import com.genexus.android.core.controls.y0;
import d4.o;
import java.util.Iterator;
import k3.m;
import k3.w;
import n5.t;
import p3.j;
import r3.f;
import u3.g0;

/* loaded from: classes.dex */
public class a extends d implements y0, g1 {

    /* renamed from: j, reason: collision with root package name */
    private w f31075j;

    /* renamed from: k, reason: collision with root package name */
    private j f31076k;

    public a(Context context, w wVar) {
        super(context);
        setLayoutDefinition(wVar);
        this.f31075j = k(wVar);
    }

    private w k(w wVar) {
        if (wVar.getType().equalsIgnoreCase("Data")) {
            return wVar;
        }
        Iterator it = wVar.V0().iterator();
        w wVar2 = null;
        while (it.hasNext() && (wVar2 = k((w) it.next())) == null) {
        }
        return wVar2;
    }

    private void setLayoutDefinition(w wVar) {
        if (wVar != null) {
            setControlInfo(wVar.W0());
        }
    }

    @Override // com.genexus.android.core.controls.g1
    public void A(j jVar) {
        if (jVar == null) {
            return;
        }
        c options = getOptions();
        options.h(t.s(jVar.Y0(), options.c()));
        if (jVar.a1() != 0) {
            options.i(jVar.a1());
        }
        setBackgroundColor(t.s(jVar.V0(), -1));
    }

    @Override // com.genexus.android.core.controls.y0
    public void c(o oVar) {
        b bVar = new b();
        if (this.f31075j != null) {
            f f10 = oVar.f();
            for (int i10 = 0; i10 < f10.size(); i10++) {
                r3.b bVar2 = (r3.b) f10.get(i10);
                String Z0 = this.f31075j.Z0(i10);
                int lastIndexOf = Z0.lastIndexOf(46);
                if (lastIndexOf != -1) {
                    Z0 = Z0.substring(lastIndexOf + 1);
                }
                try {
                    bVar.add(Float.valueOf((String) bVar2.a(Z0)));
                } catch (NumberFormatException unused) {
                    g0.f34465j.c("Invalid Values for SparkLine");
                    bVar = null;
                }
            }
        }
        if (bVar != null) {
            setDataValues(bVar);
        }
    }

    @Override // com.genexus.android.core.controls.y0
    public void e(y0.a aVar) {
    }

    @Override // com.genexus.android.core.controls.g1
    public j getThemeClass() {
        return this.f31076k;
    }

    public void setControlInfo(m mVar) {
        c cVar = new c();
        cVar.g(mVar.k("@SDSparkLineLabelText"));
        cVar.j(mVar.R("@SDSparkLineShowCurrentValue"));
        cVar.f(t.s("@SDSparkLineCurrentValueColor", cVar.a()));
        setOptions(cVar);
    }

    @Override // com.genexus.android.core.controls.g1
    public void setThemeClass(j jVar) {
        this.f31076k = jVar;
        A(jVar);
    }
}
