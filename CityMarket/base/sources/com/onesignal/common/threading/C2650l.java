package com.onesignal.common.threading;

import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3284i0;
import p316te.InterfaceC3301r0;
import p316te.X;

/* JADX INFO: renamed from: com.onesignal.common.threading.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/onesignal/common/threading/l;", "Lte/C;", "Lcom/onesignal/common/threading/d;", "Lcom/onesignal/common/threading/Lane;", "lane", "Lkotlin/Function1;", "", "requestBootstrap", "<init>", "(Lcom/onesignal/common/threading/Lane;Lkotlin/jvm/functions/Function1;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C2650l extends p316te.C implements InterfaceC2642d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Lane f25680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function1<C2650l, Unit> f25681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f25682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<Pair<CoroutineContext, Runnable>> f25683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public LaneState f25684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public p f25685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public C2648j f25686i;

    /* JADX INFO: renamed from: com.onesignal.common.threading.l$a */
    /* JADX INFO: compiled from: BootstrapDispatcherPools.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25687a;

        static {
            int[] iArr = new int[LaneState.values().length];
            try {
                iArr[LaneState.COLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LaneState.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LaneState.DRAINING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LaneState.READY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LaneState.CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f25687a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2650l(@NotNull Lane lane, @NotNull Function1<? super C2650l, Unit> requestBootstrap) {
        Intrinsics.checkNotNullParameter(lane, "lane");
        Intrinsics.checkNotNullParameter(requestBootstrap, "requestBootstrap");
        this.f25680c = lane;
        this.f25681d = requestBootstrap;
        this.f25682e = new Object();
        this.f25683f = new ArrayDeque<>();
        this.f25684g = LaneState.COLD;
    }

    public static void d1(CoroutineContext coroutineContext, Runnable runnable, String str) {
        InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) coroutineContext.j(InterfaceC3301r0.f36340i3);
        if (interfaceC3301r0 != null) {
            interfaceC3301r0.b(new CancellationException(str));
        }
        Ae.b bVar = X.f36277a;
        Ae.a.f186c.U0(coroutineContext, runnable);
    }

    @Override // com.onesignal.common.threading.InterfaceC2642d
    @NotNull
    public final p316te.C C0() {
        return this;
    }

    @Override // p316te.C
    public final void U0(@NotNull CoroutineContext context, @NotNull Runnable block) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        synchronized (this.f25682e) {
            try {
                int i10 = a.f25687a[this.f25684g.ordinal()];
                if (i10 == 1) {
                    this.f25683f.addLast(new Pair<>(context, block));
                    this.f25684g = LaneState.STARTING;
                    obj = C2649k.f25679a;
                } else if (i10 == 2 || i10 == 3) {
                    this.f25683f.addLast(new Pair<>(context, block));
                    obj = C2646h.f25676a;
                } else if (i10 == 4) {
                    obj = this.f25686i;
                    Intrinsics.c(obj);
                } else {
                    if (i10 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    obj = C2647i.f25677a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (Intrinsics.a(obj, C2646h.f25676a)) {
            return;
        }
        if (Intrinsics.a(obj, C2649k.f25679a)) {
            this.f25681d.invoke(this);
        } else if (obj instanceof C2648j) {
            e1(((C2648j) obj).f25678a, context, block);
        } else if (Intrinsics.a(obj, C2647i.f25677a)) {
            d1(context, block, "OneSignal dispatcher generation is closed");
        }
    }

    public final void e1(p316te.C c10, CoroutineContext coroutineContext, Runnable runnable) {
        try {
            c10.U0(coroutineContext, runnable);
        } catch (RuntimeException e10) {
            StringBuilder sb2 = new StringBuilder("OneSignalDispatchers: ");
            Lane lane = this.f25680c;
            sb2.append(lane);
            sb2.append(" dispatch rejected: ");
            sb2.append(e10.getMessage());
            S9.a.c(sb2.toString(), e10);
            d1(coroutineContext, runnable, "OneSignal " + lane + " dispatch rejected");
        }
    }

    public final void f1(String str) {
        List<Pair> listI0;
        synchronized (this.f25682e) {
            listI0 = CollectionsKt.i0(this.f25683f);
            this.f25683f.clear();
            if (this.f25684g != LaneState.CLOSED) {
                this.f25684g = LaneState.COLD;
            }
        }
        for (Pair pair : listI0) {
            d1((CoroutineContext) pair.f31174a, (Runnable) pair.f31175b, str);
        }
    }

    public final void g1() {
        p pVar;
        LaneState laneState;
        Pair<CoroutineContext, Runnable> pair;
        boolean z10;
        Lane lane = this.f25680c;
        try {
            C2645g.f25675a.getClass();
            ThreadPoolExecutor threadPoolExecutorA = C2643e.a(lane);
            try {
                threadPoolExecutorA.prestartAllCoreThreads();
                pVar = new p(new C3284i0(threadPoolExecutorA), threadPoolExecutorA);
            } catch (Throwable th) {
                threadPoolExecutorA.shutdownNow();
                throw th;
            }
        } catch (Throwable th2) {
            z.f25743a.d(lane + " fell back", th2);
            try {
                C2645g.f25675a.getClass();
                p316te.C cFallbackDispatcher = lane.fallbackDispatcher();
                cFallbackDispatcher.U0(EmptyCoroutineContext.f31215a, new Cc.d(1));
                pVar = new p(cFallbackDispatcher, null);
            } catch (Throwable th3) {
                z.f25743a.d(lane + " fallback failed", th3);
                f1("OneSignal " + lane + " dispatcher fallback failed");
                pVar = null;
            }
        }
        if (pVar != null) {
            while (true) {
                synchronized (this.f25682e) {
                    try {
                        LaneState laneState2 = this.f25684g;
                        laneState = LaneState.CLOSED;
                        if (laneState2 == laneState) {
                            pair = null;
                        } else {
                            this.f25684g = LaneState.DRAINING;
                            ArrayDeque<Pair<CoroutineContext, Runnable>> arrayDeque = this.f25683f;
                            Pair<CoroutineContext, Runnable> pairRemoveFirst = arrayDeque.isEmpty() ? null : arrayDeque.removeFirst();
                            if (pairRemoveFirst == null) {
                                this.f25685h = pVar;
                                this.f25686i = new C2648j(pVar.f25704a);
                                this.f25684g = LaneState.READY;
                            }
                            pair = pairRemoveFirst;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (pair == null) {
                    break;
                } else {
                    e1(pVar.f25704a, pair.f31174a, pair.f31175b);
                }
            }
            synchronized (this.f25682e) {
                z10 = this.f25684g == laneState;
            }
            if (z10) {
                ThreadPoolExecutor threadPoolExecutor = pVar.f25705b;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdownNow();
                    return;
                }
                return;
            }
            C c10 = C.f25610a;
            Lane lane2 = this.f25680c;
            c10.getClass();
            C.c(lane2);
        }
    }
}
