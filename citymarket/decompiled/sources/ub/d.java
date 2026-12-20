package ub;

import hc.q;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.apache.xerces.impl.dv.i;

/* loaded from: classes3.dex */
public class d implements i {

    /* renamed from: k, reason: collision with root package name */
    private static final Object f34539k = new Object();

    /* renamed from: a, reason: collision with root package name */
    private boolean f34540a = true;

    /* renamed from: b, reason: collision with root package name */
    private boolean f34541b = true;

    /* renamed from: c, reason: collision with root package name */
    private boolean f34542c = true;

    /* renamed from: d, reason: collision with root package name */
    private boolean f34543d = true;

    /* renamed from: e, reason: collision with root package name */
    private b f34544e = null;

    /* renamed from: f, reason: collision with root package name */
    private ic.b f34545f = null;

    /* renamed from: g, reason: collision with root package name */
    private q f34546g = null;

    /* renamed from: h, reason: collision with root package name */
    private Locale f34547h = null;

    /* renamed from: i, reason: collision with root package name */
    private final HashMap f34548i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final HashMap f34549j = new HashMap();

    public Iterator a() {
        HashSet hashSet = null;
        for (String str : this.f34549j.keySet()) {
            if (!this.f34548i.containsKey(str)) {
                if (hashSet == null) {
                    hashSet = new HashSet();
                }
                hashSet.add(str);
            }
        }
        if (hashSet != null) {
            return hashSet.iterator();
        }
        return null;
    }

    @Override // org.apache.xerces.impl.dv.i
    public boolean b(String str) {
        b bVar = this.f34544e;
        if (bVar != null) {
            return bVar.b(g(str));
        }
        return false;
    }

    @Override // org.apache.xerces.impl.dv.i
    public void c(String str) {
        this.f34548i.put(str, f34539k);
    }

    @Override // org.apache.xerces.impl.dv.i
    public boolean d() {
        return this.f34543d;
    }

    @Override // org.apache.xerces.impl.dv.i
    public void e(String str) {
        this.f34549j.put(str, f34539k);
    }

    @Override // org.apache.xerces.impl.dv.i
    public boolean f(String str) {
        return this.f34548i.containsKey(str);
    }

    public String g(String str) {
        q qVar = this.f34546g;
        return qVar != null ? qVar.a(str) : str.intern();
    }

    public void h() {
        this.f34548i.clear();
        this.f34549j.clear();
    }

    public void i(b bVar) {
        this.f34544e = bVar;
    }

    public void j(boolean z10) {
        this.f34540a = z10;
    }

    public void k(boolean z10) {
        this.f34541b = z10;
    }

    public void l(Locale locale) {
        this.f34547h = locale;
    }

    public void m(ic.b bVar) {
        this.f34545f = bVar;
    }

    public void n(boolean z10) {
        this.f34542c = z10;
    }

    public void o(q qVar) {
        this.f34546g = qVar;
    }

    public void p(boolean z10) {
        this.f34543d = z10;
    }
}
