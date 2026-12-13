package r7;

import C0.B0;
import C0.C0024q;
import C0.C0026t;
import C0.InterfaceC0028v;
import C0.L;
import S0.I;
import a7.C0363a;
import android.content.Context;
import io.flutter.view.TextureRegistry$SurfaceProducer;
import java.util.ArrayList;
import java.util.Iterator;
import s7.C1246d;
import v0.C1353P;
import v0.C1354Q;
import v0.C1361d;
import v0.C1372o;
import v0.C1381x;
import v0.V;
import v0.W;
import x4.AbstractC1451L;
import x4.i0;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public abstract class w implements z {

    /* renamed from: b, reason: collision with root package name */
    public final C0363a f15812b;

    /* renamed from: c, reason: collision with root package name */
    public final TextureRegistry$SurfaceProducer f15813c;

    /* renamed from: d, reason: collision with root package name */
    public D0.b f15814d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0028v f15815e;

    /* renamed from: f, reason: collision with root package name */
    public final V0.p f15816f;

    public w(C0363a c0363a, C1381x c1381x, B0 b02, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer, C1246d c1246d) {
        L a2;
        this.f15812b = c0363a;
        this.f15813c = textureRegistry$SurfaceProducer;
        switch (c1246d.f16050a) {
            case 0:
                Context context = c1246d.f16051b;
                V0.p pVar = new V0.p(context);
                C0026t c0026t = new C0026t(context);
                AbstractC1506a.i(!c0026t.f1022t);
                c0026t.f1009e = new C0024q(pVar, 2);
                I c3 = c1246d.f16052c.c(context);
                AbstractC1506a.i(!c0026t.f1022t);
                c0026t.f1008d = new C0024q(c3, 3);
                a2 = c0026t.a();
                break;
            default:
                Context context2 = c1246d.f16051b;
                V0.p pVar2 = new V0.p(context2);
                C0026t c0026t2 = new C0026t(context2);
                AbstractC1506a.i(!c0026t2.f1022t);
                c0026t2.f1009e = new C0024q(pVar2, 2);
                I c9 = c1246d.f16052c.c(context2);
                AbstractC1506a.i(!c0026t2.f1022t);
                c0026t2.f1008d = new C0024q(c9, 3);
                a2 = c0026t2.a();
                break;
        }
        L l = a2;
        this.f15815e = l;
        l.Y();
        V0.t tVar = l.f679i;
        if (tVar instanceof V0.p) {
            l.Y();
            this.f15816f = (V0.p) tVar;
        }
        i0 H8 = AbstractC1451L.H(c1381x);
        l.Y();
        ArrayList arrayList = new ArrayList();
        for (int i9 = 0; i9 < H8.f17554d; i9++) {
            arrayList.add(l.f686r.c((C1381x) H8.get(i9)));
        }
        l.Y();
        l.M(arrayList, -1, -9223372036854775807L, true);
        ((L) this.f15815e).G();
        InterfaceC0028v interfaceC0028v = this.f15815e;
        h a4 = a(interfaceC0028v, textureRegistry$SurfaceProducer);
        L l8 = (L) interfaceC0028v;
        l8.getClass();
        l8.m.a(a4);
        ((L) this.f15815e).L(new C1361d(3, 0, 1), !b02.f620b);
    }

    public abstract h a(InterfaceC0028v interfaceC0028v, TextureRegistry$SurfaceProducer textureRegistry$SurfaceProducer);

    public void b() {
        D0.b bVar = this.f15814d;
        if (bVar != null) {
            String str = (String) bVar.f1250c;
            z.f15821a.getClass();
            y.b((Z6.f) bVar.f1249b, null, str);
        }
        ((L) this.f15815e).H();
    }

    public final n c() {
        ArrayList arrayList = new ArrayList();
        L l = (L) this.f15815e;
        l.Y();
        W w9 = l.f673e0.f969i.f7022d;
        for (int i9 = 0; i9 < w9.f16855a.size(); i9++) {
            V v9 = (V) w9.f16855a.get(i9);
            if (v9.f16850b.f16806c == 1) {
                for (int i10 = 0; i10 < v9.f16849a; i10++) {
                    C1372o c1372o = v9.f16850b.f16807d[i10];
                    boolean z8 = v9.f16853e[i10];
                    long j9 = i9;
                    long j10 = i10;
                    String str = c1372o.f16960b;
                    int i11 = c1372o.f16968j;
                    Long valueOf = i11 != -1 ? Long.valueOf(i11) : null;
                    int i12 = c1372o.f16950G;
                    Long valueOf2 = i12 != -1 ? Long.valueOf(i12) : null;
                    int i13 = c1372o.f16949F;
                    Long valueOf3 = i13 != -1 ? Long.valueOf(i13) : null;
                    String str2 = c1372o.f16969k;
                    arrayList.add(new g(j9, j10, str, c1372o.f16962d, z8, valueOf, valueOf2, valueOf3, str2 != null ? str2 : null));
                }
            }
        }
        return new n(arrayList);
    }

    public final void d(long j9, long j10) {
        int i9;
        V0.p pVar = this.f15816f;
        if (pVar == null) {
            throw new IllegalStateException("Cannot select audio track: track selector is null");
        }
        L l = (L) this.f15815e;
        l.Y();
        W w9 = l.f673e0.f969i.f7022d;
        if (j9 < 0 || j9 >= w9.f16855a.size()) {
            throw new IllegalArgumentException("Cannot select audio track: groupIndex " + j9 + " is out of bounds (available groups: " + w9.f16855a.size() + ")");
        }
        V v9 = (V) w9.f16855a.get((int) j9);
        C1353P c1353p = v9.f16850b;
        if (c1353p.f16806c != 1) {
            StringBuilder sb = new StringBuilder("Cannot select audio track: group at index ");
            sb.append(j9);
            sb.append(" is not an audio track (type: ");
            throw new IllegalArgumentException(B2.v.m(sb, v9.f16850b.f16806c, ")"));
        }
        int i10 = v9.f16849a;
        if (j10 < 0 || (i9 = (int) j10) >= i10) {
            throw new IllegalArgumentException("Cannot select audio track: trackIndex " + j10 + " is out of bounds (available tracks in group: " + i10 + ")");
        }
        C1354Q c1354q = new C1354Q(c1353p, i9);
        V0.j e9 = pVar.e();
        e9.getClass();
        V0.i iVar = new V0.i(e9);
        C1353P c1353p2 = c1354q.f16809a;
        int i11 = c1353p2.f16806c;
        Iterator it = iVar.f16830r.values().iterator();
        while (it.hasNext()) {
            if (((C1354Q) it.next()).f16809a.f16806c == i11) {
                it.remove();
            }
        }
        iVar.f16830r.put(c1353p2, c1354q);
        pVar.b(new V0.j(iVar));
    }
}
