package com.genexus.android.core.controls;

import android.content.Context;
import android.content.Intent;
import com.genexus.android.core.externalobjects.PropertiesTypeAPI;
import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import g3.q;
import java.util.List;

/* loaded from: classes.dex */
public abstract class u1 extends androidx.appcompat.widget.a0 implements d3.g, d3.d {

    /* renamed from: j, reason: collision with root package name */
    protected final d5.c f7028j;

    /* renamed from: k, reason: collision with root package name */
    protected final k3.w f7029k;

    /* renamed from: l, reason: collision with root package name */
    protected final p3.j f7030l;

    /* renamed from: m, reason: collision with root package name */
    protected g4.l f7031m;

    public u1(Context context, d5.c cVar, k3.w wVar) {
        super(context);
        this.f7029k = wVar;
        this.f7028j = cVar;
        this.f7030l = wVar.getThemeClass();
        g4.g.a(this, wVar);
    }

    @Override // d3.d
    public /* synthetic */ void B(String str, q.b bVar) {
        d3.c.c(this, str, bVar);
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        g4.l lVar = this.f7031m;
        if (lVar != null) {
            lVar.a(jVar);
        }
    }

    public k3.w getDefinition() {
        return this.f7029k;
    }

    public abstract /* synthetic */ c1 getEditControl();

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return getTag().toString();
    }

    public abstract /* synthetic */ String getGxValue();

    public abstract /* synthetic */ c1 getViewControl();

    protected int j(String str) {
        for (int i10 = 0; i10 < this.f7031m.getCount(); i10++) {
            if (str.equals(((g4.r) this.f7031m.getItem(i10)).f28146a)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return isEnabled();
    }

    @Override // d3.d
    public q.b r(String str) {
        if (PropertiesTypeAPI.PROPERTY_COUNT.equalsIgnoreCase(str)) {
            return q.b.E(this.f7031m.getCount());
        }
        return null;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        setTag(str);
    }

    public abstract /* synthetic */ void setGxValue(String str);

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // d3.d
    public q.b z(String str, List list) {
        int h10;
        String str2;
        if ("AddItem".equalsIgnoreCase(str) && list.size() >= 1 && list.size() <= 3) {
            String l10 = ((q.b) list.get(0)).l();
            if (l10 != null) {
                g4.r rVar = new g4.r(l10, list.size() == 1 ? l10 : ((q.b) list.get(1)).l());
                for (int i10 = 0; i10 < this.f7031m.getCount(); i10++) {
                    g4.r rVar2 = (g4.r) this.f7031m.getItem(i10);
                    if (l10.equals(rVar2.f28146a)) {
                        this.f7031m.remove(rVar2);
                        if (i10 < this.f7031m.getCount()) {
                            this.f7031m.insert(rVar, i10);
                        } else {
                            this.f7031m.add(rVar);
                        }
                        return null;
                    }
                }
                if (list.size() >= 3) {
                    int h11 = ((q.b) list.get(2)).h() - 1;
                    if (h11 < 0) {
                        this.f7031m.insert(rVar, 0);
                    }
                    if (h11 < this.f7031m.getCount()) {
                        this.f7031m.insert(rVar, h11);
                    }
                }
                this.f7031m.add(rVar);
            }
        } else if ("RemoveItem".equalsIgnoreCase(str) && list.size() == 1) {
            int h12 = ((q.b) list.get(0)).h() - 1;
            if (h12 >= 0 && h12 < this.f7031m.getCount()) {
                g4.l lVar = this.f7031m;
                lVar.remove((g4.r) lVar.getItem(h12));
            }
        } else if (PropertiesTypeAPI.METHOD_CLEAR.equalsIgnoreCase(str) && list.size() == 0) {
            this.f7031m.clear();
        } else if (PropertyTypeAPI.PROPERTY_VALUE.equalsIgnoreCase(str) && list.size() == 1) {
            int h13 = ((q.b) list.get(0)).h() - 1;
            if (h13 >= 0 && h13 < this.f7031m.getCount()) {
                str2 = ((g4.r) this.f7031m.getItem(h13)).f28146a;
                return q.b.G(str2);
            }
        } else if ("Text".equalsIgnoreCase(str) && list.size() == 1 && (h10 = ((q.b) list.get(0)).h() - 1) >= 0 && h10 < this.f7031m.getCount()) {
            str2 = ((g4.r) this.f7031m.getItem(h10)).f28147b;
            return q.b.G(str2);
        }
        return null;
    }
}
