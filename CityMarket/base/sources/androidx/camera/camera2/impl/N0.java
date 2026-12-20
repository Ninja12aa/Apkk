package androidx.camera.camera2.impl;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: StillCaptureRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.StillCaptureRequestControl$trySubmitPendingRequests$1", f = "StillCaptureRequestControl.kt", l = {118, 222, 123}, m = "invokeSuspend", v = 1)
public final class N0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UseCaseCameraRequestControl f11848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.a f11849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I0 f11850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public I0.a f11851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public UseCaseCameraRequestControl f11852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public I0 f11853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ I0 f11855h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N0(I0 i10, p045cd.b<? super N0> bVar) {
        super(2, bVar);
        this.f11855h = i10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new N0(this.f11855h, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((N0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:8:0x001e, B:39:0x009e, B:31:0x0074, B:33:0x007c, B:35:0x0087, B:40:0x00ae), top: B:46:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x009b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x009c -> B:39:0x009e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p077ed.a
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.f11854g
            androidx.camera.camera2.impl.I0 r2 = r11.f11855h
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L3e
            if (r1 == r5) goto L38
            if (r1 == r4) goto L2e
            if (r1 != r3) goto L26
            androidx.camera.camera2.impl.I0 r1 = r11.f11853f
            androidx.camera.camera2.impl.UseCaseCameraRequestControl r2 = r11.f11852e
            androidx.camera.camera2.impl.I0$a r4 = r11.f11851d
            androidx.camera.camera2.impl.I0 r5 = r11.f11850c
            Ce.a r7 = r11.f11849b
            androidx.camera.camera2.impl.UseCaseCameraRequestControl r8 = r11.f11848a
            kotlin.q.b(r12)     // Catch: java.lang.Throwable -> L23
            goto L9e
        L23:
            r12 = move-exception
            goto Lb4
        L26:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L2e:
            androidx.camera.camera2.impl.I0 r2 = r11.f11850c
            Ce.a r1 = r11.f11849b
            androidx.camera.camera2.impl.UseCaseCameraRequestControl r4 = r11.f11848a
            kotlin.q.b(r12)
            goto L71
        L38:
            androidx.camera.camera2.impl.UseCaseCameraRequestControl r1 = r11.f11848a
            kotlin.q.b(r12)
            goto L56
        L3e:
            kotlin.q.b(r12)
            androidx.camera.camera2.impl.UseCaseCameraRequestControl r12 = r2.f11789d
            if (r12 != 0) goto L48
            kotlin.Unit r12 = p174kotlin.Unit.f31176a
            return r12
        L48:
            r11.f11848a = r12
            r11.f11854g = r5
            java.lang.Object r1 = r12.m(r11)
            if (r1 != r0) goto L53
            return r0
        L53:
            r10 = r1
            r1 = r12
            r12 = r10
        L56:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lb8
            Ce.d r12 = r2.f11788c
            r11.f11848a = r1
            r11.f11849b = r12
            r11.f11850c = r2
            r11.f11854g = r4
            java.lang.Object r4 = r12.a(r11, r6)
            if (r4 != r0) goto L6f
            return r0
        L6f:
            r4 = r1
            r1 = r12
        L71:
            r7 = r1
            r1 = r2
            r2 = r4
        L74:
            java.util.LinkedList<androidx.camera.camera2.impl.I0$a> r12 = r1.f11790e     // Catch: java.lang.Throwable -> L23
            boolean r12 = r12.isEmpty()     // Catch: java.lang.Throwable -> L23
            if (r12 != 0) goto Lae
            java.util.LinkedList<androidx.camera.camera2.impl.I0$a> r12 = r1.f11790e     // Catch: java.lang.Throwable -> L23
            java.lang.Object r12 = r12.poll()     // Catch: java.lang.Throwable -> L23
            r4 = r12
            androidx.camera.camera2.impl.I0$a r4 = (androidx.camera.camera2.impl.I0.a) r4     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L74
            r11.f11848a = r2     // Catch: java.lang.Throwable -> L23
            r11.f11849b = r7     // Catch: java.lang.Throwable -> L23
            r11.f11850c = r1     // Catch: java.lang.Throwable -> L23
            r11.f11851d = r4     // Catch: java.lang.Throwable -> L23
            r11.f11852e = r2     // Catch: java.lang.Throwable -> L23
            r11.f11853f = r1     // Catch: java.lang.Throwable -> L23
            r11.f11854g = r3     // Catch: java.lang.Throwable -> L23
            java.lang.Object r12 = androidx.camera.camera2.impl.I0.b(r1, r4, r2, r11)     // Catch: java.lang.Throwable -> L23
            if (r12 != r0) goto L9c
            return r0
        L9c:
            r5 = r1
            r8 = r2
        L9e:
            te.M r12 = (p316te.M) r12     // Catch: java.lang.Throwable -> L23
            r1.getClass()     // Catch: java.lang.Throwable -> L23
            androidx.camera.camera2.impl.H0 r9 = new androidx.camera.camera2.impl.H0     // Catch: java.lang.Throwable -> L23
            r9.<init>(r1, r12, r4, r2)     // Catch: java.lang.Throwable -> L23
            r12.L(r9)     // Catch: java.lang.Throwable -> L23
            r1 = r5
            r2 = r8
            goto L74
        Lae:
            kotlin.Unit r12 = p174kotlin.Unit.f31176a     // Catch: java.lang.Throwable -> L23
            r7.b(r6)
            goto Lb8
        Lb4:
            r7.b(r6)
            throw r12
        Lb8:
            kotlin.Unit r12 = p174kotlin.Unit.f31176a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.impl.N0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
