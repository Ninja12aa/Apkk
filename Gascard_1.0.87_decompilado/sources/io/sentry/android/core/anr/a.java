package io.sentry.android.core.anr;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f9064a;

    /* renamed from: b, reason: collision with root package name */
    public final float f9065b;

    /* renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f9066c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9067d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9068e;

    /* renamed from: f, reason: collision with root package name */
    public int f9069f = 1;

    /* renamed from: g, reason: collision with root package name */
    public long f9070g;

    /* renamed from: h, reason: collision with root package name */
    public long f9071h;

    public a(StackTraceElement[] stackTraceElementArr, int i6, int i7, long j, float f2) {
        this.f9066c = stackTraceElementArr;
        this.f9067d = i6;
        this.f9068e = i7;
        this.f9064a = (i7 - i6) + 1;
        this.f9070g = j;
        this.f9071h = j;
        this.f9065b = f2;
    }
}
