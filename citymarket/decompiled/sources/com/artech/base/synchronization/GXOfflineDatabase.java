package com.artech.base.synchronization;

import h2.y;
import java.io.InputStream;
import java.util.LinkedHashMap;
import v6.s;

/* loaded from: classes.dex */
public abstract class GXOfflineDatabase extends y {

    /* renamed from: i, reason: collision with root package name */
    private s f6264i;

    /* renamed from: j, reason: collision with root package name */
    private LinkedHashMap f6265j;

    /* renamed from: k, reason: collision with root package name */
    private Integer f6266k;

    public abstract void h();

    public abstract String i();

    public LinkedHashMap j() {
        return this.f6265j;
    }

    public Integer k(InputStream inputStream) {
        s sVar = new s(inputStream);
        this.f6264i = sVar;
        sVar.b();
        try {
            this.f6266k = Integer.valueOf(Integer.parseInt(this.f6264i.a().d(4)));
        } catch (NumberFormatException unused) {
            this.f6266k = null;
        }
        return this.f6266k;
    }
}
