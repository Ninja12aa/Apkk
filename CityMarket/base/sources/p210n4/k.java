package p210n4;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p226o4.f;

/* JADX INFO: compiled from: TrackMessageOpenCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/TrackMessageOpenCommand;", "Ljava/lang/Runnable;", "pushInternal", "Lcom/emarsys/mobileengage/push/PushInternal;", "sid", "", "<init>", "(Lcom/emarsys/mobileengage/push/PushInternal;Ljava/lang/String;)V", "run", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final f f33591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final String f33592b;

    public k(@NotNull f pushInternal, @Nullable String str) {
        Intrinsics.checkNotNullParameter(pushInternal, "pushInternal");
        this.f33591a = pushInternal;
        this.f33592b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f33591a.e(this.f33592b);
    }
}
