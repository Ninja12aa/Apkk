package p353w3;

import E3.b;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.n;
import p241p3.a;

/* JADX INFO: compiled from: SetPushTokenCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J`\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t2>\u0010\f\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\rj\u0002`\u0013H\u0016J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/mobileengage/push/SetPushTokenCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "pushTokenStorage", "Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;", "<init>", "(Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f36800a;

    public e(@NotNull b pushTokenStorage) {
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        this.f36800a = pushTokenStorage;
    }

    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull A3.b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Object obj = map != null ? map.get("pushToken") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            resultCallback.invoke(null, new IllegalArgumentException("pushToken must not be null or empty!"));
        } else {
            c cVar = c.f31020a;
            n.b().d(str, new p257q3.b(this, str, resultCallback));
        }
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
