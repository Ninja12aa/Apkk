package p138ib;

import com.medallia.digital.mobilesdk.AbstractActivityC2525f2;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationLimitManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.limiting.impl.NotificationLimitManager", f = "NotificationLimitManager.kt", l = {57, AbstractActivityC2525f2.f24701q}, m = "clearOldestOverLimitStandard")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f28863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f28864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f28865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f28867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f28868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28869g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f28868f = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f28867e = obj;
        this.f28869g |= Integer.MIN_VALUE;
        return this.f28868f.b(0, this);
    }
}
