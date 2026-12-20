package com.lacomerapp;

import com.lacomerapp.mobile.lsecurebinw_003;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class editarpatrocinadoscodigo extends y implements b2.g {
    private h2.p[] A;
    private h2.p B;
    private SdtsdtPatrocinadosCodigos_ItemPatrocinado C;

    /* renamed from: i, reason: collision with root package name */
    private short f18111i;

    /* renamed from: j, reason: collision with root package name */
    private short f18112j;

    /* renamed from: k, reason: collision with root package name */
    private int f18113k;

    /* renamed from: l, reason: collision with root package name */
    private long f18114l;

    /* renamed from: m, reason: collision with root package name */
    private String f18115m;

    /* renamed from: n, reason: collision with root package name */
    private String[] f18116n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f18117o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f18118p;

    /* renamed from: q, reason: collision with root package name */
    private boolean[] f18119q;

    /* renamed from: r, reason: collision with root package name */
    private String f18120r;

    /* renamed from: s, reason: collision with root package name */
    private String f18121s;

    /* renamed from: t, reason: collision with root package name */
    private String f18122t;

    /* renamed from: u, reason: collision with root package name */
    private String f18123u;

    /* renamed from: v, reason: collision with root package name */
    private String f18124v;

    /* renamed from: w, reason: collision with root package name */
    private String f18125w;

    /* renamed from: x, reason: collision with root package name */
    private String f18126x;

    /* renamed from: y, reason: collision with root package name */
    private String f18127y;

    /* renamed from: z, reason: collision with root package name */
    private boolean[] f18128z;

    public editarpatrocinadoscodigo(int i10) {
        super(i10, new u0(editarpatrocinadoscodigo.class), "");
    }

    private void k(String str, String str2, long j10, String str3, String str4, String str5, short s10, boolean[] zArr, h2.p[] pVarArr) {
        this.f18120r = str;
        this.f18121s = str2;
        this.f18114l = j10;
        this.f18122t = str3;
        this.f18123u = str4;
        this.f18124v = str5;
        this.f18111i = s10;
        this.f18128z = zArr;
        this.B = pVarArr[0];
        this.A = pVarArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        h2.p[] pVarArr = {new h2.p(SdtsdtPatrocinadosCodigos_ItemPatrocinado.class, "ItemPatrocinado", "LaComerApp_PerfHorario", this.f28598a)};
        String k10 = hVar.k("AutBinW");
        String k11 = hVar.k("TokenRestric");
        long lval = d0.lval(hVar.k("ClienteId"));
        String k12 = hVar.k("Formato");
        String k13 = hVar.k("Titulo");
        String k14 = hVar.k("Codigo");
        short lval2 = (short) d0.lval(hVar.k("Tipo"));
        List list = (List) hVar.a("sdtPatrocinadosCodigos");
        if (list != null) {
            for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                b2.d dVar = (b2.d) it.next();
                SdtsdtPatrocinadosCodigos_ItemPatrocinado sdtsdtPatrocinadosCodigos_ItemPatrocinado = new SdtsdtPatrocinadosCodigos_ItemPatrocinado();
                sdtsdtPatrocinadosCodigos_ItemPatrocinado.entitytosdt(dVar);
                pVarArr[0].add(sdtsdtPatrocinadosCodigos_ItemPatrocinado);
            }
        }
        j(k10, k11, lval, k12, k13, k14, lval2, zArr, pVarArr);
        hVar.b("ProcesoExitoso", d0.trim(d0.booltostr(zArr[0])));
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtsdtPatrocinadosCodigos_ItemPatrocinado sdtsdtPatrocinadosCodigos_ItemPatrocinado2 = (SdtsdtPatrocinadosCodigos_ItemPatrocinado) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "sdtPatrocinadosCodigos.ItemPatrocinado", null, f10);
                sdtsdtPatrocinadosCodigos_ItemPatrocinado2.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("sdtPatrocinadosCodigos", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f18128z[0] = this.f18117o;
        this.A[0] = this.B;
        h();
        g();
    }

    public void j(String str, String str2, long j10, String str3, String str4, String str5, short s10, boolean[] zArr, h2.p[] pVarArr) {
        k(str, str2, j10, str3, str4, str5, s10, zArr, pVarArr);
    }

    public void l() {
        this.f18115m = "";
        this.f18119q = new boolean[1];
        this.f18125w = "";
        this.f18116n = new String[1];
        this.C = new SdtsdtPatrocinadosCodigos_ItemPatrocinado(this.f28598a, this.f28599b);
        this.f18127y = "";
        this.f18126x = "";
        this.f18115m = "EditarPatrocinadosCodigo";
    }

    protected void m() {
        this.f18119q[0] = this.f18118p;
        this.f18116n[0] = this.f18125w;
        new lsecurebinw_003(this.f28598a, this.f28599b).j(this.f18120r, this.f18114l, false, this.f18115m, this.f18119q, this.f18116n);
        boolean z10 = this.f18119q[0];
        this.f18118p = z10;
        this.f18125w = this.f18116n[0];
        if (z10) {
            short s10 = this.f18111i;
            if (s10 == 1) {
                SdtsdtPatrocinadosCodigos_ItemPatrocinado sdtsdtPatrocinadosCodigos_ItemPatrocinado = new SdtsdtPatrocinadosCodigos_ItemPatrocinado(this.f28598a, this.f28599b);
                this.C = sdtsdtPatrocinadosCodigos_ItemPatrocinado;
                sdtsdtPatrocinadosCodigos_ItemPatrocinado.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulo(this.f18124v);
                if (d0.strcmp(this.f18122t, "LC") == 0) {
                    this.f18127y = this.f28599b.j().c("43143670-f869-4ba2-b308-b77fda25adb1", "", this.f28599b.j().g());
                    this.f18126x = h2.r.d(this.f28599b.j().c("43143670-f869-4ba2-b308-b77fda25adb1", "", this.f28599b.j().g()), this.f28599b.j());
                    this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Tituloverde(this.f18124v);
                } else if (d0.strcmp(this.f18122t, "F") == 0) {
                    this.f18127y = this.f28599b.j().c("88481788-2d15-4b00-acf5-fbcbe45b7285", "", this.f28599b.j().g());
                    this.f18126x = h2.r.d(this.f28599b.j().c("88481788-2d15-4b00-acf5-fbcbe45b7285", "", this.f28599b.j().g()), this.f28599b.j());
                    this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulonaranja(this.f18124v);
                } else if (d0.strcmp(this.f18122t, "CM") == 0) {
                    this.f18127y = this.f28599b.j().c("ff60a36f-beaf-49ea-81b1-66e3b0d7664f", "", this.f28599b.j().g());
                    this.f18126x = h2.r.d(this.f28599b.j().c("ff60a36f-beaf-49ea-81b1-66e3b0d7664f", "", this.f28599b.j().g()), this.f28599b.j());
                    this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Titulovino(this.f18124v);
                }
                this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Icono(this.f18127y);
                this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Icono_gxi(this.f18126x);
                this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Codigo(this.f18124v);
                this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Texto("QUITAR");
                this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Iconoeliminar(this.f28599b.j().c("2f5e2f2e-2b35-4a22-b5c7-ef5669697b0d", "", this.f28599b.j().g()));
                this.C.setgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Iconoeliminar_gxi(h2.r.d(this.f28599b.j().c("2f5e2f2e-2b35-4a22-b5c7-ef5669697b0d", "", this.f28599b.j().g()), this.f28599b.j()));
                this.B.l(this.C, 0);
            } else if (s10 == 2) {
                this.f18113k = 1;
                while (true) {
                    if (this.f18113k > this.B.size()) {
                        break;
                    }
                    SdtsdtPatrocinadosCodigos_ItemPatrocinado sdtsdtPatrocinadosCodigos_ItemPatrocinado2 = (SdtsdtPatrocinadosCodigos_ItemPatrocinado) this.B.elementAt(this.f18113k - 1);
                    this.C = sdtsdtPatrocinadosCodigos_ItemPatrocinado2;
                    if (d0.strcmp(sdtsdtPatrocinadosCodigos_ItemPatrocinado2.getgxTv_SdtsdtPatrocinadosCodigos_ItemPatrocinado_Codigo(), this.f18124v) == 0) {
                        this.f18112j = (short) this.B.L(this.C);
                        break;
                    }
                    this.f18113k++;
                }
                this.B.s(this.f18112j);
            }
            this.f18117o = true;
        }
        i();
    }
}
