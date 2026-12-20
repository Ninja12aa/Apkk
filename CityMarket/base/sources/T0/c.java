package T0;

import P0.InterfaceC0992l;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.InterfaceC3325e;

/* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LT0/c;", "LP0/l;", "LT0/f;", "delegate", "<init>", "(LP0/l;)V", "datastore-preferences-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c implements InterfaceC0992l<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC0992l<f> f7909a;

    /* JADX INFO: compiled from: PreferenceDataStoreFactory.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LT0/f;", "it", "<anonymous>", "(LT0/f;)LT0/f;"}, k = 3, mv = {1, 8, 0})
    @p077ed.e(c = "androidx.datastore.preferences.core.PreferenceDataStore$updateData$2", f = "PreferenceDataStoreFactory.kt", l = {94}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function2<f, p045cd.b<? super f>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f7910a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f7911b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2<f, p045cd.b<? super f>, Object> f7912c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super f, ? super p045cd.b<? super f>, ? extends Object> function2, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f7912c = function2;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            a aVar = new a(this.f7912c, bVar);
            aVar.f7911b = obj;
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
            int i10 = this.f7910a;
            if (i10 == 0) {
                q.b(obj);
                f fVar = (f) this.f7911b;
                this.f7910a = 1;
                obj = this.f7912c.invoke(fVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            f fVar2 = (f) obj;
            Intrinsics.d(fVar2, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
            ((b) fVar2).f7907b.f7905a.set(true);
            return fVar2;
        }
    }

    public c(@NotNull InterfaceC0992l<f> delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f7909a = delegate;
    }

    @Override // P0.InterfaceC0992l
    @Nullable
    public final Object a(@NotNull Function2<? super f, ? super p045cd.b<? super f>, ? extends Object> function2, @NotNull p045cd.b<? super f> bVar) {
        return this.f7909a.a(new a(function2, null), bVar);
    }

    @Override // P0.InterfaceC0992l
    @NotNull
    public final InterfaceC3325e<f> getData() {
        return this.f7909a.getData();
    }
}
