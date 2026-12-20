package p042ca;

import X9.C1277a;
import com.mastercard.gateway.android.sdk.AuthenticationHandler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppDisplayer", f = "InAppDisplayer.kt", l = {52, AuthenticationHandler.MIN_API_VERSION}, m = "displayMessage")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1501a f16568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f16569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1501a f16571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16572e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(C1501a c1501a, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f16571d = c1501a;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16570c = obj;
        this.f16572e |= Integer.MIN_VALUE;
        return this.f16571d.a(null, this);
    }
}
