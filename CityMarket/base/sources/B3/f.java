package B3;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptyMap;
import p174kotlin.collections.H;
import p174kotlin.collections.I;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RecommendationLogicMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u001c\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002\u0012\u0004\u0012\u00020\u00050\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\b\u001a\u00020\u00052\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016J(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u000bH\u0002¨\u0006\u000e"}, d2 = {"Lcom/emarsys/emarsys_sdk/mapper/RecommendationLogicMapper;", "Lcom/emarsys/core/Mapper;", "", "", "", "Lcom/emarsys/predict/api/model/Logic;", "<init>", "()V", "map", "input", "mapCartItems", "", "Lcom/emarsys/predict/api/model/CartItem;", "cartItems", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class f implements p224o2.c<Map<String, ? extends Object>, Object> {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public static p385y4.e b(@NotNull Map input) {
        p385y4.e eVar;
        p385y4.e eVar2;
        Intrinsics.checkNotNullParameter(input, "input");
        String str = (String) input.get(Constants.NAME);
        if (str == null) {
            throw new IllegalArgumentException("Name should not be empty!");
        }
        Map map = (Map) input.get("data");
        if (map == null) {
            throw new IllegalArgumentException("Data should not be empty!");
        }
        List list = (List) input.get("variants");
        switch (str.hashCode()) {
            case -1961059229:
                if (str.equals("ALSO_BOUGHT")) {
                    if (map.get("itemId") == null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("ALSO_BOUGHT", I.f(), EmptyList.f31207a);
                        return eVar;
                    }
                    y4.e.a aVar = p385y4.e.f37836d;
                    Object obj = map.get("itemId");
                    Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
                    aVar.getClass();
                    return y4.e.a.a((String) obj);
                }
                throw new IllegalArgumentException("Invalid logic name!");
            case -1853007448:
                if (str.equals("SEARCH")) {
                    if (map.get("searchTerm") == null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("SEARCH", I.f(), EmptyList.f31207a);
                        return eVar;
                    }
                    y4.e.a aVar2 = p385y4.e.f37836d;
                    Object obj2 = map.get("searchTerm");
                    Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
                    String searchTerm = (String) obj2;
                    aVar2.getClass();
                    Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
                    eVar2 = new p385y4.e("SEARCH", H.d(new Pair("q", searchTerm)), EmptyList.f31207a);
                    return eVar2;
                }
                throw new IllegalArgumentException("Invalid logic name!");
            case 2061088:
                if (str.equals("CART")) {
                    if (map.get("cartItems") == null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("CART", I.f(), EmptyList.f31207a);
                        return eVar;
                    }
                    y4.e.a aVar3 = p385y4.e.f37836d;
                    Object obj3 = map.get("cartItems");
                    Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.Any>>");
                    List<Map> list2 = (List) obj3;
                    ArrayList arrayList = new ArrayList(q.m(list2, 10));
                    for (Map map2 : list2) {
                        Object obj4 = map2.get("itemId");
                        Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj4;
                        Object obj5 = map2.get("price");
                        Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.Double");
                        double dDoubleValue = ((Double) obj5).doubleValue();
                        Object obj6 = map2.get("quantity");
                        Intrinsics.d(obj6, "null cannot be cast to non-null type kotlin.Double");
                        arrayList.add(new p385y4.b(str2, dDoubleValue, ((Double) obj6).doubleValue()));
                    }
                    List listI0 = CollectionsKt.i0(arrayList);
                    aVar3.getClass();
                    return y4.e.a.b(listI0);
                }
                throw new IllegalArgumentException("Invalid logic name!");
            case 2223327:
                if (str.equals("HOME")) {
                    if (list != null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("HOME", I.f(), list);
                        return eVar;
                    }
                    y4.e.a aVar4 = p385y4.e.f37836d;
                    EmptyList emptyList = EmptyList.f31207a;
                    aVar4.getClass();
                    EmptyMap emptyMapF = I.f();
                    Intrinsics.c(emptyList);
                    return new p385y4.e("HOME", emptyMapF, emptyList);
                }
                throw new IllegalArgumentException("Invalid logic name!");
            case 324042425:
                if (str.equals("POPULAR")) {
                    if (map.get("categoryPath") == null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("POPULAR", I.f(), EmptyList.f31207a);
                        return eVar;
                    }
                    y4.e.a aVar5 = p385y4.e.f37836d;
                    Object obj7 = map.get("categoryPath");
                    Intrinsics.d(obj7, "null cannot be cast to non-null type kotlin.String");
                    String categoryPath = (String) obj7;
                    aVar5.getClass();
                    Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
                    eVar2 = new p385y4.e("POPULAR", H.d(new Pair("vc", categoryPath)), EmptyList.f31207a);
                    return eVar2;
                }
                throw new IllegalArgumentException("Invalid logic name!");
            case 833137918:
                if (str.equals("CATEGORY")) {
                    if (map.get("categoryPath") == null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("CATEGORY", I.f(), EmptyList.f31207a);
                        return eVar;
                    }
                    y4.e.a aVar6 = p385y4.e.f37836d;
                    Object obj8 = map.get("categoryPath");
                    Intrinsics.d(obj8, "null cannot be cast to non-null type kotlin.String");
                    String categoryPath2 = (String) obj8;
                    aVar6.getClass();
                    Intrinsics.checkNotNullParameter(categoryPath2, "categoryPath");
                    eVar2 = new p385y4.e("CATEGORY", H.d(new Pair("vc", categoryPath2)), EmptyList.f31207a);
                    return eVar2;
                }
                throw new IllegalArgumentException("Invalid logic name!");
            case 1225791040:
                if (str.equals("PERSONAL")) {
                    if (list != null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("PERSONAL", I.f(), list);
                        return eVar;
                    }
                    y4.e.a aVar7 = p385y4.e.f37836d;
                    EmptyList emptyList2 = EmptyList.f31207a;
                    aVar7.getClass();
                    EmptyMap emptyMapF2 = I.f();
                    Intrinsics.c(emptyList2);
                    return new p385y4.e("PERSONAL", emptyMapF2, emptyList2);
                }
                throw new IllegalArgumentException("Invalid logic name!");
            case 1808476171:
                if (str.equals("RELATED")) {
                    if (map.get("itemId") == null) {
                        p385y4.e.f37836d.getClass();
                        eVar = new p385y4.e("RELATED", I.f(), EmptyList.f31207a);
                        return eVar;
                    }
                    y4.e.a aVar8 = p385y4.e.f37836d;
                    Object obj9 = map.get("itemId");
                    Intrinsics.d(obj9, "null cannot be cast to non-null type kotlin.String");
                    aVar8.getClass();
                    return y4.e.a.c((String) obj9);
                }
                throw new IllegalArgumentException("Invalid logic name!");
            default:
                throw new IllegalArgumentException("Invalid logic name!");
        }
    }

    @Override // p224o2.c
    public final /* bridge */ /* synthetic */ Object a(Map<String, ? extends Object> map) {
        return b(map);
    }
}
