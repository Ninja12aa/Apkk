package p024b8;

import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SettingsCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lb8/i;", "it", "<anonymous>", "(Lb8/i;)Lb8/i;"}, k = 3, mv = {2, 1, 0})
@e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl$updateConfigs$2", f = "SettingsCache.kt", l = {}, m = "invokeSuspend", v = 1)
public final class q extends i implements Function2<i, b<? super i>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f16359a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(i iVar, b<? super q> bVar) {
        super(2, bVar);
        this.f16359a = iVar;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        return new q(this.f16359a, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(i iVar, b<? super i> bVar) {
        return ((q) create(iVar, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        return this.f16359a;
    }
}
