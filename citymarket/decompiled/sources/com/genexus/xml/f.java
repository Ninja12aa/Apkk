package com.genexus.xml;

import java.util.Vector;

/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    Vector f7834a = new Vector();

    /* renamed from: b, reason: collision with root package name */
    int f7835b = 0;

    f() {
    }

    public void a(e eVar) {
        this.f7834a.addElement(eVar);
    }

    public void b() {
        this.f7834a.removeAllElements();
        this.f7835b = 0;
    }

    public void c() {
        int i10 = this.f7835b + 1;
        this.f7835b = i10;
        if (i10 >= this.f7834a.size()) {
            this.f7835b = 0;
            this.f7834a.removeAllElements();
        }
    }

    public e d(int i10) {
        return (e) this.f7834a.elementAt(this.f7835b + i10);
    }

    public int e() {
        return this.f7834a.size() - this.f7835b;
    }
}
