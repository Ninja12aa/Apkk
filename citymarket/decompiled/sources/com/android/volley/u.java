package com.android.volley;

/* loaded from: classes.dex */
public class u extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final k f6242a;

    /* renamed from: b, reason: collision with root package name */
    private long f6243b;

    public u() {
        this.f6242a = null;
    }

    void a(long j10) {
        this.f6243b = j10;
    }

    public u(k kVar) {
        this.f6242a = kVar;
    }

    public u(Throwable th) {
        super(th);
        this.f6242a = null;
    }
}
