package M3;

import C4.c;
import N3.k;
import W2.b;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;
import p174kotlin.text.n;

/* JADX INFO: compiled from: MerchantIdHeaderMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/emarsys/mapper/MerchantIdHeaderMapper;", "Lcom/emarsys/mobileengage/request/mapper/AbstractRequestMapper;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "predictRequestContext", "Lcom/emarsys/predict/request/PredictRequestContext;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/mobileengage/util/RequestModelHelper;Lcom/emarsys/predict/request/PredictRequestContext;)V", "getRequestContext", "()Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "getRequestModelHelper", "()Lcom/emarsys/mobileengage/util/RequestModelHelper;", "createHeaders", "", "", "requestModel", "Lcom/emarsys/core/request/model/RequestModel;", "shouldMapRequestModel", "", "Companion", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends p258q4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p338v4.a f4650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f4651b;

    /* JADX INFO: renamed from: M3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MerchantIdHeaderMapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/emarsys/mapper/MerchantIdHeaderMapper$Companion;", "", "<init>", "()V", "MERCHANT_ID_HEADER", "", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0063a {
        private C0063a() {
        }

        public /* synthetic */ C0063a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        new C0063a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull k requestContext, @NotNull p338v4.a requestModelHelper, @NotNull c predictRequestContext) {
        super(requestContext, requestModelHelper);
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        Intrinsics.checkNotNullParameter(predictRequestContext, "predictRequestContext");
        this.f4650a = requestModelHelper;
        this.f4651b = predictRequestContext;
    }

    @Override // p258q4.a
    @NotNull
    public final Map<String, String> b(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        LinkedHashMap linkedHashMapQ = I.q(requestModel.f8814c);
        c cVar = this.f4651b;
        String str = cVar.f967a;
        if (str != null && !StringsKt.G(str)) {
            String str2 = cVar.f967a;
            Intrinsics.c(str2);
            linkedHashMapQ.put("X-Merchant-Id", str2);
        }
        return linkedHashMapQ;
    }

    @Override // p258q4.a
    public final boolean d(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        p338v4.a aVar = this.f4650a;
        if (!aVar.e(requestModel) && !aVar.c(requestModel)) {
            Intrinsics.checkNotNullParameter(requestModel, "requestModel");
            String strA = aVar.f36625a.a();
            String string = requestModel.f8818g.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!n.q(string, strA, false) || StringsKt.B(string, "apps", false) || !n.i(string, "/contact-token", false)) {
                return false;
            }
        }
        String str = this.f4651b.f967a;
        return (str == null || StringsKt.G(str)) ? false : true;
    }
}
