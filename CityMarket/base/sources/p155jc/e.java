package p155jc;

import B.l;
import android.util.Log;
import io.constructor.data.model.browse.BrowseResponse;
import io.flutter.plugin.common.MethodChannel;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.q;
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
@p077ed.e(c = "com.vinneren.lacomer.ConstructorChannelHandler$lookupByIds$1", f = "ConstructorChannelHandler.kt", l = {626, 638, 643}, m = "invokeSuspend", v = 2)
public final class e extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p155jc.a f30721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<String> f30722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<String> f30723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f30724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List<String> f30725f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List<Pair<String, List<String>>> f30726g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f30727h;

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "com.vinneren.lacomer.ConstructorChannelHandler$lookupByIds$1$1", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ BrowseResponse f30730c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MethodChannel.Result result, p155jc.a aVar, BrowseResponse browseResponse, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f30728a = result;
            this.f30729b = aVar;
            this.f30730c = browseResponse;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f30728a, this.f30729b, this.f30730c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            this.f30728a.success(p155jc.a.a(this.f30729b, this.f30730c));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "com.vinneren.lacomer.ConstructorChannelHandler$lookupByIds$1$2", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f30732b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MethodChannel.Result result, Exception exc, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f30731a = result;
            this.f30732b = exc;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(this.f30731a, this.f30732b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Exception exc = this.f30732b;
            String localizedMessage = exc.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = exc.getMessage();
            }
            this.f30731a.error("LOOKUP_BY_IDS_ERROR", localizedMessage, null);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lio/constructor/data/model/browse/BrowseResponse;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @p077ed.e(c = "com.vinneren.lacomer.ConstructorChannelHandler$lookupByIds$1$response$1", f = "ConstructorChannelHandler.kt", l = {627}, m = "invokeSuspend", v = 2)
    public static final class c extends i implements Function1<p045cd.b<? super BrowseResponse>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30733a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<String> f30734b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List<String> f30735c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30736d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f30737e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ List<String> f30738f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ List<Pair<String, List<String>>> f30739g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<String> list, List<String> list2, p155jc.a aVar, String str, List<String> list3, List<? extends Pair<String, ? extends List<String>>> list4, p045cd.b<? super c> bVar) {
            super(1, bVar);
            this.f30734b = list;
            this.f30735c = list2;
            this.f30736d = aVar;
            this.f30737e = str;
            this.f30738f = list3;
            this.f30739g = list4;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return new c(this.f30734b, this.f30735c, this.f30736d, this.f30737e, this.f30738f, this.f30739g, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super BrowseResponse> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws UnsupportedEncodingException {
            List<String> listD;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f30733a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
                return obj;
            }
            q.b(obj);
            p282rc.b bVar = p282rc.b.f35679a;
            String str = this.f30737e;
            p155jc.a aVar = this.f30736d;
            List<String> listB = this.f30735c;
            if (listB == null) {
                listB = p155jc.a.b(aVar, str);
            }
            List<String> list = listB;
            List<String> list2 = this.f30738f;
            if (list2 == null) {
                Regex regex = p155jc.a.f30653b;
                aVar.getClass();
                listD = p155jc.a.d(str);
            } else {
                listD = list2;
            }
            int size = this.f30734b.size();
            Map<String, Object> map = p155jc.a.f30654c;
            Integer num = new Integer(1);
            Integer num2 = new Integer(size);
            this.f30733a = 1;
            bVar.getClass();
            ArrayList arrayListB = p282rc.b.b(bVar, null, null, null, num, num2, null, null, null, list, null, null, this.f30739g, listD, null, null, null, null, null, this.f30734b, null, null, map, null, null, 903839766);
            p298sc.a aVar2 = p282rc.b.f35680b;
            if (aVar2 == null) {
                Intrinsics.l("dataManager");
                throw null;
            }
            Object[] array = arrayListB.toArray(new Pair[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            Object objL = aVar2.f35955a.l(l.k("/browse/items", p298sc.a.a((Pair[]) array)), this);
            return objL == coroutineSingletons ? coroutineSingletons : objL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(p155jc.a aVar, List<String> list, List<String> list2, String str, List<String> list3, List<? extends Pair<String, ? extends List<String>>> list4, MethodChannel.Result result, p045cd.b<? super e> bVar) {
        super(2, bVar);
        this.f30721b = aVar;
        this.f30722c = list;
        this.f30723d = list2;
        this.f30724e = str;
        this.f30725f = list3;
        this.f30726g = list4;
        this.f30727h = result;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new e(this.f30721b, this.f30722c, this.f30723d, this.f30724e, this.f30725f, this.f30726g, this.f30727h, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f30720a;
        MethodChannel.Result result = this.f30727h;
        List<String> list = this.f30722c;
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
            p155jc.a aVar = this.f30721b;
            c cVar = new c(this.f30722c, this.f30723d, aVar, this.f30724e, this.f30725f, this.f30726g, null);
            this.f30720a = 1;
            objC = p155jc.a.c(aVar, "lookupByIds", cVar, this);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            Log.d("ConstructorIO", "lookupByIds OK ids=" + list.size());
            Ae.b bVar = X.f36277a;
            C0 c10 = s.f38119a;
            a aVar2 = new a(result, this.f30721b, (BrowseResponse) objC, null);
            this.f30720a = 2;
            if (C3279g.h(c10, aVar2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } catch (Exception e10) {
            Log.e("ConstructorIO", "LOOKUP_BY_IDS_ERROR → ids=" + list.size() + ": " + e10.getMessage());
            Ae.b bVar2 = X.f36277a;
            C0 c11 = s.f38119a;
            b bVar3 = new b(result, e10, null);
            this.f30720a = 3;
            if (C3279g.h(c11, bVar3, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }
}
