package p137ia;

import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagePreviewHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.preview.InAppMessagePreviewHandler", f = "InAppMessagePreviewHandler.kt", l = {58, AuthenticationHandler.MIN_API_VERSION}, m = "canOpenNotification")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f28842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f28843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f28844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f28845d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28846e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, b<? super a> bVar) {
        super(bVar);
        this.f28845d = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f28844c = obj;
        this.f28846e |= Integer.MIN_VALUE;
        return this.f28845d.a(null, null, this);
    }
}
