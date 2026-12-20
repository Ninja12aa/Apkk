package Ce;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p203md.n;
import p316te.InterfaceC3285j;
import p395ye.A;
import p395ye.C;
import p395ye.C3389b;
import p395ye.z;

/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u0016H\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010\u001bJ\u0016\u0010\u001a\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001eH\u0005Jb\u0010\u001a\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u001f2\u0006\u0010\u001d\u001a\u0002H\u001f2!\u0010 \u001a\u001d\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00190!2!\u0010$\u001a\u001d\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u00160!H\u0083\b¢\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u00162\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0004J\b\u0010*\u001a\u00020\u0003H\u0002J\u0006\u0010+\u001a\u00020\u0016J\b\u0010,\u001a\u00020\u0016H\u0002J\u0010\u0010-\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\u0019H\u0002J\f\u00100\u001a\u00020\u0019*\u00020\u0001H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004R\t\u0010\n\u001a\u00020\u000bX\u0082\u0004R\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004R\t\u0010\r\u001a\u00020\u000bX\u0082\u0004R\t\u0010\u000e\u001a\u00020\u000fX\u0082\u0004R\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R&\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00160\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lkotlinx/coroutines/sync/SemaphoreAndMutexImpl;", "", "permits", "", "acquiredPermits", "<init>", "(II)V", "head", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", "deqIdx", "Lkotlinx/atomicfu/AtomicLong;", "tail", "enqIdx", "_availablePermits", "Lkotlinx/atomicfu/AtomicInt;", "availablePermits", "getAvailablePermits", "()I", "onCancellationRelease", "Lkotlin/Function3;", "", "", "Lkotlin/coroutines/CoroutineContext;", "tryAcquire", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireSlowPath", "waiter", "Lkotlinx/coroutines/CancellableContinuation;", "W", "suspend", "Lkotlin/Function1;", "Lkotlin/ParameterName;", Constants.NAME, "onAcquired", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onAcquireRegFunction", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "ignoredParam", "decPermits", "release", "coerceAvailablePermitsAtMaximum", "addAcquireToQueue", "Lkotlinx/coroutines/Waiter;", "tryResumeNextFromQueue", "tryResumeAcquire", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1097c = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f1098d = AtomicLongFieldUpdater.newUpdater(i.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f1099e = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f1100f = AtomicLongFieldUpdater.newUpdater(i.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f1101g = AtomicIntegerFieldUpdater.newUpdater(i.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f1103b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public i(int i10, int i11) {
        this.f1102a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(Dc.a.k(i10, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(Dc.a.k(i10, "The number of acquired permits should be in 0..").toString());
        }
        k kVar = new k(0L, null, 2);
        this.head$volatile = kVar;
        this.tail$volatile = kVar;
        this._availablePermits$volatile = i10 - i11;
        this.f1103b = new f(this, 0);
    }

    public final void c(@NotNull d.a aVar) {
        Object objA;
        g gVar;
        long j10;
        while (true) {
            int andDecrement = f1101g.getAndDecrement(this);
            if (andDecrement <= this.f1102a) {
                n nVar = this.f1103b;
                if (andDecrement > 0) {
                    aVar.d(nVar, Unit.f31176a);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1099e;
                k kVar = (k) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f1100f.getAndIncrement(this);
                g gVar2 = g.f1095a;
                long j11 = andIncrement / ((long) j.f1109f);
                while (true) {
                    objA = C3389b.a(kVar, j11, gVar2);
                    if (A.b(objA)) {
                        break;
                    }
                    z zVarA = A.a(objA);
                    while (true) {
                        z zVar = (z) atomicReferenceFieldUpdater.get(this);
                        gVar = gVar2;
                        j10 = j11;
                        if (zVar.f38128c >= zVarA.f38128c) {
                            break;
                        }
                        if (!zVarA.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, zVar, zVarA)) {
                                if (!zVar.f()) {
                                    break;
                                }
                                zVar.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == zVar);
                        if (zVarA.f()) {
                            zVarA.e();
                        }
                        gVar2 = gVar;
                        j11 = j10;
                    }
                    gVar2 = gVar;
                    j11 = j10;
                }
                k kVar2 = (k) A.a(objA);
                int i10 = (int) (andIncrement % ((long) j.f1109f));
                AtomicReferenceArray atomicReferenceArray = kVar2.f1110e;
                do {
                    if (atomicReferenceArray.compareAndSet(i10, null, aVar)) {
                        aVar.c(kVar2, i10);
                        return;
                    }
                } while (atomicReferenceArray.get(i10) == null);
                C c10 = j.f1105b;
                C c11 = j.f1106c;
                do {
                    if (atomicReferenceArray.compareAndSet(i10, c10, c11)) {
                        aVar.d(nVar, Unit.f31176a);
                        return;
                    }
                } while (atomicReferenceArray.get(i10) == c10);
            }
        }
    }

    public final void d() {
        int i10;
        Object objA;
        boolean zA;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1101g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i11 = this.f1102a;
            if (andIncrement >= i11) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i11).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1097c;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f1098d.getAndIncrement(this);
            long j10 = andIncrement2 / ((long) j.f1109f);
            h hVar = h.f1096a;
            while (true) {
                objA = C3389b.a(kVar, j10, hVar);
                if (!A.b(objA)) {
                    z zVarA = A.a(objA);
                    while (true) {
                        z zVar = (z) atomicReferenceFieldUpdater.get(this);
                        if (zVar.f38128c >= zVarA.f38128c) {
                            break;
                        }
                        if (!zVarA.j()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, zVar, zVarA)) {
                                if (!zVar.f()) {
                                    break;
                                }
                                zVar.e();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == zVar);
                        if (zVarA.f()) {
                            zVarA.e();
                        }
                    }
                } else {
                    break;
                }
            }
            k kVar2 = (k) A.a(objA);
            kVar2.a();
            zA = false;
            if (kVar2.f38128c <= j10) {
                int i12 = (int) (andIncrement2 % ((long) j.f1109f));
                C c10 = j.f1105b;
                AtomicReferenceArray atomicReferenceArray = kVar2.f1110e;
                Object andSet = atomicReferenceArray.getAndSet(i12, c10);
                if (andSet == null) {
                    int i13 = j.f1104a;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= i13) {
                            C c11 = j.f1105b;
                            C c12 = j.f1107d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i12, c11, c12)) {
                                    zA = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i12) == c11);
                            zA = !zA;
                            break;
                        }
                        if (atomicReferenceArray.get(i12) == j.f1106c) {
                            zA = true;
                            break;
                        }
                        i14++;
                    }
                } else if (andSet != j.f1108e) {
                    if (andSet instanceof InterfaceC3285j) {
                        InterfaceC3285j interfaceC3285j = (InterfaceC3285j) andSet;
                        C cQ = interfaceC3285j.q(this.f1103b, Unit.f31176a);
                        if (cQ != null) {
                            interfaceC3285j.v(cQ);
                            zA = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof Be.f)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        zA = ((Be.f) andSet).a(this, Unit.f31176a);
                    }
                }
            }
        } while (!zA);
    }
}
