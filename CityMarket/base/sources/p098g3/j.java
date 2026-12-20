package p098g3;

import W2.b;
import Z2.c;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestLog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00100\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/emarsys/core/util/log/entry/RequestLog;", "Lcom/emarsys/core/util/log/entry/LogEntry;", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "inDatabaseTimeEnd", "", "updatedRequestModel", "Lcom/emarsys/core/request/model/RequestModel;", "<init>", "(Lcom/emarsys/core/response/ResponseModel;JLcom/emarsys/core/request/model/RequestModel;)V", "topic", "", "getTopic", "()Ljava/lang/String;", "data", "", "", "getData", "()Ljava/util/Map;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f27502a;

    public j(@NotNull c responseModel, long j10, @Nullable b bVar) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        b bVar2 = responseModel.f10169g;
        long j11 = bVar2.f8815d;
        long j12 = responseModel.f10168f;
        LinkedHashMap linkedHashMapI = I.i(new Pair("requestId", bVar2.f8817f), new Pair("url", bVar2.f8818g), new Pair(HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(responseModel.f10163a)), new Pair("inDbStart", Long.valueOf(j11)), new Pair("inDbEnd", Long.valueOf(j10)), new Pair("inDbDuration", Long.valueOf(j10 - j11)), new Pair("networkingStart", Long.valueOf(j10)), new Pair("networkingEnd", Long.valueOf(j12)), new Pair("networkingDuration", Long.valueOf(j12 - j10)));
        this.f27502a = linkedHashMapI;
        if (bVar != null) {
            linkedHashMapI.put("header", bVar.f8814c.toString());
            linkedHashMapI.put("payload", String.valueOf(bVar.f8813b));
        }
    }

    public /* synthetic */ j(c cVar, long j10, b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, j10, (i10 & 4) != 0 ? null : bVar);
    }

    @Override // p098g3.e
    @NotNull
    public final String a() {
        return "log_request";
    }

    @Override // p098g3.e
    @NotNull
    public final Map<String, Object> getData() {
        return this.f27502a;
    }
}
