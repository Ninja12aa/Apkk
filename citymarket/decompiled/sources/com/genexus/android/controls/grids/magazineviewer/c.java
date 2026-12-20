package com.genexus.android.controls.grids.magazineviewer;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import n5.t;
import p3.j;
import u3.g0;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList f6401a;

    /* renamed from: b, reason: collision with root package name */
    private int f6402b;

    /* renamed from: c, reason: collision with root package name */
    private a f6403c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f6404d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6405e;

    /* renamed from: f, reason: collision with root package name */
    private String f6406f;

    /* renamed from: g, reason: collision with root package name */
    private int f6407g;

    /* renamed from: h, reason: collision with root package name */
    private int f6408h = -1;

    /* renamed from: i, reason: collision with root package name */
    private Integer f6409i = null;

    /* renamed from: j, reason: collision with root package name */
    private Integer f6410j = null;

    /* renamed from: k, reason: collision with root package name */
    private Integer f6411k = null;

    enum a {
        Specific,
        Random
    }

    private int g(int i10, int i11) {
        return new Random().nextInt((i11 - i10) + 1) + i10;
    }

    public Integer a() {
        return this.f6409i;
    }

    public int b() {
        if (!this.f6404d || this.f6405e) {
            return 0;
        }
        return g0.f34458c.f(26);
    }

    public Integer c() {
        return this.f6411k;
    }

    public Integer d() {
        return this.f6410j;
    }

    public int e() {
        int i10;
        int i11 = this.f6402b;
        if (i11 > 0) {
            return i11;
        }
        ArrayList arrayList = this.f6401a;
        if (arrayList != null) {
            this.f6402b = 0;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f6402b += ((Integer) it.next()).intValue();
            }
            if (this.f6402b == 0) {
                i10 = 1;
            }
            return this.f6402b;
        }
        i10 = this.f6407g;
        this.f6402b = i10;
        return this.f6402b;
    }

    public ArrayList f() {
        if (this.f6403c == a.Specific) {
            return this.f6401a;
        }
        int e10 = e();
        this.f6401a = new ArrayList();
        int i10 = 0;
        while (i10 < e10) {
            int g10 = g(1, e10 - i10);
            this.f6401a.add(Integer.valueOf(g10));
            i10 += g10;
        }
        return this.f6401a;
    }

    public int h() {
        return this.f6408h;
    }

    public boolean i() {
        return this.f6404d;
    }

    public boolean j() {
        return this.f6405e;
    }

    public void k(Integer num) {
        this.f6409i = num;
        this.f6405e = num != null && Color.alpha(num.intValue()) < 255;
    }

    public void l(Integer num) {
        this.f6411k = num;
    }

    public void m(j jVar) {
        k(t.t(jVar.k("SDPageControllerBackgroundColor")));
        l(t.t(jVar.k("SDPageIndicatorSelectedColor")));
        n(t.t(jVar.k("SDPageIndicatorUnselectedColor")));
    }

    public void n(Integer num) {
        this.f6410j = num;
    }

    public void o(String str) {
        this.f6406f = str;
    }

    public void p(int i10) {
        this.f6407g = i10;
    }

    public void q(ArrayList arrayList) {
        this.f6401a = arrayList;
    }

    public void r(a aVar) {
        this.f6403c = aVar;
    }

    public void s(int i10) {
        this.f6408h = i10;
    }

    public void t(boolean z10) {
        this.f6404d = z10;
    }
}
