package p121ha;

import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppPreferencesController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lha/a;", "Lga/a;", "LJ9/a;", "_prefs", "<init>", "(LJ9/a;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p105ga.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J9.a f28708a;

    public a(@NotNull J9.a _prefs) {
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this.f28708a = _prefs;
    }

    @Override // p105ga.a
    public final void a(@Nullable LinkedHashSet linkedHashSet) {
        this.f28708a.d(linkedHashSet, "PREFS_OS_IMPRESSIONED_IAMS");
    }

    @Override // p105ga.a
    public final void b(@Nullable LinkedHashSet linkedHashSet) {
        this.f28708a.d(linkedHashSet, "PREFS_OS_CLICKED_CLICK_IDS_IAMS");
    }

    @Override // p105ga.a
    public final void c(@Nullable Long l9) {
        this.f28708a.e("PREFS_OS_IAM_LAST_DISMISSED_TIME", l9);
    }

    @Override // p105ga.a
    @Nullable
    public final Set<String> d() {
        return this.f28708a.g("PREFS_OS_DISPLAYED_IAMS");
    }

    @Override // p105ga.a
    public final void e(@Nullable LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        J9.a aVar = this.f28708a;
        Set setG = aVar.g("PREFS_OS_DISPLAYED_IAMS");
        Set setG2 = aVar.g("PREFS_OS_IMPRESSIONED_IAMS");
        if (setG != null && !setG.isEmpty()) {
            LinkedHashSet linkedHashSetK0 = CollectionsKt.k0(setG);
            linkedHashSetK0.removeAll(linkedHashSet);
            aVar.d(linkedHashSetK0, "PREFS_OS_DISPLAYED_IAMS");
        }
        if (setG2 == null || setG2.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSetK1 = CollectionsKt.k0(setG2);
        linkedHashSetK1.removeAll(linkedHashSet);
        aVar.d(linkedHashSetK1, "PREFS_OS_IMPRESSIONED_IAMS");
    }

    @Override // p105ga.a
    public final void f(@Nullable LinkedHashSet linkedHashSet) {
        this.f28708a.d(linkedHashSet, "PREFS_OS_DISPLAYED_IAMS");
    }

    @Override // p105ga.a
    public final void g(@Nullable LinkedHashSet linkedHashSet) {
        this.f28708a.d(linkedHashSet, "PREFS_OS_PAGE_IMPRESSIONED_IAMS");
    }

    @Override // p105ga.a
    public final void h(@Nullable LinkedHashSet linkedHashSet) {
        J9.a aVar;
        Set setG;
        if (linkedHashSet.isEmpty() || (setG = (aVar = this.f28708a).g("PREFS_OS_CLICKED_CLICK_IDS_IAMS")) == null || setG.isEmpty()) {
            return;
        }
        LinkedHashSet linkedHashSetK0 = CollectionsKt.k0(setG);
        linkedHashSetK0.removeAll(linkedHashSet);
        aVar.d(linkedHashSetK0, "PREFS_OS_CLICKED_CLICK_IDS_IAMS");
    }

    @Override // p105ga.a
    @Nullable
    public final Long i() {
        return this.f28708a.c("PREFS_OS_IAM_LAST_DISMISSED_TIME", null);
    }
}
