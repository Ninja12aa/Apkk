package C0;

import S0.AbstractC0251a;
import a7.C0363a;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import i4.InterfaceC0813c;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import v0.AbstractC1352O;
import y0.AbstractC1527v;
import y0.C1525t;

/* loaded from: classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f949a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f950b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f951c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f952d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f953e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f954f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f955g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f956h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f957i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f958j;

    /* renamed from: k, reason: collision with root package name */
    public Object f959k;
    public Object l;

    public m0() {
        this.f950b = new i4.t[4];
        this.f951c = new Matrix[4];
        this.f952d = new Matrix[4];
        this.f953e = new PointF();
        this.f954f = new Path();
        this.f955g = new Path();
        this.f956h = new i4.t();
        this.f957i = new float[2];
        this.f958j = new float[2];
        this.f959k = new Path();
        this.l = new Path();
        this.f949a = true;
        for (int i9 = 0; i9 < 4; i9++) {
            ((i4.t[]) this.f950b)[i9] = new i4.t();
            ((Matrix[]) this.f951c)[i9] = new Matrix();
            ((Matrix[]) this.f952d)[i9] = new Matrix();
        }
    }

    public AbstractC1352O a(int i9, ArrayList arrayList, S0.m0 m0Var) {
        if (!arrayList.isEmpty()) {
            this.f959k = m0Var;
            for (int i10 = i9; i10 < arrayList.size() + i9; i10++) {
                l0 l0Var = (l0) arrayList.get(i10 - i9);
                ArrayList arrayList2 = (ArrayList) this.f951c;
                if (i10 > 0) {
                    l0 l0Var2 = (l0) arrayList2.get(i10 - 1);
                    l0Var.f945d = l0Var2.f942a.f5891B.f6200b.o() + l0Var2.f945d;
                    l0Var.f946e = false;
                    l0Var.f944c.clear();
                } else {
                    l0Var.f945d = 0;
                    l0Var.f946e = false;
                    l0Var.f944c.clear();
                }
                int o8 = l0Var.f942a.f5891B.f6200b.o();
                for (int i11 = i10; i11 < arrayList2.size(); i11++) {
                    ((l0) arrayList2.get(i11)).f945d += o8;
                }
                arrayList2.add(i10, l0Var);
                ((HashMap) this.f953e).put(l0Var.f943b, l0Var);
                if (this.f949a) {
                    g(l0Var);
                    if (((IdentityHashMap) this.f952d).isEmpty()) {
                        ((HashSet) this.f956h).add(l0Var);
                    } else {
                        k0 k0Var = (k0) ((HashMap) this.f954f).get(l0Var);
                        if (k0Var != null) {
                            k0Var.f933a.c(k0Var.f934b);
                        }
                    }
                }
            }
        }
        return c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v6 */
    public void b(i4.k kVar, float f9, RectF rectF, C0363a c0363a, Path path) {
        Matrix[] matrixArr;
        Matrix[] matrixArr2;
        i4.t[] tVarArr;
        int i9;
        boolean z8;
        float[] fArr;
        float f10;
        boolean z9;
        int i10;
        m0 m0Var = this;
        path.rewind();
        Path path2 = (Path) m0Var.f954f;
        path2.rewind();
        Path path3 = (Path) m0Var.f955g;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i11 = 0;
        while (true) {
            matrixArr = (Matrix[]) m0Var.f952d;
            matrixArr2 = (Matrix[]) m0Var.f951c;
            tVarArr = (i4.t[]) m0Var.f950b;
            i9 = 4;
            z8 = 0;
            fArr = (float[]) m0Var.f957i;
            if (i11 >= 4) {
                break;
            }
            InterfaceC0813c interfaceC0813c = i11 != 1 ? i11 != 2 ? i11 != 3 ? kVar.f12523f : kVar.f12522e : kVar.f12525h : kVar.f12524g;
            B2.x xVar = i11 != 1 ? i11 != 2 ? i11 != 3 ? kVar.f12519b : kVar.f12518a : kVar.f12521d : kVar.f12520c;
            i4.t tVar = tVarArr[i11];
            xVar.getClass();
            xVar.k(tVar, f9, interfaceC0813c.a(rectF));
            int i12 = i11 + 1;
            float f11 = (i12 % 4) * 90;
            matrixArr2[i11].reset();
            PointF pointF = (PointF) m0Var.f953e;
            if (i11 == 1) {
                i10 = i11;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i11 == 2) {
                i10 = i11;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i11 != 3) {
                i10 = i11;
                pointF.set(rectF.right, rectF.top);
            } else {
                i10 = i11;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i10].setTranslate(pointF.x, pointF.y);
            matrixArr2[i10].preRotate(f11);
            i4.t tVar2 = tVarArr[i10];
            fArr[0] = tVar2.f12549b;
            fArr[1] = tVar2.f12550c;
            matrixArr2[i10].mapPoints(fArr);
            matrixArr[i10].reset();
            matrixArr[i10].setTranslate(fArr[0], fArr[1]);
            matrixArr[i10].preRotate(f11);
            i11 = i12;
        }
        int i13 = 0;
        while (i13 < i9) {
            i4.t tVar3 = tVarArr[i13];
            tVar3.getClass();
            fArr[z8] = 0.0f;
            fArr[1] = tVar3.f12548a;
            matrixArr2[i13].mapPoints(fArr);
            if (i13 == 0) {
                path.moveTo(fArr[z8], fArr[1]);
            } else {
                path.lineTo(fArr[z8], fArr[1]);
            }
            tVarArr[i13].b(matrixArr2[i13], path);
            if (c0363a != null) {
                i4.t tVar4 = tVarArr[i13];
                Matrix matrix = matrixArr2[i13];
                i4.g gVar = (i4.g) c0363a.f8461b;
                BitSet bitSet = gVar.f12496d;
                tVar4.getClass();
                f10 = 0.0f;
                bitSet.set(i13, z8);
                tVar4.a(tVar4.f12552e);
                gVar.f12494b[i13] = new i4.m(new ArrayList(tVar4.f12554g), new Matrix(matrix));
            } else {
                f10 = 0.0f;
            }
            int i14 = i13 + 1;
            int i15 = i14 % 4;
            i4.t tVar5 = tVarArr[i13];
            fArr[0] = tVar5.f12549b;
            fArr[1] = tVar5.f12550c;
            matrixArr2[i13].mapPoints(fArr);
            i4.t tVar6 = tVarArr[i15];
            tVar6.getClass();
            float[] fArr2 = (float[]) m0Var.f958j;
            fArr2[0] = f10;
            fArr2[1] = tVar6.f12548a;
            matrixArr2[i15].mapPoints(fArr2);
            Matrix[] matrixArr3 = matrixArr2;
            i4.t[] tVarArr2 = tVarArr;
            float max = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, f10);
            i4.t tVar7 = tVarArr2[i13];
            fArr[0] = tVar7.f12549b;
            fArr[1] = tVar7.f12550c;
            matrixArr3[i13].mapPoints(fArr);
            if (i13 == 1 || i13 == 3) {
                Math.abs(rectF.centerX() - fArr[0]);
            } else {
                Math.abs(rectF.centerY() - fArr[1]);
            }
            i4.t tVar8 = (i4.t) m0Var.f956h;
            tVar8.d(0.0f, 270.0f, 0.0f);
            (i13 != 1 ? i13 != 2 ? i13 != 3 ? kVar.f12527j : kVar.f12526i : kVar.l : kVar.f12528k).getClass();
            tVar8.c(max, 0.0f);
            Path path4 = (Path) m0Var.f959k;
            path4.reset();
            tVar8.b(matrixArr[i13], path4);
            if (m0Var.f949a && (m0Var.f(path4, i13) || m0Var.f(path4, i15))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = 0.0f;
                fArr[1] = tVar8.f12548a;
                matrixArr[i13].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                tVar8.b(matrixArr[i13], path2);
            } else {
                tVar8.b(matrixArr[i13], path);
            }
            if (c0363a != null) {
                Matrix matrix2 = matrixArr[i13];
                i4.g gVar2 = (i4.g) c0363a.f8461b;
                z9 = false;
                gVar2.f12496d.set(i13 + 4, false);
                tVar8.a(tVar8.f12552e);
                gVar2.f12495c[i13] = new i4.m(new ArrayList(tVar8.f12554g), new Matrix(matrix2));
            } else {
                z9 = false;
            }
            z8 = z9;
            i13 = i14;
            tVarArr = tVarArr2;
            matrixArr2 = matrixArr3;
            i9 = 4;
            m0Var = this;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    public AbstractC1352O c() {
        ArrayList arrayList = (ArrayList) this.f951c;
        if (arrayList.isEmpty()) {
            return AbstractC1352O.f16803a;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            l0 l0Var = (l0) arrayList.get(i10);
            l0Var.f945d = i9;
            i9 += l0Var.f942a.f5891B.f6200b.o();
        }
        return new s0(arrayList, (S0.m0) this.f959k);
    }

    public void d() {
        Iterator it = ((HashSet) this.f956h).iterator();
        while (it.hasNext()) {
            l0 l0Var = (l0) it.next();
            if (l0Var.f944c.isEmpty()) {
                k0 k0Var = (k0) ((HashMap) this.f954f).get(l0Var);
                if (k0Var != null) {
                    k0Var.f933a.c(k0Var.f934b);
                }
                it.remove();
            }
        }
    }

    public void e(l0 l0Var) {
        if (l0Var.f946e && l0Var.f944c.isEmpty()) {
            k0 k0Var = (k0) ((HashMap) this.f954f).remove(l0Var);
            k0Var.getClass();
            e0 e0Var = k0Var.f934b;
            AbstractC0251a abstractC0251a = k0Var.f933a;
            abstractC0251a.s(e0Var);
            j0 j0Var = k0Var.f935c;
            abstractC0251a.v(j0Var);
            abstractC0251a.u(j0Var);
            ((HashSet) this.f956h).remove(l0Var);
        }
    }

    public boolean f(Path path, int i9) {
        Path path2 = (Path) this.l;
        path2.reset();
        ((i4.t[]) this.f950b)[i9].b(((Matrix[]) this.f951c)[i9], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [C0.e0, S0.K] */
    public void g(l0 l0Var) {
        S0.F f9 = l0Var.f942a;
        ?? r12 = new S0.K() { // from class: C0.e0
            @Override // S0.K
            public final void a(AbstractC0251a abstractC0251a, AbstractC1352O abstractC1352O) {
                C1525t c1525t = ((V) m0.this.f955g).f773u;
                c1525t.d(2);
                c1525t.e(22);
            }
        };
        j0 j0Var = new j0(this, l0Var);
        ((HashMap) this.f954f).put(l0Var, new k0(f9, r12, j0Var));
        String str = AbstractC1527v.f17731a;
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(myLooper, null);
        f9.getClass();
        H0.f fVar = f9.f5963c;
        fVar.getClass();
        S0.O o8 = new S0.O();
        o8.f5916a = handler;
        o8.f5917b = j0Var;
        fVar.f2489c.add(o8);
        Looper myLooper2 = Looper.myLooper();
        if (myLooper2 == null) {
            myLooper2 = Looper.getMainLooper();
        }
        new Handler(myLooper2, null);
        H0.f fVar2 = f9.f5964d;
        fVar2.getClass();
        H0.e eVar = new H0.e();
        eVar.f2486a = j0Var;
        fVar2.f2489c.add(eVar);
        f9.m(r12, (A0.B) this.l, (D0.o) this.f950b);
    }

    public void h(S0.H h9) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.f952d;
        l0 l0Var = (l0) identityHashMap.remove(h9);
        l0Var.getClass();
        l0Var.f942a.q(h9);
        l0Var.f944c.remove(((S0.C) h9).f5879a);
        if (!identityHashMap.isEmpty()) {
            d();
        }
        e(l0Var);
    }

    public void i(int i9, int i10) {
        for (int i11 = i10 - 1; i11 >= i9; i11--) {
            ArrayList arrayList = (ArrayList) this.f951c;
            l0 l0Var = (l0) arrayList.remove(i11);
            ((HashMap) this.f953e).remove(l0Var.f943b);
            int i12 = -l0Var.f942a.f5891B.f6200b.o();
            for (int i13 = i11; i13 < arrayList.size(); i13++) {
                ((l0) arrayList.get(i13)).f945d += i12;
            }
            l0Var.f946e = true;
            if (this.f949a) {
                e(l0Var);
            }
        }
    }

    public m0(V v9, D0.f fVar, C1525t c1525t, D0.o oVar) {
        this.f950b = oVar;
        this.f955g = v9;
        this.f959k = new S0.m0();
        this.f952d = new IdentityHashMap();
        this.f953e = new HashMap();
        this.f951c = new ArrayList();
        this.f957i = fVar;
        this.f958j = c1525t;
        this.f954f = new HashMap();
        this.f956h = new HashSet();
    }
}
