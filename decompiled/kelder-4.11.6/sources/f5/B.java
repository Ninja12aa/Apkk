package f5;

import c5.C0754h;
import com.google.android.gms.internal.measurement.X;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes.dex */
public final class B extends X implements x, InterfaceC1329e, g5.f {

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f8823W = AtomicReferenceFieldUpdater.newUpdater(B.class, Object.class, "_state$volatile");

    /* renamed from: V, reason: collision with root package name */
    public int f8824V;
    private volatile /* synthetic */ Object _state$volatile;

    public B(Object obj) {
        this._state$volatile = obj;
    }

    public final Object J() {
        H0.o oVar = g5.h.f9848a;
        Object obj = f8823W.get(this);
        if (obj == oVar) {
            return null;
        }
        return obj;
    }

    public final void K(Object obj) {
        if (obj == null) {
            obj = g5.h.f9848a;
        }
        L(null, obj);
    }

    public final boolean L(Object obj, Object obj2) {
        int i5;
        D[] dArr;
        H0.o oVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f8823W;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !kotlin.jvm.internal.l.a(obj3, obj)) {
                return false;
            }
            if (kotlin.jvm.internal.l.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i6 = this.f8824V;
            if ((i6 & 1) != 0) {
                this.f8824V = i6 + 2;
                return true;
            }
            int i7 = i6 + 1;
            this.f8824V = i7;
            D[] dArr2 = (D[]) this.f7182U;
            while (true) {
                if (dArr2 != null) {
                    for (D d4 : dArr2) {
                        if (d4 != null) {
                            AtomicReference atomicReference = d4.f8827a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (oVar = C.f8826b)) {
                                    H0.o oVar2 = C.f8825a;
                                    if (obj4 != oVar2) {
                                        while (!atomicReference.compareAndSet(obj4, oVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((C0754h) obj4).resumeWith(F4.p.f1660a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, oVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i5 = this.f8824V;
                    if (i5 == i7) {
                        this.f8824V = i7 + 1;
                        return true;
                    }
                    dArr = (D[]) this.f7182U;
                }
                dArr2 = dArr;
                i7 = i5;
            }
        }
    }

    @Override // g5.f
    public final InterfaceC1329e a(I4.k kVar, int i5, e5.a aVar) {
        return C.f(this, kVar, i5, aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e2, code lost:
    
        if (r0.equals(r4) != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0144, code lost:
    
        if (r4 == r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0147, code lost:
    
        if (r5 != r3) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d0 A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:13:0x0039, B:16:0x00c8, B:18:0x00d0, B:21:0x00d7, B:22:0x00db, B:26:0x00de, B:28:0x00ff, B:31:0x010f, B:32:0x0129, B:39:0x013b, B:34:0x0132, B:38:0x0138, B:47:0x00e4, B:50:0x00eb, B:58:0x0054, B:60:0x005f, B:61:0x00b9), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010f A[Catch: all -> 0x003f, TryCatch #2 {all -> 0x003f, blocks: (B:13:0x0039, B:16:0x00c8, B:18:0x00d0, B:21:0x00d7, B:22:0x00db, B:26:0x00de, B:28:0x00ff, B:31:0x010f, B:32:0x0129, B:39:0x013b, B:34:0x0132, B:38:0x0138, B:47:0x00e4, B:50:0x00eb, B:58:0x0054, B:60:0x005f, B:61:0x00b9), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x010e -> B:16:0x00c8). Please report as a decompilation issue!!! */
    @Override // f5.InterfaceC1329e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(f5.f r18, I4.f r19) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f5.B.collect(f5.f, I4.f):java.lang.Object");
    }

    @Override // f5.f
    public final Object emit(Object obj, I4.f fVar) {
        K(obj);
        return F4.p.f1660a;
    }
}
