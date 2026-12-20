package com.lacomerapp;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.medallia.digital.mobilesdk.o2;
import h2.b0;
import h2.d0;
import h2.h0;
import h2.u0;
import h2.y;

/* loaded from: classes3.dex */
public final class detailfromurl extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private byte f17966i;

    /* renamed from: j, reason: collision with root package name */
    private int f17967j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17968k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17969l;

    /* renamed from: m, reason: collision with root package name */
    private String f17970m;

    /* renamed from: n, reason: collision with root package name */
    private String f17971n;

    /* renamed from: o, reason: collision with root package name */
    private String f17972o;

    /* renamed from: p, reason: collision with root package name */
    private String f17973p;

    /* renamed from: q, reason: collision with root package name */
    private byte[] f17974q;

    /* renamed from: r, reason: collision with root package name */
    private String[] f17975r;

    /* renamed from: s, reason: collision with root package name */
    private int[] f17976s;

    /* renamed from: t, reason: collision with root package name */
    private String[] f17977t;

    /* renamed from: u, reason: collision with root package name */
    private b0 f17978u;

    /* renamed from: v, reason: collision with root package name */
    private SdtsdtTokenDevice f17979v;

    /* renamed from: w, reason: collision with root package name */
    private SdtsdtTokenDevice f17980w;

    /* renamed from: x, reason: collision with root package name */
    private SdtsdtTokenDevice[] f17981x;

    public detailfromurl(int i10) {
        super(i10, new u0(detailfromurl.class), "");
    }

    private void k(String str, byte[] bArr, String[] strArr, int[] iArr, String[] strArr2) {
        this.f17970m = str;
        this.f17974q = bArr;
        this.f17975r = strArr;
        this.f17976s = iArr;
        this.f17977t = strArr2;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        String[] strArr2 = {""};
        j(hVar.k("autbinw"), new byte[]{0}, strArr, new int[]{0}, strArr2);
        hVar.b("Secure", d0.trim(d0.str(r7[0], 1, 0)));
        hVar.b(HttpHeaders.HOST, d0.trim(strArr[0]));
        hVar.b("Port", d0.trim(d0.str(r10[0], 5, 0)));
        hVar.b(ImagesContract.URL, d0.trim(strArr2[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f17974q[0] = this.f17966i;
        this.f17975r[0] = this.f17971n;
        this.f17976s[0] = this.f17967j;
        this.f17977t[0] = this.f17972o;
        h();
        g();
    }

    public void j(String str, byte[] bArr, String[] strArr, int[] iArr, String[] strArr2) {
        k(str, bArr, strArr, iArr, strArr2);
    }

    public void l() {
        this.f17971n = "";
        this.f17972o = "";
        this.f17979v = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f17980w = new SdtsdtTokenDevice(this.f28598a, this.f28599b);
        this.f17981x = new SdtsdtTokenDevice[1];
        this.f17973p = "";
        this.f17978u = new b0(String.class, "internal", "");
    }

    protected void m() {
        StringBuilder sb2;
        SdtsdtTokenDevice sdtsdtTokenDevice = this.f17979v;
        this.f17980w = sdtsdtTokenDevice;
        this.f17981x[0] = sdtsdtTokenDevice;
        new tokendevicefromstring(this.f28598a, this.f28599b).j(this.f17970m, this.f17981x);
        SdtsdtTokenDevice sdtsdtTokenDevice2 = this.f17981x[0];
        this.f17980w = sdtsdtTokenDevice2;
        this.f17979v = sdtsdtTokenDevice2;
        String str = sdtsdtTokenDevice2.getgxTv_SdtsdtTokenDevice_Networkurlservice();
        this.f17973p = str;
        this.f17968k = d0.contains(d0.strReplace(str, "://", ""), ":");
        this.f17969l = d0.contains(d0.lower(this.f17973p), "https://");
        this.f17972o = d0.strReplace(d0.strReplace(this.f17973p, "//", ""), o2.f23978c, ":");
        b0 b0Var = new b0(String.class, "internal", "", h0.Split(this.f17972o, ":"));
        this.f17978u = b0Var;
        if (b0Var.size() > 1) {
            this.f17971n = (String) this.f17978u.elementAt(1);
            int i10 = 2;
            if (this.f17968k) {
                if (this.f17978u.size() > 2) {
                    this.f17967j = (int) d0.lval((String) this.f17978u.elementAt(2));
                    i10 = 3;
                    if (this.f17978u.size() > 3) {
                        sb2 = new StringBuilder();
                        sb2.append(o2.f23978c);
                        sb2.append((String) this.f17978u.elementAt(i10));
                        sb2.append(o2.f23978c);
                        this.f17972o = sb2.toString();
                    }
                }
            } else if (this.f17978u.size() > 2) {
                sb2 = new StringBuilder();
                sb2.append(o2.f23978c);
                sb2.append((String) this.f17978u.elementAt(i10));
                sb2.append(o2.f23978c);
                this.f17972o = sb2.toString();
            }
        }
        if (this.f17969l) {
            this.f17966i = (byte) 1;
            if (this.f17967j == 0) {
                this.f17967j = 443;
            }
        }
        i();
    }

    public detailfromurl(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
