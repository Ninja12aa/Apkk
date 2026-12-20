package p169ka;

import Ha.i;
import com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePrompt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p153ja.a;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessagePromptFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lka/b;", "Lja/a;", "LHa/i;", "_notificationsManager", "Lra/a;", "_locationManager", "<init>", "(LHa/i;Lra/a;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f31085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p280ra.a f31086b;

    public b(@NotNull i _notificationsManager, @NotNull p280ra.a _locationManager) {
        Intrinsics.checkNotNullParameter(_notificationsManager, "_notificationsManager");
        Intrinsics.checkNotNullParameter(_locationManager, "_locationManager");
        this.f31085a = _notificationsManager;
        this.f31086b = _locationManager;
    }

    @Override // p153ja.a
    @Nullable
    public final InAppMessagePrompt a(@NotNull String promptType) {
        Intrinsics.checkNotNullParameter(promptType, "promptType");
        if (promptType.equals("push")) {
            return new com.onesignal.inAppMessages.internal.prompt.impl.b(this.f31085a);
        }
        if (promptType.equals("location")) {
            return new com.onesignal.inAppMessages.internal.prompt.impl.a(this.f31086b);
        }
        return null;
    }
}
