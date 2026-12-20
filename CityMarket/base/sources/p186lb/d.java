package p186lb;

import android.content.Context;
import android.content.Intent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", l = {107, 113, 119, 130}, m = "processIntent")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f33122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f33123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f33124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f33125d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f33126e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33127f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f33128g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ f f33129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f33130i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, b<? super d> bVar) {
        super(bVar);
        this.f33129h = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33128g = obj;
        this.f33130i |= Integer.MIN_VALUE;
        return this.f33129h.d(null, null, this);
    }
}
