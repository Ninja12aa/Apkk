package p368x3;

import A3.b;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p241p3.a;

/* JADX INFO: compiled from: TrackPurchaseCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J`\u0010\u0004\u001a\u00020\u00052\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\u00072>\u0010\n\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00050\u000bj\u0002`\u0011H\u0016J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016¨\u0006\u0017"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/predict/TrackPurchaseCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "<init>", "()V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class e implements a {
    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        String str = (String) (map != null ? map.get("orderId") : null);
        if (str == null) {
            throw new IllegalArgumentException("orderId should not be null!");
        }
        List list = (List) (map != null ? map.get("items") : null);
        if (list == null) {
            throw new IllegalArgumentException("items should not be null!");
        }
        p369x4.e eVarF = c.f();
        List<Map> list2 = list;
        ArrayList arrayList = new ArrayList(q.m(list2, 10));
        for (Map map2 : list2) {
            Object obj = map2.get("itemId");
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj;
            Object obj2 = map2.get("price");
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj2).doubleValue();
            Object obj3 = map2.get("quantity");
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            arrayList.add(new p385y4.b(str2, dDoubleValue, ((Double) obj3).doubleValue()));
        }
        eVarF.c(str, arrayList);
        resultCallback.invoke(null, null);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return e.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return e.class.hashCode();
    }
}
