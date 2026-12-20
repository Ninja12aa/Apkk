package p408zb;

import com.huawei.hms.api.ConnectionResult;
import com.onesignal.common.threading.F;
import com.onesignal.debug.LogLevel;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.f;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lzb/a;", "Lyb/a;", "LCb/a;", "_outcomeController", "<init>", "(LCb/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class a implements p392yb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Cb.a f38319a;

    /* JADX INFO: renamed from: zb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SessionManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.session.internal.SessionManager$addOutcome$1", f = "SessionManager.kt", l = {ConnectionResult.SERVICE_MISSING_PERMISSION}, m = "invokeSuspend")
    public static final class C0514a extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38320a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f38322c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0514a(String str, p045cd.b<? super C0514a> bVar) {
            super(1, bVar);
            this.f38322c = str;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new C0514a(this.f38322c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((C0514a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38320a;
            if (i10 == 0) {
                q.b(obj);
                Cb.a aVar = a.this.f38319a;
                this.f38320a = 1;
                if (aVar.b(this.f38322c, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: SessionManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.session.internal.SessionManager$addOutcomeWithValue$1", f = "SessionManager.kt", l = {42}, m = "invokeSuspend")
    public static final class b extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38323a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f38325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f38326d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, float f10, p045cd.b<? super b> bVar) {
            super(1, bVar);
            this.f38325c = str;
            this.f38326d = f10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new b(this.f38325c, this.f38326d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38323a;
            if (i10 == 0) {
                q.b(obj);
                Cb.a aVar = a.this.f38319a;
                this.f38323a = 1;
                if (aVar.d(this.f38325c, this.f38326d, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: SessionManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.session.internal.SessionManager$addUniqueOutcome$1", f = "SessionManager.kt", l = {29}, m = "invokeSuspend")
    public static final class c extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38327a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f38329c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, p045cd.b<? super c> bVar) {
            super(1, bVar);
            this.f38329c = str;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new c(this.f38329c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f38327a;
            if (i10 == 0) {
                q.b(obj);
                Cb.a aVar = a.this.f38319a;
                this.f38327a = 1;
                if (aVar.c(this.f38329c, this) == coroutineSingletons) {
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

    public a(@NotNull Cb.a _outcomeController) {
        Intrinsics.checkNotNullParameter(_outcomeController, "_outcomeController");
        this.f38319a = _outcomeController;
    }

    @Override // p392yb.a
    public final void a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        S9.a.f(LogLevel.DEBUG, "sendOutcome(name: " + name + ')');
        if (f.c(name, "addOutcome: name")) {
            return;
        }
        F.g(new C0514a(name, null));
    }

    @Override // p392yb.a
    public final void b(@NotNull String name, float f10) {
        Intrinsics.checkNotNullParameter(name, "name");
        S9.a.f(LogLevel.DEBUG, "sendOutcomeWithValue(name: " + name + ", value: " + f10 + ')');
        if (f.c(name, "addOutcomeWithValue: name")) {
            return;
        }
        F.g(new b(name, f10, null));
    }

    @Override // p392yb.a
    public final void c(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        S9.a.f(LogLevel.DEBUG, "sendUniqueOutcome(name: " + name + ')');
        if (f.c(name, "addUniqueOutcome: name")) {
            return;
        }
        F.g(new c(name, null));
    }
}
