package Vb;

import java.util.LinkedHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p311t9.b;

/* JADX INFO: compiled from: NewRecordsState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LVb/a;", "", "LN9/a;", "_time", "Lt9/b;", "_configModelStore", "<init>", "(LN9/a;Lt9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final N9.a f8607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f8608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f8609c;

    public a(@NotNull N9.a _time, @NotNull b _configModelStore) {
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f8607a = _time;
        this.f8608b = _configModelStore;
        this.f8609c = new LinkedHashMap();
    }

    public final boolean a(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l9 = (Long) this.f8609c.get(key);
        if (l9 != null) {
            return this.f8607a.b() - l9.longValue() >= this.f8608b.f().getOpRepoPostCreateDelay();
        }
        return true;
    }

    public final boolean b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l9 = (Long) this.f8609c.get(key);
        if (l9 != null) {
            return this.f8607a.b() - l9.longValue() <= this.f8608b.f().getOpRepoPostCreateRetryUpTo();
        }
        return false;
    }
}
