package com.lacomerapp;

import com.genexuscore.genexus.client.SdtClientStorage;
import h2.b0;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class cmptsuscripcionplanes_level_detail extends y implements b2.g {
    private String A;
    private SdtcmptSuscripcionPlanes_Level_DetailSdt[] B;
    private b2.b C;
    private b0 D;
    private b0 E;
    private h2.p F;
    private SdtcmptSuscripcionPlanes_Level_DetailSdt G;

    /* renamed from: i, reason: collision with root package name */
    private short f17802i;

    /* renamed from: j, reason: collision with root package name */
    private short f17803j;

    /* renamed from: k, reason: collision with root package name */
    private int f17804k;

    /* renamed from: l, reason: collision with root package name */
    private int f17805l;

    /* renamed from: m, reason: collision with root package name */
    private int f17806m;

    /* renamed from: n, reason: collision with root package name */
    private String f17807n;

    /* renamed from: o, reason: collision with root package name */
    private String f17808o;

    /* renamed from: p, reason: collision with root package name */
    private String f17809p;

    /* renamed from: q, reason: collision with root package name */
    private String f17810q;

    /* renamed from: r, reason: collision with root package name */
    private String f17811r;

    /* renamed from: s, reason: collision with root package name */
    private String f17812s;

    /* renamed from: t, reason: collision with root package name */
    private String f17813t;

    /* renamed from: u, reason: collision with root package name */
    private String f17814u;

    /* renamed from: v, reason: collision with root package name */
    private String f17815v;

    /* renamed from: w, reason: collision with root package name */
    private String f17816w;

    /* renamed from: x, reason: collision with root package name */
    private String f17817x;

    /* renamed from: y, reason: collision with root package name */
    private String f17818y;

    /* renamed from: z, reason: collision with root package name */
    private String f17819z;

    public cmptsuscripcionplanes_level_detail(int i10) {
        super(i10, new u0(cmptsuscripcionplanes_level_detail.class), "");
    }

    private void k(short s10, short s11, String str, int i10, SdtcmptSuscripcionPlanes_Level_DetailSdt[] sdtcmptSuscripcionPlanes_Level_DetailSdtArr) {
        this.f17802i = s10;
        this.f17803j = s11;
        this.f17815v = str;
        this.f17804k = i10;
        this.B = sdtcmptSuscripcionPlanes_Level_DetailSdtArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtcmptSuscripcionPlanes_Level_DetailSdt[] sdtcmptSuscripcionPlanes_Level_DetailSdtArr = {new SdtcmptSuscripcionPlanes_Level_DetailSdt()};
        j((short) d0.lval(hVar.k("idSucursal")), (short) d0.lval(hVar.k("Layout")), hVar.k("arraySuscripcionesJSON"), (int) d0.lval(hVar.k("gxid")), sdtcmptSuscripcionPlanes_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "cmptSuscripcionPlanes_Level_Detail", null);
        SdtcmptSuscripcionPlanes_Level_DetailSdt sdtcmptSuscripcionPlanes_Level_DetailSdt = sdtcmptSuscripcionPlanes_Level_DetailSdtArr[0];
        if (sdtcmptSuscripcionPlanes_Level_DetailSdt != null) {
            sdtcmptSuscripcionPlanes_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.B[0] = this.G;
        h();
        g();
    }

    public void j(short s10, short s11, String str, int i10, SdtcmptSuscripcionPlanes_Level_DetailSdt[] sdtcmptSuscripcionPlanes_Level_DetailSdtArr) {
        k(s10, s11, str, i10, sdtcmptSuscripcionPlanes_Level_DetailSdtArr);
    }

    public void l() {
        this.G = new SdtcmptSuscripcionPlanes_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f17807n = "";
        this.C = b2.a.f5233a.k();
        this.F = new h2.p(SdtcSuscripciones.class, "cSuscripciones", "LaComerApp_PerfHorario", this.f28598a);
        this.f17816w = "";
        this.f17817x = "";
        this.f17808o = "";
        this.f17818y = "";
        this.f17809p = "";
        this.f17810q = "";
        this.f17811r = "";
        this.f17812s = "";
        this.f17813t = "";
        this.f17814u = "";
        this.f17819z = "";
        this.A = "";
        this.D = new b0(String.class, "internal", "");
        this.E = new b0(String.class, "internal", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x02c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m() {
        StringBuilder sb2;
        String str;
        short s10;
        StringBuilder sb3;
        String str2;
        String str3 = "gxid_" + d0.str(this.f17804k, 8, 0);
        this.f17807n = str3;
        if (d0.strcmp(this.C.b(str3), "") == 0) {
            this.C.setObject(this.f17807n + "gxvar_Csuscripciones", this.F);
            this.C.c(this.f17807n, "true");
        } else {
            this.F = (h2.p) this.C.getObject(this.f17807n + "gxvar_Csuscripciones");
        }
        this.F.H(this.f17815v, null);
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k("Formato");
        this.f17816w = k10;
        this.f17817x = k10;
        this.f17805l = 1;
        while (this.f17805l <= this.F.size()) {
            h2.p pVar = this.F;
            pVar.D((SdtcSuscripciones) pVar.elementAt(this.f17805l - 1));
            String str4 = ", ";
            if (d0.strcmp(this.f17817x, "LC") == 0) {
                this.f17808o = "BtnSuscripcionLC";
                sb2 = new StringBuilder();
                sb2.append(this.f17818y);
                sb2.append(d0.strcmp(this.f17818y, "") == 0 ? "" : ", ");
                sb2.append("[\"Btnpagar\",\"Class\",\"");
                str = this.f17808o;
            } else if (d0.strcmp(this.f17817x, "CM") == 0) {
                this.f17809p = "BtnSuscripcionC";
                sb2 = new StringBuilder();
                sb2.append(this.f17818y);
                sb2.append(d0.strcmp(this.f17818y, "") == 0 ? "" : ", ");
                sb2.append("[\"Btnpagar\",\"Class\",\"");
                str = this.f17809p;
            } else {
                if (d0.strcmp(this.f17817x, "F") == 0) {
                    this.f17810q = "BtnSuscripcionF";
                    sb2 = new StringBuilder();
                    sb2.append(this.f17818y);
                    sb2.append(d0.strcmp(this.f17818y, "") == 0 ? "" : ", ");
                    sb2.append("[\"Btnpagar\",\"Class\",\"");
                    str = this.f17810q;
                }
                s10 = this.f17803j;
                if (s10 != 1) {
                    this.f17811r = "layout_planes";
                    sb3 = new StringBuilder();
                    sb3.append(this.f17818y);
                    sb3.append(d0.strcmp(this.f17818y, "") == 0 ? "" : ", ");
                    sb3.append("[\"Gridmembresias\",\"Itemlayout\",\"");
                    str2 = this.f17811r;
                } else if (s10 == 2) {
                    this.f17812s = "layout_beneficios";
                    sb3 = new StringBuilder();
                    sb3.append(this.f17818y);
                    sb3.append(d0.strcmp(this.f17818y, "") == 0 ? "" : ", ");
                    sb3.append("[\"Gridmembresias\",\"Itemlayout\",\"");
                    str2 = this.f17812s;
                } else {
                    this.f17813t = "layout_planes";
                    sb3 = new StringBuilder();
                    sb3.append(this.f17818y);
                    sb3.append(d0.strcmp(this.f17818y, "") == 0 ? "" : ", ");
                    sb3.append("[\"Gridmembresias\",\"Itemlayout\",\"");
                    str2 = this.f17813t;
                }
                sb3.append(d0.encodeJSON(str2));
                sb3.append("\"]");
                this.f17818y = sb3.toString();
                this.f17814u = "$" + d0.trim(d0.str(((SdtcSuscripciones) this.F.E()).getgxTv_SdtcSuscripciones_Precio(), 10, 2));
                StringBuilder sb4 = new StringBuilder();
                sb4.append(this.f17818y);
                sb4.append(d0.strcmp(this.f17818y, "") != 0 ? "" : ", ");
                sb4.append("[\"Textprecio\",\"Caption\",\"");
                sb4.append(d0.encodeJSON(this.f17814u));
                sb4.append("\"]");
                this.f17818y = sb4.toString();
                this.f17806m = 1;
                while (this.f17806m <= ((SdtcSuscripciones) this.F.E()).getgxTv_SdtcSuscripciones_Beneficios().size()) {
                    ((SdtcSuscripciones) this.F.E()).getgxTv_SdtcSuscripciones_Beneficios().D((String) ((SdtcSuscripciones) this.F.E()).getgxTv_SdtcSuscripciones_Beneficios().elementAt(this.f17806m - 1));
                    this.f17819z = (String) ((SdtcSuscripciones) this.F.E()).getgxTv_SdtcSuscripciones_Beneficios().E();
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(this.A);
                    sb5.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb5.append("[\"Textblock1\",\"Caption\",\"");
                    sb5.append(d0.encodeJSON(this.f17819z));
                    sb5.append("\"]");
                    this.A = sb5.toString();
                    String str5 = "[" + this.A + "]";
                    this.A = str5;
                    this.D.l(str5, 0);
                    this.A = "";
                    this.f17806m++;
                }
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.f17818y);
                if (d0.strcmp(this.f17818y, "") != 0) {
                    str4 = "";
                }
                sb6.append(str4);
                sb6.append("[\"Grid2\",\"Gxprops\",\"");
                sb6.append(d0.encodeJSON(this.D.Z(false)));
                sb6.append("\"]");
                this.f17818y = sb6.toString();
                this.D.clear();
                String str6 = "[" + this.f17818y + "]";
                this.f17818y = str6;
                this.E.l(str6, 0);
                this.f17818y = "";
                this.f17805l++;
            }
            sb2.append(d0.encodeJSON(str));
            sb2.append("\"]");
            this.f17818y = sb2.toString();
            s10 = this.f17803j;
            if (s10 != 1) {
            }
            sb3.append(d0.encodeJSON(str2));
            sb3.append("\"]");
            this.f17818y = sb3.toString();
            this.f17814u = "$" + d0.trim(d0.str(((SdtcSuscripciones) this.F.E()).getgxTv_SdtcSuscripciones_Precio(), 10, 2));
            StringBuilder sb42 = new StringBuilder();
            sb42.append(this.f17818y);
            sb42.append(d0.strcmp(this.f17818y, "") != 0 ? "" : ", ");
            sb42.append("[\"Textprecio\",\"Caption\",\"");
            sb42.append(d0.encodeJSON(this.f17814u));
            sb42.append("\"]");
            this.f17818y = sb42.toString();
            this.f17806m = 1;
            while (this.f17806m <= ((SdtcSuscripciones) this.F.E()).getgxTv_SdtcSuscripciones_Beneficios().size()) {
            }
            StringBuilder sb62 = new StringBuilder();
            sb62.append(this.f17818y);
            if (d0.strcmp(this.f17818y, "") != 0) {
            }
            sb62.append(str4);
            sb62.append("[\"Grid2\",\"Gxprops\",\"");
            sb62.append(d0.encodeJSON(this.D.Z(false)));
            sb62.append("\"]");
            this.f17818y = sb62.toString();
            this.D.clear();
            String str62 = "[" + this.f17818y + "]";
            this.f17818y = str62;
            this.E.l(str62, 0);
            this.f17818y = "";
            this.f17805l++;
        }
        this.G.setgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Gxprops_csuscripciones(this.E.Z(false));
        this.E.clear();
        this.G.setgxTv_SdtcmptSuscripcionPlanes_Level_DetailSdt_Csuscripciones(this.F);
        this.C.setObject(this.f17807n + "gxvar_Csuscripciones", this.F);
        i();
    }
}
