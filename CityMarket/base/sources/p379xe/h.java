package p379xe;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;
import p395ye.E;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.internal.ChannelFlowKt", f = "ChannelFlow.kt", l = {221}, m = "withContextUndispatched", v = 1)
    public static final class a<T, V> extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public CoroutineContext f37541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f37542b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Function2 f37543c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CoroutineContext f37544d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Object f37545e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public /* synthetic */ Object f37546f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f37547g;

        public a(b<? super a> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37546f = obj;
            this.f37547g |= Integer.MIN_VALUE;
            return h.a(null, null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T, V> Object a(@NotNull CoroutineContext coroutineContext, V v10, @NotNull Object obj, @NotNull Function2<? super V, ? super b<? super T>, ? extends Object> function2, @NotNull b<? super T> bVar) throws Throwable {
        a frame;
        Object objC;
        Object objInvoke;
        if (bVar instanceof a) {
            frame = (a) bVar;
            int i10 = frame.f37547g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                frame.f37547g = i10 - Integer.MIN_VALUE;
            } else {
                frame = new a(bVar);
            }
        } else {
            frame = new a(bVar);
        }
        Object obj2 = frame.f37546f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = frame.f37547g;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = frame.f37545e;
            CoroutineContext coroutineContext2 = frame.f37544d;
            try {
                q.b(obj2);
                objC = obj3;
                coroutineContext = coroutineContext2;
                E.a(coroutineContext, objC);
                return obj2;
            } catch (Throwable th) {
                objC = obj3;
                coroutineContext = coroutineContext2;
                th = th;
                E.a(coroutineContext, objC);
                throw th;
            }
        }
        q.b(obj2);
        objC = E.c(coroutineContext, obj);
        try {
            frame.f37541a = coroutineContext;
            frame.f37542b = v10;
            frame.f37543c = function2;
            frame.f37544d = coroutineContext;
            frame.f37545e = objC;
            frame.f37547g = 1;
            v vVar = new v(frame, coroutineContext);
            if (function2 instanceof p077ed.a) {
                P.e(2, function2);
                objInvoke = function2.invoke(v10, vVar);
            } else {
                objInvoke = p061dd.a.c(function2, v10, vVar);
            }
            obj2 = objInvoke;
            if (obj2 == coroutineSingletons) {
                Intrinsics.checkNotNullParameter(frame, "frame");
            }
            if (obj2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            E.a(coroutineContext, objC);
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            E.a(coroutineContext, objC);
            throw th;
        }
    }
}
