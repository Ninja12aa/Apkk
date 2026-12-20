package com.lacomerapp;

import com.genexus.android.websockets.WebSocketClient;
import com.google.maps.android.BuildConfig;
import h2.d0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class sdinfoaccordeon_level_detail extends y implements b2.g {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private String F;
    private String G;
    private String H;
    private b2.h I;
    private b2.h J;
    private b2.d K;
    private SdtSDInfoAccordeon_Level_DetailSdt[] L;
    private b2.b M;
    private h2.p N;
    private h2.p O;
    private SdtSDTListaAccord_SDTListaAccordItem P;
    private SdtSDTDetalleAccordeon Q;
    private SdtSDTDetalleAccordeon R;
    private SdtSDTDetalleAccordeon[] S;
    private SdtSDInfoAccordeon_Level_DetailSdt T;

    /* renamed from: i, reason: collision with root package name */
    private short f21134i;

    /* renamed from: j, reason: collision with root package name */
    private short f21135j;

    /* renamed from: k, reason: collision with root package name */
    private short f21136k;

    /* renamed from: l, reason: collision with root package name */
    private short f21137l;

    /* renamed from: m, reason: collision with root package name */
    private int f21138m;

    /* renamed from: n, reason: collision with root package name */
    private long f21139n;

    /* renamed from: o, reason: collision with root package name */
    private long f21140o;

    /* renamed from: p, reason: collision with root package name */
    private String f21141p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f21142q;

    /* renamed from: r, reason: collision with root package name */
    private String f21143r;

    /* renamed from: s, reason: collision with root package name */
    private String f21144s;

    /* renamed from: t, reason: collision with root package name */
    private String f21145t;

    /* renamed from: u, reason: collision with root package name */
    private String f21146u;

    /* renamed from: v, reason: collision with root package name */
    private String f21147v;

    /* renamed from: w, reason: collision with root package name */
    private String f21148w;

    /* renamed from: x, reason: collision with root package name */
    private String f21149x;

    /* renamed from: y, reason: collision with root package name */
    private String f21150y;

    /* renamed from: z, reason: collision with root package name */
    private String f21151z;

    public sdinfoaccordeon_level_detail(int i10) {
        super(i10, new u0(sdinfoaccordeon_level_detail.class), "");
    }

    private void n(String str, long j10, long j11, int i10, SdtSDInfoAccordeon_Level_DetailSdt[] sdtSDInfoAccordeon_Level_DetailSdtArr) {
        this.f21144s = str;
        this.f21139n = j10;
        this.f21140o = j11;
        this.f21138m = i10;
        this.L = sdtSDInfoAccordeon_Level_DetailSdtArr;
        o();
        p();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        SdtSDInfoAccordeon_Level_DetailSdt[] sdtSDInfoAccordeon_Level_DetailSdtArr = {new SdtSDInfoAccordeon_Level_DetailSdt()};
        m(hVar.k("artEan"), d0.lval(hVar.k("departamentoId")), d0.lval(hVar.k("SuccId")), (int) d0.lval(hVar.k("gxid")), sdtSDInfoAccordeon_Level_DetailSdtArr);
        b2.d j10 = b2.a.f5233a.j("", "SDInfoAccordeon_Level_Detail", null);
        SdtSDInfoAccordeon_Level_DetailSdt sdtSDInfoAccordeon_Level_DetailSdt = sdtSDInfoAccordeon_Level_DetailSdtArr[0];
        if (sdtSDInfoAccordeon_Level_DetailSdt != null) {
            sdtSDInfoAccordeon_Level_DetailSdt.sdttoentity(j10);
        }
        hVar.b("Gx_Output", j10);
        return true;
    }

    protected void h() {
    }

    public void i() {
        StringBuilder sb2;
        String str;
        this.f21142q = false;
        this.R = this.Q;
        b2.h m10 = b2.a.f5233a.m();
        this.I = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim(d0.str((short) this.f21140o, 4, 0)));
        this.I.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(this.f21144s));
        this.I.b("2", d0.trim(d0.str((short) this.f21139n, 4, 0)));
        this.S[0] = this.R;
        b2.h c10 = b2.a.f5233a.c("obtenerdetallefichaarticulo", this.I);
        this.J = c10;
        if (c10 != null) {
            b2.d dVar = (b2.d) c10.a(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
            this.K = dVar;
            if (dVar != null) {
                if (this.R == null) {
                    this.R = new SdtSDTDetalleAccordeon(this.f28598a, this.f28599b);
                }
                this.R.entitytosdt(this.K);
            }
        }
        SdtSDTDetalleAccordeon sdtSDTDetalleAccordeon = this.R;
        this.Q = sdtSDTDetalleAccordeon;
        this.O = sdtSDTDetalleAccordeon.getgxTv_SdtSDTDetalleAccordeon_Listitem();
        h2.p pVar = this.Q.getgxTv_SdtSDTDetalleAccordeon_Sellos();
        this.N = pVar;
        short size = (short) pVar.size();
        this.f21134i = size;
        if (size == 0) {
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            str = "[\"Tbsellos\",\"Visible\",\"0\"]";
        } else if (size == 1) {
            String str2 = ((SdtSDTSelloImg_SDTSelloImgItem) this.N.elementAt(0)).getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url();
            this.B = str2;
            this.C = d0.trim(str2);
            this.f21150y = h2.r.d(d0.trim(this.B), this.f28599b.j());
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            str = "[\"Tbunicosello\",\"Visible\",\"1\"]";
        } else if (size == 2) {
            String str3 = ((SdtSDTSelloImg_SDTSelloImgItem) this.N.elementAt(0)).getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url();
            this.B = str3;
            this.D = d0.trim(str3);
            this.f21148w = h2.r.d(d0.trim(this.B), this.f28599b.j());
            String str4 = ((SdtSDTSelloImg_SDTSelloImgItem) this.N.elementAt(1)).getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url();
            this.B = str4;
            this.E = d0.trim(str4);
            this.f21149x = h2.r.d(d0.trim(this.B), this.f28599b.j());
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            str = "[\"Tbparsellos\",\"Visible\",\"1\"]";
        } else if (size == 3) {
            String str5 = ((SdtSDTSelloImg_SDTSelloImgItem) this.N.elementAt(0)).getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url();
            this.B = str5;
            this.F = d0.trim(str5);
            this.f21145t = h2.r.d(d0.trim(this.B), this.f28599b.j());
            String str6 = ((SdtSDTSelloImg_SDTSelloImgItem) this.N.elementAt(1)).getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url();
            this.B = str6;
            this.G = d0.trim(str6);
            this.f21146u = h2.r.d(d0.trim(this.B), this.f28599b.j());
            String str7 = ((SdtSDTSelloImg_SDTSelloImgItem) this.N.elementAt(2)).getgxTv_SdtSDTSelloImg_SDTSelloImgItem_Url();
            this.B = str7;
            this.H = d0.trim(str7);
            this.f21147v = h2.r.d(d0.trim(this.B), this.f28599b.j());
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            str = "[\"Tbtriosellos\",\"Visible\",\"1\"]";
        } else {
            if (size <= 3) {
                return;
            }
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            str = "[\"Gdsellos\",\"Visible\",\"1\"]";
        }
        sb2.append(str);
        this.A = sb2.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0caf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j() {
        StringBuilder sb2;
        String str;
        StringBuilder sb3;
        this.f21142q = false;
        if (d0.strcmp(this.Q.getgxTv_SdtSDTDetalleAccordeon_Nombre(), BuildConfig.TRAVIS) == 0) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append(this.A);
            sb4.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            sb4.append("[\"Ctlproducto_nombre\",\"Visible\",\"0\"]");
            this.A = sb4.toString();
        }
        if (d0.strcmp(this.Q.getgxTv_SdtSDTDetalleAccordeon_Marca(), BuildConfig.TRAVIS) == 0) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append(this.A);
            sb5.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            sb5.append("[\"Ctlmarca\",\"Visible\",\"0\"]");
            this.A = sb5.toString();
        }
        if (d0.strcmp(this.Q.getgxTv_SdtSDTDetalleAccordeon_Hechoen(), BuildConfig.TRAVIS) == 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(this.A);
            sb6.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            sb6.append("[\"Ctlcontenidoneto\",\"Visible\",\"0\"]");
            this.A = sb6.toString();
        }
        if (d0.strcmp(this.Q.getgxTv_SdtSDTDetalleAccordeon_Contenidoneto(), BuildConfig.TRAVIS) == 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(this.A);
            sb7.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            sb7.append("[\"Tbcontenidoneto\",\"Visible\",\"0\"]");
            this.A = sb7.toString();
        }
        short size = (short) this.O.size();
        this.f21135j = size;
        if (size > 0) {
            if (size == 1) {
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(0);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb8 = new StringBuilder();
                sb8.append(this.A);
                sb8.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb8.append("[\"Cmp_acc1\",\"Object\",\"sd:sdaccordeon?");
                sb8.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb8.append(",");
                sb8.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb8.append(",");
                sb8.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb8.append(",");
                sb8.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb8.append(",");
                sb8.append(d0.URLEncode(d0.booltostr(true)));
                sb8.append("\"]");
                this.A = sb8.toString();
                sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb3.append("[\"Cmp_acc1\",\"Visible\",\"1\"]");
            } else if (size == 2) {
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(0);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb9 = new StringBuilder();
                sb9.append(this.A);
                sb9.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb9.append("[\"Cmp_acc1\",\"Object\",\"sd:sdaccordeon?");
                sb9.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb9.append(",");
                sb9.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb9.append(",");
                sb9.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb9.append(",");
                sb9.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb9.append(",");
                sb9.append(d0.URLEncode(d0.booltostr(true)));
                sb9.append("\"]");
                this.A = sb9.toString();
                StringBuilder sb10 = new StringBuilder();
                sb10.append(this.A);
                sb10.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb10.append("[\"Cmp_acc1\",\"Visible\",\"1\"]");
                this.A = sb10.toString();
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(1);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb11 = new StringBuilder();
                sb11.append(this.A);
                sb11.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb11.append("[\"Cmp_acc2\",\"Object\",\"sd:sdaccordeon?");
                sb11.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb11.append(",");
                sb11.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb11.append(",");
                sb11.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb11.append(",");
                sb11.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb11.append(",");
                sb11.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                sb11.append("\"]");
                this.A = sb11.toString();
                sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb3.append("[\"Cmp_acc2\",\"Visible\",\"1\"]");
            } else if (size == 3) {
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(0);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb12 = new StringBuilder();
                sb12.append(this.A);
                sb12.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb12.append("[\"Cmp_acc1\",\"Object\",\"sd:sdaccordeon?");
                sb12.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb12.append(",");
                sb12.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb12.append(",");
                sb12.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb12.append(",");
                sb12.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb12.append(",");
                sb12.append(d0.URLEncode(d0.booltostr(true)));
                sb12.append("\"]");
                this.A = sb12.toString();
                StringBuilder sb13 = new StringBuilder();
                sb13.append(this.A);
                sb13.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb13.append("[\"Cmp_acc1\",\"Visible\",\"1\"]");
                this.A = sb13.toString();
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(1);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb14 = new StringBuilder();
                sb14.append(this.A);
                sb14.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb14.append("[\"Cmp_acc2\",\"Object\",\"sd:sdaccordeon?");
                sb14.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb14.append(",");
                sb14.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb14.append(",");
                sb14.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb14.append(",");
                sb14.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb14.append(",");
                sb14.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                sb14.append("\"]");
                this.A = sb14.toString();
                StringBuilder sb15 = new StringBuilder();
                sb15.append(this.A);
                sb15.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb15.append("[\"Cmp_acc2\",\"Visible\",\"1\"]");
                this.A = sb15.toString();
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(2);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb16 = new StringBuilder();
                sb16.append(this.A);
                sb16.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb16.append("[\"Cmp_acc3\",\"Object\",\"sd:sdaccordeon?");
                sb16.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb16.append(",");
                sb16.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb16.append(",");
                sb16.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb16.append(",");
                sb16.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb16.append(",");
                sb16.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                sb16.append("\"]");
                this.A = sb16.toString();
                sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb3.append("[\"Cmp_acc3\",\"Visible\",\"1\"]");
            } else if (size == 4) {
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(0);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb17 = new StringBuilder();
                sb17.append(this.A);
                sb17.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb17.append("[\"Cmp_acc1\",\"Object\",\"sd:sdaccordeon?");
                sb17.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb17.append(",");
                sb17.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb17.append(",");
                sb17.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb17.append(",");
                sb17.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb17.append(",");
                sb17.append(d0.URLEncode(d0.booltostr(true)));
                sb17.append("\"]");
                this.A = sb17.toString();
                StringBuilder sb18 = new StringBuilder();
                sb18.append(this.A);
                sb18.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb18.append("[\"Cmp_acc1\",\"Visible\",\"1\"]");
                this.A = sb18.toString();
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(1);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb19 = new StringBuilder();
                sb19.append(this.A);
                sb19.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb19.append("[\"Cmp_acc2\",\"Object\",\"sd:sdaccordeon?");
                sb19.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb19.append(",");
                sb19.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb19.append(",");
                sb19.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb19.append(",");
                sb19.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb19.append(",");
                sb19.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                sb19.append("\"]");
                this.A = sb19.toString();
                StringBuilder sb20 = new StringBuilder();
                sb20.append(this.A);
                sb20.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb20.append("[\"Cmp_acc2\",\"Visible\",\"1\"]");
                this.A = sb20.toString();
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(2);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb21 = new StringBuilder();
                sb21.append(this.A);
                sb21.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb21.append("[\"Cmp_acc3\",\"Object\",\"sd:sdaccordeon?");
                sb21.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb21.append(",");
                sb21.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb21.append(",");
                sb21.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb21.append(",");
                sb21.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb21.append(",");
                sb21.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                sb21.append("\"]");
                this.A = sb21.toString();
                StringBuilder sb22 = new StringBuilder();
                sb22.append(this.A);
                sb22.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb22.append("[\"Cmp_acc3\",\"Visible\",\"1\"]");
                this.A = sb22.toString();
                this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(3);
                k();
                if (this.f21142q) {
                    return;
                }
                this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                StringBuilder sb23 = new StringBuilder();
                sb23.append(this.A);
                sb23.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb23.append("[\"Cmp_acc4\",\"Object\",\"sd:sdaccordeon?");
                sb23.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                sb23.append(",");
                sb23.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                sb23.append(",");
                sb23.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                sb23.append(",");
                sb23.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                sb23.append(",");
                sb23.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                sb23.append("\"]");
                this.A = sb23.toString();
                sb3 = new StringBuilder();
                sb3.append(this.A);
                sb3.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                sb3.append("[\"Cmp_acc4\",\"Visible\",\"1\"]");
            } else {
                if (size >= 5) {
                    this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(0);
                    k();
                    if (this.f21142q) {
                        return;
                    }
                    this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                    StringBuilder sb24 = new StringBuilder();
                    sb24.append(this.A);
                    sb24.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb24.append("[\"Cmp_acc1\",\"Object\",\"sd:sdaccordeon?");
                    sb24.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                    sb24.append(",");
                    sb24.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                    sb24.append(",");
                    sb24.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                    sb24.append(",");
                    sb24.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                    sb24.append(",");
                    sb24.append(d0.URLEncode(d0.booltostr(true)));
                    sb24.append("\"]");
                    this.A = sb24.toString();
                    StringBuilder sb25 = new StringBuilder();
                    sb25.append(this.A);
                    sb25.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb25.append("[\"Cmp_acc1\",\"Visible\",\"1\"]");
                    this.A = sb25.toString();
                    this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(1);
                    k();
                    if (this.f21142q) {
                        return;
                    }
                    this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                    StringBuilder sb26 = new StringBuilder();
                    sb26.append(this.A);
                    sb26.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb26.append("[\"Cmp_acc2\",\"Object\",\"sd:sdaccordeon?");
                    sb26.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                    sb26.append(",");
                    sb26.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                    sb26.append(",");
                    sb26.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                    sb26.append(",");
                    sb26.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                    sb26.append(",");
                    sb26.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                    sb26.append("\"]");
                    this.A = sb26.toString();
                    StringBuilder sb27 = new StringBuilder();
                    sb27.append(this.A);
                    sb27.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb27.append("[\"Cmp_acc2\",\"Visible\",\"1\"]");
                    this.A = sb27.toString();
                    this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(2);
                    k();
                    if (this.f21142q) {
                        return;
                    }
                    this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                    StringBuilder sb28 = new StringBuilder();
                    sb28.append(this.A);
                    sb28.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb28.append("[\"Cmp_acc3\",\"Object\",\"sd:sdaccordeon?");
                    sb28.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                    sb28.append(",");
                    sb28.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                    sb28.append(",");
                    sb28.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                    sb28.append(",");
                    sb28.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                    sb28.append(",");
                    sb28.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                    sb28.append("\"]");
                    this.A = sb28.toString();
                    StringBuilder sb29 = new StringBuilder();
                    sb29.append(this.A);
                    sb29.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb29.append("[\"Cmp_acc3\",\"Visible\",\"1\"]");
                    this.A = sb29.toString();
                    this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(3);
                    k();
                    if (this.f21142q) {
                        return;
                    }
                    this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                    StringBuilder sb30 = new StringBuilder();
                    sb30.append(this.A);
                    sb30.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb30.append("[\"Cmp_acc4\",\"Object\",\"sd:sdaccordeon?");
                    sb30.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                    sb30.append(",");
                    sb30.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                    sb30.append(",");
                    sb30.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                    sb30.append(",");
                    sb30.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                    sb30.append(",");
                    sb30.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                    sb30.append("\"]");
                    this.A = sb30.toString();
                    StringBuilder sb31 = new StringBuilder();
                    sb31.append(this.A);
                    sb31.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb31.append("[\"Cmp_acc4\",\"Visible\",\"1\"]");
                    this.A = sb31.toString();
                    this.P = (SdtSDTListaAccord_SDTListaAccordItem) this.O.elementAt(4);
                    k();
                    if (this.f21142q) {
                        return;
                    }
                    this.f21143r = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Listatributos().Z(false);
                    StringBuilder sb32 = new StringBuilder();
                    sb32.append(this.A);
                    sb32.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb32.append("[\"Cmp_acc5\",\"Object\",\"sd:sdaccordeon?");
                    sb32.append(d0.URLEncode(d0.rtrim(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Descripcion())));
                    sb32.append(",");
                    sb32.append(d0.URLEncode(d0.rtrim(this.f21143r)));
                    sb32.append(",");
                    sb32.append(d0.URLEncode(d0.ltrim(d0.str(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo(), 4, 0))));
                    sb32.append(",");
                    sb32.append(d0.URLEncode(d0.ltrim(d0.str(this.f21136k, 4, 0))));
                    sb32.append(",");
                    sb32.append(d0.URLEncode(d0.booltostr(this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Collapsable())));
                    sb32.append("\"]");
                    this.A = sb32.toString();
                    sb3 = new StringBuilder();
                    sb3.append(this.A);
                    sb3.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                    sb3.append("[\"Cmp_acc5\",\"Visible\",\"1\"]");
                }
                sb2 = new StringBuilder();
                sb2.append(this.A);
                sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
                str = "[\"Tbaccordeons\",\"Visible\",\"1\"]";
            }
            this.A = sb3.toString();
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            str = "[\"Tbaccordeons\",\"Visible\",\"1\"]";
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.A);
            sb2.append(d0.strcmp(this.A, "") == 0 ? "" : ", ");
            str = "[\"Tbaccordeons\",\"Visible\",\"0\"]";
        }
        sb2.append(str);
        this.A = sb2.toString();
    }

    public void k() {
        this.f21142q = false;
        short s10 = this.P.getgxTv_SdtSDTListaAccord_SDTListaAccordItem_Tipo();
        this.f21137l = s10;
        if (s10 == 1) {
            this.f21136k = (short) 3;
        } else if (s10 == 2 || s10 == 3 || s10 != 4) {
            this.f21136k = (short) 1;
        } else {
            this.f21136k = (short) 2;
        }
    }

    protected void l() {
        this.L[0] = this.T;
        h();
        g();
    }

    public void m(String str, long j10, long j11, int i10, SdtSDInfoAccordeon_Level_DetailSdt[] sdtSDInfoAccordeon_Level_DetailSdtArr) {
        n(str, j10, j11, i10, sdtSDInfoAccordeon_Level_DetailSdtArr);
    }

    public void o() {
        this.T = new SdtSDInfoAccordeon_Level_DetailSdt(this.f28598a, this.f28599b);
        this.f21141p = "";
        this.M = b2.a.f5233a.k();
        this.N = new h2.p(SdtSDTSelloImg_SDTSelloImgItem.class, "SDTSelloImgItem", "LaComerApp_PerfHorario", this.f28598a);
        this.Q = new SdtSDTDetalleAccordeon(this.f28598a, this.f28599b);
        this.f21145t = "";
        this.f21146u = "";
        this.f21147v = "";
        this.f21148w = "";
        this.f21149x = "";
        this.f21150y = "";
        this.C = "";
        this.D = "";
        this.E = "";
        this.F = "";
        this.G = "";
        this.H = "";
        this.f21151z = "";
        this.A = "";
        this.R = new SdtSDTDetalleAccordeon(this.f28598a, this.f28599b);
        this.S = new SdtSDTDetalleAccordeon[1];
        this.O = new h2.p(SdtSDTListaAccord_SDTListaAccordItem.class, "SDTListaAccordItem", "LaComerApp_PerfHorario", this.f28598a);
        this.B = "";
        this.P = new SdtSDTListaAccord_SDTListaAccordItem(this.f28598a, this.f28599b);
        this.f21143r = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0056, code lost:
    
        if (r12.f21142q != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void p() {
        String str = "gxid_" + d0.str(this.f21138m, 8, 0);
        this.f21141p = str;
        if (d0.strcmp(this.M.b(str), "") == 0) {
            if (d0.strcmp("", this.f21144s) != 0) {
                i();
                if (!this.f21142q) {
                    j();
                }
                this.f21142q = true;
                l();
            }
            this.M.setObject(this.f21141p + "gxvar_Listasellos", this.N);
            this.M.setObject(this.f21141p + "gxvar_Sdtdetalleaccordeon", this.Q);
            this.M.c(this.f21141p + "gxvar_Img4", this.f21145t);
            this.M.c(this.f21141p + "gxvar_Img5", this.f21146u);
            this.M.c(this.f21141p + "gxvar_Img6", this.f21147v);
            this.M.c(this.f21141p + "gxvar_Img2", this.f21148w);
            this.M.c(this.f21141p + "gxvar_Img3", this.f21149x);
            this.M.c(this.f21141p + "gxvar_Img1", this.f21150y);
            this.M.c(this.f21141p, "true");
        } else {
            this.Q = (SdtSDTDetalleAccordeon) this.M.getObject(this.f21141p + "gxvar_Sdtdetalleaccordeon");
            this.N = (h2.p) this.M.getObject(this.f21141p + "gxvar_Listasellos");
            this.f21150y = this.M.b(this.f21141p + "gxvar_Img1");
            this.C = "";
            this.f21148w = this.M.b(this.f21141p + "gxvar_Img2");
            this.D = "";
            this.f21149x = this.M.b(this.f21141p + "gxvar_Img3");
            this.E = "";
            this.f21145t = this.M.b(this.f21141p + "gxvar_Img4");
            this.F = "";
            this.f21146u = this.M.b(this.f21141p + "gxvar_Img5");
            this.G = "";
            this.f21147v = this.M.b(this.f21141p + "gxvar_Img6");
            this.H = "";
        }
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Listasellos(this.N);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Sdtdetalleaccordeon(this.Q);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img4(this.F);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img4_gxi(this.f21145t);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img5(this.G);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img5_gxi(this.f21146u);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img6(this.H);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img6_gxi(this.f21147v);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img2(this.D);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img2_gxi(this.f21148w);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img3(this.E);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img3_gxi(this.f21149x);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img1(this.C);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Img1_gxi(this.f21150y);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Descripcion(this.f21151z);
        this.T.setgxTv_SdtSDInfoAccordeon_Level_DetailSdt_Gxdynprop("[ " + this.A + " ]");
        this.A = "";
        l();
    }
}
