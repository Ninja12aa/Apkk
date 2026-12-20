package p369x4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083f3.d;
import p098g3.b;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.c;

/* JADX INFO: compiled from: PredictResponseMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\b\u0017\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016J.\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u000eH\u0012¨\u0006\u000f"}, d2 = {"Lcom/emarsys/predict/PredictResponseMapper;", "Lcom/emarsys/core/Mapper;", "Lcom/emarsys/core/response/ResponseModel;", "", "Lcom/emarsys/predict/api/model/Product;", "<init>", "()V", "map", "responseModel", "createProductFromFields", "feature", "", "cohort", "productFields", "", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class g implements c<Z2.c, List<? extends p385y4.c>> {
    public static p385y4.c b(String str, String str2, LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMapQ = I.q(linkedHashMap);
        String str3 = (String) linkedHashMapQ.remove("msrp");
        String str4 = (String) linkedHashMapQ.remove("price");
        String str5 = (String) linkedHashMapQ.remove("available");
        Object objRemove = linkedHashMapQ.remove("item");
        Intrinsics.c(objRemove);
        String str6 = (String) objRemove;
        Object objRemove2 = linkedHashMapQ.remove("title");
        Intrinsics.c(objRemove2);
        String str7 = (String) objRemove2;
        Object objRemove3 = linkedHashMapQ.remove("link");
        Intrinsics.c(objRemove3);
        String str8 = (String) objRemove3;
        String str9 = (String) linkedHashMapQ.remove("category");
        Boolean boolValueOf = str5 != null ? Boolean.valueOf(Boolean.parseBoolean(str5)) : null;
        Float fValueOf = str3 != null ? Float.valueOf(Float.parseFloat(str3)) : null;
        Float fValueOf2 = str4 != null ? Float.valueOf(Float.parseFloat(str4)) : null;
        String str10 = (String) linkedHashMapQ.remove("image");
        String str11 = (String) linkedHashMapQ.remove("zoom_image");
        String str12 = (String) linkedHashMapQ.remove("description");
        String str13 = (String) linkedHashMapQ.remove("album");
        String str14 = (String) linkedHashMapQ.remove("actor");
        String str15 = (String) linkedHashMapQ.remove("artist");
        String str16 = (String) linkedHashMapQ.remove("author");
        String str17 = (String) linkedHashMapQ.remove("brand");
        String str18 = (String) linkedHashMapQ.remove("year");
        return new p385y4.c(str6, str7, str8, str, str2, linkedHashMapQ, str10, null, str11, null, str9, boolValueOf, str12, fValueOf2, fValueOf, str13, str14, str15, str16, str17, str18 != null ? Integer.valueOf(Integer.parseInt(str18)) : null, 640, null);
    }

    @NotNull
    public static ArrayList c(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        ArrayList arrayList = new ArrayList();
        try {
            String str = responseModel.f10167e;
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("products")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("products");
                    JSONObject jSONObject3 = jSONObject.getJSONObject("features");
                    String string = jSONObject.getString("cohort");
                    Iterator<String> itKeys = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONArray jSONArray = jSONObject3.getJSONObject(next).getJSONArray("items");
                        int length = jSONArray.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            JSONObject jSONObject4 = jSONObject2.getJSONObject(jSONArray.getJSONObject(i10).getString("id"));
                            Intrinsics.c(jSONObject4);
                            LinkedHashMap linkedHashMapE = p051d3.g.e(jSONObject4);
                            Intrinsics.c(next);
                            Intrinsics.c(string);
                            arrayList.add(b(next, string, linkedHashMapE));
                        }
                    }
                }
            }
        } catch (JSONException e10) {
            d.a aVar = d.f27256h;
            b bVar = new b(e10, null, 2, null);
            aVar.getClass();
            d.a.b(bVar);
        }
        return arrayList;
    }

    @Override // p224o2.c
    public final /* bridge */ /* synthetic */ List<? extends p385y4.c> a(Z2.c cVar) {
        return c(cVar);
    }
}
