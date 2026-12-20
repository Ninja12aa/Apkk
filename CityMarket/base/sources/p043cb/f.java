package p043cb;

import Ya.d;
import android.app.PendingIntent;
import java.security.SecureRandom;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SummaryNotificationDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.display.impl.SummaryNotificationDisplayer", f = "SummaryNotificationDisplayer.kt", l = {108, 113, 116}, m = "createSummaryNotification")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f16688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f16689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b.a f16690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f16691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f16692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f16693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SecureRandom f16694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PendingIntent f16695h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f16696i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f16697j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f16698k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f16699l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f16700m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f16701n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, b<? super f> bVar) {
        super(bVar);
        this.f16700m = gVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16699l = obj;
        this.f16701n |= Integer.MIN_VALUE;
        return this.f16700m.d(null, null, 0, this);
    }
}
