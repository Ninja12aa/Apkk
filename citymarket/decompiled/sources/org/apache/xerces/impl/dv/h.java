package org.apache.xerces.impl.dv;

import lc.s;
import lc.v;

/* loaded from: classes3.dex */
public class h implements v {

    /* renamed from: a, reason: collision with root package name */
    public String f32451a;

    /* renamed from: b, reason: collision with root package name */
    public Object f32452b;

    /* renamed from: c, reason: collision with root package name */
    public short f32453c;

    /* renamed from: d, reason: collision with root package name */
    public k[] f32454d;

    /* renamed from: e, reason: collision with root package name */
    public lc.d f32455e;

    private static short e(short s10) {
        if (s10 <= 20) {
            return s10;
        }
        if (s10 <= 29) {
            return (short) 2;
        }
        if (s10 <= 42) {
            return (short) 4;
        }
        return s10;
    }

    public static boolean i(h hVar, h hVar2) {
        short e10 = e(hVar.f32453c);
        short e11 = e(hVar2.f32453c);
        if (e10 != e11) {
            return (e10 == 1 && e11 == 2) || (e10 == 2 && e11 == 1);
        }
        if (e10 == 44 || e10 == 43) {
            lc.d dVar = hVar.f32455e;
            lc.d dVar2 = hVar2.f32455e;
            int length = dVar != null ? dVar.getLength() : 0;
            if (length != (dVar2 != null ? dVar2.getLength() : 0)) {
                return false;
            }
            for (int i10 = 0; i10 < length; i10++) {
                short e12 = e(dVar.d(i10));
                short e13 = e(dVar2.d(i10));
                if (e12 != e13 && ((e12 != 1 || e13 != 2) && (e12 != 2 || e13 != 1))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // lc.v
    public String a() {
        return this.f32451a;
    }

    @Override // lc.v
    public Object b() {
        return this.f32452b;
    }

    @Override // lc.v
    public lc.d c() {
        lc.d dVar = this.f32455e;
        return dVar == null ? bc.a.f5300c : dVar;
    }

    @Override // lc.v
    public short d() {
        return this.f32453c;
    }

    @Override // lc.v
    public s f() {
        return null;
    }

    public void g(v vVar) {
        lc.d c10;
        if (vVar == null) {
            j();
            return;
        }
        if (vVar instanceof h) {
            h hVar = (h) vVar;
            this.f32451a = hVar.f32451a;
            this.f32452b = hVar.f32452b;
            this.f32453c = hVar.f32453c;
            this.f32454d = hVar.f32454d;
            c10 = hVar.f32455e;
        } else {
            this.f32451a = vVar.a();
            this.f32452b = vVar.b();
            this.f32453c = vVar.d();
            vVar.f();
            vVar.h();
            this.f32454d = null;
            c10 = vVar.c();
        }
        this.f32455e = c10;
    }

    @Override // lc.v
    public s h() {
        return null;
    }

    public void j() {
        this.f32451a = null;
        this.f32452b = null;
        this.f32453c = (short) 45;
        this.f32454d = null;
        this.f32455e = null;
    }

    public String k() {
        Object obj = this.f32452b;
        return obj == null ? this.f32451a : obj.toString();
    }
}
