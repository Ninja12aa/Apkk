package S5;

import p275r5.C3247p;

/* JADX INFO: renamed from: S5.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1209x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7813d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f7814e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f7815f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f7816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f7817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f7818i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Long f7819j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Boolean f7820k;

    public C1209x(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l9, Long l10, Long l11, Boolean bool) {
        C3247p.e(str);
        C3247p.e(str2);
        C3247p.b(j10 >= 0);
        C3247p.b(j11 >= 0);
        C3247p.b(j12 >= 0);
        C3247p.b(j14 >= 0);
        this.f7810a = str;
        this.f7811b = str2;
        this.f7812c = j10;
        this.f7813d = j11;
        this.f7814e = j12;
        this.f7815f = j13;
        this.f7816g = j14;
        this.f7817h = l9;
        this.f7818i = l10;
        this.f7819j = l11;
        this.f7820k = bool;
    }

    public final C1209x a(long j10) {
        return new C1209x(this.f7810a, this.f7811b, this.f7812c, this.f7813d, this.f7814e, j10, this.f7816g, this.f7817h, this.f7818i, this.f7819j, this.f7820k);
    }

    public final C1209x b(Long l9, Long l10, Boolean bool) {
        return new C1209x(this.f7810a, this.f7811b, this.f7812c, this.f7813d, this.f7814e, this.f7815f, this.f7816g, this.f7817h, l9, l10, bool);
    }
}
