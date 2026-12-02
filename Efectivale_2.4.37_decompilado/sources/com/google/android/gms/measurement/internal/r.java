package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class r {

    /* renamed from: a, reason: collision with root package name */
    final String f8587a;

    /* renamed from: b, reason: collision with root package name */
    final String f8588b;

    /* renamed from: c, reason: collision with root package name */
    final long f8589c;

    /* renamed from: d, reason: collision with root package name */
    final long f8590d;

    /* renamed from: e, reason: collision with root package name */
    final long f8591e;

    /* renamed from: f, reason: collision with root package name */
    final long f8592f;

    /* renamed from: g, reason: collision with root package name */
    final long f8593g;

    /* renamed from: h, reason: collision with root package name */
    final Long f8594h;

    /* renamed from: i, reason: collision with root package name */
    final Long f8595i;

    /* renamed from: j, reason: collision with root package name */
    final Long f8596j;

    /* renamed from: k, reason: collision with root package name */
    final Boolean f8597k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(String str, String str2, long j6, long j7, long j8, long j9, long j10, Long l6, Long l7, Long l8, Boolean bool) {
        boolean z6;
        boolean z7;
        boolean z8;
        t1.e.g(str);
        t1.e.g(str2);
        if (j6 >= 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        t1.e.a(z6);
        if (j7 >= 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        t1.e.a(z7);
        if (j8 >= 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        t1.e.a(z8);
        t1.e.a(j10 >= 0);
        this.f8587a = str;
        this.f8588b = str2;
        this.f8589c = j6;
        this.f8590d = j7;
        this.f8591e = j8;
        this.f8592f = j9;
        this.f8593g = j10;
        this.f8594h = l6;
        this.f8595i = l7;
        this.f8596j = l8;
        this.f8597k = bool;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r a(Long l6, Long l7, Boolean bool) {
        Boolean bool2;
        if (bool != null && !bool.booleanValue()) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        return new r(this.f8587a, this.f8588b, this.f8589c, this.f8590d, this.f8591e, this.f8592f, this.f8593g, this.f8594h, l6, l7, bool2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r b(long j6, long j7) {
        return new r(this.f8587a, this.f8588b, this.f8589c, this.f8590d, this.f8591e, this.f8592f, j6, Long.valueOf(j7), this.f8595i, this.f8596j, this.f8597k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final r c(long j6) {
        return new r(this.f8587a, this.f8588b, this.f8589c, this.f8590d, this.f8591e, j6, this.f8593g, this.f8594h, this.f8595i, this.f8596j, this.f8597k);
    }
}
