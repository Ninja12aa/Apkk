package com.genexus.android.core.activities;

import android.app.Activity;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final HashMap f6571a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final e4.b f6572b;

    public a(Activity activity) {
        this.f6572b = new e4.b(activity);
    }

    public void a(s4.j jVar) {
        this.f6571a.put(jVar, new e4.g(jVar));
        this.f6572b.b(jVar);
    }

    e4.b b() {
        return this.f6572b;
    }

    public com.genexus.android.core.controls.b1 c(s4.j jVar, String str) {
        com.genexus.android.core.controls.b1 a10;
        if (jVar == null) {
            return null;
        }
        e4.g gVar = (e4.g) this.f6571a.get(jVar);
        if (gVar != null && (a10 = gVar.a(str)) != null) {
            return a10;
        }
        com.genexus.android.core.controls.b1 g10 = this.f6572b.g(jVar, str);
        if (g10 != null) {
            return g10;
        }
        return null;
    }

    public void d() {
        Iterator it = this.f6571a.values().iterator();
        while (it.hasNext()) {
            ((e4.g) it.next()).c();
        }
        this.f6571a.clear();
        this.f6572b.d();
    }

    public void e(s4.j jVar) {
        e4.g gVar = (e4.g) this.f6571a.get(jVar);
        if (gVar != null) {
            gVar.c();
            this.f6571a.remove(jVar);
        }
        this.f6572b.j(jVar);
    }
}
