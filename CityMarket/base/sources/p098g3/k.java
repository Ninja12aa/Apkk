package p098g3;

import io.flutter.plugins.firebase.analytics.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StatusLog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u0001BK\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\b0\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/emarsys/core/util/log/entry/StatusLog;", "Lcom/emarsys/core/util/log/entry/LogEntry;", "klass", "Ljava/lang/Class;", "callerMethodName", "", Constants.PARAMETERS, "", "", "status", "<init>", "(Ljava/lang/Class;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)V", "data", "", "getData", "()Ljava/util/Map;", "topic", "getTopic", "()Ljava/lang/String;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f27503a;

    public k(@NotNull Class<?> klass, @NotNull String callerMethodName, @Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(callerMethodName, "callerMethodName");
        LinkedHashMap linkedHashMapI = I.i(new Pair("className", klass.getSimpleName()), new Pair("methodName", callerMethodName));
        this.f27503a = linkedHashMapI;
        if (map != null) {
            linkedHashMapI.put(Constants.PARAMETERS, map);
        }
        if (map2 != null) {
            linkedHashMapI.put("status", map2);
        }
    }

    public /* synthetic */ k(Class cls, String str, Map map, Map map2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, str, map, (i10 & 8) != 0 ? null : map2);
    }

    @Override // p098g3.e
    @NotNull
    public final String a() {
        return "log_status";
    }

    @Override // p098g3.e
    @NotNull
    public final Map<String, Object> getData() {
        return this.f27503a;
    }
}
