package p217nb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.permissions.impl.NotificationPermissionController", f = "NotificationPermissionController.kt", l = {183, 199}, m = "prompt")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f33711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f33714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33715e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b bVar, b<? super f> bVar2) {
        super(bVar2);
        this.f33714d = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33713c = obj;
        this.f33715e |= Integer.MIN_VALUE;
        return this.f33714d.i(false, this);
    }
}
