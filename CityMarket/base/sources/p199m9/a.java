package p199m9;

import com.onesignal.core.activities.PermissionsActivity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: PermissionsActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.core.activities.PermissionsActivity", f = "PermissionsActivity.kt", l = {92}, m = "handleBundleParams")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PermissionsActivity f33396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f33397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PermissionsActivity f33399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33400e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(PermissionsActivity permissionsActivity, b<? super a> bVar) {
        super(bVar);
        this.f33399d = permissionsActivity;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33398c = obj;
        this.f33400e |= Integer.MIN_VALUE;
        return PermissionsActivity.g(this.f33399d, null, this);
    }
}
