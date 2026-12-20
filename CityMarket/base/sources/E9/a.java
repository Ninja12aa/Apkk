package E9;

import com.onesignal.core.internal.operations.ExecutionResult;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LE9/a;", "", "Lcom/onesignal/core/internal/operations/ExecutionResult;", "result", "", "", "idTranslations", "", "LE9/e;", "operations", "", "retryAfterSeconds", "httpStatusCode", "httpResponse", "LE9/f;", "metadata", "<init>", "(Lcom/onesignal/core/internal/operations/ExecutionResult;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;LE9/f;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ExecutionResult f1674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final Map<String, String> f1675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final List<e> f1676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final Integer f1677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final Integer f1678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final String f1679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final f f1680g;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull ExecutionResult result, @Nullable Map<String, String> map, @Nullable List<? extends e> list, @Nullable Integer num, @Nullable Integer num2, @Nullable String str, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f1674a = result;
        this.f1675b = map;
        this.f1676c = list;
        this.f1677d = num;
        this.f1678e = num2;
        this.f1679f = str;
        this.f1680g = fVar;
    }

    public /* synthetic */ a(ExecutionResult executionResult, Map map, List list, Integer num, Integer num2, String str, f fVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(executionResult, (i10 & 2) != 0 ? null : map, (i10 & 4) != 0 ? null : list, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : str, (i10 & 64) == 0 ? fVar : null);
    }
}
