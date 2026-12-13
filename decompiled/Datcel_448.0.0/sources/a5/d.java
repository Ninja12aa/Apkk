package a5;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8432a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f8433b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f8434c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f8435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f8436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f8437f;

    public /* synthetic */ d(g gVar, Runnable runnable, long j9, long j10, TimeUnit timeUnit, int i9) {
        this.f8432a = i9;
        this.f8433b = gVar;
        this.f8434c = runnable;
        this.f8435d = j9;
        this.f8436e = j10;
        this.f8437f = timeUnit;
    }

    @Override // a5.h
    public final ScheduledFuture a(Y6.f fVar) {
        switch (this.f8432a) {
            case 0:
                g gVar = this.f8433b;
                return gVar.f8446b.scheduleAtFixedRate(new e(gVar, this.f8434c, fVar, 0), this.f8435d, this.f8436e, this.f8437f);
            default:
                g gVar2 = this.f8433b;
                return gVar2.f8446b.scheduleWithFixedDelay(new e(gVar2, this.f8434c, fVar, 2), this.f8435d, this.f8436e, this.f8437f);
        }
    }
}
