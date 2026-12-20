package com.lacomerapp;

import h2.d0;
import h2.u0;
import h2.y;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

/* loaded from: classes3.dex */
public final class url_encoding extends y implements b2.g {

    /* renamed from: i, reason: collision with root package name */
    private String f22702i;

    /* renamed from: j, reason: collision with root package name */
    private String f22703j;

    /* renamed from: k, reason: collision with root package name */
    private String f22704k;

    /* renamed from: l, reason: collision with root package name */
    private String[] f22705l;

    public url_encoding(int i10) {
        super(i10, new u0(url_encoding.class), "");
    }

    private void k(String str, String str2, String[] strArr) {
        this.f22702i = str;
        this.f22703j = str2;
        this.f22705l = strArr;
        l();
        m();
    }

    @Override // b2.g
    public boolean a(b2.h hVar) {
        String[] strArr = {""};
        j(hVar.k("Encoding"), hVar.k("Url"), strArr);
        hVar.b("cUrl", d0.trim(strArr[0]));
        return true;
    }

    protected void h() {
    }

    protected void i() {
        this.f22705l[0] = this.f22704k;
        h();
        g();
    }

    public void j(String str, String str2, String[] strArr) {
        k(str, str2, strArr);
    }

    public void l() {
        this.f22704k = "";
    }

    protected void m() {
        try {
        } catch (Exception e10) {
            e10.getMessage();
        }
        if (d0.strcmp(this.f22702i, "ISO-8859-1") != 0) {
            if (d0.strcmp(this.f22702i, "UTF-8") == 0) {
                this.f22703j = URLEncoder.encode(this.f22703j, StandardCharsets.UTF_8.toString());
            }
            this.f22704k = this.f22703j;
            i();
        }
        this.f22703j = URLEncoder.encode(this.f22703j, StandardCharsets.ISO_8859_1.toString());
        this.f22704k = this.f22703j;
        i();
    }

    public url_encoding(int i10, u0 u0Var) {
        super(i10, u0Var, "");
    }
}
