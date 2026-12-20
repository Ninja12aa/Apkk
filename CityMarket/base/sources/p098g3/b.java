package p098g3;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.collections.I;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrashLog.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\"\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/emarsys/core/util/log/entry/CrashLog;", "Lcom/emarsys/core/util/log/entry/LogEntry;", "throwable", "", "additionalInformation", "", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "getThrowable", "()Ljava/lang/Throwable;", "data", "", "", "getData", "()Ljava/util/Map;", "topic", "getTopic", "()Ljava/lang/String;", "getStackTrace", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final Throwable f27492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Object f27493b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlin.collections.A] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.util.AbstractMap, java.util.LinkedHashMap] */
    public b(@Nullable Throwable th, @Nullable String str) {
        Object objF;
        this.f27492a = th;
        if (th != null) {
            Pair pair = new Pair(Constants.EXCEPTION, th.getClass().getName());
            Pair pair2 = new Pair(Constants.REASON, th.getMessage());
            Pair pair3 = new Pair("additionalInformation", str);
            StackTraceElement[] stackTrace = th.getStackTrace();
            ArrayList arrayList = new ArrayList(stackTrace.length);
            for (StackTraceElement stackTraceElement : stackTrace) {
                String string = stackTraceElement.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList.add(string);
            }
            Map mapH = I.h(pair, pair2, pair3, new Pair("stackTrace", arrayList));
            objF = new LinkedHashMap();
            for (Map.Entry entry : mapH.entrySet()) {
                if (entry.getValue() != null) {
                    objF.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            objF = I.f();
        }
        this.f27493b = objF;
    }

    public /* synthetic */ b(Throwable th, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i10 & 2) != 0 ? null : str);
    }

    @Override // p098g3.e
    @NotNull
    public final String a() {
        return "log_crash";
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.Object>] */
    @Override // p098g3.e
    @NotNull
    public final Map<String, Object> getData() {
        return this.f27493b;
    }
}
