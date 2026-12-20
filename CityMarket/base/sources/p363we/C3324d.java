package p363we;

import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p379xe.r;

/* JADX INFO: renamed from: we.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002Bg\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012:\u0010\u0007\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001c\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096@¢\u0006\u0002\u0010\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000RD\u0010\u0007\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/flow/DistinctFlowImpl;", "T", "Lkotlinx/coroutines/flow/Flow;", "upstream", "keySelector", "Lkotlin/Function1;", "", "areEquivalent", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "old", "new", "", "<init>", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3324d<T> implements InterfaceC3325e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3325e<T> f37026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function1<T, Object> f37027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function2<Object, Object, Boolean> f37028c;

    /* JADX INFO: renamed from: we.d$a */
    /* JADX INFO: compiled from: Distinct.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements InterfaceC3326f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3324d<T> f37029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ I<Object> f37030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3326f<T> f37031c;

        /* JADX INFO: renamed from: we.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Distinct.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @e(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {73}, m = "emit", v = 1)
        public static final class C0487a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f37032a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a<T> f37033b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int f37034c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0487a(a<? super T> aVar, b<? super C0487a> bVar) {
                super(bVar);
                this.f37033b = aVar;
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                this.f37032a = obj;
                this.f37034c |= Integer.MIN_VALUE;
                return this.f37033b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(C3324d<T> c3324d, I<Object> i10, InterfaceC3326f<? super T> interfaceC3326f) {
            this.f37029a = c3324d;
            this.f37030b = i10;
            this.f37031c = interfaceC3326f;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p363we.InterfaceC3326f
        public final Object emit(T t10, b<? super Unit> bVar) {
            C0487a c0487a;
            if (bVar instanceof C0487a) {
                c0487a = (C0487a) bVar;
                int i10 = c0487a.f37034c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0487a.f37034c = i10 - Integer.MIN_VALUE;
                } else {
                    c0487a = new C0487a(this, bVar);
                }
            } else {
                c0487a = new C0487a(this, bVar);
            }
            Object obj = c0487a.f37032a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = c0487a.f37034c;
            if (i11 == 0) {
                q.b(obj);
                C3324d<T> c3324d = this.f37029a;
                T t11 = (T) c3324d.f37027b.invoke(t10);
                I<Object> i12 = this.f37030b;
                Object obj2 = i12.f31220a;
                if (obj2 != r.f37575a && c3324d.f37028c.invoke(obj2, t11).booleanValue()) {
                    return Unit.f31176a;
                }
                i12.f31220a = t11;
                c0487a.f37034c = 1;
                if (this.f37031c.emit(t10, c0487a) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3324d(@NotNull InterfaceC3325e<? extends T> interfaceC3325e, @NotNull Function1<? super T, ? extends Object> function1, @NotNull Function2<Object, Object, Boolean> function2) {
        this.f37026a = interfaceC3325e;
        this.f37027b = function1;
        this.f37028c = function2;
    }

    @Override // p363we.InterfaceC3325e
    @Nullable
    public final Object collect(@NotNull InterfaceC3326f<? super T> interfaceC3326f, @NotNull b<? super Unit> bVar) {
        I i10 = new I();
        i10.f31220a = (T) r.f37575a;
        Object objCollect = this.f37026a.collect(new a(this, i10, interfaceC3326f), bVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
    }
}
