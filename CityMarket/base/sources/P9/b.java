package P9;

import com.onesignal.debug.LogLevel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.h;

/* JADX INFO: compiled from: OneSignalLogEvent.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LP9/b;", "", "Lcom/onesignal/debug/LogLevel;", "level", "", "entry", "<init>", "(Lcom/onesignal/debug/LogLevel;Ljava/lang/String;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final LogLevel f5958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f5959b;

    public b(@NotNull LogLevel level, @NotNull String entry) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.f5958a = level;
        this.f5959b = entry;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f5958a == bVar.f5958a && Intrinsics.a(this.f5959b, bVar.f5959b);
    }

    public final int hashCode() {
        return this.f5959b.hashCode() + (this.f5958a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OneSignalLogEvent(level=");
        sb2.append(this.f5958a);
        sb2.append(", entry=");
        return h.h(sb2, this.f5959b, ')');
    }
}
