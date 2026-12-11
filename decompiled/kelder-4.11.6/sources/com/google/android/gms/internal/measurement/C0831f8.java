package com.google.android.gms.internal.measurement;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.f8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0831f8 implements InterfaceC0821e8, p8 {

    /* renamed from: i, reason: collision with root package name */
    public static final String f7320i = new String();

    /* renamed from: a, reason: collision with root package name */
    public final Level f7321a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7322b;

    /* renamed from: c, reason: collision with root package name */
    public C0871j8 f7323c;

    /* renamed from: d, reason: collision with root package name */
    public AbstractC0901m8 f7324d;

    /* renamed from: e, reason: collision with root package name */
    public v8 f7325e;

    /* renamed from: f, reason: collision with root package name */
    public C0832g f7326f;

    /* renamed from: g, reason: collision with root package name */
    public Object[] f7327g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ P2 f7328h;

    public C0831f8(P2 p22, Level level) {
        Objects.requireNonNull(p22);
        this.f7328h = p22;
        AbstractC0802d.f7285a.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.f7323c = null;
        this.f7324d = null;
        this.f7325e = null;
        this.f7326f = null;
        this.f7327g = null;
        AbstractC0868j5.b(level, FirebaseAnalytics.Param.LEVEL);
        this.f7321a = level;
        this.f7322b = nanos;
    }

    @Override // com.google.android.gms.internal.measurement.p8
    public final p8 a() {
        C0891l8 c0891l8 = new C0891l8();
        c0891l8.f7436b = 0;
        if (this.f7324d == null) {
            this.f7324d = c0891l8;
        }
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.p8
    public final p8 b(Exception exc) {
        r8 r8Var = AbstractC0861i8.f7380a;
        AbstractC0868j5.b(r8Var, "metadata key");
        if (exc != null) {
            e(r8Var, exc);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0238  */
    @Override // com.google.android.gms.internal.measurement.p8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(java.lang.String r19, java.lang.Object[] r20) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C0831f8.c(java.lang.String, java.lang.Object[]):void");
    }

    public final AbstractC0842h d() {
        C0871j8 c0871j8 = this.f7323c;
        return c0871j8 != null ? c0871j8 : F8.f6839e;
    }

    public final void e(r8 r8Var, Object obj) {
        if (this.f7323c == null) {
            C0871j8 c0871j8 = new C0871j8();
            c0871j8.f7402e = new Object[8];
            c0871j8.f7403f = 0;
            this.f7323c = c0871j8;
        }
        this.f7323c.k(r8Var, obj);
    }
}
