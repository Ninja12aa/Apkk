package p042ca;

import com.onesignal.inAppMessages.internal.display.impl.WebViewManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppDisplayer", f = "InAppDisplayer.kt", l = {140}, m = "initInAppMessage")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1501a f16578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WebViewManager f16579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1501a f16581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16582e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C1501a c1501a, b<? super d> bVar) {
        super(bVar);
        this.f16581d = c1501a;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16580c = obj;
        this.f16582e |= Integer.MIN_VALUE;
        int i10 = C1501a.f16558j;
        return this.f16581d.d(null, null, null, this);
    }
}
