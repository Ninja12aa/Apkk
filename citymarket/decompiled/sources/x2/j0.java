package x2;

import android.content.Intent;
import g3.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class j0 extends b {

    /* renamed from: h, reason: collision with root package name */
    private e3.t0 f35960h;

    /* renamed from: i, reason: collision with root package name */
    private b f35961i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f35962j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f35963k;

    public j0(h1 h1Var, e3.a aVar, g gVar) {
        super(h1Var, aVar, gVar);
    }

    private void L() {
        List w10 = w();
        if (w10.size() >= 1) {
            String l10 = ((q.b) w10.get(0)).l();
            if (u3.g0.f34473r.i(l10)) {
                this.f35961i = e.a(getContext(), M(l10, p()), x(), this.f35963k);
            }
        }
    }

    private e3.a M(String str, e3.a aVar) {
        e3.a aVar2 = aVar != null ? new e3.a(aVar.b1()) : new e3.a(null);
        try {
            P(str, aVar2);
            if (aVar != null) {
                for (int i10 = 1; i10 < aVar.c().size(); i10++) {
                    aVar2.c().add(aVar.a1(i10));
                }
                if (this.f35960h != null) {
                    for (int i11 = 0; i11 < this.f35960h.f27214c.o1().size(); i11++) {
                        e3.h hVar = (e3.h) this.f35960h.f27214c.o1().get(i11);
                        if (i11 >= aVar2.c().size()) {
                            break;
                        }
                        aVar2.a1(i11).setName(hVar.getName());
                    }
                }
            }
        } catch (Exception e10) {
            u3.g0.f34465j.a("Invalid Parsing for DynamicCall: " + str, e10);
        }
        return aVar2;
    }

    private static boolean N(e3.a aVar) {
        Iterator it = aVar.c().iterator();
        while (it.hasNext()) {
            if (((e3.b) it.next()).c().contains("=")) {
                return true;
            }
        }
        return false;
    }

    public static e3.a O(h1 h1Var, String str) {
        return new j0(h1Var, null, null).M(str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void P(String str, e3.a aVar) {
        String substring;
        String[] c10;
        String trim = str.trim();
        if (!x3.v.h(str, "sd:")) {
            if (str.startsWith("eo:")) {
                trim = str.substring(3);
                substring = "eo";
            } else if (str.startsWith("prc:") || str.startsWith("wbp:")) {
                trim = str.substring(4);
                substring = str.substring(0, 3);
            }
            String[] I = u3.g0.f34473r.I(trim, "?");
            String str2 = "";
            String str3 = I.length <= 0 ? I[0] : "";
            aVar.c1(str3);
            c10 = I.length <= 1 ? u3.g0.f34473r.c(I[1].trim(), ',') : null;
            if (c10 != null) {
                for (String str4 : c10) {
                    aVar.c().add(new e3.b("\"" + u3.g0.f34461f.h(str4.replace("+", " ")) + "\""));
                }
            }
            if (!substring.equalsIgnoreCase("prc")) {
                aVar.d1((short) 1);
            } else if (substring.equalsIgnoreCase("wbp")) {
                aVar.d1((short) 3);
            } else if (substring.equalsIgnoreCase("eo")) {
                aVar.d1((short) 6);
                int lastIndexOf = str3.lastIndexOf(".");
                if (lastIndexOf > 1) {
                    aVar.c1(str3.substring(0, lastIndexOf));
                    aVar.b("@exoMethod", str3.substring(lastIndexOf + 1));
                }
            } else if (substring.equalsIgnoreCase("sd")) {
                String[] I2 = u3.g0.f34473r.I(str3, ".");
                if (I2.length > 1) {
                    String str5 = I2[0];
                    int i10 = 0;
                    while (true) {
                        if (i10 >= I2.length) {
                            break;
                        }
                        if (u3.g0.f34456a.getDefinition().s(str5) != null) {
                            str3 = str5;
                            break;
                        }
                        i10++;
                        if (i10 < I2.length) {
                            str5 = str5 + "." + I2[i10];
                        }
                    }
                    aVar.c1(str3);
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = i10 + 1; i11 < I2.length && i11 <= i10 + 2; i11++) {
                        arrayList.add(I2[i11]);
                    }
                    String B = u3.g0.f34473r.B(arrayList, ".");
                    int i12 = i10 + 3;
                    if (I2.length > i12) {
                        aVar.b("@bcMode", I2[i12].replace("(", ""));
                    }
                    str2 = B;
                }
                e3.f0 s10 = u3.g0.f34456a.getDefinition().s(str3);
                e3.x0 x0Var = (e3.x0) n5.d.a(e3.x0.class, s10);
                if (x0Var == null) {
                    if (s10 != null) {
                        aVar.d1((short) 5);
                        return;
                    }
                    u3.g0.f34465j.c("Could not execute dyncall to " + str + " .The referenced object does not exist or is not included in the application call tree; check documentation for more information");
                    return;
                }
                aVar.d1((short) 4);
                aVar.b("@instanceComponent", str2);
                if (u3.g0.f34473r.i(aVar.k("@bcMode"))) {
                    this.f35960h = x0Var.a();
                    return;
                }
            }
        }
        trim = str.substring(3);
        substring = "sd";
        String[] I3 = u3.g0.f34473r.I(trim, "?");
        String str22 = "";
        if (I3.length <= 0) {
        }
        aVar.c1(str3);
        if (I3.length <= 1) {
        }
        if (c10 != null) {
        }
        if (!substring.equalsIgnoreCase("prc")) {
        }
    }

    private static void Q(b bVar) {
        e3.h0 O;
        i1 i1Var = (i1) n5.d.a(i1.class, bVar);
        if (i1Var == null && (bVar instanceof f0)) {
            i1Var = (i1) n5.d.a(i1.class, ((f0) bVar).Q());
        }
        if (i1Var == null || (O = i1Var.O()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(O.c().size());
        for (int size = O.c().size(); size > 0; size--) {
            arrayList.add(new e3.b(""));
        }
        int i10 = 0;
        for (e3.b bVar2 : bVar.p().c()) {
            String substring = bVar2.c().substring(1, bVar2.c().length() - 1);
            int indexOf = substring.indexOf(61);
            if (indexOf != -1) {
                String substring2 = substring.substring(0, indexOf);
                String str = "\"" + substring.substring(indexOf + 1) + "\"";
                int i11 = 0;
                for (e3.k0 k0Var : O.c()) {
                    if (k0Var.k1() && (k0Var.getName().compareToIgnoreCase(substring2) == 0 || (k0Var.getName().startsWith("&") && k0Var.getName().substring(1).compareToIgnoreCase(substring2) == 0))) {
                        arrayList.set(i11, new e3.b(k0Var.getName(), str, null));
                        break;
                    }
                    i11++;
                }
            } else {
                arrayList.set(i10, new e3.b(bVar2.c()));
            }
            i10++;
        }
        bVar.p().f1(arrayList);
    }

    public static j0 R(h1 h1Var, r3.b bVar, String str, boolean z10) {
        return new j0(h1Var, bVar, str, false, z10);
    }

    private static void S(b bVar) {
        e3.h0 O;
        i1 i1Var = (i1) n5.d.a(i1.class, bVar);
        if (i1Var == null && (bVar instanceof f0)) {
            i1Var = (i1) n5.d.a(i1.class, ((f0) bVar).Q());
        }
        if (i1Var == null || (O = i1Var.O()) == null) {
            return;
        }
        e5.b.h(O.Y(), "Type", e5.d.REPLACE.name());
    }

    @Override // x2.b
    public boolean A() {
        b bVar = this.f35961i;
        return bVar != null ? bVar.A() : super.A();
    }

    @Override // x2.b
    protected boolean I() {
        return false;
    }

    @Override // x2.b
    public boolean d() {
        if (this.f35961i == null) {
            L();
        }
        b bVar = this.f35961i;
        if (bVar == null) {
            u3.g0.f34465j.b("Could not execute DynamicCallAction ");
            return true;
        }
        if (this.f35962j) {
            S(bVar);
        }
        return this.f35961i.d();
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        return super.f(i10, i11, intent);
    }

    @Override // x2.b
    public boolean h() {
        if (this.f35961i == null) {
            L();
        }
        b bVar = this.f35961i;
        if (bVar == null) {
            return false;
        }
        return bVar.h();
    }

    @Override // x2.b
    public int q() {
        b bVar = this.f35961i;
        if (bVar != null) {
            return bVar.q();
        }
        return 0;
    }

    @Override // x2.b
    public String r() {
        b bVar = this.f35961i;
        return bVar != null ? bVar.r() : "";
    }

    private j0(h1 h1Var, r3.b bVar, String str, boolean z10, boolean z11) {
        super(h1Var, null, new g(bVar));
        this.f35963k = z11;
        if (bVar == null || !u3.g0.f34473r.i(str)) {
            return;
        }
        e3.a M = M(str, null);
        this.f35961i = e.a(h1Var, M, new g(bVar), z11);
        this.f35962j = true;
        if (z10 && N(M)) {
            Q(this.f35961i);
        }
    }
}
