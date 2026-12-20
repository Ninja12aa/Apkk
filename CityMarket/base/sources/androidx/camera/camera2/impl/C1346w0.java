package androidx.camera.camera2.impl;

import androidx.camera.core.InterfaceC1427n;
import com.google.mlkit.common.MlKitException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.InterfaceC3302s;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: UseCaseThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.LowLightBoostControl$setLowLightBoostAsync$$inlined$confineLaunch$1", f = "LowLightBoostControl.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "invokeSuspend", v = 1)
public final class C1346w0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1344v0 f12384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3302s f12385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f12386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f12387e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1346w0(p045cd.b bVar, C1344v0 c1344v0, InterfaceC3302s interfaceC3302s, boolean z10, boolean z11) {
        super(2, bVar);
        this.f12384b = c1344v0;
        this.f12385c = interfaceC3302s;
        this.f12386d = z10;
        this.f12387e = z11;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1346w0(bVar, this.f12384b, this.f12385c, this.f12386d, this.f12387e);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1346w0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v1, types: [te.M, te.w0] */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        InterfaceC3302s<Unit> interfaceC3302s;
        boolean z10;
        InterfaceC3302s<Unit> interfaceC3302s2;
        E0 e10;
        Integer num;
        InterfaceC3302s<Unit> interfaceC3302s3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12383a;
        C1344v0 c1344v0 = this.f12384b;
        if (i10 == 0) {
            kotlin.q.b(obj);
            ?? r10 = c1344v0.f12375j;
            if (r10 != 0) {
                this.f12383a = 1;
                obj = r10.E(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                zBooleanValue = false;
            }
            interfaceC3302s = this.f12385c;
            if (zBooleanValue) {
                c1344v0.d(c1344v0.f12372g, -1);
                interfaceC3302s.S(new IllegalStateException("Low Light Boost is disabled when expected frame rate range exceeds 30."));
            } else {
                z10 = this.f12386d;
                c1344v0.f12371f = z10;
                if (!z10) {
                    c1344v0.d(c1344v0.f12372g, -1);
                }
                if (c1344v0.f12369d == null) {
                    interfaceC3302s.S(new InterfaceC1427n.a("Camera is not active."));
                    Unit unit = Unit.f31176a;
                } else {
                    if (z10) {
                        c1344v0.d(c1344v0.f12372g, 0);
                    }
                    if (this.f12387e) {
                        interfaceC3302s3 = c1344v0.f12374i;
                        if (interfaceC3302s3 != null) {
                            interfaceC3302s3.S(new InterfaceC1427n.a("There is a new enableLowLightBoost being set"));
                        }
                        c1344v0.f12374i = null;
                    } else {
                        interfaceC3302s2 = c1344v0.f12374i;
                        if (interfaceC3302s2 != null) {
                            p364x.t.c(interfaceC3302s, interfaceC3302s2);
                        }
                    }
                    c1344v0.f12374i = interfaceC3302s;
                    e10 = c1344v0.f12367b;
                    num = z10 ? new Integer(6) : null;
                    synchronized (e10.f11742d) {
                        e10.f11749k = num;
                        Unit unit2 = Unit.f31176a;
                    }
                    p364x.t.c(e10.g(), interfaceC3302s);
                    if (interfaceC3302s.L(new C1348x0(interfaceC3302s, c1344v0)) == null) {
                        interfaceC3302s.S(new InterfaceC1427n.a("Camera is not active."));
                        Unit unit3 = Unit.f31176a;
                    }
                }
            }
            return Unit.f31176a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.q.b(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        interfaceC3302s = this.f12385c;
        if (zBooleanValue) {
            c1344v0.d(c1344v0.f12372g, -1);
            interfaceC3302s.S(new IllegalStateException("Low Light Boost is disabled when expected frame rate range exceeds 30."));
        } else {
            z10 = this.f12386d;
            c1344v0.f12371f = z10;
            if (!z10) {
                c1344v0.d(c1344v0.f12372g, -1);
            }
            if (c1344v0.f12369d == null) {
                interfaceC3302s.S(new InterfaceC1427n.a("Camera is not active."));
                Unit unit4 = Unit.f31176a;
            } else {
                if (z10) {
                    c1344v0.d(c1344v0.f12372g, 0);
                }
                if (this.f12387e) {
                    interfaceC3302s3 = c1344v0.f12374i;
                    if (interfaceC3302s3 != null) {
                        interfaceC3302s3.S(new InterfaceC1427n.a("There is a new enableLowLightBoost being set"));
                    }
                    c1344v0.f12374i = null;
                } else {
                    interfaceC3302s2 = c1344v0.f12374i;
                    if (interfaceC3302s2 != null) {
                        p364x.t.c(interfaceC3302s, interfaceC3302s2);
                    }
                }
                c1344v0.f12374i = interfaceC3302s;
                e10 = c1344v0.f12367b;
                if (z10) {
                }
                synchronized (e10.f11742d) {
                    e10.f11749k = num;
                    Unit unit5 = Unit.f31176a;
                    p364x.t.c(e10.g(), interfaceC3302s);
                    if (interfaceC3302s.L(new C1348x0(interfaceC3302s, c1344v0)) == null) {
                        interfaceC3302s.S(new InterfaceC1427n.a("Camera is not active."));
                        Unit unit6 = Unit.f31176a;
                    }
                }
            }
        }
        return Unit.f31176a;
    }
}
