package s0;

import O2.J7;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: s0.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1654l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X5.a f12697a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G5.o f12698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f12699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D f12700d;

    public C1654l(X5.a aVar, G5.o oVar, Ref$ObjectRef ref$ObjectRef, D d6) {
        this.f12697a = aVar;
        this.f12698b = oVar;
        this.f12699c = ref$ObjectRef;
        this.f12700d = d6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:27:0x0050, B:28:0x00ae, B:30:0x00b6), top: B:26:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[Catch: all -> 0x00d6, TRY_LEAVE, TryCatch #1 {all -> 0x00d6, blocks: (B:40:0x0092, B:42:0x0096, B:45:0x00d9, B:46:0x00e0), top: B:39:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9 A[Catch: all -> 0x00d6, TRY_ENTER, TryCatch #1 {all -> 0x00d6, blocks: (B:40:0x0092, B:42:0x0096, B:45:0x00d9, B:46:0x00e0), top: B:39:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r7v2, types: [X5.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C1649g c1649g, AbstractC1903c abstractC1903c) {
        C1653k c1653k;
        int i6;
        D d6;
        X5.c cVar;
        G5.o oVar;
        Ref$ObjectRef ref$ObjectRef;
        Function2 function2;
        X5.a aVar;
        X5.a aVar2;
        D d7;
        Object obj;
        Ref$ObjectRef ref$ObjectRef2;
        try {
            if (abstractC1903c instanceof C1653k) {
                c1653k = (C1653k) abstractC1903c;
                int i7 = c1653k.f12696d0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    c1653k.f12696d0 = i7 - Integer.MIN_VALUE;
                    Object obj2 = c1653k.f12694b0;
                    EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = c1653k.f12696d0;
                    if (i6 == 0) {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    obj = c1653k.f12691Y;
                                    ref$ObjectRef2 = (Ref$ObjectRef) c1653k.f12690X;
                                    aVar = (X5.a) c1653k.f12689Q;
                                    try {
                                        J7.b(obj2);
                                        ref$ObjectRef2.f11428H = obj;
                                        ref$ObjectRef = ref$ObjectRef2;
                                        Object obj3 = ref$ObjectRef.f11428H;
                                        ((X5.c) aVar).e(null);
                                        return obj3;
                                    } catch (Throwable th) {
                                        th = th;
                                        ((X5.c) aVar).e(null);
                                        throw th;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            d7 = (D) c1653k.f12691Y;
                            ref$ObjectRef = (Ref$ObjectRef) c1653k.f12690X;
                            aVar2 = (X5.a) c1653k.f12689Q;
                            try {
                                J7.b(obj2);
                                if (G5.i.a(obj2, ref$ObjectRef.f11428H)) {
                                    c1653k.f12689Q = aVar2;
                                    c1653k.f12690X = ref$ObjectRef;
                                    c1653k.f12691Y = obj2;
                                    c1653k.f12696d0 = 3;
                                    if (d7.j(obj2, false, c1653k) != enumC1877a) {
                                        obj = obj2;
                                        ref$ObjectRef2 = ref$ObjectRef;
                                        aVar = aVar2;
                                        ref$ObjectRef2.f11428H = obj;
                                        ref$ObjectRef = ref$ObjectRef2;
                                        Object obj32 = ref$ObjectRef.f11428H;
                                        ((X5.c) aVar).e(null);
                                        return obj32;
                                    }
                                    return enumC1877a;
                                }
                                aVar = aVar2;
                                Object obj322 = ref$ObjectRef.f11428H;
                                ((X5.c) aVar).e(null);
                                return obj322;
                            } catch (Throwable th2) {
                                th = th2;
                                aVar = aVar2;
                                ((X5.c) aVar).e(null);
                                throw th;
                            }
                        }
                        D d8 = c1653k.f12693a0;
                        ref$ObjectRef = c1653k.f12692Z;
                        oVar = (G5.o) c1653k.f12691Y;
                        ?? r7 = (X5.a) c1653k.f12690X;
                        Function2 function22 = (Function2) c1653k.f12689Q;
                        J7.b(obj2);
                        d6 = d8;
                        function2 = function22;
                        cVar = r7;
                    } else {
                        J7.b(obj2);
                        c1653k.f12689Q = c1649g;
                        X5.a aVar3 = this.f12697a;
                        c1653k.f12690X = aVar3;
                        G5.o oVar2 = this.f12698b;
                        c1653k.f12691Y = oVar2;
                        Ref$ObjectRef ref$ObjectRef3 = this.f12699c;
                        c1653k.f12692Z = ref$ObjectRef3;
                        d6 = this.f12700d;
                        c1653k.f12693a0 = d6;
                        c1653k.f12696d0 = 1;
                        cVar = (X5.c) aVar3;
                        if (cVar.c(c1653k) != enumC1877a) {
                            oVar = oVar2;
                            ref$ObjectRef = ref$ObjectRef3;
                            function2 = c1649g;
                        }
                        return enumC1877a;
                    }
                    if (oVar.f1130H) {
                        Object obj4 = ref$ObjectRef.f11428H;
                        c1653k.f12689Q = cVar;
                        c1653k.f12690X = ref$ObjectRef;
                        c1653k.f12691Y = d6;
                        c1653k.f12692Z = null;
                        c1653k.f12693a0 = null;
                        c1653k.f12696d0 = 2;
                        Object invoke = function2.invoke(obj4, c1653k);
                        if (invoke != enumC1877a) {
                            aVar2 = cVar;
                            obj2 = invoke;
                            d7 = d6;
                            if (G5.i.a(obj2, ref$ObjectRef.f11428H)) {
                            }
                        }
                        return enumC1877a;
                    }
                    throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                }
            }
            if (oVar.f1130H) {
            }
        } catch (Throwable th3) {
            th = th3;
            aVar = cVar;
            ((X5.c) aVar).e(null);
            throw th;
        }
        c1653k = new C1653k(this, abstractC1903c);
        Object obj22 = c1653k.f12694b0;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = c1653k.f12696d0;
        if (i6 == 0) {
        }
    }
}
