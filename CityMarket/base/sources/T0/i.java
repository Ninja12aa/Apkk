package T0;

import P0.InterfaceC0992l;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Preferences.kt */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: compiled from: Preferences.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LT0/f;", "it", "<anonymous>", "(LT0/f;)LT0/f;"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", f = "Preferences.kt", l = {358}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function2<f, p045cd.b<? super f>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f7921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2<b, p045cd.b<? super Unit>, Object> f7922c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super b, ? super p045cd.b<? super Unit>, ? extends Object> function2, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f7922c = function2;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            a aVar = new a(this.f7922c, bVar);
            aVar.f7921b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(f fVar, p045cd.b<? super f> bVar) {
            return ((a) create(fVar, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f7920a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                b bVar = (b) this.f7921b;
                q.b(obj);
                return bVar;
            }
            q.b(obj);
            b bVar2 = new b(I.q(((f) this.f7921b).a()), false);
            this.f7921b = bVar2;
            this.f7920a = 1;
            return this.f7922c.invoke(bVar2, this) == coroutineSingletons ? coroutineSingletons : bVar2;
        }
    }

    @Nullable
    public static final Object a(@NotNull InterfaceC0992l<f> interfaceC0992l, @NotNull Function2<? super b, ? super p045cd.b<? super Unit>, ? extends Object> function2, @NotNull p045cd.b<? super f> bVar) {
        return interfaceC0992l.a(new a(function2, null), bVar);
    }
}
