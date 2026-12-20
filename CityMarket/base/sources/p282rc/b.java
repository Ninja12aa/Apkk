package p282rc;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.camera.camera2.pipe.internal.j;
import androidx.datastore.preferences.protobuf.C1443e;
import com.huawei.hms.framework.common.ContainerUtils;
import com.medallia.digital.mobilesdk.W0;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import io.constructor.data.model.browse.BrowseResultClickRequestBody;
import io.constructor.data.model.browse.BrowseResultLoadRequestBody;
import io.constructor.data.model.common.ResultGroup;
import io.constructor.data.model.common.TrackingItem;
import io.constructor.data.model.common.VariationsMap;
import io.constructor.data.model.conversion.ConversionRequestBody;
import io.constructor.data.model.purchase.PurchaseItem;
import io.constructor.data.model.purchase.PurchaseRequestBody;
import io.constructor.data.model.recommendations.RecommendationResultClickRequestBody;
import io.constructor.data.model.recommendations.RecommendationResultViewRequestBody;
import io.constructor.data.model.search.SearchResultLoadRequestBody;
import io.constructor.data.model.tracking.ItemDetailLoadRequestBody;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.collections.I;
import p174kotlin.collections.K;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p174kotlin.jvm.internal.StringCompanionObject;
import p174kotlin.text.Regex;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;
import p183l7.h;
import p183l7.i;
import zc.c;

