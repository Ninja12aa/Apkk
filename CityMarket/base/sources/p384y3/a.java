package p384y3;

import A3.b;
import android.content.SharedPreferences;
import android.os.Handler;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitializeCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J`\u0010\b\u001a\u00020\t2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u000b2>\u0010\u000e\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\t0\u000fj\u0002`\u0015H\u0016J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/emarsys/emarsys_sdk/command/setup/InitializeCommand;", "Lcom/emarsys/emarsys_sdk/command/EmarsysCommand;", "sharedPreferences", "Landroid/content/SharedPreferences;", "backgroundHandler", "Landroid/os/Handler;", "<init>", "(Landroid/content/SharedPreferences;Landroid/os/Handler;)V", "execute", "", Constants.PARAMETERS, "", "", "", "resultCallback", "Lkotlin/Function2;", "Lkotlin/ParameterName;", Constants.NAME, "success", "", "error", "Lcom/emarsys/emarsys_sdk/command/ResultCallback;", "equals", "", "other", "hashCode", "", "emarsys_sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class a implements p241p3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f37797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Handler f37798b;

    public a(@NotNull SharedPreferences sharedPreferences, @NotNull Handler backgroundHandler) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(backgroundHandler, "backgroundHandler");
        this.f37797a = sharedPreferences;
        this.f37798b = backgroundHandler;
    }

    @Override // p241p3.a
    public final void a(@Nullable Map map, @NotNull b resultCallback) {
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        this.f37798b.post(new RunnableC2457z(18, (Long) (map != null ? map.get("callbackHandle") : null), this));
        resultCallback.invoke(null, null);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return a.class.equals(other != null ? other.getClass() : null);
    }

    public final int hashCode() {
        return a.class.hashCode();
    }
}
