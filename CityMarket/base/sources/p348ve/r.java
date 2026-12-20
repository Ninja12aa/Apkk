package p348ve;

import kotlin.e;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.J;
import p183l7.i;
import p316te.Z0;
import p395ye.I;
import p395ye.v;

/* JADX INFO: compiled from: ConflatedBufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B;\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\"\b\u0002\u0010\u0007\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\n¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0090@¢\u0006\u0004\b\u0014\u0010\u0012J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0011\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\u0006\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b \u0010\u0018J\u001e\u0010!\u001a\u00020\t2\n\u0010\"\u001a\u0006\u0012\u0002\b\u00030#2\b\u0010\u0011\u001a\u0004\u0018\u00010$H\u0014J\r\u0010%\u001a\u00020\u000eH\u0010¢\u0006\u0002\b&R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000f¨\u0006'"}, d2 = {"Lkotlinx/coroutines/channels/ConflatedBufferedChannel;", "E", "Lkotlinx/coroutines/channels/BufferedChannel;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "onUndeliveredElement", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "<init>", "(ILkotlinx/coroutines/channels/BufferOverflow;Lkotlin/jvm/functions/Function1;)V", "isConflatedDropOldest", "", "()Z", "send", "element", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendBroadcast", "sendBroadcast$kotlinx_coroutines_core", "trySend", "Lkotlinx/coroutines/channels/ChannelResult;", "trySend-JP2dKIU", "(Ljava/lang/Object;)Ljava/lang/Object;", "trySendImpl", "isSendOp", "trySendImpl-Mj0NB7M", "(Ljava/lang/Object;Z)Ljava/lang/Object;", "trySendDropLatest", "trySendDropLatest-Mj0NB7M", "trySendDropOldest", "trySendDropOldest-JP2dKIU", "registerSelectForSend", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "", "shouldSendSuspend", "shouldSendSuspend$kotlinx_coroutines_core", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class r<E> extends c<E> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final BufferOverflow f36774m;

    public r(int i10, @NotNull BufferOverflow bufferOverflow, @Nullable Function1<? super E, Unit> function1) {
        super(i10, function1);
        this.f36774m = bufferOverflow;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            if (i10 < 1) {
                throw new IllegalArgumentException(i.h("Buffered channel capacity must be at least 1, but ", i10, " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + J.f31221a.b(c.class).q() + " instead").toString());
        }
    }

    public /* synthetic */ r(int i10, BufferOverflow bufferOverflow, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, bufferOverflow, (i11 & 4) != 0 ? null : function1);
    }

    public final Object J(E e10, boolean z10) {
        m mVar;
        l.b bVar;
        Unit unit;
        Function1<E, Unit> function1;
        I iB;
        if (this.f36774m == BufferOverflow.DROP_LATEST) {
            Object objG = super.g(e10);
            l.b bVar2 = l.f36764b;
            if (!(objG instanceof l.c) || (objG instanceof l.a)) {
                return objG;
            }
            if (z10 && (function1 = this.f36731b) != null && (iB = v.b(function1, e10, null)) != null) {
                throw iB;
            }
            l.b bVar3 = l.f36764b;
            unit = Unit.f31176a;
            bVar3.getClass();
        } else {
            Object obj = g.f36744d;
            m mVar2 = (m) c.f36725h.get(this);
            while (true) {
                long andIncrement = c.f36721d.getAndIncrement(this);
                long j10 = andIncrement & 1152921504606846975L;
                boolean zV = v(andIncrement, false);
                int i10 = g.f36742b;
                long j11 = i10;
                long j12 = j10 / j11;
                int i11 = (int) (j10 % j11);
                if (mVar2.f38128c != j12) {
                    m mVarA = c.a(this, j12, mVar2);
                    if (mVarA != null) {
                        mVar = mVarA;
                    } else if (zV) {
                        l.b bVar4 = l.f36764b;
                        Throwable thR = r();
                        bVar4.getClass();
                        return l.b.a(thR);
                    }
                } else {
                    mVar = mVar2;
                }
                int iE = c.e(this, mVar, i11, e10, j10, obj, zV);
                if (iE == 0) {
                    mVar.a();
                    bVar = l.f36764b;
                    unit = Unit.f31176a;
                    break;
                }
                if (iE == 1) {
                    bVar = l.f36764b;
                    unit = Unit.f31176a;
                    break;
                }
                if (iE != 2) {
                    if (iE == 3) {
                        throw new IllegalStateException("unexpected");
                    }
                    if (iE != 4) {
                        if (iE == 5) {
                            mVar.a();
                        }
                        mVar2 = mVar;
                    } else if (j10 < c.f36722e.get(this)) {
                        mVar.a();
                    }
                } else if (zV) {
                    mVar.i();
                } else {
                    Z0 z11 = obj instanceof Z0 ? (Z0) obj : null;
                    if (z11 != null) {
                        z11.c(mVar, i11 + i10);
                    }
                    l((mVar.f38128c * j11) + ((long) i11));
                    l.b bVar5 = l.f36764b;
                    unit = Unit.f31176a;
                    bVar5.getClass();
                }
                l.b bVar6 = l.f36764b;
                Throwable thR2 = r();
                bVar6.getClass();
                return l.b.a(thR2);
            }
            bVar.getClass();
        }
        return unit;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p348ve.c, p348ve.z
    @Nullable
    public final Object f(@NotNull b bVar, Object obj) throws Throwable {
        I iB;
        Object objJ = J(obj, true);
        if (!(objJ instanceof l.a)) {
            return Unit.f31176a;
        }
        l.b(objJ);
        Function1<E, Unit> function1 = this.f36731b;
        if (function1 == null || (iB = v.b(function1, obj, null)) == null) {
            throw r();
        }
        e.a(iB, r());
        throw iB;
    }

    @Override // p348ve.c, p348ve.z
    @NotNull
    public final Object g(E e10) {
        return J(e10, false);
    }

    @Override // p348ve.c
    public final boolean x() {
        return this.f36774m == BufferOverflow.DROP_OLDEST;
    }
}
