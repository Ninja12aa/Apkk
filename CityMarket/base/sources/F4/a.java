package F4;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.net.URLEncoder;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.Charsets;

/* JADX INFO: compiled from: CartItemUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/emarsys/predict/util/CartItemUtils;", "", "<init>", "()V", "cartItemsToQueryParam", "", "items", "", "Lcom/emarsys/predict/api/model/CartItem;", "cartItemToQueryParam", "cartItem", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f1995a = new a();

    private a() {
    }

    @NotNull
    public static String a(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        StringBuilder sb2 = new StringBuilder();
        int size = items.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 != 0) {
                sb2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            }
            p385y4.a aVar = (p385y4.a) items.get(i10);
            sb2.append("i:" + URLEncoder.encode(aVar.getF37803a(), Charsets.UTF_8) + ",p:" + aVar.getF37804b() + ",q:" + aVar.getF37805c());
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