/* JADX INFO: compiled from: ConstructorIo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lrc/b;", "", "<init>", "()V", "library_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
@SuppressLint({"StaticFieldLeak"})
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static p298sc.a f35680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static p330uc.a f35681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static p346vc.a f35682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Context f35683e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f35679a = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Gc.a f35684f = new Gc.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JsonAdapter<VariationsMap> f35685g = new Moshi.Builder().build().adapter(VariationsMap.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final SynchronizedLazyImpl f35686h = m.b(a.f35688a);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final C0453b f35687i = C0453b.f35689a;

    /* JADX INFO: compiled from: ConstructorIo.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lyc/a;", "kotlin.jvm.PlatformType", "<anonymous>", "()Lyc/a;"}, k = 3, mv = {1, 5, 1})
    public static final class a extends Lambda implements Function0<p393yc.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f35688a = new a();

        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final p393yc.a invoke() {
            int i10 = 0;
            new yc.b.a(i10);
            Context context = b.f35683e;
            if (context != null) {
                return new p393yc.b(new c(context), i10);
            }
            Intrinsics.l("context");
            throw null;
        }
    }

    /* JADX INFO: renamed from: rc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConstructorIo.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class C0453b extends Lambda implements Function1<String, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0453b f35689a = new C0453b();

        public C0453b() {
            super(1);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            b.f35679a.getClass();
            p298sc.a aVar = b.f35680b;
            if (aVar == null) {
                Intrinsics.l("dataManager");
                throw null;
            }
            Pair[] params = {new Pair("action", "session_start")};
            Intrinsics.checkNotNullParameter(params, "params");
            b.f35684f.a(aVar.f35955a.c(I.p(params)).e(Wc.a.f9169b).c(new h(8), new i(6)));
            return Unit.f31176a;
        }
    }

    private b() {
    }

    public static Object a(b bVar, String str, List list, p155jc.b bVar2) throws UnsupportedEncodingException {
        Set<Map.Entry<String, Integer>> setEntrySet;
        bVar.getClass();
        ArrayList arrayListB = b(bVar, null, null, null, null, null, null, null, null, null, null, null, list, null, null, null, null, null, null, null, null, null, null, null, null, 1006604286);
        p346vc.a aVar = f35682d;
        if (aVar == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        Map<String, Integer> map = aVar.f36702c;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                arrayListB.add(new Pair("num_results_" + entry.getKey(), String.valueOf(((Number) entry.getValue()).intValue())));
            }
        }
        p298sc.a aVar2 = f35680b;
        if (aVar2 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        String strD = Ac.a.d(str);
        Object[] array = arrayListB.toArray(new Pair[0]);
        if (array != null) {
            return aVar2.f35955a.i(android.support.v4.media.session.c.k(W0.f24417c, C1443e.m(1, "autocomplete/%s", "format(this, *args)", new Object[]{strD}), p298sc.a.a((Pair[]) array)), bVar2);
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static ArrayList b(b bVar, Integer num, String str, String str2, Integer num2, Integer num3, String str3, String str4, String str5, List list, String str6, String str7, List list2, List list3, VariationsMap variationsMap, String str8, Integer num4, String str9, String str10, List list4, String str11, Map map, Map map2, String str12, String str13, int i10) throws UnsupportedEncodingException {
        String str14;
        String filterBy;
        List<Pair> listR;
        String strD;
        String strD2;
        String strD3;
        String strD4;
        Integer num5 = (i10 & 1) != 0 ? null : num;
        String str15 = (i10 & 2) != 0 ? null : str;
        String str16 = (i10 & 4) != 0 ? null : str2;
        Integer num6 = (i10 & 8) != 0 ? null : num2;
        Integer num7 = (i10 & 32) != 0 ? null : num3;
        String str17 = (i10 & 64) != 0 ? null : str3;
        String str18 = (i10 & 128) != 0 ? null : str4;
        String str19 = (i10 & 256) != 0 ? null : str5;
        List<String> list5 = (i10 & 512) != 0 ? null : list;
        String str20 = (i10 & 1024) != 0 ? null : str6;
        String str21 = (i10 & 2048) != 0 ? null : str7;
        List list6 = (i10 & 4096) != 0 ? null : list2;
        List list7 = (i10 & Segment.SIZE) != 0 ? null : list3;
        VariationsMap variationsMap2 = (i10 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : variationsMap;
        String str22 = (i10 & 65536) != 0 ? null : str8;
        Integer num8 = (i10 & 131072) != 0 ? null : num4;
        String str23 = (i10 & 262144) != 0 ? null : str9;
        String str24 = (i10 & 524288) != 0 ? null : str10;
        List list8 = (i10 & 2097152) != 0 ? null : list4;
        String str25 = (i10 & 33554432) != 0 ? null : str11;
        Map map3 = (i10 & 67108864) != 0 ? null : map;
        Map map4 = (i10 & 134217728) != 0 ? null : map2;
        String str26 = (i10 & 268435456) != 0 ? null : str12;
        String str27 = (i10 & 536870912) != 0 ? null : str13;
        bVar.getClass();
        ArrayList arrayList = new ArrayList();
        if (num5 != null) {
            Dc.a.p(Ac.a.d("filters[group_id]"), String.valueOf(num5.intValue()), arrayList);
        }
        if (list6 != null) {
            Iterator it = list6.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Iterator it2 = it;
                Iterator it3 = ((Iterable) pair.f31175b).iterator();
                while (it3.hasNext()) {
                    String str28 = (String) it3.next();
                    Iterator it4 = it3;
                    String str29 = String.format("filters[%s]", Arrays.copyOf(new Object[]{pair.f31174a}, 1));
                    Intrinsics.checkNotNullExpressionValue(str29, "format(this, *args)");
                    Dc.a.p(Ac.a.d(str29), Ac.a.d(str28), arrayList);
                    it3 = it4;
                    pair = pair;
                }
                it = it2;
            }
            Unit unit = Unit.f31176a;
        }
        if (list7 == null) {
            str14 = str15;
        } else {
            Iterator it5 = list7.iterator();
            while (it5.hasNext()) {
                String str30 = (String) it5.next();
                Iterator it6 = it5;
                String str31 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{"hidden_fields"}, 1));
                Intrinsics.checkNotNullExpressionValue(str31, "format(this, *args)");
                Dc.a.p(Ac.a.d(str31), Ac.a.d(str30), arrayList);
                it5 = it6;
                str15 = str15;
            }
            str14 = str15;
            Unit unit2 = Unit.f31176a;
        }
        if (variationsMap2 == null) {
            str20 = str20;
        } else {
            if (variationsMap2.getFilterBy() != null) {
                filterBy = variationsMap2.getFilterBy();
                variationsMap2.setFilterBy(null);
            } else {
                filterBy = null;
            }
            String json = f35685g.toJson(variationsMap2);
            Intrinsics.checkNotNullExpressionValue(json, "jsonAdapter.toJson(variationsMap)");
            String strO = n.o(json, "groupBy", "group_by");
            if (filterBy != null) {
                strO = new Regex("\\}$").replace(strO, ",\"filter_by\":" + filterBy + "}");
            }
            arrayList.add(new Pair(Ac.a.d("variations_map"), Ac.a.d(strO)));
            variationsMap2.setFilterBy(filterBy);
            Unit unit3 = Unit.f31176a;
        }
        if (num6 != null) {
            Dc.a.p(Ac.a.d("page"), Ac.a.d(num6.toString()), arrayList);
        }
        if (num7 != null) {
            Dc.a.p(Ac.a.d("num_results_per_page"), Ac.a.d(num7.toString()), arrayList);
        }
        if (str17 != null) {
            Dc.a.p(Ac.a.d("sort_by"), Ac.a.d(str17), arrayList);
        }
        if (str18 != null) {
            Dc.a.p(Ac.a.d("sort_order"), Ac.a.d(str18), arrayList);
        }
        if (str19 != null) {
            Dc.a.p(Ac.a.d("section"), Ac.a.d(str19.toString()), arrayList);
        }
        if (list5 != null) {
            for (String str32 : list5) {
                String str33 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{"hidden_facets"}, 1));
                Intrinsics.checkNotNullExpressionValue(str33, "format(this, *args)");
                Dc.a.p(Ac.a.d(str33), Ac.a.d(str32), arrayList);
            }
            Unit unit4 = Unit.f31176a;
        }
        if (map4 != null) {
            for (Map.Entry entry : map4.entrySet()) {
                String str34 = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof List) {
                    for (Object obj : (Iterable) value) {
                        if (obj instanceof String) {
                            String str35 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{str34}, 1));
                            Intrinsics.checkNotNullExpressionValue(str35, "format(this, *args)");
                            strD = Ac.a.d(str35);
                            strD2 = Ac.a.d((String) obj);
                        } else if ((obj instanceof Number) || (obj instanceof Boolean)) {
                            String str36 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{str34}, 1));
                            Intrinsics.checkNotNullExpressionValue(str36, "format(this, *args)");
                            strD = Ac.a.d(str36);
                            strD2 = obj.toString();
                        }
                        Dc.a.p(strD, strD2, arrayList);
                    }
                } else {
                    if (value instanceof String) {
                        String str37 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{str34}, 1));
                        Intrinsics.checkNotNullExpressionValue(str37, "format(this, *args)");
                        strD3 = Ac.a.d(str37);
                        strD4 = Ac.a.d((String) value);
                    } else if (value instanceof Number ? true : value instanceof Boolean) {
                        String str38 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{str34}, 1));
                        Intrinsics.checkNotNullExpressionValue(str38, "format(this, *args)");
                        strD3 = Ac.a.d(str38);
                        strD4 = value.toString();
                    }
                    Dc.a.p(strD3, strD4, arrayList);
                }
            }
            Unit unit5 = Unit.f31176a;
        }
        if (str26 != null) {
            Dc.a.p(Ac.a.d("sl_campaign_id"), Ac.a.d(str26), arrayList);
        }
        if (str27 != null) {
            Dc.a.p(Ac.a.d("sl_campaign_owner"), Ac.a.d(str27), arrayList);
        }
        if (str20 != null) {
            String str39 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{"groups_sort_by"}, 1));
            Intrinsics.checkNotNullExpressionValue(str39, "format(this, *args)");
            Dc.a.p(Ac.a.d(str39), Ac.a.d(str20), arrayList);
        }
        if (str21 != 0) {
            String str40 = String.format("fmt_options[%s]", Arrays.copyOf(new Object[]{"groups_sort_order"}, 1));
            Intrinsics.checkNotNullExpressionValue(str40, "format(this, *args)");
            Dc.a.p(Ac.a.d(str40), Ac.a.d(str21), arrayList);
        }
        if (str22 != null) {
            Dc.a.p(Ac.a.d("result_id"), Ac.a.d(str22), arrayList);
        }
        if (str14 != null) {
            Dc.a.p(Ac.a.d("group[group_id]"), str14, arrayList);
        }
        if (str16 != 0) {
            Dc.a.p(Ac.a.d("group[display_name]"), Ac.a.d(str16), arrayList);
        }
        if (num8 != null) {
            Dc.a.p(Ac.a.d("num_results"), Ac.a.d(num8.toString()), arrayList);
        }
        if (str23 != null) {
            Dc.a.p(Ac.a.d("item_id"), Ac.a.d(str23.toString()), arrayList);
        }
        if (str24 != null) {
            Dc.a.p(Ac.a.d("term"), Ac.a.d(str24.toString()), arrayList);
        }
        if (list8 != null) {
            Iterator it7 = list8.iterator();
            while (it7.hasNext()) {
                Dc.a.p(Ac.a.d("ids"), Ac.a.d((String) it7.next()), arrayList);
            }
            Unit unit6 = Unit.f31176a;
        }
        if (str25 != null) {
            Dc.a.p(Ac.a.d("pre_filter_expression"), Ac.a.d(str25), arrayList);
        }
        if (map3 != null && (listR = K.r(map3)) != null) {
            for (Pair pair2 : listR) {
                for (Pair pair3 : (Iterable) pair2.f31175b) {
                    for (String str41 : (Iterable) pair3.f31175b) {
                        String str42 = String.format("filters[%s][%s]", Arrays.copyOf(new Object[]{pair2.f31174a, pair3.f31174a}, 2));
                        Intrinsics.checkNotNullExpressionValue(str42, "format(this, *args)");
                        Dc.a.p(Ac.a.d(str42), Ac.a.d(str41), arrayList);
                    }
                }
            }
            Unit unit7 = Unit.f31176a;
        }
        return arrayList;
    }

    public static Map d(Map map, Map map2) {
        if (map2 == null || map2.isEmpty()) {
            return map;
        }
        return (map == null || map.isEmpty()) ? map2 : I.j(map, map2);
    }

    public static void e(b bVar, String term, String originalQuery, String sectionName, ResultGroup resultGroup) throws UnsupportedEncodingException {
        bVar.getClass();
        Intrinsics.checkNotNullParameter(term, "searchTerm");
        Intrinsics.checkNotNullParameter(originalQuery, "originalQuery");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(term, "searchTerm");
        Intrinsics.checkNotNullParameter(originalQuery, "originalQuery");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        ArrayList arrayListB = b(bVar, null, resultGroup == null ? null : resultGroup.getGroupId(), resultGroup == null ? null : resultGroup.getDisplayName(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073414137);
        p298sc.a aVar2 = f35680b;
        if (aVar2 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("section", sectionName), new Pair("original_query", originalQuery), new Pair("tr", "click")};
        Object[] array = arrayListB.toArray(new Pair[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Pair[] encodedParams = (Pair[]) array;
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(encodedParams, "encodedParams");
        f35684f.a(aVar2.f35955a.e(term, I.p(params), I.p(encodedParams)).e(Wc.a.f9169b).c(new i(7), new com.google.gson.internal.b(term, 2)));
    }

    public static void f(b bVar, String filterName, String filterValue, String customerId, int i10, String str, String str2) {
        bVar.getClass();
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        f35684f.a(h(filterName, filterValue, customerId, null, i10, str, str2, null, null, null).e(Wc.a.f9169b).c(new i(5), new i(6)));
    }

    public static void g(b bVar, String filterName, String filterValue, String customerId, String variationId, int i10, String str, String str2) {
        bVar.getClass();
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(variationId, "variationId");
        f35684f.a(h(filterName, filterValue, customerId, variationId, i10, str, str2, null, null, null).e(Wc.a.f9169b).c(new p246p8.a(7), new i(6)));
    }

    @NotNull
    public static Fc.a h(@NotNull String filterName, @NotNull String filterValue, @NotNull String customerId, @Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Map map) {
        String strB;
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        if (str2 == null) {
            p330uc.a aVar2 = f35681c;
            if (aVar2 == null) {
                Intrinsics.l("preferenceHelper");
                throw null;
            }
            strB = aVar2.b();
        } else {
            strB = str2;
        }
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar3.c();
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        int iD = p330uc.a.d(aVar4, null, 3);
        p330uc.a aVar5 = f35681c;
        if (aVar5 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strA = aVar5.a();
        p346vc.a aVar6 = f35682d;
        if (aVar6 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        BrowseResultClickRequestBody browseResultClickRequestBody = new BrowseResultClickRequestBody(filterName, filterValue, customerId, str, i10, "cioand-2.46.0", strC, iD, strA, aVar6.f36703d, aVar6.f36701b, d(aVar6.f36704e, map), Boolean.TRUE, strB, Long.valueOf(System.currentTimeMillis()), str3, str4, str5);
        p298sc.a aVar7 = f35680b;
        if (aVar7 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("section", strB)};
        Pair[] encodedParams = new Pair[0];
        Intrinsics.checkNotNullParameter(browseResultClickRequestBody, "browseResultClickRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(encodedParams, "encodedParams");
        return aVar7.f35955a.o(browseResultClickRequestBody, I.p(params), I.p(encodedParams));
    }

    public static void i(@NotNull String filterName, @NotNull String filterValue, @NotNull String[] itemIds, int i10, @Nullable String str, @NotNull String url, @Nullable Map map) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(itemIds, "itemIds");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        Intrinsics.checkNotNullParameter(url, "url");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        ArrayList arrayList = new ArrayList(itemIds.length);
        int length = itemIds.length;
        int i11 = 0;
        while (i11 < length) {
            String str2 = itemIds[i11];
            i11++;
            arrayList.add(new TrackingItem(str2, null, null, null));
        }
        p330uc.a aVar2 = f35681c;
        if (aVar2 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar2.c();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        int iD = p330uc.a.d(aVar3, null, 3);
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strA = aVar4.a();
        p346vc.a aVar5 = f35682d;
        if (aVar5 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        BrowseResultLoadRequestBody browseResultLoadRequestBody = new BrowseResultLoadRequestBody(filterName, filterValue, arrayList, i10, url, "cioand-2.46.0", strC, iD, strA, aVar5.f36703d, aVar5.f36701b, d(aVar5.f36704e, map), Boolean.TRUE, str, Long.valueOf(System.currentTimeMillis()));
        p298sc.a aVar6 = f35680b;
        if (aVar6 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = new Pair[0];
        Intrinsics.checkNotNullParameter(browseResultLoadRequestBody, "browseResultLoadRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar6.f35955a.f(browseResultLoadRequestBody, I.p(params)).e(Wc.a.f9169b).c(new i(4), new i(6)));
    }

    public static void j(b bVar, String itemName, String customerId, String str, Double d10, String searchTerm, String str2, String str3) {
        bVar.getClass();
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        StringCompanionObject stringCompanionObject = StringCompanionObject.f31225a;
        String strM = C1443e.m(1, "%.2f", "format(format, *args)", new Object[]{d10});
        p330uc.a aVar2 = f35681c;
        if (aVar2 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar2.c();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        int iD = p330uc.a.d(aVar3, null, 3);
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strA = aVar4.a();
        p346vc.a aVar5 = f35682d;
        if (aVar5 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        ConversionRequestBody conversionRequestBody = new ConversionRequestBody(searchTerm, customerId, str, itemName, strM, str3, null, null, "cioand-2.46.0", strC, iD, strA, aVar5.f36703d, aVar5.f36701b, aVar5.f36704e, Boolean.TRUE, str2, Long.valueOf(System.currentTimeMillis()));
        p298sc.a aVar6 = f35680b;
        if (aVar6 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = new Pair[0];
        Intrinsics.checkNotNullParameter(conversionRequestBody, "conversionRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar6.f35955a.j(conversionRequestBody, I.p(params)).e(Wc.a.f9169b).c(new p246p8.a(4), new i(6)));
    }

    public static void k(@Nullable String str) {
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        p298sc.a aVar2 = f35680b;
        if (aVar2 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("action", "focus")};
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar2.f35955a.m(str, I.p(params)).e(Wc.a.f9169b).c(new h(10), new i(6)));
    }

    public static void l(b bVar, String itemName, String customerId, String str, String str2, String url) {
        bVar.getClass();
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(url, "url");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        p330uc.a aVar2 = f35681c;
        if (aVar2 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar2.c();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        int iD = p330uc.a.d(aVar3, null, 3);
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strA = aVar4.a();
        p346vc.a aVar5 = f35682d;
        if (aVar5 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        ItemDetailLoadRequestBody itemDetailLoadRequestBody = new ItemDetailLoadRequestBody(itemName, customerId, str, url, "cioand-2.46.0", strC, iD, strA, aVar5.f36703d, aVar5.f36701b, aVar5.f36704e, Boolean.TRUE, str2, Long.valueOf(System.currentTimeMillis()));
        p298sc.a aVar6 = f35680b;
        if (aVar6 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("section", str2)};
        Intrinsics.checkNotNullParameter(itemDetailLoadRequestBody, "itemDetailLoadRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar6.f35955a.h(itemDetailLoadRequestBody, I.p(params)).e(Wc.a.f9169b).c(new h(5), new i(6)));
    }

    public static void m(b bVar, String[] customerIds, Double d10, String orderID, String str) {
        bVar.getClass();
        Intrinsics.checkNotNullParameter(customerIds, "customerIds");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        ArrayList arrayList = new ArrayList(customerIds.length);
        int length = customerIds.length;
        int i10 = 0;
        while (i10 < length) {
            String str2 = customerIds[i10];
            i10++;
            arrayList.add(new PurchaseItem(str2, null, 0, 6, null));
        }
        Object[] array = arrayList.toArray(new PurchaseItem[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        PurchaseItem[] items = (PurchaseItem[]) array;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(orderID, "orderID");
        ArrayList arrayList2 = new ArrayList();
        int length2 = items.length;
        int i11 = 0;
        while (i11 < length2) {
            PurchaseItem purchaseItem = items[i11];
            i11++;
            int quantity = purchaseItem.getQuantity();
            int i12 = 0;
            while (i12 < quantity) {
                i12++;
                arrayList2.add(purchaseItem);
            }
        }
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        ArrayList arrayListI = p.i(new Pair("section", str));
        p330uc.a aVar2 = f35681c;
        if (aVar2 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar2.c();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        Integer numValueOf = Integer.valueOf(p330uc.a.d(aVar3, null, 3));
        p346vc.a aVar4 = f35682d;
        if (aVar4 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        String str3 = aVar4.f36703d;
        List<String> list = aVar4.f36701b;
        Map<String, String> map = aVar4.f36704e;
        p330uc.a aVar5 = f35681c;
        if (aVar5 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        PurchaseRequestBody purchaseRequestBody = new PurchaseRequestBody(arrayList2, orderID, d10, "cioand-2.46.0", strC, numValueOf, str3, list, map, aVar5.a(), Boolean.TRUE, Long.valueOf(System.currentTimeMillis()));
        p298sc.a aVar6 = f35680b;
        if (aVar6 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Object[] array2 = arrayListI.toArray(new Pair[0]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Pair[] params = (Pair[]) array2;
        Intrinsics.checkNotNullParameter(purchaseRequestBody, "purchaseRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar6.f35955a.n(purchaseRequestBody, I.p(params)).e(Wc.a.f9169b).c(new i(3), new i(6)));
    }

    public static void n(@NotNull String podId, @NotNull String strategyId, @NotNull String customerId, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Map map, @Nullable List list) {
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(strategyId, "strategyId");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        p330uc.a aVar2 = f35681c;
        if (aVar2 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar2.c();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        int iD = p330uc.a.d(aVar3, null, 3);
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strA = aVar4.a();
        p346vc.a aVar5 = f35682d;
        if (aVar5 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        RecommendationResultClickRequestBody recommendationResultClickRequestBody = new RecommendationResultClickRequestBody(podId, strategyId, customerId, str, str3, num, num2, num3, num4, "cioand-2.46.0", strC, iD, strA, aVar5.f36703d, aVar5.f36701b, d(aVar5.f36704e, map), Boolean.TRUE, str2, Long.valueOf(System.currentTimeMillis()), (list == null || list.isEmpty()) ? null : list);
        p298sc.a aVar6 = f35680b;
        if (aVar6 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("section", str2)};
        Intrinsics.checkNotNullParameter(recommendationResultClickRequestBody, "recommendationResultClickRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar6.f35955a.b(recommendationResultClickRequestBody, I.p(params)).e(Wc.a.f9169b).c(new i(8), new i(6)));
    }

    public static void o(@NotNull String podId, @NotNull String[] itemIds, int i10, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable String str2, @NotNull String url, @Nullable Map map, @Nullable List list) {
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(itemIds, "itemIds");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(podId, "podId");
        Intrinsics.checkNotNullParameter(url, "url");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        ArrayList arrayList = new ArrayList(itemIds.length);
        int length = itemIds.length;
        int i11 = 0;
        while (i11 < length) {
            String str3 = itemIds[i11];
            i11++;
            arrayList.add(new TrackingItem(str3, null, null, null));
        }
        p330uc.a aVar2 = f35681c;
        if (aVar2 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar2.c();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        int iD = p330uc.a.d(aVar3, null, 3);
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strA = aVar4.a();
        p346vc.a aVar5 = f35682d;
        if (aVar5 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        RecommendationResultViewRequestBody recommendationResultViewRequestBody = new RecommendationResultViewRequestBody(podId, arrayList, i10, num, num2, str, url, "cioand-2.46.0", strC, iD, strA, aVar5.f36703d, aVar5.f36701b, d(aVar5.f36704e, map), Boolean.TRUE, str2, Long.valueOf(System.currentTimeMillis()), (list == null || list.isEmpty()) ? null : list);
        p298sc.a aVar6 = f35680b;
        if (aVar6 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("section", str2)};
        Intrinsics.checkNotNullParameter(recommendationResultViewRequestBody, "recommendationResultViewRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar6.f35955a.q(recommendationResultViewRequestBody, I.p(params)).e(Wc.a.f9169b).c(new p246p8.a(5), new i(6)));
    }

    public static void p(b bVar, String itemName, String customerId, String str, String term, String str2, String str3) throws UnsupportedEncodingException {
        bVar.getClass();
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(term, "searchTerm");
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(term, "searchTerm");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        ArrayList arrayListB = b(bVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str3, null, null, null, null, null, null, null, null, null, 268369919);
        p298sc.a aVar2 = f35680b;
        if (aVar2 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("section", str2)};
        Object[] array = arrayListB.toArray(new Pair[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Pair[] encodedParams = (Pair[]) array;
        Intrinsics.checkNotNullParameter(itemName, "itemName");
        Intrinsics.checkNotNullParameter(customerId, "customerId");
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(encodedParams, "encodedParams");
        f35684f.a(aVar2.f35955a.k(term, itemName, customerId, str, I.p(params), I.p(encodedParams)).e(Wc.a.f9169b).c(new h(6), new i(6)));
    }

    public static void q(@NotNull String term, int i10, @Nullable String[] strArr, @Nullable Map map) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(term, "term");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        if (strArr != null) {
            arrayList = new ArrayList(strArr.length);
            int length = strArr.length;
            int i11 = 0;
            while (i11 < length) {
                String str = strArr[i11];
                i11++;
                arrayList.add(new TrackingItem(str, null, null, null));
            }
        } else {
            arrayList = null;
        }
        p330uc.a aVar2 = f35681c;
        if (aVar2 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strC = aVar2.c();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        int iD = p330uc.a.d(aVar3, null, 3);
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String strA = aVar4.a();
        p346vc.a aVar5 = f35682d;
        if (aVar5 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        String str2 = aVar5.f36703d;
        List<String> list = aVar5.f36701b;
        Map mapD = d(aVar5.f36704e, map);
        Boolean bool = Boolean.TRUE;
        p330uc.a aVar6 = f35681c;
        if (aVar6 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        SearchResultLoadRequestBody searchResultLoadRequestBody = new SearchResultLoadRequestBody(term, arrayList, i10, "Not Available", "cioand-2.46.0", strC, iD, strA, str2, list, mapD, bool, aVar6.b(), Long.valueOf(System.currentTimeMillis()));
        p298sc.a aVar7 = f35680b;
        if (aVar7 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = new Pair[0];
        Intrinsics.checkNotNullParameter(searchResultLoadRequestBody, "searchResultLoadRequestBody");
        Intrinsics.checkNotNullParameter(params, "params");
        f35684f.a(aVar7.f35955a.d(searchResultLoadRequestBody, I.p(params)).e(Wc.a.f9169b).c(new h(9), new i(6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(@Nullable Context context, @NotNull c constructorIoConfig) {
        String strM;
        Intrinsics.checkNotNullParameter(constructorIoConfig, "constructorIoConfig");
        if (context == null) {
            throw new IllegalStateException("context is null, please init library using ConstructorIo.with(context)");
        }
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        f35683e = applicationContext;
        synchronized (this) {
            if (Vc.a.f8610a == null) {
                Vc.a.f8610a = new h(7);
            }
        }
        Object value = f35686h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-component>(...)");
        p346vc.a aVarC = ((p393yc.a) value).c();
        f35682d = aVarC;
        if (aVarC == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        aVarC.f36702c = constructorIoConfig.f35695f;
        List<Pair<String, String>> value2 = constructorIoConfig.f35694e;
        Intrinsics.checkNotNullParameter(value2, "value");
        ArrayList arrayList = new ArrayList();
        for (Object obj : value2) {
            if (((Pair) obj) != null) {
                arrayList.add(obj);
            }
        }
        String str = "";
        int i10 = 0;
        for (Object obj2 : arrayList) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p.l();
                throw null;
            }
            Pair pair = (Pair) obj2;
            if (i10 == 0) {
                Intrinsics.c(pair);
                strM = Dc.a.l(Ac.a.a((String) pair.f31174a), ContainerUtils.KEY_VALUE_DELIMITER, Ac.a.a((String) pair.f31175b));
            } else {
                Intrinsics.c(pair);
                strM = j.m(";", Ac.a.a((String) pair.f31174a), ContainerUtils.KEY_VALUE_DELIMITER, Ac.a.a((String) pair.f31175b));
            }
            str = ((Object) str) + strM;
            i10 = i11;
        }
        aVarC.f36700a = str;
        p346vc.a aVar = f35682d;
        if (aVar == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        List<String> list = constructorIoConfig.f35693d;
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        aVar.f36701b = list;
        p346vc.a aVar2 = f35682d;
        if (aVar2 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        aVar2.f36704e = constructorIoConfig.f35699j;
        SynchronizedLazyImpl synchronizedLazyImpl = f35686h;
        Object value3 = synchronizedLazyImpl.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "<get-component>(...)");
        p330uc.a aVarB = ((p393yc.a) value3).b();
        f35681c = aVarB;
        String value4 = constructorIoConfig.f35690a;
        Intrinsics.checkNotNullParameter(value4, "value");
        aVarB.f36573a.edit().putString("api key", value4).apply();
        p330uc.a aVar3 = f35681c;
        if (aVar3 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        aVar3.f36573a.edit().putString("service_url", constructorIoConfig.f35691b).apply();
        p330uc.a aVar4 = f35681c;
        if (aVar4 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        aVar4.f36573a.edit().putString("quizzes_service_url", constructorIoConfig.f35692c).apply();
        p330uc.a aVar5 = f35681c;
        if (aVar5 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        aVar5.f36573a.edit().putString("media_service_url", constructorIoConfig.f35700k).apply();
        p330uc.a aVar6 = f35681c;
        if (aVar6 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        aVar6.f36573a.edit().putInt("service_port", constructorIoConfig.f35697h).apply();
        p330uc.a aVar7 = f35681c;
        if (aVar7 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        aVar7.f36573a.edit().putString("service_scheme", constructorIoConfig.f35698i).apply();
        p330uc.a aVar8 = f35681c;
        if (aVar8 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        String value5 = constructorIoConfig.f35696g;
        Intrinsics.checkNotNullParameter(value5, "value");
        aVar8.f36573a.edit().putString("default_item_section", value5).apply();
        p330uc.a aVar9 = f35681c;
        if (aVar9 == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        if (StringsKt.G(aVar9.c())) {
            p330uc.a aVar10 = f35681c;
            if (aVar10 == null) {
                Intrinsics.l("preferenceHelper");
                throw null;
            }
            String value6 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(value6, "randomUUID().toString()");
            Intrinsics.checkNotNullParameter(value6, "value");
            aVar10.f36573a.edit().putString("id", value6).apply();
        }
        Object value7 = synchronizedLazyImpl.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "<get-component>(...)");
        f35680b = ((p393yc.a) value7).a();
    }

    public final void r(@NotNull String term, @NotNull String originalQuery, @Nullable ResultGroup resultGroup) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(term, "searchTerm");
        Intrinsics.checkNotNullParameter(originalQuery, "originalQuery");
        Intrinsics.checkNotNullParameter(term, "searchTerm");
        Intrinsics.checkNotNullParameter(originalQuery, "originalQuery");
        p330uc.a aVar = f35681c;
        if (aVar == null) {
            Intrinsics.l("preferenceHelper");
            throw null;
        }
        p330uc.a.d(aVar, f35687i, 2);
        ArrayList arrayListB = b(this, null, resultGroup == null ? null : resultGroup.getGroupId(), resultGroup == null ? null : resultGroup.getDisplayName(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741817);
        p346vc.a aVar2 = f35682d;
        if (aVar2 == null) {
            Intrinsics.l("configMemoryHolder");
            throw null;
        }
        Map<String, String> map = aVar2.f36704e;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String str = String.format("analytics_tags[%s]", Arrays.copyOf(new Object[]{key}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
                Dc.a.p(Ac.a.d(str), Ac.a.d(value), arrayListB);
            }
        }
        p298sc.a aVar3 = f35680b;
        if (aVar3 == null) {
            Intrinsics.l("dataManager");
            throw null;
        }
        Pair[] params = {new Pair("original_query", originalQuery), new Pair("tr", "search")};
        Object[] array = arrayListB.toArray(new Pair[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Pair[] encodedParams = (Pair[]) array;
        Intrinsics.checkNotNullParameter(term, "term");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(encodedParams, "encodedParams");
        f35684f.a(aVar3.f35955a.a(term, I.p(params), I.p(encodedParams)).e(Wc.a.f9169b).c(new p246p8.a(6), new com.google.gson.internal.b(term, 1)));
    }
}
