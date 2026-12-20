package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LowLightBoostControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C1348x0 implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s<Unit> f12395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1344v0 f12396b;

    public C1348x0(InterfaceC3302s<Unit> interfaceC3302s, C1344v0 c1344v0) {
        this.f12395a = interfaceC3302s;
        this.f12396b = c1344v0;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th) {
        C1344v0 c1344v0 = this.f12396b;
        if (Intrinsics.a(this.f12395a, c1344v0.f12374i)) {
            c1344v0.f12374i = null;
        }
        return Unit.f31176a;
    }
}
