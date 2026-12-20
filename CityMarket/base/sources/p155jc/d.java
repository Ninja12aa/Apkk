package p155jc;

import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.medallia.digital.mobilesdk.W0;
import io.constructor.data.model.recommendations.RecommendationsResponse;
import io.constructor.data.model.recommendations.RecommendationsResponseInner;
import io.flutter.plugin.common.MethodChannel;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import kotlin.q;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Regex;
import p316te.C0;
import p316te.C3279g;
import p316te.G;
import p316te.X;
import p395ye.s;

/* JADX INFO: compiled from: ConstructorChannelHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@e(c = "com.vinneren.lacomer.ConstructorChannelHandler$getRecommendations$1", f = "ConstructorChannelHandler.kt", l = {753, 765, 769}, m = "invokeSuspend", v = 2)
public final class d extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p155jc.a f30698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<Pair<String, List<String>>> f30700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f30702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f30703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f30704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List<String> f30705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f30706j;

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$getRecommendations$1$1", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ RecommendationsResponse f30709c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MethodChannel.Result result, p155jc.a aVar, RecommendationsResponse recommendationsResponse, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f30707a = result;
            this.f30708b = aVar;
            this.f30709c = recommendationsResponse;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f30707a, this.f30708b, this.f30709c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Regex regex = p155jc.a.f30653b;
            this.f30708b.getClass();
            RecommendationsResponse recommendationsResponse = this.f30709c;
            RecommendationsResponseInner response = recommendationsResponse.getResponse();
            this.f30707a.success(p155jc.a.e(recommendationsResponse.getResultId(), response != null ? Integer.valueOf(response.getResultCount()) : null, response != null ? response.getResults() : null, null, null, null));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$getRecommendations$1$2", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f30711b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MethodChannel.Result result, Exception exc, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f30710a = result;
            this.f30711b = exc;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(this.f30710a, this.f30711b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Exception exc = this.f30711b;
            String localizedMessage = exc.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = exc.getMessage();
            }
            this.f30710a.error("RECOMMENDATIONS_ERROR", localizedMessage, null);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/constructor/data/model/recommendations/RecommendationsResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$getRecommendations$1$response$1", f = "ConstructorChannelHandler.kt", l = {754}, m = "invokeSuspend", v = 2)
    public static final class c extends i implements Function1<p045cd.b<? super RecommendationsResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f30713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<Pair<String, List<String>>> f30714c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f30715d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f30716e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f30717f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f30718g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ List<String> f30719h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, List<? extends Pair<String, ? extends List<String>>> list, int i10, String str2, String str3, String str4, List<String> list2, p045cd.b<? super c> bVar) {
            super(1, bVar);
            this.f30713b = str;
            this.f30714c = list;
            this.f30715d = i10;
            this.f30716e = str2;
            this.f30717f = str3;
            this.f30718g = str4;
            this.f30719h = list2;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return new c(this.f30713b, this.f30714c, this.f30715d, this.f30716e, this.f30717f, this.f30718g, this.f30719h, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super RecommendationsResponse> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f30712a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            p282rc.b bVar = p282rc.b.f35679a;
            Integer num = new Integer(this.f30715d);
            this.f30712a = 1;
            bVar.getClass();
            ArrayList arrayListB = p282rc.b.b(bVar, null, null, null, null, null, null, null, this.f30716e, null, null, null, this.f30714c, this.f30719h, null, null, num, this.f30717f, this.f30718g, null, null, null, null, null, null, 1039240959);
            p298sc.a aVar = p282rc.b.f35680b;
            if (aVar == null) {
                Intrinsics.l("dataManager");
                throw null;
            }
            Object[] array = arrayListB.toArray(new Pair[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            Object objP = aVar.f35955a.p(android.support.v4.media.session.c.k(W0.f24417c, C1443e.m(1, "recommendations/v1/pods/%s", "format(this, *args)", new Object[]{this.f30713b}), p298sc.a.a((Pair[]) array)), this);
            return objP == coroutineSingletons ? coroutineSingletons : objP;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public d(p155jc.a aVar, String str, List<? extends Pair<String, ? extends List<String>>> list, int i10, String str2, String str3, String str4, List<String> list2, MethodChannel.Result result, p045cd.b<? super d> bVar) {
        super(2, bVar);
        this.f30698b = aVar;
        this.f30699c = str;
        this.f30700d = list;
        this.f30701e = i10;
        this.f30702f = str2;
        this.f30703g = str3;
        this.f30704h = str4;
        this.f30705i = list2;
        this.f30706j = result;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new d(this.f30698b, this.f30699c, this.f30700d, this.f30701e, this.f30702f, this.f30703g, this.f30704h, this.f30705i, this.f30706j, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((d) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f30697a;
        MethodChannel.Result result = this.f30706j;
        p155jc.a aVar = this.f30698b;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                    objC = obj;
                } else {
                    if (i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.f31176a;
            }
            q.b(obj);
            c cVar = new c(this.f30699c, this.f30700d, this.f30701e, this.f30702f, this.f30703g, this.f30704h, this.f30705i, null);
            this.f30697a = 1;
            objC = p155jc.a.c(aVar, "getRecommendations", cVar, this);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            Log.d("ConstructorIO", "getRecommendations OK");
            Ae.b bVar = X.f36277a;
            C0 c10 = s.f38119a;
            a aVar2 = new a(result, aVar, (RecommendationsResponse) objC, null);
            this.f30697a = 2;
            if (C3279g.h(c10, aVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } catch (Exception e10) {
            Ae.b bVar2 = X.f36277a;
            C0 c11 = s.f38119a;
            b bVar3 = new b(result, e10, null);
            this.f30697a = 3;
            if (C3279g.h(c11, bVar3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }
}
