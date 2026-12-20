package p075eb;

import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", l = {52, AuthenticationHandler.MIN_API_VERSION, 78, 100, 111, 135, 142, 148, 154}, m = "processNotificationData")
public final class f extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f26876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f26877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f26878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f26879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f26880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f26883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f26884i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f26885j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f26886k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, b<? super f> bVar) {
        super(bVar);
        this.f26885j = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26884i = obj;
        this.f26886k |= Integer.MIN_VALUE;
        return this.f26885j.a(null, 0, null, null, 0L, this);
    }
}
