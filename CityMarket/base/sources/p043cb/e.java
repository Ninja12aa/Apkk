package p043cb;

import Ya.d;
import java.security.SecureRandom;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p045cd.b;
import p077ed.c;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SummaryNotificationDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.notifications.internal.display.impl.SummaryNotificationDisplayer", f = "SummaryNotificationDisplayer.kt", l = {264}, m = "createGrouplessSummaryNotification")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f16675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f16676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f16677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f16678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SecureRandom f16679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f16681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16682h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16683i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16684j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f16685k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f16686l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f16687m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, b<? super e> bVar) {
        super(bVar);
        this.f16686l = gVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16685k = obj;
        this.f16687m |= Integer.MIN_VALUE;
        return this.f16686l.e(null, null, 0, 0, this);
    }
}
