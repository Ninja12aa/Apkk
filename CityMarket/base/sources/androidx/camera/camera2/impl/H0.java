package androidx.camera.camera2.impl;

import java.util.List;
import java.util.concurrent.CancellationException;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I0 f11777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p316te.M f11778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I0.a f11779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UseCaseCameraRequestControl f11780d;

    public /* synthetic */ H0(I0 i10, p316te.M m10, I0.a aVar, UseCaseCameraRequestControl useCaseCameraRequestControl) {
        this.f11777a = i10;
        this.f11778b = m10;
        this.f11779c = aVar;
        this.f11780d = useCaseCameraRequestControl;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable cause = (Throwable) obj;
        boolean z10 = cause instanceof androidx.camera.core.V;
        I0.a aVar = this.f11779c;
        if (z10 && ((androidx.camera.core.V) cause).f13586a == 3) {
            I0 i10 = this.f11777a;
            C3279g.e(i10.f11787b.f12275f, null, null, new K0(i10, this.f11780d, aVar, null), 3);
        } else {
            InterfaceC3302s<List<Void>> destination = aVar.f11794d;
            p316te.M m10 = this.f11778b;
            Intrinsics.checkNotNullParameter(m10, "<this>");
            Intrinsics.checkNotNullParameter(destination, "destination");
            if (cause != null) {
                Intrinsics.checkNotNullParameter(destination, "<this>");
                Intrinsics.checkNotNullParameter(cause, "cause");
                if (cause instanceof CancellationException) {
                    destination.b((CancellationException) cause);
                } else {
                    destination.S(cause);
                }
            } else {
                destination.f0((List<Void>) m10.e());
            }
        }
        return Unit.f31176a;
    }
}
