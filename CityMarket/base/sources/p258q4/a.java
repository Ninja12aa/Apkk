package p258q4;

import N3.k;
import W2.b;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p224o2.c;

/* JADX INFO: compiled from: AbstractRequestMapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u00102\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000e\u001a\u00020\u0002H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u0002H&R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/emarsys/mobileengage/request/mapper/AbstractRequestMapper;", "Lcom/emarsys/core/Mapper;", "Lcom/emarsys/core/request/model/RequestModel;", "requestContext", "Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/mobileengage/MobileEngageRequestContext;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "getRequestContext", "()Lcom/emarsys/mobileengage/MobileEngageRequestContext;", "getRequestModelHelper", "()Lcom/emarsys/mobileengage/util/RequestModelHelper;", "map", "requestModel", "createPayload", "", "", "", "createHeaders", "shouldMapRequestModel", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a implements c<b, b> {
    public a(@NotNull k requestContext, @Nullable p338v4.a aVar) {
        Intrinsics.checkNotNullParameter(requestContext, "requestContext");
    }

    public /* synthetic */ a(k kVar, p338v4.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, (i10 & 2) != 0 ? null : aVar);
    }

    @Override // p224o2.c
    public final b a(b bVar) {
        b requestModel = bVar;
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        if (!d(requestModel)) {
            return requestModel;
        }
        Map<String, String> headers = b(requestModel);
        Map<String, ? extends Object> payload = c(requestModel);
        if (requestModel instanceof W2.a) {
            W2.a.C0118a c0118a = new W2.a.C0118a(requestModel);
            c0118a.g(headers);
            if (payload != null) {
                c0118a.i(payload);
            }
            return c0118a.f();
        }
        b.a aVar = new b.a(requestModel);
        Intrinsics.checkNotNullParameter(headers, "headers");
        aVar.f8822d = headers;
        if (payload != null) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            aVar.f8821c = payload;
        }
        return aVar.a();
    }

    @NotNull
    public Map<String, String> b(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        return requestModel.f8814c;
    }

    @Nullable
    public Map<String, Object> c(@NotNull b requestModel) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        return requestModel.f8813b;
    }

    public abstract boolean d(@NotNull b bVar);
}
