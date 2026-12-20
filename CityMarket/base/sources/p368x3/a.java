package p368x3;

import B3.d;
import B3.e;
import B3.f;
import S.k;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.m;
import p304t2.b;
import p304t2.c;

/* JADX INFO: compiled from: RecommendProductsCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ`\u0010\n\u001a\u00020\u000b2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r2>\u0010\u0010\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000b0\u0011j\u0002`\u0017H\u0016J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/predict/RecommendProductsCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "logicMapper", "Lcom/emarsys/emarsys_sdk/mapper/RecommendationLogicMapper;", "filterListMapper", "Lcom/emarsys/emarsys_sdk/mapper/RecommendationFilterListMapper;", "productMapper", "Lcom/emarsys/emarsys_sdk/mapper/ProductMapper;", "<init>", "(Lcom/emarsys/emarsys_sdk/mapper/RecommendationLogicMapper;Lcom/emarsys/emarsys_sdk/mapper/RecommendationFilterListMapper;Lcom/emarsys/emarsys_sdk/mapper/ProductMapper;)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a implements p241p3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f37323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f37324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final d f37325c;

    /* JADX INFO: renamed from: x3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RecommendProductsCommand.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class C0491a implements b, m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function1 f37326a;

        public C0491a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f37326a = function;
        }

        @Override // p304t2.b
        public final /* synthetic */ void a(c cVar) {
            this.f37326a.invoke(cVar);
        }

        @Override // p174kotlin.jvm.internal.m
        @NotNull
        public final kotlin.f<?> b() {
            return this.f37326a;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof b) && (obj instanceof m)) {
                return Intrinsics.a(b(), ((m) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }
    }

    public a(@NotNull f logicMapper, @NotNull e filterListMapper, @NotNull d productMapper) {
        Intrinsics.checkNotNullParameter(logicMapper, "logicMapper");
        Intrinsics.checkNotNullParameter(filterListMapper, "filterListMapper");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        this.f37323a = logicMapper;
        this.f37324b = filterListMapper;
        this.f37325c = productMapper;
    }

    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull A3.b resultCallback) {
        k kVar;
        Map map2;
        Integer num;
        String str;
        List listG;
        p385y4.d dVar;
        p385y4.d dVar2;
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        if (map == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (map.get("logic") == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Object obj = map.get("logic");
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        Map map3 = (Map) obj;
        List input = (List) map.get("recommendationFilter");
        Integer num2 = (Integer) map.get("limit");
        String str2 = (String) map.get("availabilityZone");
        k kVar2 = new k(4, this, resultCallback);
        if (input != null) {
            this.f37324b.getClass();
            Intrinsics.checkNotNullParameter(input, "input");
            List list = input;
            ArrayList arrayList = new ArrayList(q.m(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Map map4 = (Map) it.next();
                Object obj2 = map4.get("values");
                Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                List values = (List) obj2;
                Iterator it2 = it;
                k kVar3 = kVar2;
                Map map5 = map3;
                String str3 = str2;
                Integer num3 = num2;
                p385y4.d dVar3 = null;
                if (Intrinsics.a(map4.get("filterType"), "INCLUDE")) {
                    y4.d.a aVar = p385y4.d.f37827e;
                    Object obj3 = map4.get("field");
                    Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
                    String field = (String) obj3;
                    aVar.getClass();
                    Intrinsics.checkNotNullParameter(field, "field");
                    y4.d.c.f37834b.getClass();
                    Intrinsics.checkNotNullParameter(field, "field");
                    y4.d.c cVar = new y4.d.c(field, null);
                    Object obj4 = map4.get("comparison");
                    boolean zA = Intrinsics.a(obj4, "IS");
                    String str4 = cVar.f37835a;
                    if (zA) {
                        String value = (String) values.get(0);
                        Intrinsics.checkNotNullParameter(value, "value");
                        dVar2 = new p385y4.d("INCLUDE", str4, "IS", value);
                        dVar3 = dVar2;
                    } else if (Intrinsics.a(obj4, "HAS")) {
                        String value2 = (String) values.get(0);
                        Intrinsics.checkNotNullParameter(value2, "value");
                        dVar = new p385y4.d("INCLUDE", str4, "HAS", value2);
                        dVar3 = dVar;
                    } else if (Intrinsics.a(obj4, "IN")) {
                        Intrinsics.checkNotNullParameter(values, "values");
                        dVar3 = new p385y4.d("INCLUDE", str4, "IN", (List<String>) values);
                    } else if (Intrinsics.a(obj4, "OVERLAPS")) {
                        Intrinsics.checkNotNullParameter(values, "values");
                        dVar3 = new p385y4.d("INCLUDE", str4, "OVERLAPS", (List<String>) values);
                    }
                } else if (Intrinsics.a(map4.get("filterType"), "EXCLUDE")) {
                    y4.d.a aVar2 = p385y4.d.f37827e;
                    Object obj5 = map4.get("field");
                    Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.String");
                    String field2 = (String) obj5;
                    aVar2.getClass();
                    Intrinsics.checkNotNullParameter(field2, "field");
                    y4.d.b.f37832b.getClass();
                    Intrinsics.checkNotNullParameter(field2, "field");
                    y4.d.b bVar = new y4.d.b(field2, null);
                    Object obj6 = map4.get("comparison");
                    boolean zA2 = Intrinsics.a(obj6, "IS");
                    String str5 = bVar.f37833a;
                    if (zA2) {
                        String value3 = (String) values.get(0);
                        Intrinsics.checkNotNullParameter(value3, "value");
                        dVar2 = new p385y4.d("EXCLUDE", str5, "IS", value3);
                        dVar3 = dVar2;
                    } else if (Intrinsics.a(obj6, "HAS")) {
                        String value4 = (String) values.get(0);
                        Intrinsics.checkNotNullParameter(value4, "value");
                        dVar = new p385y4.d("EXCLUDE", str5, "HAS", value4);
                        dVar3 = dVar;
                    } else if (Intrinsics.a(obj6, "IN")) {
                        Intrinsics.checkNotNullParameter(values, "values");
                        dVar3 = new p385y4.d("EXCLUDE", str5, "IN", (List<String>) values);
                    } else if (Intrinsics.a(obj6, "OVERLAPS")) {
                        Intrinsics.checkNotNullParameter(values, "values");
                        dVar3 = new p385y4.d("EXCLUDE", str5, "OVERLAPS", (List<String>) values);
                    }
                }
                arrayList.add(dVar3);
                it = it2;
                kVar2 = kVar3;
                map3 = map5;
                str2 = str3;
                num2 = num3;
            }
            kVar = kVar2;
            map2 = map3;
            num = num2;
            str = str2;
            listG = CollectionsKt.G(arrayList);
        } else {
            kVar = kVar2;
            map2 = map3;
            num = num2;
            str = str2;
            listG = EmptyList.f31207a;
        }
        List list2 = listG;
        f fVar = this.f37323a;
        if (num != null && !list2.isEmpty() && str != null) {
            p369x4.e eVarF = p161k2.c.f();
            fVar.getClass();
            eVarF.o(f.b(map2), list2, num.intValue(), str, new C0491a(kVar));
            return;
        }
        k kVar4 = kVar;
        List list3 = list2;
        if (!list3.isEmpty() && str != null) {
            p369x4.e eVarF2 = p161k2.c.f();
            fVar.getClass();
            eVarF2.l(f.b(map2), list2, str, new C0491a(kVar4));
            return;
        }
        String str6 = str;
        if (!list3.isEmpty() && num != null) {
            p369x4.e eVarF3 = p161k2.c.f();
            fVar.getClass();
            eVarF3.k(f.b(map2), list2, num.intValue(), new C0491a(kVar4));
            return;
        }
        if (num != null && str6 != null) {
            p369x4.e eVarF4 = p161k2.c.f();
            fVar.getClass();
            eVarF4.p(f.b(map2), num.intValue(), str6, new C0491a(kVar4));
            return;
        }
        if (str6 != null) {
            p369x4.e eVarF5 = p161k2.c.f();
            fVar.getClass();
            eVarF5.n(f.b(map2), str6, new C0491a(kVar4));
        } else if (num != null) {
            p369x4.e eVarF6 = p161k2.c.f();
            fVar.getClass();
            eVarF6.q(f.b(map2), num.intValue(), new C0491a(kVar4));
        } else if (list3.isEmpty()) {
            p369x4.e eVarF7 = p161k2.c.f();
            fVar.getClass();
            eVarF7.m(f.b(map2), new C0491a(kVar4));
        } else {
            p369x4.e eVarF8 = p161k2.c.f();
            fVar.getClass();
            eVarF8.j(f.b(map2), list2, new C0491a(kVar4));
        }
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return a.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return a.class.hashCode();
    }
}
