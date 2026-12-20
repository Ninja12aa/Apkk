package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;
import java.util.List;

/* loaded from: classes3.dex */
public final class prselecciondepartamento extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private int f19732i;

    /* renamed from: j, reason: collision with root package name */
    private int f19733j;

    /* renamed from: k, reason: collision with root package name */
    private int f19734k;

    /* renamed from: l, reason: collision with root package name */
    private long f19735l;

    /* renamed from: m, reason: collision with root package name */
    private String f19736m;

    /* renamed from: n, reason: collision with root package name */
    private String f19737n;

    /* renamed from: o, reason: collision with root package name */
    private String f19738o;

    /* renamed from: p, reason: collision with root package name */
    private String f19739p;

    /* renamed from: q, reason: collision with root package name */
    private String f19740q;

    /* renamed from: r, reason: collision with root package name */
    private String f19741r;

    /* renamed from: s, reason: collision with root package name */
    private String f19742s;

    /* renamed from: t, reason: collision with root package name */
    private String f19743t;

    /* renamed from: u, reason: collision with root package name */
    private b2.h f19744u;

    /* renamed from: v, reason: collision with root package name */
    private b2.h f19745v;

    /* renamed from: w, reason: collision with root package name */
    private h2.p[] f19746w;

    /* renamed from: x, reason: collision with root package name */
    private h2.p f19747x;

    /* renamed from: y, reason: collision with root package name */
    private SdtSDTDepartamento f19748y;

    public prselecciondepartamento(int i10) {
        super(i10, new u0(prselecciondepartamento.class), "");
    }

    private void k(String str, h2.p[] pVarArr, String str2, String str3) {
        this.f19737n = str;
        this.f19747x = pVarArr[0];
        this.f19746w = pVarArr;
        this.f19738o = str2;
        this.f19739p = str3;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        h2.p[] pVarArr = {new h2.p(SdtSDTDepartamento.class, "SDTDepartamento", "LaComerApp_PerfHorario", this.f28598a)};
        String k10 = hVar.k("BuscadorMotor");
        List<b2.d> list = (List) hVar.a("SDTDepartamentos");
        if (list != null) {
            for (b2.d dVar : list) {
                SdtSDTDepartamento sdtSDTDepartamento = new SdtSDTDepartamento();
                sdtSDTDepartamento.entitytosdt(dVar);
                pVarArr[0].add(sdtSDTDepartamento);
            }
        }
        j(k10, pVarArr, hVar.k("Formato"), hVar.k("DepartamentoNombre"));
        b2.e f10 = b2.a.f5233a.f();
        if (pVarArr[0] != null) {
            for (int i10 = 0; i10 < pVarArr[0].size(); i10++) {
                SdtSDTDepartamento sdtSDTDepartamento2 = (SdtSDTDepartamento) pVarArr[0].elementAt(i10);
                b2.d b10 = b2.a.f5233a.b("", "SDTDepartamento", null, f10);
                sdtSDTDepartamento2.sdttoentity(b10);
                f10.l(b10);
            }
        }
        hVar.b("SDTDepartamentos", f10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f19746w[0] = this.f19747x;
        h();
        g();
    }

    public void j(String str, h2.p[] pVarArr, String str2, String str3) {
        k(str, pVarArr, str2, str3);
    }

    public void l() {
        this.f19742s = "";
        this.f19740q = "";
        this.f19743t = "";
        this.f19741r = "";
        this.f19748y = new SdtSDTDepartamento(this.f28598a, this.f28599b);
        this.f19736m = "PRSeleccionDepartamento";
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        p0 j10;
        String g10;
        String c10;
        String str = "d168aed0-fd14-4b8b-ae78-10fb689dbe3e";
        if (d0.strcmp(this.f19738o, "LC") == 0) {
            this.f19742s = this.f28599b.j().c("d168aed0-fd14-4b8b-ae78-10fb689dbe3e", "", this.f28599b.j().g());
            this.f19740q = h2.r.d(this.f28599b.j().c("d168aed0-fd14-4b8b-ae78-10fb689dbe3e", "", this.f28599b.j().g()), this.f28599b.j());
            this.f19743t = this.f28599b.j().c("d28a53c8-1f3c-4b9e-af58-3be715bed3e4", "", this.f28599b.j().g());
            c10 = this.f28599b.j().c("d28a53c8-1f3c-4b9e-af58-3be715bed3e4", "", this.f28599b.j().g());
        } else {
            if (d0.strcmp(this.f19738o, "F") != 0) {
                if (d0.strcmp(this.f19738o, "CM") == 0) {
                    this.f19742s = this.f28599b.j().c("37b2ef8c-fb8a-46c7-aa5c-d31566f7e880", "", this.f28599b.j().g());
                    this.f19740q = h2.r.d(this.f28599b.j().c("37b2ef8c-fb8a-46c7-aa5c-d31566f7e880", "", this.f28599b.j().g()), this.f28599b.j());
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "9e1cee7a-24bf-44ea-9124-791d8ca7611a";
                }
                if (d0.strcmp("", this.f19739p) != 0) {
                    this.f19732i = 1;
                    while (this.f19732i <= this.f19747x.size()) {
                        SdtSDTDepartamento sdtSDTDepartamento = (SdtSDTDepartamento) this.f19747x.elementAt(this.f19732i - 1);
                        this.f19748y = sdtSDTDepartamento;
                        sdtSDTDepartamento.setgxTv_SdtSDTDepartamento_Departamentoimagen(this.f19742s);
                        this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen_gxi(this.f19740q);
                        this.f19748y.setgxTv_SdtSDTDepartamento_Isseleccion(false);
                        if (d0.strcmp("", this.f19748y.getgxTv_SdtSDTDepartamento_Departamentonombren()) != 0) {
                            SdtSDTDepartamento sdtSDTDepartamento2 = this.f19748y;
                            sdtSDTDepartamento2.setgxTv_SdtSDTDepartamento_Departamentonombre(sdtSDTDepartamento2.getgxTv_SdtSDTDepartamento_Departamentonombren());
                        }
                        this.f19748y.setgxTv_SdtSDTDepartamento_Departamentonombren("");
                        this.f19732i++;
                    }
                } else {
                    b2.h m10 = b2.a.f5233a.m();
                    this.f19744u = m10;
                    m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19736m));
                    this.f19744u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19737n));
                    this.f19745v = b2.a.f5233a.c("log_guarda_error", this.f19744u);
                    b2.h m11 = b2.a.f5233a.m();
                    this.f19744u = m11;
                    m11.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(this.f19736m));
                    this.f19744u.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f19739p));
                    this.f19745v = b2.a.f5233a.c("log_guarda_error", this.f19744u);
                    if (d0.strcmp(this.f19737n, "AMARELLO") == 0) {
                        this.f19735l = d0.lval(this.f19739p);
                        this.f19733j = 1;
                        while (this.f19733j <= this.f19747x.size()) {
                            SdtSDTDepartamento sdtSDTDepartamento3 = (SdtSDTDepartamento) this.f19747x.elementAt(this.f19733j - 1);
                            this.f19748y = sdtSDTDepartamento3;
                            sdtSDTDepartamento3.setgxTv_SdtSDTDepartamento_Departamentonombre(d0.strcmp("", sdtSDTDepartamento3.getgxTv_SdtSDTDepartamento_Departamentonombren()) == 0 ? this.f19748y.getgxTv_SdtSDTDepartamento_Departamentonombre() : this.f19748y.getgxTv_SdtSDTDepartamento_Departamentonombren());
                            this.f19748y.setgxTv_SdtSDTDepartamento_Departamentonombren("");
                            this.f19748y.setgxTv_SdtSDTDepartamento_Isseleccion(false);
                            this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen(this.f19742s);
                            this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen_gxi(this.f19740q);
                            if (this.f19748y.getgxTv_SdtSDTDepartamento_Departamentoid() == this.f19735l) {
                                this.f19748y.setgxTv_SdtSDTDepartamento_Isseleccion(true);
                                this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen(this.f19743t);
                                this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen_gxi(this.f19741r);
                                SdtSDTDepartamento sdtSDTDepartamento4 = this.f19748y;
                                sdtSDTDepartamento4.setgxTv_SdtSDTDepartamento_Departamentonombren(sdtSDTDepartamento4.getgxTv_SdtSDTDepartamento_Departamentonombre());
                                this.f19748y.setgxTv_SdtSDTDepartamento_Departamentonombre("");
                            }
                            this.f19733j++;
                        }
                    } else {
                        this.f19734k = 1;
                        while (this.f19734k <= this.f19747x.size()) {
                            SdtSDTDepartamento sdtSDTDepartamento5 = (SdtSDTDepartamento) this.f19747x.elementAt(this.f19734k - 1);
                            this.f19748y = sdtSDTDepartamento5;
                            sdtSDTDepartamento5.setgxTv_SdtSDTDepartamento_Departamentonombre(d0.strcmp("", sdtSDTDepartamento5.getgxTv_SdtSDTDepartamento_Departamentonombren()) == 0 ? this.f19748y.getgxTv_SdtSDTDepartamento_Departamentonombre() : this.f19748y.getgxTv_SdtSDTDepartamento_Departamentonombren());
                            this.f19748y.setgxTv_SdtSDTDepartamento_Departamentonombren("");
                            this.f19748y.setgxTv_SdtSDTDepartamento_Isseleccion(false);
                            this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen(this.f19742s);
                            this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen_gxi(this.f19740q);
                            if (d0.strcmp(this.f19748y.getgxTv_SdtSDTDepartamento_Departamentonombre(), this.f19739p) == 0) {
                                this.f19748y.setgxTv_SdtSDTDepartamento_Isseleccion(true);
                                this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen(this.f19743t);
                                this.f19748y.setgxTv_SdtSDTDepartamento_Departamentoimagen_gxi(this.f19741r);
                                SdtSDTDepartamento sdtSDTDepartamento6 = this.f19748y;
                                sdtSDTDepartamento6.setgxTv_SdtSDTDepartamento_Departamentonombren(sdtSDTDepartamento6.getgxTv_SdtSDTDepartamento_Departamentonombre());
                                this.f19748y.setgxTv_SdtSDTDepartamento_Departamentonombre("");
                            }
                            this.f19734k++;
                        }
                    }
                }
                i();
            }
            this.f19742s = this.f28599b.j().c("d28a53c8-1f3c-4b9e-af58-3be715bed3e4", "", this.f28599b.j().g());
            this.f19740q = h2.r.d(this.f28599b.j().c("d28a53c8-1f3c-4b9e-af58-3be715bed3e4", "", this.f28599b.j().g()), this.f28599b.j());
            j10 = this.f28599b.j();
            g10 = this.f28599b.j().g();
            this.f19743t = j10.c(str, "", g10);
            c10 = this.f28599b.j().c(str, "", this.f28599b.j().g());
        }
        this.f19741r = h2.r.d(c10, this.f28599b.j());
        if (d0.strcmp("", this.f19739p) != 0) {
        }
        i();
    }
}
