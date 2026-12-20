package p186lb;

import android.app.Activity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationOpenedProcessorHMS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.open.impl.NotificationOpenedProcessorHMS", f = "NotificationOpenedProcessorHMS.kt", l = {62, 66}, m = "handleProcessJsonOpenData")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f33142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Activity f33143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f33144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f33146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33147f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, b<? super g> bVar) {
        super(bVar);
        this.f33146e = hVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33145d = obj;
        this.f33147f |= Integer.MIN_VALUE;
        return this.f33146e.b(null, null, this);
    }
}
