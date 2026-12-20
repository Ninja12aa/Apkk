package Db;

import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OutcomeEventsPreferences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LDb/p;", "LDb/c;", "LJ9/a;", "preferences", "<init>", "(LJ9/a;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class p implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J9.a f1264a;

    public p(@NotNull J9.a preferences) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        this.f1264a = preferences;
    }

    @Override // Db.c
    @Nullable
    public final Set<String> a() {
        return this.f1264a.g("PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT");
    }

    @Override // Db.c
    public final void b(@Nullable LinkedHashSet linkedHashSet) {
        this.f1264a.d(linkedHashSet, "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT");
    }
}
