package Gb;

import com.onesignal.common.threading.F;
import com.onesignal.debug.LogLevel;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.e;

/* JADX INFO: compiled from: SessionService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B'\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"LGb/b;", "LFb/b;", "LM9/a;", "LM9/b;", "Lr9/b;", "Ln9/d;", "Ln9/e;", "_applicationService", "Lt9/b;", "_configModelStore", "LFb/d;", "_sessionModelStore", "LN9/a;", "_time", "<init>", "(Ln9/e;Lt9/b;LFb/d;LN9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements Fb.b, M9.a, M9.b, p279r9.b, p215n9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f2447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f2448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Fb.d f2449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final N9.a f2450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p104g9.b<Fb.a> f2451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Fb.c f2452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public p311t9.a f2453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2455i;

    /* JADX INFO: compiled from: SessionService.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFb/a;", "it", "", "invoke", "(LFb/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Fb.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ long f2456a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j10) {
            super(1);
            this.f2456a = j10;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Fb.a aVar) {
            Fb.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.n(this.f2456a);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: Gb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SessionService.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C0034b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f2458b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f2459c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0034b(boolean z10, long j10) {
            super(0);
            this.f2458b = z10;
            this.f2459c = j10;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b bVar = b.this;
            bVar.getClass();
            LogLevel logLevel = LogLevel.DEBUG;
            StringBuilder sb2 = new StringBuilder("SessionService.onFocus() - fired from start: ");
            boolean z10 = this.f2458b;
            sb2.append(z10);
            S9.a.f(logLevel, sb2.toString());
            Fb.c cVar = bVar.f2452f;
            if (cVar == null) {
                S9.a.i("SessionService.onFocus called before bootstrap; ignoring.", null);
            } else {
                if (!bVar.f2455i) {
                    bVar.f2455i = true;
                    bVar.n();
                }
                boolean zIsValid = cVar.isValid();
                p104g9.b<Fb.a> bVar2 = bVar.f2451e;
                long j10 = this.f2459c;
                if (zIsValid) {
                    g.Z(cVar, "focusTime", j10);
                    bVar2.a(d.f2463a);
                } else {
                    bVar.f2454h = z10;
                    String value = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(value, "toString(...)");
                    Intrinsics.checkNotNullParameter(value, "value");
                    g.f0(cVar, "sessionId", value, null, 12);
                    g.Z(cVar, "startTime", j10);
                    g.Z(cVar, "focusTime", cVar.getStartTime());
                    g.V(cVar, "isValid", true, null, false, 12);
                    S9.a.b("SessionService: New session started at " + cVar.getStartTime());
                    bVar2.a(Gb.c.f2462a);
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SessionService.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ long f2461b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10) {
            super(0);
            this.f2461b = j10;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            Fb.c cVar = b.this.f2452f;
            if (cVar == null) {
                S9.a.i("SessionService.onUnfocused called before bootstrap; ignoring.", null);
            } else {
                long focusTime = this.f2461b - cVar.getFocusTime();
                g.Z(cVar, "activeDuration", cVar.getActiveDuration() + focusTime);
                LogLevel logLevel = LogLevel.DEBUG;
                StringBuilder sbM = android.support.v4.media.session.c.m(focusTime, "SessionService.onUnfocused adding time ", " for total: ");
                sbM.append(cVar.getActiveDuration());
                S9.a.f(logLevel, sbM.toString());
            }
            return Unit.f31176a;
        }
    }

    public b(@NotNull e _applicationService, @NotNull p311t9.b _configModelStore, @NotNull Fb.d _sessionModelStore, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_sessionModelStore, "_sessionModelStore");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f2447a = _applicationService;
        this.f2448b = _configModelStore;
        this.f2449c = _sessionModelStore;
        this.f2450d = _time;
        this.f2451e = new p104g9.b<>();
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
        F.e(new C0034b(z10, this.f2450d.b()));
    }

    @Override // p279r9.b
    @Nullable
    public final Long a() {
        p311t9.a aVar;
        Fb.c cVar = this.f2452f;
        if (cVar == null || (aVar = this.f2453g) == null || !cVar.isValid()) {
            return null;
        }
        return Long.valueOf(aVar.getSessionFocusTimeout());
    }

    @Override // p279r9.b
    @Nullable
    public final Unit f() {
        n();
        return Unit.f31176a;
    }

    @Override // Fb.b
    public final long getStartTime() {
        Fb.c cVar = this.f2452f;
        return cVar != null ? cVar.getStartTime() : this.f2450d.b();
    }

    @Override // M9.a
    public final void l() {
        this.f2452f = this.f2449c.f();
        this.f2453g = this.f2448b.f();
    }

    public final void n() {
        Fb.c cVar = this.f2452f;
        if (cVar != null && cVar.isValid()) {
            long activeDuration = cVar.getActiveDuration();
            S9.a.b("SessionService.backgroundRun: Session ended. activeDuration: " + activeDuration);
            g.V(cVar, "isValid", false, null, false, 12);
            this.f2451e.a(new a(activeDuration));
            g.Z(cVar, "activeDuration", 0L);
        }
    }

    @Override // p104g9.d
    public final void q(Fb.a aVar) {
        Fb.a handler = aVar;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f2451e.q(handler);
        if (this.f2454h) {
            handler.l();
        }
    }

    @Override // M9.b
    public final void start() {
        this.f2447a.d(this);
    }

    @Override // p215n9.d
    public final void u() {
        F.e(new c(this.f2450d.b()));
    }
}
