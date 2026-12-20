package P0;

import java.io.File;
import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: MulticastFileObserver.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lve/w;", "", "<anonymous>", "(Lve/w;)V"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.MulticastFileObserver$Companion$observe$1", f = "MulticastFileObserver.android.kt", l = {84, 85}, m = "invokeSuspend")
public final class h0 extends p077ed.i implements Function2<p348ve.w<? super Unit>, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g0 f5702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f5704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ File f5705d;

    /* JADX INFO: compiled from: MulticastFileObserver.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p316te.Z f5706a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p316te.Z z10) {
            super(0);
            this.f5706a = z10;
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            this.f5706a.dispose();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: MulticastFileObserver.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "fileName", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ File f5707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p348ve.w<Unit> f5708b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(File file, p348ve.w<? super Unit> wVar) {
            super(1);
            this.f5707a = file;
            this.f5708b = wVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            if (Intrinsics.a(str, this.f5707a.getName())) {
                p348ve.n.a(this.f5708b, Unit.f31176a);
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(File file, p045cd.b<? super h0> bVar) {
        super(2, bVar);
        this.f5705d = file;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        h0 h0Var = new h0(this.f5705d, bVar);
        h0Var.f5704c = obj;
        return h0Var;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p348ve.w<? super Unit> wVar, p045cd.b<? super Unit> bVar) {
        return ((h0) create(wVar, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [te.Z] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r6v3, types: [P0.g0] */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        p348ve.w wVar;
        ?? r10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5703b;
        if (i10 != 0) {
            if (i10 == 1) {
                g0 g0Var = this.f5702a;
                wVar = (p348ve.w) this.f5704c;
                kotlin.q.b(obj);
                r10 = g0Var;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return Unit.f31176a;
        }
        kotlin.q.b(obj);
        p348ve.w wVar2 = (p348ve.w) this.f5704c;
        final b bVar = new b(this.f5705d, wVar2);
        i0.a aVar = i0.f5714b;
        File parentFile = this.f5705d.getParentFile();
        Intrinsics.c(parentFile);
        aVar.getClass();
        final String key = parentFile.getCanonicalFile().getPath();
        synchronized (i0.f5715c) {
            try {
                LinkedHashMap linkedHashMap = i0.f5716d;
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Object i0Var = linkedHashMap.get(key);
                if (i0Var == null) {
                    i0Var = new i0(key, null);
                    linkedHashMap.put(key, i0Var);
                }
                i0 i0Var2 = (i0) i0Var;
                i0Var2.f5717a.add(bVar);
                if (i0Var2.f5717a.size() == 1) {
                    i0Var2.startWatching();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ?? r11 = new p316te.Z() { // from class: P0.g0
            @Override // p316te.Z
            public final void dispose() {
                String str = key;
                h0.b observer = bVar;
                Intrinsics.checkNotNullParameter(observer, "$observer");
                synchronized (i0.f5715c) {
                    try {
                        i0.f5714b.getClass();
                        LinkedHashMap linkedHashMap2 = i0.f5716d;
                        i0 i0Var3 = (i0) linkedHashMap2.get(str);
                        if (i0Var3 != null) {
                            i0Var3.f5717a.remove(observer);
                            if (i0Var3.f5717a.isEmpty()) {
                                linkedHashMap2.remove(str);
                                i0Var3.stopWatching();
                            }
                        }
                        Unit unit = Unit.f31176a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        };
        Unit unit = Unit.f31176a;
        this.f5704c = wVar2;
        this.f5702a = r11;
        this.f5703b = 1;
        if (wVar2.f(this, unit) == coroutineSingletons) {
            return coroutineSingletons;
        }
        wVar = wVar2;
        r10 = r11;
        a aVar2 = new a(r10);
        this.f5704c = null;
        this.f5702a = null;
        this.f5703b = 2;
        if (p348ve.u.a(wVar, aVar2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }
}
