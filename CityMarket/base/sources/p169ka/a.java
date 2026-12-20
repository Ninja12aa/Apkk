package p169ka;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessageLocationPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.prompt.impl.InAppMessageLocationPrompt", f = "InAppMessageLocationPrompt.kt", l = {10}, m = "handlePrompt")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.onesignal.inAppMessages.internal.prompt.impl.a f31083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31084c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(com.onesignal.inAppMessages.internal.prompt.impl.a aVar, b<? super a> bVar) {
        super(bVar);
        this.f31083b = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f31082a = obj;
        this.f31084c |= Integer.MIN_VALUE;
        return this.f31083b.b(this);
    }
}
