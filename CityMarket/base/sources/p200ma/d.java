package p200ma;

import X9.C1277a;
import X9.h;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import p045cd.b;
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
@e(c = "com.onesignal.inAppMessages.internal.repositories.impl.InAppRepository$listInAppMessages$2", f = "InAppRepository.kt", l = {}, m = "invokeSuspend")
public final class d extends i implements Function2<G, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p200ma.a f33411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<C1277a> f33412b;

    /* JADX INFO: compiled from: InAppRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lv9/a;", "it", "", "invoke", "(Lv9/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<p343v9.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p200ma.a f33413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<C1277a> f33414b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p200ma.a aVar, List<C1277a> list) {
            super(1);
            this.f33413a = aVar;
            this.f33414b = list;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p343v9.a aVar) throws JSONException {
            p343v9.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.moveToFirst()) {
                do {
                    String strA = it.a("message_id");
                    String strA2 = it.a("click_ids");
                    int iE = it.e("display_quantity");
                    long jC = it.c("last_display");
                    boolean z10 = it.e("displayed_in_session") == 1;
                    p041c9.i iVar = p041c9.i.f16544a;
                    JSONArray jSONArray = new JSONArray(strA2);
                    iVar.getClass();
                    LinkedHashSet linkedHashSetE = p041c9.i.e(jSONArray);
                    p200ma.a aVar2 = this.f33413a;
                    this.f33414b.add(new C1277a(strA, linkedHashSetE, z10, new h(iE, jC, aVar2.f33402b), aVar2.f33402b));
                } while (it.moveToNext());
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p200ma.a aVar, List<C1277a> list, b<? super d> bVar) {
        super(2, bVar);
        this.f33411a = aVar;
        this.f33412b = list;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@Nullable Object obj, @NotNull b<?> bVar) {
        return new d(this.f33411a, this.f33412b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<? super Unit> bVar) {
        return ((d) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        p200ma.a aVar = this.f33411a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        try {
            aVar.f33401a.a().a("in_app_message", (240 & 2) != 0 ? null : null, (240 & 4) != 0 ? null : null, (240 & 8) != 0 ? null : null, null, null, (240 & 64) != 0 ? null : null, (240 & 128) != 0 ? null : null, new a(aVar, this.f33412b));
        } catch (JSONException e10) {
            S9.a.c("Generating JSONArray from iam click ids:JSON Failed.", e10);
        }
        return Unit.f31176a;
    }
}
