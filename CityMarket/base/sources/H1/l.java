package H1;

import android.app.Activity;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C0;
import p316te.InterfaceC3301r0;
import p316te.X;
import p348ve.u;
import p348ve.w;
import p363we.C3322b;
import p363we.InterfaceC3325e;
import p395ye.s;

/* JADX INFO: compiled from: WindowInfoTrackerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LH1/l;", "LH1/j;", "LH1/o;", "windowMetricsCalculator", "LI1/a;", "windowBackend", "<init>", "(LH1/o;LI1/a;)V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l implements j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final o f2765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final I1.a f2766c;

    /* JADX INFO: compiled from: WindowInfoTrackerImpl.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lve/w;", "LH1/m;", "", "<anonymous>", "(Lve/w;)V"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$2", f = "WindowInfoTrackerImpl.kt", l = {63}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function2<w<? super m>, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f2768b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Activity f2770d;

        /* JADX INFO: renamed from: H1.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WindowInfoTrackerImpl.kt */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        public static final class C0038a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ l f2771a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ D0.a<m> f2772b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0038a(l lVar, D0.a<m> aVar) {
                super(0);
                this.f2771a = lVar;
                this.f2772b = aVar;
            }

            @Override // p174kotlin.jvm.functions.Function0
            public final Unit invoke() {
                this.f2771a.f2766c.b(this.f2772b);
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f2770d = activity;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            a aVar = l.this.new a(this.f2770d, bVar);
            aVar.f2768b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(w<? super m> wVar, p045cd.b<? super Unit> bVar) {
            return ((a) create(wVar, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2767a;
            if (i10 == 0) {
                q.b(obj);
                w wVar = (w) this.f2768b;
                k kVar = new k(wVar, 0);
                l lVar = l.this;
                lVar.f2766c.a(this.f2770d, new androidx.profileinstaller.e(), kVar);
                C0038a c0038a = new C0038a(lVar, kVar);
                this.f2767a = 1;
                if (u.a(wVar, c0038a, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    public l(@NotNull o windowMetricsCalculator, @NotNull I1.a windowBackend) {
        Intrinsics.checkNotNullParameter(windowMetricsCalculator, "windowMetricsCalculator");
        Intrinsics.checkNotNullParameter(windowBackend, "windowBackend");
        this.f2765b = windowMetricsCalculator;
        this.f2766c = windowBackend;
    }

    @Override // H1.j
    @NotNull
    public final InterfaceC3325e<m> a(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C3322b c3322b = new C3322b(new a(activity, null), null, 0, null, 14, null);
        Ae.b bVar = X.f36277a;
        C0 c10 = s.f38119a;
        if (c10.j(InterfaceC3301r0.f36340i3) == null) {
            return c10.equals(EmptyCoroutineContext.f31215a) ? c3322b : p379xe.o.a(c3322b, c10, 0, null, 6);
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + c10).toString());
    }
}
