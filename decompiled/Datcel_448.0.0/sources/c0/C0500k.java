package c0;

/* renamed from: c0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0500k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z7.a f9649a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.p f9650b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.r f9651c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0468N f9652d;

    public C0500k(Z7.a aVar, kotlin.jvm.internal.p pVar, kotlin.jvm.internal.r rVar, C0468N c0468n) {
        this.f9649a = aVar;
        this.f9650b = pVar;
        this.f9651c = rVar;
        this.f9652d = c0468n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b6 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:27:0x0050, B:28:0x00ae, B:30:0x00b6), top: B:26:0x0050 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0096 A[Catch: all -> 0x00d6, TRY_LEAVE, TryCatch #1 {all -> 0x00d6, blocks: (B:40:0x0092, B:42:0x0096, B:45:0x00d9, B:46:0x00e0), top: B:39:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9 A[Catch: all -> 0x00d6, TRY_ENTER, TryCatch #1 {all -> 0x00d6, blocks: (B:40:0x0092, B:42:0x0096, B:45:0x00d9, B:46:0x00e0), top: B:39:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r7v2, types: [Z7.a] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C0492g c0492g, B7.c cVar) {
        C0498j c0498j;
        int i9;
        C0468N c0468n;
        Z7.d dVar;
        kotlin.jvm.internal.p pVar;
        kotlin.jvm.internal.r rVar;
        I7.p pVar2;
        Z7.a aVar;
        Z7.a aVar2;
        C0468N c0468n2;
        Object obj;
        kotlin.jvm.internal.r rVar2;
        try {
            if (cVar instanceof C0498j) {
                c0498j = (C0498j) cVar;
                int i10 = c0498j.f9647u;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0498j.f9647u = i10 - Integer.MIN_VALUE;
                    Object obj2 = c0498j.f9645f;
                    A7.a aVar3 = A7.a.f168a;
                    i9 = c0498j.f9647u;
                    if (i9 != 0) {
                        p8.a.B(obj2);
                        c0498j.f9640a = c0492g;
                        Z7.a aVar4 = this.f9649a;
                        c0498j.f9641b = aVar4;
                        kotlin.jvm.internal.p pVar3 = this.f9650b;
                        c0498j.f9642c = pVar3;
                        kotlin.jvm.internal.r rVar3 = this.f9651c;
                        c0498j.f9643d = rVar3;
                        c0468n = this.f9652d;
                        c0498j.f9644e = c0468n;
                        c0498j.f9647u = 1;
                        dVar = (Z7.d) aVar4;
                        if (dVar.c(c0498j) != aVar3) {
                            pVar = pVar3;
                            rVar = rVar3;
                            pVar2 = c0492g;
                        }
                        return aVar3;
                    }
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = c0498j.f9642c;
                            rVar2 = (kotlin.jvm.internal.r) c0498j.f9641b;
                            aVar = (Z7.a) c0498j.f9640a;
                            try {
                                p8.a.B(obj2);
                                rVar2.f13730a = obj;
                                rVar = rVar2;
                                Object obj3 = rVar.f13730a;
                                ((Z7.d) aVar).e(null);
                                return obj3;
                            } catch (Throwable th) {
                                th = th;
                                ((Z7.d) aVar).e(null);
                                throw th;
                            }
                        }
                        c0468n2 = (C0468N) c0498j.f9642c;
                        rVar = (kotlin.jvm.internal.r) c0498j.f9641b;
                        aVar2 = (Z7.a) c0498j.f9640a;
                        try {
                            p8.a.B(obj2);
                            if (!kotlin.jvm.internal.k.a(obj2, rVar.f13730a)) {
                                aVar = aVar2;
                                Object obj32 = rVar.f13730a;
                                ((Z7.d) aVar).e(null);
                                return obj32;
                            }
                            c0498j.f9640a = aVar2;
                            c0498j.f9641b = rVar;
                            c0498j.f9642c = obj2;
                            c0498j.f9647u = 3;
                            if (c0468n2.j(obj2, false, c0498j) != aVar3) {
                                obj = obj2;
                                rVar2 = rVar;
                                aVar = aVar2;
                                rVar2.f13730a = obj;
                                rVar = rVar2;
                                Object obj322 = rVar.f13730a;
                                ((Z7.d) aVar).e(null);
                                return obj322;
                            }
                            return aVar3;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar = aVar2;
                            ((Z7.d) aVar).e(null);
                            throw th;
                        }
                    }
                    C0468N c0468n3 = c0498j.f9644e;
                    rVar = c0498j.f9643d;
                    pVar = (kotlin.jvm.internal.p) c0498j.f9642c;
                    ?? r72 = (Z7.a) c0498j.f9641b;
                    I7.p pVar4 = (I7.p) c0498j.f9640a;
                    p8.a.B(obj2);
                    c0468n = c0468n3;
                    pVar2 = pVar4;
                    dVar = r72;
                    if (!pVar.f13728a) {
                        throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                    }
                    Object obj4 = rVar.f13730a;
                    c0498j.f9640a = dVar;
                    c0498j.f9641b = rVar;
                    c0498j.f9642c = c0468n;
                    c0498j.f9643d = null;
                    c0498j.f9644e = null;
                    c0498j.f9647u = 2;
                    Object invoke = pVar2.invoke(obj4, c0498j);
                    if (invoke != aVar3) {
                        aVar2 = dVar;
                        obj2 = invoke;
                        c0468n2 = c0468n;
                        if (!kotlin.jvm.internal.k.a(obj2, rVar.f13730a)) {
                        }
                    }
                    return aVar3;
                }
            }
            if (!pVar.f13728a) {
            }
        } catch (Throwable th3) {
            th = th3;
            aVar = dVar;
            ((Z7.d) aVar).e(null);
            throw th;
        }
        c0498j = new C0498j(this, cVar);
        Object obj22 = c0498j.f9645f;
        A7.a aVar32 = A7.a.f168a;
        i9 = c0498j.f9647u;
        if (i9 != 0) {
        }
    }
}
