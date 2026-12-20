package Ke;

import Je.C0875b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveScope;
import kotlin.DeepRecursiveScopeImpl;
import kotlin.Result;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.EmptyCoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.P;

/* JADX INFO: compiled from: JsonTreeReader.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"LKe/D;", "", "LJe/f;", "configuration", "LKe/a;", "lexer", "<init>", "(LJe/f;LKe/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final AbstractC0882a f4433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4436d;

    public D(@NotNull Je.f configuration, @NotNull AbstractC0882a lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.f4433a = lexer;
        this.f4434b = configuration.f4072c;
        this.f4435c = configuration.f4083n;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:31:0x009e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0083 -> B:27:0x008a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(Ke.D r13, kotlin.DeepRecursiveScope r14, p077ed.a r15) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ke.D.a(Ke.D, Zc.c, ed.a):java.lang.Object");
    }

    @NotNull
    public final Je.h b() {
        Je.h a10;
        Object obj;
        Object objA;
        AbstractC0882a abstractC0882a = this.f4433a;
        byte bR = abstractC0882a.r();
        if (bR == 1) {
            return d(true);
        }
        if (bR == 0) {
            return d(false);
        }
        if (bR != 6) {
            if (bR == 8) {
                return c();
            }
            AbstractC0882a.n(abstractC0882a, "Cannot read Json element because of unexpected ".concat(C0883b.c(bR)), 0, null, 6);
            throw null;
        }
        int i10 = this.f4436d + 1;
        this.f4436d = i10;
        if (i10 == 200) {
            DeepRecursiveFunction deepRecursiveFunction = new DeepRecursiveFunction(new B(this, null));
            Unit unit = Unit.f31176a;
            CoroutineSingletons coroutineSingletons = kotlin.b.f10336a;
            Intrinsics.checkNotNullParameter(deepRecursiveFunction, "<this>");
            DeepRecursiveScopeImpl deepRecursiveScopeImpl = new DeepRecursiveScopeImpl(deepRecursiveFunction.f10335a, unit);
            while (true) {
                obj = deepRecursiveScopeImpl.f10340d;
                p045cd.b<Object> completion = deepRecursiveScopeImpl.f10339c;
                if (completion == null) {
                    break;
                }
                CoroutineSingletons coroutineSingletons2 = kotlin.b.f10336a;
                Result.a aVar = Result.f10350b;
                if (Intrinsics.a(coroutineSingletons2, obj)) {
                    try {
                        p203md.n<? super DeepRecursiveScope<?, ?>, Object, ? super p045cd.b<Object>, ? extends Object> nVar = deepRecursiveScopeImpl.f10337a;
                        Object obj2 = deepRecursiveScopeImpl.f10338b;
                        if (nVar instanceof p077ed.a) {
                            P.e(3, nVar);
                            objA = nVar.a(deepRecursiveScopeImpl, obj2, completion);
                        } else {
                            Intrinsics.checkNotNullParameter(nVar, "<this>");
                            Intrinsics.checkNotNullParameter(completion, "completion");
                            Intrinsics.checkNotNullParameter(completion, "completion");
                            CoroutineContext f36328e = completion.getF37585b();
                            Object bVar = f36328e == EmptyCoroutineContext.f31215a ? new p061dd.b(completion) : new p061dd.c(completion, f36328e);
                            P.e(3, nVar);
                            objA = nVar.a(deepRecursiveScopeImpl, obj2, bVar);
                        }
                        if (objA != CoroutineSingletons.COROUTINE_SUSPENDED) {
                            completion.resumeWith(objA);
                        }
                    } catch (Throwable th) {
                        Result.a aVar2 = Result.f10350b;
                        completion.resumeWith(kotlin.q.a(th));
                    }
                } else {
                    deepRecursiveScopeImpl.f10340d = coroutineSingletons2;
                    completion.resumeWith(obj);
                }
            }
            kotlin.q.b(obj);
            a10 = (Je.h) obj;
        } else {
            byte bF = abstractC0882a.f((byte) 6);
            if (abstractC0882a.r() == 4) {
                AbstractC0882a.n(abstractC0882a, "Unexpected leading comma", 0, null, 6);
                throw null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (abstractC0882a.b()) {
                String strJ = this.f4434b ? abstractC0882a.j() : abstractC0882a.i();
                abstractC0882a.f((byte) 5);
                linkedHashMap.put(strJ, b());
                bF = abstractC0882a.e();
                if (bF != 4) {
                    if (bF == 7) {
                        break;
                    }
                    AbstractC0882a.n(abstractC0882a, "Expected end of the object or comma", 0, null, 6);
                    throw null;
                }
            }
            if (bF == 6) {
                abstractC0882a.f((byte) 7);
            } else if (bF == 4) {
                if (!this.f4435c) {
                    s.f(abstractC0882a, "object");
                    throw null;
                }
                abstractC0882a.f((byte) 7);
            }
            a10 = new Je.A(linkedHashMap);
        }
        this.f4436d--;
        return a10;
    }

    public final C0875b c() {
        AbstractC0882a abstractC0882a = this.f4433a;
        byte bE = abstractC0882a.e();
        if (abstractC0882a.r() == 4) {
            AbstractC0882a.n(abstractC0882a, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (abstractC0882a.b()) {
            arrayList.add(b());
            bE = abstractC0882a.e();
            if (bE != 4) {
                boolean z10 = bE == 9;
                int i10 = abstractC0882a.f4462a;
                if (!z10) {
                    AbstractC0882a.n(abstractC0882a, "Expected end of the array or comma", i10, null, 4);
                    throw null;
                }
            }
        }
        if (bE == 8) {
            abstractC0882a.f((byte) 9);
        } else if (bE == 4) {
            if (!this.f4435c) {
                s.f(abstractC0882a, "array");
                throw null;
            }
            abstractC0882a.f((byte) 9);
        }
        return new C0875b(arrayList);
    }

    public final Je.D d(boolean z10) {
        boolean z11 = this.f4434b;
        AbstractC0882a abstractC0882a = this.f4433a;
        String strJ = (z11 || !z10) ? abstractC0882a.j() : abstractC0882a.i();
        return (z10 || !Intrinsics.a(strJ, "null")) ? new Je.t(strJ, z10, null, 4, null) : Je.x.INSTANCE;
    }
}
