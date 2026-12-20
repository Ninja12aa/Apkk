package Jb;

import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IUserBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B=\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LJb/a;", "", "", "", "identities", "LJb/f;", "properties", "", "LJb/h;", "subscriptions", "Ld9/b;", "rywData", "<init>", "(Ljava/util/Map;LJb/f;Ljava/util/List;Ld9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f3856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f3857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<h> f3858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final p057d9.b f3859d;

    public a(@NotNull Map<String, String> identities, @NotNull f properties, @NotNull List<h> subscriptions, @Nullable p057d9.b bVar) {
        Intrinsics.checkNotNullParameter(identities, "identities");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(subscriptions, "subscriptions");
        this.f3856a = identities;
        this.f3857b = properties;
        this.f3858c = subscriptions;
        this.f3859d = bVar;
    }

    public /* synthetic */ a(Map map, f fVar, List list, p057d9.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(map, fVar, list, (i10 & 8) != 0 ? null : bVar);
    }
}
