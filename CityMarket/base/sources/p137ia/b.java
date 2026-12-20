package p137ia;

import com.appsflyer.attribution.RequestError;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagePreviewHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.preview.InAppMessagePreviewHandler", f = "InAppMessagePreviewHandler.kt", l = {RequestError.NETWORK_FAILURE, 46}, m = "canReceiveNotification")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f28847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f28848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f28849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f28849c = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f28848b = obj;
        this.f28850d |= Integer.MIN_VALUE;
        return this.f28849c.b(null, this);
    }
}
