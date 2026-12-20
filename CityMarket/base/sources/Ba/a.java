package Ba;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocationPreferencesService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LBa/a;", "LAa/a;", "LJ9/a;", "_prefs", "<init>", "(LJ9/a;)V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements Aa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J9.a f607a;

    public a(@NotNull J9.a _prefs) {
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this.f607a = _prefs;
    }

    @Override // Aa.a
    public final void a(long j10) {
        this.f607a.e("OS_LAST_LOCATION_TIME", Long.valueOf(j10));
    }

    @Override // Aa.a
    public final long b() {
        Long lC = this.f607a.c("OS_LAST_LOCATION_TIME", -600000L);
        Intrinsics.c(lC);
        return lC.longValue();
    }
}
