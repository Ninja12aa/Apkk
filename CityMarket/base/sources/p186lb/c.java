package p186lb;

import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", l = {191, 192}, m = "markNotificationsConsumed")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f33115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Intent f33116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f33120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33121g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, b<? super c> bVar) {
        super(bVar);
        this.f33120f = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33119e = obj;
        this.f33121g |= Integer.MIN_VALUE;
        return this.f33120f.c(null, null, false, this);
    }
}
