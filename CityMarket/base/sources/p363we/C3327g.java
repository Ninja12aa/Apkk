package p363we;

import Dc.a;
import G.r;
import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.e;
import kotlin.q;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p045cd.c;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p316te.InterfaceC3301r0;
import p316te.J;
import p379xe.k;
import p379xe.o;

/* JADX INFO: renamed from: we.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3327g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final r f37035a = new r(17);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c f37036b = new c(1);

    public static InterfaceC3325e a(InterfaceC3325e interfaceC3325e, int i10) {
        BufferOverflow bufferOverflow = BufferOverflow.SUSPEND;
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(a.k(i10, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ").toString());
        }
        if (i10 == -1) {
            bufferOverflow = BufferOverflow.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if (interfaceC3325e instanceof o) {
            return o.a((o) interfaceC3325e, null, i11, bufferOverflow2, 1);
        }
        return new k(interfaceC3325e, null, i11, bufferOverflow2, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r4v0, types: [we.e] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, java.util.concurrent.CancellationException] */
    @Nullable
    public static final Serializable b(@NotNull InterfaceC3325e interfaceC3325e, @NotNull InterfaceC3326f interfaceC3326f, @NotNull p077ed.c cVar) {
        C3335o c3335o;
        I i10;
        ?? r10;
        InterfaceC3301r0 interfaceC3301r0;
        ?? O10;
        if (cVar instanceof C3335o) {
            c3335o = (C3335o) cVar;
            int i11 = c3335o.f37074c;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3335o.f37074c = i11 - Integer.MIN_VALUE;
            } else {
                c3335o = new C3335o(cVar);
            }
        } else {
            c3335o = new C3335o(cVar);
        }
        Object obj = c3335o.f37073b;
        ?? r11 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c3335o.f37074c;
        if (i12 == 0) {
            q.b(obj);
            I i13 = new I();
            try {
                C3336p c3336p = new C3336p(interfaceC3326f, i13);
                c3335o.f37072a = i13;
                c3335o.f37074c = 1;
                if (interfaceC3325e.collect(c3336p, c3335o) != r11) {
                    r11 = 0;
                }
            } catch (Throwable th) {
                r11 = th;
                i10 = i13;
                r10 = (Throwable) i10.f31220a;
                if (r10 == 0) {
                }
                interfaceC3301r0 = (InterfaceC3301r0) c3335o.getF36328e().j(InterfaceC3301r0.f36340i3);
                if (interfaceC3301r0 == null) {
                }
                if (r10 != 0) {
                    if (r11 instanceof CancellationException) {
                        e.a(r10, r11);
                        throw r10;
                    }
                    e.a(r11, r10);
                    throw r11;
                }
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = c3335o.f37072a;
            try {
                q.b(obj);
                r11 = 0;
            } catch (Throwable th2) {
                r11 = th2;
                r10 = (Throwable) i10.f31220a;
                if (r10 == 0 && r10.equals(r11)) {
                    throw r11;
                }
                interfaceC3301r0 = (InterfaceC3301r0) c3335o.getF36328e().j(InterfaceC3301r0.f36340i3);
                if (interfaceC3301r0 == null && interfaceC3301r0.isCancelled() && (O10 = interfaceC3301r0.o()) != 0 && O10.equals(r11)) {
                    throw r11;
                }
                if (r10 != 0) {
                    if (r11 instanceof CancellationException) {
                        e.a(r10, r11);
                        throw r10;
                    }
                    e.a(r11, r10);
                    throw r11;
                }
            }
        }
        return (Serializable) r11;
    }

    @NotNull
    public static final InterfaceC3325e c(@NotNull InterfaceC3325e interfaceC3325e) {
        if (interfaceC3325e instanceof U) {
            return interfaceC3325e;
        }
        r rVar = f37035a;
        c cVar = f37036b;
        if (interfaceC3325e instanceof C3324d) {
            C3324d c3324d = (C3324d) interfaceC3325e;
            if (c3324d.f37027b == rVar && c3324d.f37028c == cVar) {
                return interfaceC3325e;
            }
        }
        return new C3324d(interfaceC3325e, rVar, cVar);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, ye.C] */
    @Nullable
    public static final Object d(@NotNull InterfaceC3325e interfaceC3325e, @NotNull p077ed.c cVar) {
        C3344y c3344y;
        I i10;
        p379xe.a e10;
        C3342w c3342w;
        if (cVar instanceof C3344y) {
            c3344y = (C3344y) cVar;
            int i11 = c3344y.f37118d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3344y.f37118d = i11 - Integer.MIN_VALUE;
            } else {
                c3344y = new C3344y(cVar);
            }
        } else {
            c3344y = new C3344y(cVar);
        }
        Object obj = c3344y.f37117c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c3344y.f37118d;
        if (i12 == 0) {
            q.b(obj);
            I i13 = new I();
            i13.f31220a = p379xe.r.f37575a;
            C3342w c3342w2 = new C3342w(i13);
            try {
                c3344y.f37115a = i13;
                c3344y.f37116b = c3342w2;
                c3344y.f37118d = 1;
                if (interfaceC3325e.collect(c3342w2, c3344y) != obj2) {
                    i10 = i13;
                    obj2 = i10.f31220a;
                    if (obj2 == p379xe.r.f37575a) {
                        throw new NoSuchElementException("Expected at least one element");
                    }
                }
            } catch (p379xe.a e11) {
                i10 = i13;
                e10 = e11;
                c3342w = c3342w2;
                if (e10.f37525a == c3342w) {
                    throw e10;
                }
                J.c(c3344y.getF36328e());
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3342w = c3344y.f37116b;
            i10 = c3344y.f37115a;
            try {
                q.b(obj);
            } catch (p379xe.a e12) {
                e10 = e12;
                if (e10.f37525a == c3342w) {
                    throw e10;
                }
                J.c(c3344y.getF36328e());
            }
            obj2 = i10.f31220a;
            if (obj2 == p379xe.r.f37575a) {
                throw new NoSuchElementException("Expected at least one element");
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, ye.C] */
    @Nullable
    public static final Object e(@NotNull U u10, @NotNull Function2 function2, @NotNull p077ed.c cVar) {
        C3345z c3345z;
        I i10;
        p379xe.a e10;
        C3343x c3343x;
        if (cVar instanceof C3345z) {
            c3345z = (C3345z) cVar;
            int i11 = c3345z.f37122d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3345z.f37122d = i11 - Integer.MIN_VALUE;
            } else {
                c3345z = new C3345z(cVar);
            }
        } else {
            c3345z = new C3345z(cVar);
        }
        Object obj = c3345z.f37121c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = c3345z.f37122d;
        if (i12 == 0) {
            q.b(obj);
            I i13 = new I();
            i13.f31220a = p379xe.r.f37575a;
            C3343x c3343x2 = new C3343x(function2, i13);
            try {
                c3345z.f37119a = i13;
                c3345z.f37120b = c3343x2;
                c3345z.f37122d = 1;
                if (u10.collect(c3343x2, c3345z) != obj2) {
                    i10 = i13;
                    obj2 = i10.f31220a;
                    if (obj2 == p379xe.r.f37575a) {
                        throw new NoSuchElementException("Expected at least one element matching the predicate");
                    }
                }
            } catch (p379xe.a e11) {
                i10 = i13;
                e10 = e11;
                c3343x = c3343x2;
                if (e10.f37525a == c3343x) {
                    throw e10;
                }
                J.c(c3345z.getF36328e());
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3343x = c3345z.f37120b;
            i10 = c3345z.f37119a;
            try {
                q.b(obj);
            } catch (p379xe.a e12) {
                e10 = e12;
                if (e10.f37525a == c3343x) {
                    throw e10;
                }
                J.c(c3345z.getF36328e());
            }
            obj2 = i10.f31220a;
            if (obj2 == p379xe.r.f37575a) {
                throw new NoSuchElementException("Expected at least one element matching the predicate");
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final Object f(@NotNull InterfaceC3325e interfaceC3325e, @NotNull b bVar) {
        B b10;
        I i10;
        p379xe.a e10;
        A a10;
        if (bVar instanceof B) {
            b10 = (B) bVar;
            int i11 = b10.f36923d;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                b10.f36923d = i11 - Integer.MIN_VALUE;
            } else {
                b10 = new B(bVar);
            }
        } else {
            b10 = new B(bVar);
        }
        Object obj = b10.f36922c;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = b10.f36923d;
        if (i12 == 0) {
            q.b(obj);
            I i13 = new I();
            A a11 = new A(i13);
            try {
                b10.f36920a = i13;
                b10.f36921b = a11;
                b10.f36923d = 1;
                if (interfaceC3325e.collect(a11, b10) == obj2) {
                    return obj2;
                }
                i10 = i13;
            } catch (p379xe.a e11) {
                i10 = i13;
                e10 = e11;
                a10 = a11;
                if (e10.f37525a == a10) {
                    throw e10;
                }
                J.c(b10.getF36328e());
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a10 = b10.f36921b;
            i10 = b10.f36920a;
            try {
                q.b(obj);
            } catch (p379xe.a e12) {
                e10 = e12;
                if (e10.f37525a == a10) {
                    throw e10;
                }
                J.c(b10.getF36328e());
            }
        }
        return i10.f31220a;
    }
}
