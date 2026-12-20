package com.android.volley;

import com.android.volley.b;

/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6204a;

    /* renamed from: b, reason: collision with root package name */
    public final b.a f6205b;

    /* renamed from: c, reason: collision with root package name */
    public final u f6206c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6207d;

    public interface a {
        void onErrorResponse(u uVar);
    }

    public interface b {
        void onResponse(Object obj);
    }

    private p(u uVar) {
        this.f6207d = false;
        this.f6204a = null;
        this.f6205b = null;
        this.f6206c = uVar;
    }

    public static p a(u uVar) {
        return new p(uVar);
    }

    public static p c(Object obj, b.a aVar) {
        return new p(obj, aVar);
    }

    public boolean b() {
        return this.f6206c == null;
    }

    private p(Object obj, b.a aVar) {
        this.f6207d = false;
        this.f6204a = obj;
        this.f6205b = aVar;
        this.f6206c = null;
    }
}
