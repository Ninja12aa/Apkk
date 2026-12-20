package p391ya;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: GmsLocationController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.location.internal.controller.impl.GmsLocationController", f = "GmsLocationController.kt", l = {261}, m = "stop")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f37953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.d f37954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f37956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f37957e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, b<? super d> bVar2) {
        super(bVar2);
        this.f37956d = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37955c = obj;
        this.f37957e |= Integer.MIN_VALUE;
        return this.f37956d.f(this);
    }
}
