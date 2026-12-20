package p200ma;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.G;

/* JADX INFO: compiled from: InAppRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.inAppMessages.internal.repositories.impl.InAppRepository$cleanCachedInAppMessages$2", f = "InAppRepository.kt", l = {}, m = "invokeSuspend")
public final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p200ma.a f33404a;

    /* JADX INFO: compiled from: InAppRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Set<String> f33405a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Set<String> f33406b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set<String> set, Set<String> set2) {
            super(1);
            this.f33405a = set;
            this.f33406b = set2;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) throws JSONException {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.getCount() == 0) {
                S9.a.b("Attempted to clean 6 month old IAM data, but none exists!");
            } else if (it.moveToFirst()) {
                do {
                    String strA = it.a("message_id");
                    String strA2 = it.a("click_ids");
                    this.f33405a.add(strA);
                    p041c9.i iVar = p041c9.i.f16544a;
                    JSONArray jSONArray = new JSONArray(strA2);
                    iVar.getClass();
                    this.f33406b.addAll(p041c9.i.e(jSONArray));
                } while (it.moveToNext());
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p200ma.a aVar, p045cd.b<? super b> bVar) {
        super(2, bVar);
        this.f33404a = aVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new b(this.f33404a, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        p200ma.a aVar = this.f33404a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        String[] strArr = {"message_id", "click_ids"};
        String[] strArr2 = {String.valueOf((System.currentTimeMillis() / 1000) - 15552000)};
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        try {
            aVar.f33401a.a().a("in_app_message", (240 & 2) != 0 ? null : strArr, (240 & 4) != 0 ? null : "last_display < ?", (240 & 8) != 0 ? null : strArr2, null, null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null, new a(linkedHashSet, linkedHashSet2));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        aVar.f33401a.a().b("in_app_message", "last_display < ?", strArr2);
        p105ga.a aVar2 = aVar.f33403c;
        aVar2.e(linkedHashSet);
        aVar2.h(linkedHashSet2);
        return Unit.f31176a;
    }
}
