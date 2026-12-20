package p155jc;

import android.util.Log;
import androidx.datastore.preferences.protobuf.C1443e;
import com.medallia.digital.mobilesdk.W0;
import io.constructor.data.model.search.SearchResponse;
import io.constructor.data.model.search.SearchResponseInner;
import io.flutter.plugin.common.MethodChannel;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
@e(c = "com.vinneren.lacomer.ConstructorChannelHandler$search$1", f = "ConstructorChannelHandler.kt", l = {493, 507, 512}, m = "invokeSuspend", v = 2)
public final class f extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p155jc.a f30741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30742c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<String> f30743d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f30744e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<String> f30745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List<Pair<String, List<String>>> f30746g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f30747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f30748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f30749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f30750k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f30751l;

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$search$1$1", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ SearchResponse f30754c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MethodChannel.Result result, p155jc.a aVar, SearchResponse searchResponse, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f30752a = result;
            this.f30753b = aVar;
            this.f30754c = searchResponse;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f30752a, this.f30753b, this.f30754c, bVar);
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
            this.f30753b.getClass();
            SearchResponse searchResponse = this.f30754c;
            SearchResponseInner response = searchResponse.getResponse();
            this.f30752a.success(p155jc.a.e(searchResponse.getResultId(), response != null ? response.getResultCount() : null, response != null ? response.getResults() : null, response != null ? response.getFacets() : null, response != null ? response.getGroups() : null, response != null ? response.getFilterSortOptions() : null));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$search$1$2", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30755a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f30756b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MethodChannel.Result result, Exception exc, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f30755a = result;
            this.f30756b = exc;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(this.f30755a, this.f30756b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Exception exc = this.f30756b;
            String localizedMessage = exc.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = exc.getMessage();
            }
            this.f30755a.error("SEARCH_ERROR", localizedMessage, null);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/constructor/data/model/search/SearchResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$search$1$response$1", f = "ConstructorChannelHandler.kt", l = {494}, m = "invokeSuspend", v = 2)
    public static final class c extends i implements Function1<p045cd.b<? super SearchResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f30758b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<String> f30759c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f30761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<String> f30762f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ List<Pair<String, List<String>>> f30763g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ int f30764h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ int f30765i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f30766j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final /* synthetic */ String f30767k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, List<String> list, p155jc.a aVar, String str2, List<String> list2, List<? extends Pair<String, ? extends List<String>>> list3, int i10, int i11, String str3, String str4, p045cd.b<? super c> bVar) {
            super(1, bVar);
            this.f30758b = str;
            this.f30759c = list;
            this.f30760d = aVar;
            this.f30761e = str2;
            this.f30762f = list2;
            this.f30763g = list3;
            this.f30764h = i10;
            this.f30765i = i11;
            this.f30766j = str3;
            this.f30767k = str4;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return new c(this.f30758b, this.f30759c, this.f30760d, this.f30761e, this.f30762f, this.f30763g, this.f30764h, this.f30765i, this.f30766j, this.f30767k, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super SearchResponse> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
            List<String> listD;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f30757a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            p282rc.b bVar = p282rc.b.f35679a;
            String str = this.f30761e;
            p155jc.a aVar = this.f30760d;
            List<String> listB = this.f30759c;
            if (listB == null) {
                listB = p155jc.a.b(aVar, str);
            }
            List<String> list = listB;
            List<String> list2 = this.f30762f;
            if (list2 == null) {
                Regex regex = p155jc.a.f30653b;
                aVar.getClass();
                listD = p155jc.a.d(str);
            } else {
                listD = list2;
            }
            Map<String, Object> map = p155jc.a.f30654c;
            Integer num = new Integer(this.f30764h);
            Integer num2 = new Integer(this.f30765i);
            this.f30757a = 1;
            bVar.getClass();
            ArrayList arrayListB = p282rc.b.b(bVar, null, null, null, num, num2, this.f30766j, this.f30767k, null, list, null, null, this.f30763g, listD, null, null, null, null, null, null, null, null, map, null, null, 905936918);
            p298sc.a aVar2 = p282rc.b.f35680b;
            if (aVar2 == null) {
                Intrinsics.l("dataManager");
                throw null;
            }
            String strD = Ac.a.d(this.f30758b);
            Object[] array = arrayListB.toArray(new Pair[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            Object objG = aVar2.f35955a.g(android.support.v4.media.session.c.k(W0.f24417c, C1443e.m(1, "search/%s", "format(this, *args)", new Object[]{strD}), p298sc.a.a((Pair[]) array)), this);
            return objG == coroutineSingletons ? coroutineSingletons : objG;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(p155jc.a aVar, String str, List<String> list, String str2, List<String> list2, List<? extends Pair<String, ? extends List<String>>> list3, int i10, int i11, String str3, String str4, MethodChannel.Result result, p045cd.b<? super f> bVar) {
        super(2, bVar);
        this.f30741b = aVar;
        this.f30742c = str;
        this.f30743d = list;
        this.f30744e = str2;
        this.f30745f = list2;
        this.f30746g = list3;
        this.f30747h = i10;
        this.f30748i = i11;
        this.f30749j = str3;
        this.f30750k = str4;
        this.f30751l = result;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new f(this.f30741b, this.f30742c, this.f30743d, this.f30744e, this.f30745f, this.f30746g, this.f30747h, this.f30748i, this.f30749j, this.f30750k, this.f30751l, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d5 A[RETURN] */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        MethodChannel.Result result;
        C0 c10;
        b bVar;
        MethodChannel.Result result2;
        String str;
        Object objC;
        SearchResponse searchResponse;
        C0 c11;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f30740a;
        MethodChannel.Result result3 = this.f30751l;
        String str2 = "ConstructorIO";
        try {
            try {
                try {
                    if (i10 != 0) {
                        if (i10 == 1) {
                            q.b(obj);
                            objC = obj;
                            result2 = result3;
                            str = "ConstructorIO";
                        } else {
                            if (i10 != 2 && i10 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            q.b(obj);
                        }
                        return Unit.f31176a;
                    }
                    q.b(obj);
                    p155jc.a aVar = this.f30741b;
                    result2 = result3;
                    str = "ConstructorIO";
                    try {
                        c cVar = new c(this.f30742c, this.f30743d, aVar, this.f30744e, this.f30745f, this.f30746g, this.f30747h, this.f30748i, this.f30749j, this.f30750k, null);
                        this.f30740a = 1;
                        objC = p155jc.a.c(aVar, "search", cVar, this);
                        if (objC == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        result = result2;
                        str2 = str;
                        Log.e(str2, "SEARCH_ERROR → query='" + this.f30742c + "': " + e.getMessage());
                        Ae.b bVar2 = X.f36277a;
                        c10 = s.f38119a;
                        bVar = new b(result, e, null);
                        this.f30740a = 3;
                        if (C3279g.h(c10, bVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        return Unit.f31176a;
                    }
                    a aVar2 = new a(result, this.f30741b, searchResponse, null);
                    this.f30740a = 2;
                    if (C3279g.h(c11, aVar2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Exception e11) {
                    e = e11;
                    Log.e(str2, "SEARCH_ERROR → query='" + this.f30742c + "': " + e.getMessage());
                    Ae.b bVar3 = X.f36277a;
                    c10 = s.f38119a;
                    bVar = new b(result, e, null);
                    this.f30740a = 3;
                    if (C3279g.h(c10, bVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                Log.d(str2, "search OK");
                Ae.b bVar4 = X.f36277a;
                c11 = s.f38119a;
                result = result2;
            } catch (Exception e12) {
                e = e12;
                result = result2;
            }
            searchResponse = (SearchResponse) objC;
            str2 = str;
        } catch (Exception e13) {
            e = e13;
            result = result3;
        }
        return Unit.f31176a;
    }
}
