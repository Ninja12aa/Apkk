package p169ka;

import com.onesignal.inAppMessages.internal.prompt.impl.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagePushPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePushPrompt", f = "InAppMessagePushPrompt.kt", l = {10}, m = "handlePrompt")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f31088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31089c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p045cd.b<? super c> bVar2) {
        super(bVar2);
        this.f31088b = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f31087a = obj;
        this.f31089c |= Integer.MIN_VALUE;
        return this.f31088b.b(this);
    }
}
