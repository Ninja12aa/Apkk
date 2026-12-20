package p217nb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.permissions.impl.NotificationPermissionController", f = "NotificationPermissionController.kt", l = {160}, m = "pollForPermission")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f33704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f33706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, b<? super c> bVar2) {
        super(bVar2);
        this.f33706c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33705b = obj;
        this.f33707d |= Integer.MIN_VALUE;
        return b.l(this.f33706c, this);
    }
}
