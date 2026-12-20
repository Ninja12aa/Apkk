package k3;

import android.os.Build;
import e3.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class w extends r3.k implements r {
    private e3.h A;
    private p3.j B;

    /* renamed from: g, reason: collision with root package name */
    private String f30094g;

    /* renamed from: h, reason: collision with root package name */
    private String f30095h;

    /* renamed from: i, reason: collision with root package name */
    private v f30096i;

    /* renamed from: j, reason: collision with root package name */
    private w f30097j;

    /* renamed from: k, reason: collision with root package name */
    private m f30098k;

    /* renamed from: l, reason: collision with root package name */
    private String f30099l;

    /* renamed from: m, reason: collision with root package name */
    private String f30100m;

    /* renamed from: o, reason: collision with root package name */
    private boolean f30102o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f30103p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f30104q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f30105r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f30106s;

    /* renamed from: t, reason: collision with root package name */
    private String f30107t;

    /* renamed from: x, reason: collision with root package name */
    private p0 f30111x;

    /* renamed from: z, reason: collision with root package name */
    private e3.h f30113z;

    /* renamed from: n, reason: collision with root package name */
    private final ArrayList f30101n = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    private int f30108u = 0;

    /* renamed from: v, reason: collision with root package name */
    private int f30109v = 0;

    /* renamed from: w, reason: collision with root package name */
    private int f30110w = 0;

    /* renamed from: y, reason: collision with root package name */
    private int f30112y = 0;

    public w(e3.h hVar) {
        this.f30113z = hVar;
    }

    private void B1(t3.b bVar) {
        if (this.f30113z != null) {
            return;
        }
        String l10 = bVar.l("@attribute");
        if (c1() == null || l10.length() <= 0) {
            return;
        }
        e3.h l11 = c1().l(l10);
        this.f30113z = l11;
        if (l11 == null) {
            this.f30113z = p1().o().U(l10);
        }
    }

    private void H1(String str) {
        int i10;
        int i11;
        if (str.equals("Left")) {
            i10 = this.f30108u;
            i11 = 8388611;
        } else if (str.equals("Center")) {
            this.f30108u |= 1;
            this.f30109v = 1;
            return;
        } else {
            if (!str.equals("Right")) {
                if (Build.VERSION.SDK_INT < 26 || !str.equals("Justify")) {
                    return;
                }
                this.f30112y = 1;
                return;
            }
            i10 = this.f30108u;
            i11 = 8388613;
        }
        this.f30108u = i10 | i11;
        this.f30109v = i11;
    }

    private void L1(String str) {
        int i10;
        int i11;
        if (str.equals("Bottom")) {
            i10 = this.f30108u;
            i11 = 80;
        } else if (str.equals("Middle")) {
            i10 = this.f30108u;
            i11 = 16;
        } else {
            if (!str.equals("Top")) {
                return;
            }
            i10 = this.f30108u;
            i11 = 48;
        }
        this.f30108u = i10 | i11;
        this.f30110w = i11;
    }

    private e3.h h1() {
        e3.h h10;
        String k12 = k1();
        if (u3.g0.f34473r.i(k12)) {
            q3.c cVar = (q3.c) this.f30113z.a1(q3.c.class);
            if (cVar != null && (h10 = cVar.h((k12 = k12.replace("item(0).", "")))) != null) {
                return h10;
            }
            u3.g0.f34465j.d(String.format("LayoutDataItem '%s' has field specifier '%s', but field information could not be obtained from data item definition.", getName(), k12));
        }
        return this.f30113z;
    }

    private String k1() {
        return k("@fieldSpecifier");
    }

    public boolean A1() {
        return this.f30102o;
    }

    public boolean C1() {
        return x3.v.h(getName(), "GxNoScroll") || x3.v.h(getName(), "&GxNoScroll");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D1(t3.b bVar) {
        String str;
        String str2;
        this.f30094g = bVar.l("@controlName");
        if (this.f30095h.equals("textblock") || this.f30095h.equals("group")) {
            str = "@caption";
        } else {
            if (!this.f30095h.equals("data")) {
                str2 = "";
                this.f30099l = str2;
                this.f30102o = bVar.h("@visible", true);
                this.f30103p = bVar.i("@invisibleMode", "Keep Space").equalsIgnoreCase("Keep Space");
                this.f30104q = bVar.h("@enabled", true);
                this.f30106s = bVar.i("@format", "Text").equalsIgnoreCase("HTML");
                this.f30100m = bVar.l("@class");
                String l10 = bVar.l("@hAlign");
                String l11 = bVar.l("@vAlign");
                H1(l10);
                L1(l11);
                B1(bVar);
                t3.b c10 = bVar.c("CustomProperties");
                if (this.f30098k == null) {
                    String l12 = bVar.l("@controlType");
                    if (!x3.v.d(l12)) {
                        l12 = bVar.l("@ControlType");
                    }
                    if (!x3.v.d(l12) && c10 != null) {
                        l12 = c10.l("@ControlType");
                    }
                    if (x3.v.d(l12)) {
                        m mVar = new m();
                        this.f30098k = mVar;
                        mVar.P0(l12);
                        if (c10 != null) {
                            this.f30098k.g0(c10);
                        }
                    }
                }
                this.f30105r = false;
                m mVar2 = this.f30098k;
                this.f30105r = (mVar2 != null || mVar2.a("@AutoGrow") == null) ? bVar.a("@AutoGrow") : this.f30098k.R("@AutoGrow");
            }
            str = "@labelCaption";
        }
        str2 = bVar.l(str);
        this.f30099l = str2;
        this.f30102o = bVar.h("@visible", true);
        this.f30103p = bVar.i("@invisibleMode", "Keep Space").equalsIgnoreCase("Keep Space");
        this.f30104q = bVar.h("@enabled", true);
        this.f30106s = bVar.i("@format", "Text").equalsIgnoreCase("HTML");
        this.f30100m = bVar.l("@class");
        String l102 = bVar.l("@hAlign");
        String l112 = bVar.l("@vAlign");
        H1(l102);
        L1(l112);
        B1(bVar);
        t3.b c102 = bVar.c("CustomProperties");
        if (this.f30098k == null) {
        }
        this.f30105r = false;
        m mVar22 = this.f30098k;
        this.f30105r = (mVar22 != null || mVar22.a("@AutoGrow") == null) ? bVar.a("@AutoGrow") : this.f30098k.R("@AutoGrow");
    }

    public void E1(String str) {
        this.f30099l = str;
    }

    public void F1(int i10, int i11, int i12) {
        this.f30108u = i10;
        this.f30109v = i11;
        this.f30110w = i12;
    }

    public void G1(p0 p0Var) {
        this.f30111x = p0Var;
    }

    public void I1(int i10) {
        this.f30112y = i10;
    }

    public void J1(String str) {
        this.f30107t = str;
    }

    public void K1(String str) {
        this.f30095h = str;
    }

    @Override // k3.r
    public void L(s sVar) {
        if (this.f30101n.size() <= 0) {
            sVar.c(this);
            return;
        }
        sVar.b(this);
        sVar.c(this);
        for (int i10 = 0; i10 < this.f30101n.size(); i10++) {
            ((w) this.f30101n.get(i10)).L(sVar);
        }
        if (getType().equals("Cell")) {
            return;
        }
        sVar.a(this);
    }

    public List N0(Class cls) {
        ArrayList arrayList = new ArrayList();
        if (cls.isInstance(this)) {
            arrayList.add((w) cls.cast(this));
        }
        Iterator it = V0().iterator();
        while (it.hasNext()) {
            arrayList.addAll(((w) it.next()).N0(cls));
        }
        return arrayList;
    }

    public w O0(Class cls) {
        w s12 = s1();
        if (s12 == null) {
            return null;
        }
        return cls.isInstance(s12) ? (w) cls.cast(s12) : s12.O0(cls);
    }

    public boolean P0() {
        return R("@autolink");
    }

    public int Q0() {
        return this.f30108u;
    }

    public int R0() {
        return (S0() == 0 || S0() == 8388611) ? T0() | 5 : Q0();
    }

    public int S0() {
        return this.f30109v;
    }

    public int T0() {
        return this.f30110w;
    }

    public List V0() {
        return this.f30101n;
    }

    public m W0() {
        return this.f30098k;
    }

    public String X0() {
        return b1() != null ? b1().O0() : "TextBox";
    }

    public String Y0() {
        return Z0(0);
    }

    public String Z0(int i10) {
        e3.h hVar = this.f30113z;
        if (hVar == null) {
            return null;
        }
        String name = hVar.getName();
        String k12 = k1();
        if (!u3.g0.f34473r.i(k12)) {
            return name;
        }
        return name + "." + k12.replace("item(0)", String.format("item(%d)", Integer.valueOf(i10)));
    }

    public String a1(ArrayList arrayList) {
        e3.h hVar = this.f30113z;
        if (hVar == null) {
            return null;
        }
        String name = hVar.getName();
        String k12 = k1();
        if (!u3.g0.f34473r.i(k12)) {
            return name;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            k12 = k12.replaceFirst("item\\(0\\)", String.format("item(%d)", Integer.valueOf(((Integer) arrayList.get(i10)).intValue() + 1)));
        }
        return name + "." + k12;
    }

    public e3.h b1() {
        if (this.A == null && this.f30113z != null) {
            this.A = h1();
        }
        if (this.A == null) {
            u3.g0.f34465j.c(String.format("Control '%s' does not have an associated data item.", getName()));
        }
        return this.A;
    }

    public e3.b0 c1() {
        w wVar = this.f30097j;
        return wVar == null ? this.f30096i.m() : wVar.c1();
    }

    public e3.r d1() {
        return b1().Q0();
    }

    public int e1() {
        return f1(getThemeClass());
    }

    public int f1(p3.j jVar) {
        w wVar = this.f30097j;
        if (wVar == null) {
            return -1;
        }
        int M1 = ((j) wVar).M1();
        if (getThemeClass() != null) {
            M1 -= jVar.D1().e();
        }
        return Math.max(0, M1);
    }

    public int g1(p3.j jVar) {
        w wVar = this.f30097j;
        if (wVar == null) {
            return -1;
        }
        int O1 = ((j) wVar).O1();
        if (getThemeClass() != null) {
            O1 -= jVar.D1().d();
        }
        return Math.max(0, O1);
    }

    public String getCaption() {
        return u3.g0.f34463h.d(this.f30099l);
    }

    public String getName() {
        return this.f30094g;
    }

    public p3.j getThemeClass() {
        p3.j jVar = this.B;
        if (jVar == null || jVar.Z1() != u3.g0.f34475t.e() || u3.g0.f34456a.e()) {
            this.B = u3.g0.f34475t.i(this.f30100m);
        }
        return this.B;
    }

    public String getType() {
        return this.f30095h;
    }

    public e3.a i1(String str) {
        v vVar = this.f30096i;
        if (vVar == null || vVar.o() == null) {
            return null;
        }
        return this.f30096i.o().f(getName() + "." + str);
    }

    public p0 j1() {
        return this.f30111x;
    }

    public String l1() {
        return u3.g0.f34463h.d(k("@InviteMessage"));
    }

    public int m1() {
        return this.f30112y;
    }

    public boolean n1() {
        return this.f30103p;
    }

    public String o1() {
        if (this.f30107t == null) {
            String k10 = k("@labelPosition");
            if (!u3.g0.f34473r.i(k10)) {
                k10 = "Platform Default";
            }
            if (k10.equals("Platform Default")) {
                if (r1() != null) {
                    k10 = !X0().equals("PhotoEditor") ? "Left" : "None";
                } else {
                    k10 = x3.n.h();
                    if (!u3.g0.f34473r.i(k10)) {
                        k10 = "Top";
                    }
                }
            }
            this.f30107t = k10;
        }
        return this.f30107t;
    }

    public v p1() {
        return this.f30096i;
    }

    public int q1() {
        m mVar = this.f30098k;
        return f3.g.a(mVar != null ? mVar.k("@MaximumUploadSize") : k("@MaximumUploadSize"));
    }

    public n r1() {
        return (n) O0(n.class);
    }

    public w s1() {
        return this.f30097j;
    }

    public void setName(String str) {
        this.f30094g = str;
    }

    public n3.c t1(short s10, short s11) {
        v vVar = this.f30096i;
        if (vVar != null) {
            return vVar.q().c(this, s10, s11);
        }
        return null;
    }

    public String toString() {
        String name = getName();
        return u3.g0.f34473r.i(name) ? name : "<missing control name>";
    }

    public boolean u1(short s10, short s11) {
        if (k("@readonly").equalsIgnoreCase("Auto")) {
            if (s10 == 1) {
                return true;
            }
            if (s10 == 0) {
                return !k("@attribute").startsWith("&");
            }
            if (s10 == 2) {
                return k("@attribute").startsWith("&");
            }
        }
        if (s11 == 2 || b1().N0()) {
            return true;
        }
        if ((s11 == 1 && b1().c1()) || R("@readonly")) {
            return true;
        }
        return b1().X0();
    }

    public String v1() {
        return u3.g0.f34463h.d(k("@timeInviteMessage"));
    }

    public boolean w1() {
        return this.f30105r;
    }

    public boolean x1(short s10, short s11) {
        v vVar = this.f30096i;
        if (vVar != null) {
            return vVar.q().d(this, s10, s11);
        }
        return false;
    }

    public boolean y1() {
        return this.f30104q;
    }

    public boolean z1() {
        return this.f30106s;
    }

    public w(v vVar, w wVar) {
        this.f30096i = vVar;
        this.f30097j = wVar;
    }
}
