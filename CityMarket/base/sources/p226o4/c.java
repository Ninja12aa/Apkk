package p226o4;

import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultPushTokenProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/emarsys/mobileengage/push/DefaultPushTokenProvider;", "Lcom/emarsys/mobileengage/push/PushTokenProvider;", "pushTokenStorage", "Lcom/emarsys/core/storage/Storage;", "", "<init>", "(Lcom/emarsys/core/storage/Storage;)V", "providePushToken", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<String> f33857a;

    public c(@NotNull i<String> pushTokenStorage) {
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        this.f33857a = pushTokenStorage;
    }

    @Override // p226o4.g
    @Nullable
    public final String a() {
        return this.f33857a.get();
    }
}
