package a2;

import io.sentry.SentryEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0661b implements A3.d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0661b f5392a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final A3.c f5393b = A3.c.c("sdkVersion");

    /* renamed from: c, reason: collision with root package name */
    public static final A3.c f5394c = A3.c.c("model");

    /* renamed from: d, reason: collision with root package name */
    public static final A3.c f5395d = A3.c.c("hardware");

    /* renamed from: e, reason: collision with root package name */
    public static final A3.c f5396e = A3.c.c("device");

    /* renamed from: f, reason: collision with root package name */
    public static final A3.c f5397f = A3.c.c("product");

    /* renamed from: g, reason: collision with root package name */
    public static final A3.c f5398g = A3.c.c("osBuild");

    /* renamed from: h, reason: collision with root package name */
    public static final A3.c f5399h = A3.c.c("manufacturer");

    /* renamed from: i, reason: collision with root package name */
    public static final A3.c f5400i = A3.c.c(SentryEvent.JsonKeys.FINGERPRINT);
    public static final A3.c j = A3.c.c("locale");

    /* renamed from: k, reason: collision with root package name */
    public static final A3.c f5401k = A3.c.c("country");

    /* renamed from: l, reason: collision with root package name */
    public static final A3.c f5402l = A3.c.c("mccMnc");

    /* renamed from: m, reason: collision with root package name */
    public static final A3.c f5403m = A3.c.c("applicationBuild");

    @Override // A3.a
    public final void a(Object obj, Object obj2) {
        A3.e eVar = (A3.e) obj2;
        C0667h c0667h = (C0667h) ((AbstractC0660a) obj);
        eVar.a(f5393b, c0667h.f5428a);
        eVar.a(f5394c, c0667h.f5429b);
        eVar.a(f5395d, c0667h.f5430c);
        eVar.a(f5396e, c0667h.f5431d);
        eVar.a(f5397f, c0667h.f5432e);
        eVar.a(f5398g, c0667h.f5433f);
        eVar.a(f5399h, c0667h.f5434g);
        eVar.a(f5400i, c0667h.f5435h);
        eVar.a(j, c0667h.f5436i);
        eVar.a(f5401k, c0667h.j);
        eVar.a(f5402l, c0667h.f5437k);
        eVar.a(f5403m, c0667h.f5438l);
    }
}
