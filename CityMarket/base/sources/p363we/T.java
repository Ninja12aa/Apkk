package p363we;

import kotlin.q;
import kotlinx.coroutines.flow.SharingCommand;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p183l7.h;
import p203md.n;
import p316te.P;
import p379xe.l;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\fH\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/flow/StartedWhileSubscribed;", "Lkotlinx/coroutines/flow/SharingStarted;", "stopTimeout", "", "replayExpiration", "<init>", "(JJ)V", "command", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "", "toString", "", "equals", "", "other", "", "hashCode", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class T implements P {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f36989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f36990c;

    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlinx/coroutines/flow/SharingCommand;", "count", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$1", f = "SharingStarted.kt", l = {175, 177, 179, 180, 182}, m = "invokeSuspend", v = 1)
    public static final class a extends i implements n<InterfaceC3326f<? super SharingCommand>, Integer, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ InterfaceC3326f f36992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ int f36993c;

        public a(p045cd.b<? super a> bVar) {
            super(3, bVar);
        }

        @Override // p203md.n
        public final Object a(InterfaceC3326f<? super SharingCommand> interfaceC3326f, Integer num, p045cd.b<? super Unit> bVar) {
            int iIntValue = num.intValue();
            a aVar = T.this.new a(bVar);
            aVar.f36992b = interfaceC3326f;
            aVar.f36993c = iIntValue;
            return aVar.invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0060  */
        /* JADX WARN: Code duplicated, block: B:28:0x006e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x007d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x008c A[RETURN] */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            SharingCommand sharingCommand;
            long j10;
            SharingCommand sharingCommand2;
            InterfaceC3326f interfaceC3326f = this.f36992b;
            int i10 = this.f36993c;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f36991a;
            T t10 = T.this;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        q.b(obj);
                        if (t10.f36990c > 0) {
                            sharingCommand = SharingCommand.STOP;
                            this.f36992b = interfaceC3326f;
                            this.f36993c = i10;
                            this.f36991a = 3;
                            if (interfaceC3326f.emit(sharingCommand, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            j10 = t10.f36990c;
                            this.f36992b = interfaceC3326f;
                            this.f36993c = i10;
                            this.f36991a = 4;
                            if (P.a(j10, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    } else if (i11 == 3) {
                        q.b(obj);
                        j10 = t10.f36990c;
                        this.f36992b = interfaceC3326f;
                        this.f36993c = i10;
                        this.f36991a = 4;
                        if (P.a(j10, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else if (i11 == 4) {
                        q.b(obj);
                    } else if (i11 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                    this.f36992b = null;
                    this.f36993c = i10;
                    this.f36991a = 5;
                    if (interfaceC3326f.emit(sharingCommand2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                q.b(obj);
            } else {
                q.b(obj);
                if (i10 > 0) {
                    SharingCommand sharingCommand3 = SharingCommand.START;
                    this.f36992b = null;
                    this.f36993c = i10;
                    this.f36991a = 1;
                    if (interfaceC3326f.emit(sharingCommand3, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    long j11 = t10.f36989b;
                    this.f36992b = interfaceC3326f;
                    this.f36993c = i10;
                    this.f36991a = 2;
                    if (P.a(j11, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (t10.f36990c > 0) {
                        sharingCommand = SharingCommand.STOP;
                        this.f36992b = interfaceC3326f;
                        this.f36993c = i10;
                        this.f36991a = 3;
                        if (interfaceC3326f.emit(sharingCommand, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        j10 = t10.f36990c;
                        this.f36992b = interfaceC3326f;
                        this.f36993c = i10;
                        this.f36991a = 4;
                        if (P.a(j10, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    sharingCommand2 = SharingCommand.STOP_AND_RESET_REPLAY_CACHE;
                    this.f36992b = null;
                    this.f36993c = i10;
                    this.f36991a = 5;
                    if (interfaceC3326f.emit(sharingCommand2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SharingStarted.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lkotlinx/coroutines/flow/SharingCommand;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.StartedWhileSubscribed$command$2", f = "SharingStarted.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements Function2<SharingCommand, p045cd.b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f36995a;

        public b(p045cd.b<? super b> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            b bVar2 = new b(bVar);
            bVar2.f36995a = obj;
            return bVar2;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(SharingCommand sharingCommand, p045cd.b<? super Boolean> bVar) {
            return ((b) create(sharingCommand, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            SharingCommand sharingCommand = (SharingCommand) this.f36995a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            return Boolean.valueOf(sharingCommand != SharingCommand.START);
        }
    }

    public T(long j10, long j11) {
        this.f36989b = j10;
        this.f36990c = j11;
        if (j10 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j10 + " ms) cannot be negative").toString());
        }
        if (j11 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j11 + " ms) cannot be negative").toString());
    }

    @Override // p363we.P
    @NotNull
    public final InterfaceC3325e<SharingCommand> a(@NotNull U<Integer> u10) {
        a aVar = new a(null);
        int i10 = C3341v.f37107a;
        return C3327g.c(new C3337q(new l(aVar, u10, null, 0, null, 28, null), new b(null)));
    }

    public final boolean equals(@Nullable Object other) {
        if (other instanceof T) {
            T t10 = (T) other;
            if (this.f36989b == t10.f36989b && this.f36990c == t10.f36990c) {
                return true;
            }
        }
        return false;
    }

    @IgnoreJRERequirement
    public final int hashCode() {
        return Long.hashCode(this.f36990c) + (Long.hashCode(this.f36989b) * 31);
    }

    @NotNull
    public final String toString() {
        p013ad.b bVar = new p013ad.b(2);
        long j10 = this.f36989b;
        if (j10 > 0) {
            bVar.add("stopTimeout=" + j10 + "ms");
        }
        long j11 = this.f36990c;
        if (j11 < Long.MAX_VALUE) {
            bVar.add("replayExpiration=" + j11 + "ms");
        }
        return h.h(new StringBuilder("SharingStarted.WhileSubscribed("), CollectionsKt.N(C2979o.a(bVar), null, null, null, 0, null, 63), ')');
    }
}
