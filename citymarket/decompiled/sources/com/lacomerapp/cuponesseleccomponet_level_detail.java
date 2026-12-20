package com.lacomerapp;

import h2.b0;
import h2.d0;
import h2.p0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cuponesseleccomponet_level_detail extends y implements b2.g {
    private h2.p A;
    private h2.p B;
    private h2.p[] C;
    private SdtCuponesSelecComponet_Level_DetailSdt D;

    /* renamed from: i, reason: collision with root package name */
    private short f17915i;

    /* renamed from: j, reason: collision with root package name */
    private int f17916j;

    /* renamed from: k, reason: collision with root package name */
    private int f17917k;

    /* renamed from: l, reason: collision with root package name */
    private int f17918l;

    /* renamed from: m, reason: collision with root package name */
    private long f17919m;

    /* renamed from: n, reason: collision with root package name */
    private String f17920n;

    /* renamed from: o, reason: collision with root package name */
    private String f17921o;

    /* renamed from: p, reason: collision with root package name */
    private String f17922p;

    /* renamed from: q, reason: collision with root package name */
    private String f17923q;

    /* renamed from: r, reason: collision with root package name */
    private String f17924r;

    /* renamed from: s, reason: collision with root package name */
    private String f17925s;

    /* renamed from: t, reason: collision with root package name */
    private String f17926t;

    /* renamed from: u, reason: collision with root package name */
    private String f17927u;

    /* renamed from: v, reason: collision with root package name */
    private String f17928v;

    /* renamed from: w, reason: collision with root package name */
    private String f17929w;

    /* renamed from: x, reason: collision with root package name */
    private SdtCuponesSelecComponet_Level_DetailSdt[] f17930x;

    /* renamed from: y, reason: collision with root package name */
    private b2.b f17931y;

    /* renamed from: z, reason: collision with root package name */
    private b0 f17932z;

    public cuponesseleccomponet_level_detail(int i10) {
        super(i10, new u0(cuponesseleccomponet_level_detail.class), "");
    }

    private void k(String str, String str2, int i10, String str3, long j10, String str4, int i11, SdtCuponesSelecComponet_Level_DetailSdt[] sdtCuponesSelecComponet_Level_DetailSdtArr) {
        this.f17921o = str;
        this.f17922p = str2;
        this.f17916j = i10;
        this.f17923q = str3;
        this.f17919m = j10;
        this.f17924r = str4;
        this.f17917k = i11;
        this.f17930x = sdtCuponesSelecComponet_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtCuponesSelecComponet_Level_DetailSdt[] sdtCuponesSelecComponet_Level_DetailSdtArr = {new SdtCuponesSelecComponet_Level_DetailSdt()};
        j(hVar.k("cuponesseleccionados"), hVar.k("FechaEntrega"), (int) d0.lval(hVar.k("SucursalId")), hVar.k("barraTicket"), d0.lval(hVar.k("PedidoId")), hVar.k("FormatoSeleccionado"), (int) d0.lval(hVar.k("gxid")), sdtCuponesSelecComponet_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "CuponesSelecComponet_Level_Detail", null);
        SdtCuponesSelecComponet_Level_DetailSdt sdtCuponesSelecComponet_Level_DetailSdt = sdtCuponesSelecComponet_Level_DetailSdtArr[0];
        if (sdtCuponesSelecComponet_Level_DetailSdt != null) {
            sdtCuponesSelecComponet_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17930x[0] = this.D;
        h();
        g();
    }

    public void j(String str, String str2, int i10, String str3, long j10, String str4, int i11, SdtCuponesSelecComponet_Level_DetailSdt[] sdtCuponesSelecComponet_Level_DetailSdtArr) {
        k(str, str2, i10, str3, j10, str4, i11, sdtCuponesSelecComponet_Level_DetailSdtArr);
    }

    public void l() {
        this.D = new SdtCuponesSelecComponet_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17920n = "";
        this.f17931y = b2.a.f5233a.k();
        this.f17925s = "";
        this.A = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.f17926t = "";
        this.B = new h2.p(SdtSDTCuponRequest_Cupon.class, "Cupon", "LaComerApp_PerfHorario", this.f28598a);
        this.C = new h2.p[1];
        this.f17928v = "";
        this.f17929w = "";
        this.f17927u = "";
        this.f17932z = new b0(String.class, "internal", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        p0 j10;
        String g10;
        String str;
        String str2 = "gxid_" + d0.str(this.f17917k, 8, 0);
        this.f17920n = str2;
        if (d0.strcmp(this.f17931y.b(str2), "") == 0) {
            this.f17931y.c(this.f17920n + "gxvar_Imgcupon", this.f17925s);
            this.f17931y.setObject(this.f17920n + "gxvar_Sdtcuponrequest", this.A);
            this.f17931y.c(this.f17920n + "gxvar_Img_quitarcupon", this.f17926t);
            this.f17931y.c(this.f17920n, "true");
        } else {
            this.A = (h2.p) this.f17931y.getObject(this.f17920n + "gxvar_Sdtcuponrequest");
        }
        h2.p pVar = this.A;
        this.B = pVar;
        this.C[0] = pVar;
        new cuponesselectfromjson(this.f28598a, this.f28599b).j(this.f17921o, this.C);
        h2.p pVar2 = this.C[0];
        this.B = pVar2;
        this.A = pVar2;
        this.f17918l = 1;
        while (this.f17918l <= this.A.size()) {
            h2.p pVar3 = this.A;
            pVar3.D((SdtSDTCuponRequest_Cupon) pVar3.elementAt(this.f17918l - 1));
            if (d0.strcmp(this.f17924r, "LC") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "65cb2c69-e9a4-4ceb-bc17-d99a55f00867";
            } else if (d0.strcmp(this.f17924r, "F") == 0) {
                j10 = this.f28599b.j();
                g10 = this.f28599b.j().g();
                str = "b077e3ee-3f46-434b-8072-651b52817d0c";
            } else {
                if (d0.strcmp(this.f17924r, "CM") == 0) {
                    j10 = this.f28599b.j();
                    g10 = this.f28599b.j().g();
                    str = "69ddba90-bcd8-41e2-b04b-19fc5af436bd";
                }
                this.f17929w = this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g());
                this.f17926t = h2.r.d(this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g()), this.f28599b.j());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f17927u);
                String str3 = ", ";
                sb2.append(d0.strcmp(this.f17927u, "") != 0 ? "" : ", ");
                sb2.append("[\"&Imgcupon\",\"Gxvalue\",\"");
                sb2.append(d0.encodeJSON(this.f17925s));
                sb2.append("\"]");
                this.f17927u = sb2.toString();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(this.f17927u);
                sb3.append(d0.strcmp(this.f17927u, "") != 0 ? "" : ", ");
                sb3.append("[\"&Img_quitarcupon\",\"Gxvalue\",\"");
                sb3.append(d0.encodeJSON(this.f17926t));
                sb3.append("\"]");
                this.f17927u = sb3.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f17927u);
                if (d0.strcmp(this.f17927u, "") != 0) {
                    str3 = "";
                }
                sb4.append(str3);
                sb4.append("[\"&Item\",\"Gxvalue\",\"");
                sb4.append(d0.encodeJSON(d0.str(this.f17915i, 4, 0)));
                sb4.append("\"]");
                this.f17927u = sb4.toString();
                String str4 = "[" + this.f17927u + "]";
                this.f17927u = str4;
                this.f17932z.l(str4, 0);
                this.f17927u = "";
                this.f17918l++;
            }
            this.f17928v = j10.c(str, "", g10);
            this.f17925s = h2.r.d(this.f28599b.j().c(str, "", this.f28599b.j().g()), this.f28599b.j());
            this.f17929w = this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g());
            this.f17926t = h2.r.d(this.f28599b.j().c("ba818304-b3ef-4524-873a-18612565d558", "", this.f28599b.j().g()), this.f28599b.j());
            StringBuilder sb22 = new StringBuilder();
            sb22.append(this.f17927u);
            String str32 = ", ";
            sb22.append(d0.strcmp(this.f17927u, "") != 0 ? "" : ", ");
            sb22.append("[\"&Imgcupon\",\"Gxvalue\",\"");
            sb22.append(d0.encodeJSON(this.f17925s));
            sb22.append("\"]");
            this.f17927u = sb22.toString();
            StringBuilder sb32 = new StringBuilder();
            sb32.append(this.f17927u);
            sb32.append(d0.strcmp(this.f17927u, "") != 0 ? "" : ", ");
            sb32.append("[\"&Img_quitarcupon\",\"Gxvalue\",\"");
            sb32.append(d0.encodeJSON(this.f17926t));
            sb32.append("\"]");
            this.f17927u = sb32.toString();
            StringBuilder sb42 = new StringBuilder();
            sb42.append(this.f17927u);
            if (d0.strcmp(this.f17927u, "") != 0) {
            }
            sb42.append(str32);
            sb42.append("[\"&Item\",\"Gxvalue\",\"");
            sb42.append(d0.encodeJSON(d0.str(this.f17915i, 4, 0)));
            sb42.append("\"]");
            this.f17927u = sb42.toString();
            String str42 = "[" + this.f17927u + "]";
            this.f17927u = str42;
            this.f17932z.l(str42, 0);
            this.f17927u = "";
            this.f17918l++;
        }
        this.D.setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Gxprops_sdtcuponrequest(this.f17932z.Z(false));
        this.f17932z.clear();
        this.D.setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sdtcuponrequest(this.A);
        this.D.setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Fechaentrega(this.f17922p);
        this.D.setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Sucursalid(this.f17916j);
        this.D.setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Barraticket(this.f17923q);
        this.D.setgxTv_SdtCuponesSelecComponet_Level_DetailSdt_Pedidoid(this.f17919m);
        this.f17931y.setObject(this.f17920n + "gxvar_Sdtcuponrequest", this.A);
        i();
    }
}
