package p186lb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p045cd.b;
import p077ed.c;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationOpenedProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessor", f = "NotificationOpenedProcessor.kt", l = {150, 169}, m = "processToOpenIntent")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f33131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f33133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f33134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f f33136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f33137g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, b<? super e> bVar) {
        super(bVar);
        this.f33136f = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33135e = obj;
        this.f33137g |= Integer.MIN_VALUE;
        return this.f33136f.e(null, null, null, this);
    }
}
