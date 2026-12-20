package androidx.camera.camera2.pipe.compat;

import E.InterfaceC0570k;
import java.util.Iterator;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Camera2Backend.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2Backend$shutdownAsync$2", f = "Camera2Backend.kt", l = {190, 196}, m = "invokeSuspend", v = 1)
public final class L extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Iterator f12599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0570k f12600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K f12602d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(K k10, p045cd.b<? super L> bVar) {
        super(2, bVar);
        this.f12602d = k10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new L(this.f12602d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((L) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0064 -> B:23:0x0067). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p077ed.a
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.f12601c
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            kotlin.q.b(r8)
            goto Lb9
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            E.k r1 = r7.f12600b
            java.util.Iterator r4 = r7.f12599a
            kotlin.q.b(r8)
            goto L67
        L21:
            kotlin.q.b(r8)
            androidx.camera.camera2.pipe.compat.K r8 = r7.f12602d
            java.lang.Object r1 = r8.f12582f
            monitor-enter(r1)
            java.util.LinkedHashSet r8 = r8.f12583g     // Catch: java.lang.Throwable -> Lbc
            monitor-exit(r1)
            java.util.Iterator r8 = r8.iterator()
            r4 = r8
        L31:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L91
            java.lang.Object r8 = r4.next()
            r1 = r8
            E.k r1 = (E.InterfaceC0570k) r1
            G.i r8 = G.i.f2339a
            r8.getClass()
            boolean r8 = G.i.f2340b
            if (r8 == 0) goto L5a
            java.lang.String r8 = "CXCP"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Camera2Backend#shutdownAsync: Awaiting closure from "
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            android.util.Log.d(r8, r5)
        L5a:
            r7.f12599a = r4
            r7.f12600b = r1
            r7.f12601c = r3
            java.lang.Object r8 = r1.q(r7)
            if (r8 != r0) goto L67
            return r0
        L67:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L31
            G.i r8 = G.i.f2339a
            r8.getClass()
            boolean r8 = G.i.f2342d
            if (r8 == 0) goto L31
            java.lang.String r8 = "CXCP"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Failed to await closure from "
            r5.<init>(r6)
            r5.append(r1)
            r1 = 33
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            android.util.Log.w(r8, r1)
            goto L31
        L91:
            G.i r8 = G.i.f2339a
            r8.getClass()
            boolean r8 = G.i.f2340b
            if (r8 == 0) goto La1
            java.lang.String r8 = "CXCP"
            java.lang.String r1 = "Camera2Backend#shutdownAsync: Closing all cameras (if any)"
            android.util.Log.d(r8, r1)
        La1:
            androidx.camera.camera2.pipe.compat.K r8 = r7.f12602d
            androidx.camera.camera2.pipe.compat.s0 r8 = r8.f12580d
            te.t r8 = r8.a()
            r1 = 0
            r7.f12599a = r1
            r7.f12600b = r1
            r7.f12601c = r2
            java.lang.Object r8 = r8.y(r7)
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = p174kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 != r0) goto Lb9
            return r0
        Lb9:
            kotlin.Unit r8 = p174kotlin.Unit.f31176a
            return r8
        Lbc:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.pipe.compat.L.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
