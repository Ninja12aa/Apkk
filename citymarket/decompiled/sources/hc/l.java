package hc;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class l implements kc.b {

    /* renamed from: a, reason: collision with root package name */
    protected ArrayList f28778a;

    /* renamed from: b, reason: collision with root package name */
    protected HashMap f28779b;

    /* renamed from: c, reason: collision with root package name */
    protected ArrayList f28780c;

    /* renamed from: d, reason: collision with root package name */
    protected HashMap f28781d;

    /* renamed from: e, reason: collision with root package name */
    protected kc.b f28782e;

    public l() {
        this(null);
    }

    @Override // kc.b, kc.m
    public Object a(String str) {
        Object obj = this.f28779b.get(str);
        if (obj == null) {
            m(str);
        }
        return obj;
    }

    public void b(String str, Object obj) {
        m(str);
        this.f28779b.put(str, obj);
    }

    @Override // kc.b, kc.m
    public boolean e(String str) {
        Boolean bool = (Boolean) this.f28781d.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        l(str);
        return false;
    }

    public void f(String str, boolean z10) {
        l(str);
        this.f28781d.put(str, z10 ? Boolean.TRUE : Boolean.FALSE);
    }

    public void g(String[] strArr) {
        int length = strArr != null ? strArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            if (!this.f28778a.contains(str)) {
                this.f28778a.add(str);
            }
        }
    }

    public void k(String[] strArr) {
        int length = strArr != null ? strArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            if (!this.f28780c.contains(str)) {
                this.f28780c.add(str);
            }
        }
    }

    protected void l(String str) {
        if (this.f28780c.contains(str)) {
            return;
        }
        kc.b bVar = this.f28782e;
        if (bVar == null) {
            throw new kc.c((short) 0, str);
        }
        bVar.e(str);
    }

    protected void m(String str) {
        if (this.f28778a.contains(str)) {
            return;
        }
        kc.b bVar = this.f28782e;
        if (bVar == null) {
            throw new kc.c((short) 0, str);
        }
        bVar.a(str);
    }

    public l(kc.b bVar) {
        this.f28780c = new ArrayList();
        this.f28778a = new ArrayList();
        this.f28781d = new HashMap();
        this.f28779b = new HashMap();
        this.f28782e = bVar;
    }
}
