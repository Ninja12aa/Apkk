package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConcurrentSessionSequencers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/compat/SessionSequencer;", "", "Landroidx/camera/camera2/pipe/compat/W0;", "concurrentSequencer", "<init>", "(Landroidx/camera/camera2/pipe/compat/W0;)V", "State", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionSequencer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final W0 f12727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p300se.e<State> f12728b;

    /* JADX INFO: compiled from: ConcurrentSessionSequencers.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/camera/camera2/pipe/compat/SessionSequencer$State;", "", "<init>", "(Ljava/lang/String;I)V", "PENDING", "CREATING", "CREATED", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum State {
        PENDING,
        CREATING,
        CREATED;

        private static final /* synthetic */ p092fd.a $ENTRIES = p092fd.b.a(values());

        @NotNull
        public static p092fd.a<State> getEntries() {
            return $ENTRIES;
        }
    }

    public SessionSequencer(@NotNull W0 concurrentSequencer) {
        Intrinsics.checkNotNullParameter(concurrentSequencer, "concurrentSequencer");
        this.f12727a = concurrentSequencer;
        this.f12728b = p300se.b.d(State.PENDING);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull p077ed.c cVar) {
        z1 z1Var;
        if (cVar instanceof z1) {
            z1Var = (z1) cVar;
            int i10 = z1Var.f13126c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                z1Var.f13126c = i10 - Integer.MIN_VALUE;
            } else {
                z1Var = new z1(this, cVar);
            }
        } else {
            z1Var = new z1(this, cVar);
        }
        Object obj = z1Var.f13124a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = z1Var.f13126c;
        W0 w10 = this.f12727a;
        if (i11 == 0) {
            kotlin.q.b(obj);
            Ce.d dVar = w10.f12755a;
            z1Var.f13126c = 1;
            if (dVar.a(z1Var, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        if (!this.f12728b.a(State.PENDING, State.CREATING)) {
            w10.f12755a.b(null);
        }
        return Unit.f31176a;
    }

    public final void b() {
        if (this.f12728b.b(State.CREATED) == State.CREATING) {
            this.f12727a.f12755a.b(null);
        }
    }
}
