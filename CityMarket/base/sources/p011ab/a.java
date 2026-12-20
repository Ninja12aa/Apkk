package p011ab;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p311t9.b;

/* JADX INFO: compiled from: NotificationQueryHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lab/a;", "LZa/a;", "Lt9/b;", "_configModelStore", "LN9/a;", "_time", "<init>", "(Lt9/b;LN9/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Za.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f10654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f10655b;

    public a(@NotNull b _configModelStore, @NotNull N9.a _time) {
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_time, "_time");
        this.f10654a = _configModelStore;
        this.f10655b = _time;
    }

    @Override // Za.a
    @NotNull
    public final StringBuilder a() {
        long jB = this.f10655b.b() / 1000;
        StringBuilder sb2 = new StringBuilder("created_time > " + (jB - 604800) + " AND dismissed = 0 AND opened = 0 AND is_summary = 0");
        if (this.f10654a.f().getRestoreTTLFilter()) {
            sb2.append(" AND expire_time > " + jB);
        }
        return sb2;
    }
}
