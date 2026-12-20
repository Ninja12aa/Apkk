package H9;

import com.appsflyer.attribution.RequestError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: PermissionsViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.permissions.PermissionsViewModel", f = "PermissionsViewModel.kt", l = {RequestError.NO_DEV_KEY}, m = "initialize")
public final class h extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f2854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f2858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2859f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g gVar, p045cd.b<? super h> bVar) {
        super(bVar);
        this.f2858e = gVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2857d = obj;
        this.f2859f |= Integer.MIN_VALUE;
        return this.f2858e.d(null, null, null, this);
    }
}
