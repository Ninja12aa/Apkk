package ob;

import hc.s;
import hc.u;
import hc.x;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class c extends g {

    /* renamed from: b0, reason: collision with root package name */
    private final x f32199b0;

    public c() {
        this.f32199b0 = new x();
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        r9.f32199b0.f(org.locationtech.spatial4j.io.PolyshapeWriter.KEY_SEPERATOR);
        r4 = true;
     */
    @Override // ob.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected boolean L(ic.j jVar) {
        String str;
        int n10 = this.f32369h.n();
        if (n10 == 39 || n10 == 34) {
            this.f32199b0.a();
            boolean z10 = true;
            boolean z11 = true;
            while (true) {
                int n11 = this.f32369h.n();
                if (n11 != 32 && n11 != 10 && n11 != 13 && n11 != 133 && n11 != 8232) {
                    if (n11 == n10) {
                        if (z10) {
                            this.f32199b0.f29474c--;
                        }
                        jVar.d(this.f32199b0);
                        return z11;
                    }
                    if (u.k(n11)) {
                        this.f32199b0.f((char) n11);
                        z10 = false;
                    } else {
                        if (n11 == -1) {
                            str = "PublicIDUnterminated";
                            break;
                        }
                        A("InvalidCharInPublicID", new Object[]{Integer.toHexString(n11)});
                        z11 = false;
                    }
                }
            }
        } else {
            str = "QuoteRequiredInPublicID";
        }
        A(str, null);
        return false;
    }

    @Override // ob.q
    protected boolean Q(String str) {
        return str.equals("1.1") || str.equals("1.0");
    }

    @Override // ob.q
    protected String g() {
        return "VersionNotSupported11";
    }

    @Override // ob.q
    protected boolean o(int i10) {
        return !s.j(i10);
    }

    @Override // ob.q
    protected boolean s(int i10) {
        return !s.k(i10);
    }

    @Override // ob.q
    protected int t(ic.j jVar) {
        int i10 = jVar.f29473b;
        int i11 = jVar.f29474c + i10;
        while (i10 < i11) {
            if (u.l(jVar.f29472a[i10])) {
                return i10 - jVar.f29473b;
            }
            i10++;
        }
        return -1;
    }

    @Override // ob.q
    protected boolean u(int i10) {
        return s.d(i10);
    }

    @Override // ob.q
    protected boolean v(int i10) {
        return s.f(i10);
    }

    @Override // ob.q
    protected void y(ic.j jVar) {
        int i10 = jVar.f29473b;
        int i11 = jVar.f29474c + i10;
        while (i10 < i11) {
            if (u.l(jVar.f29472a[i10])) {
                jVar.f29472a[i10] = PolyshapeWriter.KEY_SEPERATOR;
            }
            i10++;
        }
    }

    @Override // ob.q
    protected void z(ic.j jVar, int i10) {
        int i11 = jVar.f29473b;
        int i12 = jVar.f29474c + i11;
        for (int i13 = i11 + i10; i13 < i12; i13++) {
            if (u.l(jVar.f29472a[i13])) {
                jVar.f29472a[i13] = PolyshapeWriter.KEY_SEPERATOR;
            }
        }
    }

    public c(hc.q qVar, n nVar, l lVar) {
        super(qVar, nVar, lVar);
        this.f32199b0 = new x();
    }
}
