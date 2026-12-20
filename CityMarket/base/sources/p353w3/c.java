package p353w3;

import E3.b;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p193m3.n;
import p241p3.a;

/* JADX INFO: compiled from: PushSendingEnabledCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J`\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\t2>\u0010\f\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\rj\u0002`\u0013H\u0016JP\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162>\u0010\f\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\rj\u0002`\u0013H\u0002J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/mobileengage/push/PushSendingEnabledCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "pushTokenStorage", "Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;", "<init>", "(Lcom/emarsys/emarsys_sdk/storage/PushTokenStorage;)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "handlePushToken", "enable", "", "equals", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f36797a;

    public c(@NotNull b pushTokenStorage) {
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        this.f36797a = pushTokenStorage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [w3.b] */
    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull final A3.b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        Object obj = map != null ? map.get("pushSendingEnabled") : null;
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool == null) {
            resultCallback.invoke(null, new IllegalArgumentException("pushSendingEnabled must not be null"));
            return;
        }
        if (!bool.booleanValue()) {
            p161k2.c cVar = p161k2.c.f31020a;
            n.b().e(new p304t2.a() { // from class: w3.b
                @Override // p304t2.a
                public final void a(Throwable th) {
                    resultCallback.invoke(null, th);
                }
            });
            return;
        }
        b bVar = this.f36797a;
        if (bVar.f1658a.getString("push_token", null) == null) {
            resultCallback.invoke(null, new IllegalArgumentException("PushToken must not be null"));
            return;
        }
        p161k2.c cVar2 = p161k2.c.f31020a;
        G4.b bVarB = n.b();
        String string = bVar.f1658a.getString("push_token", null);
        Intrinsics.c(string);
        bVarB.d(string, new p321u3.b(resultCallback, 1));
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return c.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return c.class.hashCode();
    }
}
