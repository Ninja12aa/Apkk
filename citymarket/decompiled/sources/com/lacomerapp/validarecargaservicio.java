package com.lacomerapp;

import com.genexus.SdtMessages_Message;
import com.genexus.android.core.externalobjects.PropertyTypeAPI;
import com.genexuscore.genexus.client.SdtClientStorage;
import h2.d0;
import h2.u0;
import h2.y;
import java.util.Date;

/* loaded from: classes3.dex */
public final class validarecargaservicio extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private short f22708i;

    /* renamed from: j, reason: collision with root package name */
    private int f22709j;

    /* renamed from: k, reason: collision with root package name */
    private String f22710k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f22711l;

    /* renamed from: m, reason: collision with root package name */
    private Date f22712m;

    /* renamed from: n, reason: collision with root package name */
    private Date f22713n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f22714o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f22715p;

    /* renamed from: q, reason: collision with root package name */
    private String f22716q;

    /* renamed from: r, reason: collision with root package name */
    private String f22717r;

    /* renamed from: s, reason: collision with root package name */
    private String f22718s;

    /* renamed from: t, reason: collision with root package name */
    private h2.p f22719t;

    /* renamed from: u, reason: collision with root package name */
    private boolean[] f22720u;

    /* renamed from: v, reason: collision with root package name */
    private h2.p f22721v;

    public validarecargaservicio(int i10) {
        super(i10, new u0(validarecargaservicio.class), "");
    }

    private void k(String str, boolean[] zArr) {
        this.f22716q = str;
        this.f22720u = zArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        boolean[] zArr = {false};
        j(hVar.k(PropertyTypeAPI.PROPERTY_KEY), zArr);
        hVar.b("IsRecarga", d0.trim(d0.booltostr(zArr[0])));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22720u[0] = this.f22714o;
        h();
        g();
    }

    public void j(String str, boolean[] zArr) {
        k(str, zArr);
    }

    public void l() {
        this.f22717r = "";
        this.f22712m = d0.resetTime(d0.nullDate());
        this.f22713n = d0.resetTime(d0.nullDate());
        this.f22718s = "";
        this.f22710k = "";
        this.f22711l = new String[1];
        this.f22721v = new h2.p(SdtMessages_Message.class, "Message", "GeneXus", this.f28598a);
        this.f22719t = new h2.p(SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem.class, "SDTValidaRecargaServicioItem", "LaComerApp_PerfHorario", this.f28598a);
    }

    protected void m() {
        String k10 = new SdtClientStorage(this.f28598a, this.f28599b).k(this.f22716q);
        this.f22717r = k10;
        if (d0.strcmp("", k10) != 0) {
            this.f22712m = this.f28600c.ctot(this.f22717r, 3);
            this.f22713n = d0.nowms();
            if (d0.dateCompare(d0.resetTime(d0.resetTime(this.f22712m)), d0.resetTime(d0.resetTime(this.f22713n)))) {
                String str = this.f22718s;
                this.f22710k = str;
                this.f22711l[0] = str;
                new lpropiedad_001cs(this.f28598a, this.f28599b).k("VALIDARECARGASERVICIO", false, 60, this.f22711l);
                String str2 = this.f22711l[0];
                this.f22710k = str2;
                this.f22718s = str2;
                this.f22715p = this.f22719t.H(str2, this.f22721v);
                if (this.f22719t.size() > 0) {
                    this.f22708i = (short) 1;
                    while (true) {
                        if (this.f22708i > this.f22719t.size()) {
                            break;
                        }
                        if (d0.strcmp(((SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem) this.f22719t.elementAt(this.f22708i - 1)).getgxTv_SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem_K(), this.f22716q) == 0) {
                            this.f22709j = ((SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem) this.f22719t.elementAt(this.f22708i - 1)).getgxTv_SdtSDTValidaRecargaServicio_SDTValidaRecargaServicioItem_V();
                            break;
                        }
                        this.f22708i = (short) (this.f22708i + 1);
                    }
                }
                if (this.f22709j <= 0) {
                    this.f22709j = 480;
                }
                int i10 = this.f22709j;
                this.f22709j = i10 * (-1);
                Date dtadd = d0.dtadd(this.f22713n, i10 * (-60));
                this.f22713n = dtadd;
                if (!this.f22712m.before(dtadd)) {
                    this.f22714o = false;
                    i();
                }
            }
        }
        this.f22714o = true;
        i();
    }
}
