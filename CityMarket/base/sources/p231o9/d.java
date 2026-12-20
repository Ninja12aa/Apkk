package p231o9;

import com.onesignal.core.internal.application.impl.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ApplicationService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.core.internal.application.impl.ApplicationService", f = "ApplicationService.kt", l = {471}, m = "waitUntilActivityReady")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f33974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33975c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, b<? super d> bVar) {
        super(bVar);
        this.f33974b = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33973a = obj;
        this.f33975c |= Integer.MIN_VALUE;
        return this.f33974b.g(this);
    }
}
