package p042ca;

import X9.C1277a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppDisplayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppDisplayer", f = "InAppDisplayer.kt", l = {76, 82}, m = "displayPreviewMessage")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1501a f16573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f16574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1501a f16576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16577e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C1501a c1501a, b<? super c> bVar) {
        super(bVar);
        this.f16576d = c1501a;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16575c = obj;
        this.f16577e |= Integer.MIN_VALUE;
        return this.f16576d.c(null, this);
    }
}
