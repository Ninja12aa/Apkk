package Ob;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: CustomEventBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.user.internal.customEvents.impl.CustomEventBackendService", f = "CustomEventBackendService.kt", l = {47}, m = "sendCustomEvent")
public final class a extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f5544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5545c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, p045cd.b<? super a> bVar2) {
        super(bVar2);
        this.f5544b = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f5543a = obj;
        this.f5545c |= Integer.MIN_VALUE;
        return this.f5544b.a(null, null, null, 0L, null, null, null, null, this);
    }
}
