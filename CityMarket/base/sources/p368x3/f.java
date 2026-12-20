package p368x3;

import A3.b;
import B3.c;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p241p3.a;

/* JADX INFO: compiled from: TrackRecommendationClickCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J`\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t2>\u0010\f\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\rj\u0002`\u0013H\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/predict/TrackRecommendationClickCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "mapToProductMapper", "Lcom/emarsys/emarsys_sdk/mapper/MapToProductMapper;", "<init>", "(Lcom/emarsys/emarsys_sdk/mapper/MapToProductMapper;)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f37327a;

    public f(@NotNull c mapToProductMapper) {
        Intrinsics.checkNotNullParameter(mapToProductMapper, "mapToProductMapper");
        this.f37327a = mapToProductMapper;
    }

    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Map productMap = (Map) (map != null ? map.get("product") : null);
        if (productMap == null) {
            throw new IllegalArgumentException("product should not be null!");
        }
        this.f37327a.getClass();
        Intrinsics.checkNotNullParameter(productMap, "productMap");
        Object obj = productMap.get("productId");
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = productMap.get("title");
        Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj2;
        Object obj3 = productMap.get("linkUrlString");
        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) obj3;
        Object obj4 = productMap.get("feature");
        Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.String");
        String str4 = (String) obj4;
        Object obj5 = productMap.get("cohort");
        Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.String");
        String str5 = (String) obj5;
        Object obj6 = productMap.get("customFields");
        Intrinsics.d(obj6, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String?>");
        Map map2 = (Map) obj6;
        String str6 = (String) productMap.get("imageUrlString");
        String str7 = (String) productMap.get("zoomImageUrlString");
        String str8 = (String) productMap.get("categoryPath");
        Boolean bool = (Boolean) productMap.get("available");
        String str9 = (String) productMap.get("productDescription");
        Double d10 = (Double) productMap.get("price");
        Float fValueOf = d10 != null ? Float.valueOf((float) d10.doubleValue()) : null;
        Double d11 = (Double) productMap.get("msrp");
        p161k2.c.f().b(new p385y4.c(str, str2, str3, str4, str5, map2, str6, null, str7, null, str8, bool, str9, fValueOf, d11 != null ? Float.valueOf((float) d11.doubleValue()) : null, (String) productMap.get("album"), (String) productMap.get("actor"), (String) productMap.get("artist"), (String) productMap.get("author"), (String) productMap.get("brand"), (Integer) productMap.get("year"), 640, null));
        resultCallback.invoke(null, null);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return f.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return f.class.hashCode();
    }
}
