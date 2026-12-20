package com.lacomerapp.mobile;

import b2.g;
import b2.h;
import com.genexus.android.websockets.WebSocketClient;
import h2.d0;
import h2.k;
import h2.u0;
import h2.y;
import java.math.BigDecimal;

/* loaded from: classes3.dex */
public final class ldevicebitacoraproducto extends y implements g {

    /* renamed from: i, reason: collision with root package name */
    private byte f19122i;

    /* renamed from: j, reason: collision with root package name */
    private byte f19123j;

    /* renamed from: k, reason: collision with root package name */
    private int f19124k;

    /* renamed from: l, reason: collision with root package name */
    private long f19125l;

    /* renamed from: m, reason: collision with root package name */
    private long f19126m;

    /* renamed from: n, reason: collision with root package name */
    private long f19127n;

    /* renamed from: o, reason: collision with root package name */
    private long f19128o;

    /* renamed from: p, reason: collision with root package name */
    private BigDecimal f19129p;

    /* renamed from: q, reason: collision with root package name */
    private BigDecimal f19130q;

    /* renamed from: r, reason: collision with root package name */
    private String f19131r;

    /* renamed from: s, reason: collision with root package name */
    private String f19132s;

    /* renamed from: t, reason: collision with root package name */
    private String f19133t;

    /* renamed from: u, reason: collision with root package name */
    private String f19134u;

    /* renamed from: v, reason: collision with root package name */
    private String f19135v;

    /* renamed from: w, reason: collision with root package name */
    private String f19136w;

    /* renamed from: x, reason: collision with root package name */
    private String f19137x;

    /* renamed from: y, reason: collision with root package name */
    private h f19138y;

    /* renamed from: z, reason: collision with root package name */
    private h f19139z;

    public ldevicebitacoraproducto(int i10) {
        super(i10, new u0(ldevicebitacoraproducto.class), "");
    }

    private void k(String str, byte b10, String str2, String str3, String str4, int i10, long j10, long j11, long j12, long j13, String str5, BigDecimal bigDecimal, String str6, BigDecimal bigDecimal2, String str7, byte b11) {
        this.f19131r = str;
        this.f19122i = b10;
        this.f19132s = str2;
        this.f19133t = str3;
        this.f19134u = str4;
        this.f19124k = i10;
        this.f19125l = j10;
        this.f19126m = j11;
        this.f19127n = j12;
        this.f19128o = j13;
        this.f19135v = str5;
        this.f19129p = bigDecimal;
        this.f19136w = str6;
        this.f19130q = bigDecimal2;
        this.f19137x = str7;
        this.f19123j = b11;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(h hVar) {
        BigDecimal bigDecimal = k.f28513a;
        j(hVar.k("AutbinW"), (byte) d0.lval(hVar.k("Origen")), hVar.k("Disp"), hVar.k("AppVerName"), hVar.k("AppVerCode"), (int) d0.lval(hVar.k("SucursalId")), d0.lval(hVar.k("ClienteId")), d0.lval(hVar.k("PedidoId")), d0.lval(hVar.k("CarritoId")), d0.lval(hVar.k("Ean")), hVar.k("Des"), k.f(hVar.k("Cantidad")), hVar.k("Moneda"), k.f(hVar.k("Precio")), hVar.k("Obs"), (byte) d0.lval(hVar.k("Operacion")));
        return true;
    }

    @Override // h2.y, h2.q0
    public void b(int i10, Object[] objArr) {
        if (i10 != 1) {
            return;
        }
        h m10 = b2.a.f5233a.m();
        this.f19138y = m10;
        m10.b(WebSocketClient.PROPERTY_STATUS_VALUE_DISCONNECTED, d0.trim((String) objArr[0]));
        this.f19138y.b(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, d0.trim(d0.str(((Number) objArr[1]).byteValue(), 2, 0)));
        this.f19138y.b("2", d0.trim((String) objArr[2]));
        this.f19138y.b("3", d0.trim((String) objArr[3]));
        this.f19138y.b("4", d0.trim((String) objArr[4]));
        this.f19138y.b("5", d0.trim(d0.str(((Number) objArr[5]).intValue(), 8, 0)));
        this.f19138y.b("6", d0.trim(d0.str(((Number) objArr[6]).longValue(), 10, 0)));
        this.f19138y.b("7", d0.trim(d0.str(((Number) objArr[7]).longValue(), 10, 0)));
        this.f19138y.b("8", d0.trim(d0.str(((Number) objArr[8]).longValue(), 10, 0)));
        this.f19138y.b("9", d0.trim(d0.str(((Number) objArr[9]).longValue(), 14, 0)));
        this.f19138y.b("10", d0.trim((String) objArr[10]));
        this.f19138y.b("11", d0.trim(d0.str((BigDecimal) objArr[11], 10, 3)));
        this.f19138y.b("12", d0.trim((String) objArr[12]));
        this.f19138y.b("13", d0.trim(d0.str((BigDecimal) objArr[13], 18, 2)));
        this.f19138y.b("14", d0.trim((String) objArr[14]));
        this.f19138y.b("15", d0.trim(d0.str(((Number) objArr[15]).byteValue(), 2, 0)));
        this.f19139z = b2.a.f5233a.c("addbitacoraproducto", this.f19138y);
    }

    protected void h() {
    }

    protected void i() {
        h();
        g();
    }

    public void j(String str, byte b10, String str2, String str3, String str4, int i10, long j10, long j11, long j12, long j13, String str5, BigDecimal bigDecimal, String str6, BigDecimal bigDecimal2, String str7, byte b11) {
        k(str, b10, str2, str3, str4, i10, j10, j11, j12, j13, str5, bigDecimal, str6, bigDecimal2, str7, b11);
    }

    public void l() {
    }

    protected void m() {
        e(1, new Object[]{this.f19131r, new Byte(this.f19122i), this.f19132s, this.f19133t, this.f19134u, new Integer(this.f19124k), new Long(this.f19125l), new Long(this.f19126m), new Long(this.f19127n), new Long(this.f19128o), this.f19135v, this.f19129p, this.f19136w, this.f19130q, this.f19137x, new Byte(this.f19123j)});
        i();
    }
}
