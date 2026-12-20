package p155jc;

import android.util.Log;
import io.constructor.data.model.autocomplete.AutocompleteResponse;
import io.constructor.data.model.common.Result;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.q;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.text.Regex;
import p316te.C0;
import p316te.C3279g;
import p316te.G;
import p316te.X;
import p395ye.s;

/* JADX INFO: compiled from: ConstructorChannelHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@e(c = "com.vinneren.lacomer.ConstructorChannelHandler$autocomplete$1", f = "ConstructorChannelHandler.kt", l = {709, 714, 719}, m = "invokeSuspend", v = 2)
public final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f30657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<Pair<String, List<String>>> f30658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f30659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p155jc.a f30660e;

    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$autocomplete$1$1", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p155jc.a f30662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AutocompleteResponse f30663c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MethodChannel.Result result, p155jc.a aVar, AutocompleteResponse autocompleteResponse, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f30661a = result;
            this.f30662b = aVar;
            this.f30663c = autocompleteResponse;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f30661a, this.f30662b, this.f30663c, bVar);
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
            this.f30662b.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            AutocompleteResponse autocompleteResponse = this.f30663c;
            Map<String, List<Result>> sections = autocompleteResponse.getSections();
            if (sections != null) {
                for (Map.Entry<String, List<Result>> entry : sections.entrySet()) {
                    String key = entry.getKey();
                    List<Result> value = entry.getValue();
                    ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(value, 10));
                    Iterator<T> it = value.iterator();
                    while (it.hasNext()) {
                        arrayList.add(p155jc.a.h((Result) it.next()));
                    }
                    linkedHashMap.put(key, arrayList);
                }
            }
            this.f30661a.success(I.h(new Pair("result_id", autocompleteResponse.getResultId()), new Pair("total_num_results_per_section", autocompleteResponse.getTotalNumResultsPerSection()), new Pair("sections", linkedHashMap)));
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: jc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorChannelHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @e(c = "com.vinneren.lacomer.ConstructorChannelHandler$autocomplete$1$2", f = "ConstructorChannelHandler.kt", l = {}, m = "invokeSuspend", v = 2)
    public static final class C0377b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MethodChannel.Result f30664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Exception f30665b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0377b(MethodChannel.Result result, Exception exc, p045cd.b<? super C0377b> bVar) {
            super(2, bVar);
            this.f30664a = result;
            this.f30665b = exc;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new C0377b(this.f30664a, this.f30665b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((C0377b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Exception exc = this.f30665b;
            String localizedMessage = exc.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = exc.getMessage();
            }
            this.f30664a.error("AUTOCOMPLETE_ERROR", localizedMessage, null);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(String str, List<? extends Pair<String, ? extends List<String>>> list, MethodChannel.Result result, p155jc.a aVar, p045cd.b<? super b> bVar) {
        super(2, bVar);
        this.f30657b = str;
        this.f30658c = list;
        this.f30659d = result;
        this.f30660e = aVar;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new b(this.f30657b, this.f30658c, this.f30659d, this.f30660e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f30656a;
        String str = this.f30657b;
        MethodChannel.Result result = this.f30659d;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    if (i10 != 2 && i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.f31176a;
            }
            q.b(obj);
            p282rc.b bVar = p282rc.b.f35679a;
            List<Pair<String, List<String>>> list = this.f30658c;
            this.f30656a = 1;
            obj = p282rc.b.a(bVar, str, list, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            Log.d("ConstructorIO", "autocomplete OK");
            Ae.b bVar2 = X.f36277a;
            C0 c10 = s.f38119a;
            a aVar = new a(result, this.f30660e, (AutocompleteResponse) obj, null);
            this.f30656a = 2;
            if (C3279g.h(c10, aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } catch (Exception e10) {
            Log.e("ConstructorIO", "AUTOCOMPLETE_ERROR → query='" + str + "': " + e10.getMessage());
            Ae.b bVar3 = X.f36277a;
            C0 c11 = s.f38119a;
            C0377b c0377b = new C0377b(result, e10, null);
            this.f30656a = 3;
            if (C3279g.h(c11, c0377b, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }
}
