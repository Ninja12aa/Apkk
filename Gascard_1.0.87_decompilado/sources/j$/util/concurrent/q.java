package j$.util.concurrent;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes2.dex */
public final class q extends l {

    /* renamed from: h, reason: collision with root package name */
    public static final j$.sun.misc.a f10857h;

    /* renamed from: i, reason: collision with root package name */
    public static final long f10858i;

    /* renamed from: e, reason: collision with root package name */
    public r f10859e;

    /* renamed from: f, reason: collision with root package name */
    public volatile r f10860f;

    /* renamed from: g, reason: collision with root package name */
    public volatile Thread f10861g;
    volatile int lockState;

    static {
        j$.sun.misc.a aVar = j$.sun.misc.a.f10493b;
        f10857h = aVar;
        f10858i = aVar.h(q.class, "lockState");
    }

    public static int i(Object obj, Object obj2) {
        int compareTo;
        return (obj == null || obj2 == null || (compareTo = obj.getClass().getName().compareTo(obj2.getClass().getName())) == 0) ? System.identityHashCode(obj) <= System.identityHashCode(obj2) ? -1 : 1 : compareTo;
    }

    public q(r rVar) {
        super(-2, null, null);
        int i6;
        this.f10860f = rVar;
        r rVar2 = null;
        while (rVar != null) {
            r rVar3 = (r) rVar.f10844d;
            rVar.f10864g = null;
            rVar.f10863f = null;
            if (rVar2 == null) {
                rVar.f10862e = null;
                rVar.f10866i = false;
            } else {
                Object obj = rVar.f10842b;
                int i7 = rVar.f10841a;
                r rVar4 = rVar2;
                Class<?> cls = null;
                while (true) {
                    Object obj2 = rVar4.f10842b;
                    int i8 = rVar4.f10841a;
                    if (i8 > i7) {
                        i6 = -1;
                    } else if (i8 < i7) {
                        i6 = 1;
                    } else {
                        if (cls != null || (cls = ConcurrentHashMap.c(obj)) != null) {
                            int i9 = ConcurrentHashMap.f10811g;
                            int compareTo = (obj2 == null || obj2.getClass() != cls) ? 0 : ((Comparable) obj).compareTo(obj2);
                            if (compareTo != 0) {
                                i6 = compareTo;
                            }
                        }
                        i6 = i(obj, obj2);
                    }
                    r rVar5 = i6 <= 0 ? rVar4.f10863f : rVar4.f10864g;
                    if (rVar5 == null) {
                        break;
                    } else {
                        rVar4 = rVar5;
                    }
                }
                rVar.f10862e = rVar4;
                if (i6 <= 0) {
                    rVar4.f10863f = rVar;
                } else {
                    rVar4.f10864g = rVar;
                }
                rVar = c(rVar2, rVar);
            }
            rVar2 = rVar;
            rVar = rVar3;
        }
        this.f10859e = rVar2;
    }

    public final void d() {
        if (f10857h.c(this, f10858i, 0, 1)) {
            return;
        }
        boolean z3 = false;
        while (true) {
            int i6 = this.lockState;
            if ((i6 & (-3)) == 0) {
                if (f10857h.c(this, f10858i, i6, 1)) {
                    break;
                }
            } else if ((i6 & 2) == 0) {
                if (f10857h.c(this, f10858i, i6, i6 | 2)) {
                    this.f10861g = Thread.currentThread();
                    z3 = true;
                }
            } else if (z3) {
                LockSupport.park(this);
            }
        }
        if (z3) {
            this.f10861g = null;
        }
    }

    @Override // j$.util.concurrent.l
    public final l a(Object obj, int i6) {
        Object obj2;
        Thread thread;
        l lVar = this.f10860f;
        while (true) {
            r rVar = null;
            if (lVar == null) {
                return null;
            }
            int i7 = this.lockState;
            if ((i7 & 3) != 0) {
                if (lVar.f10841a != i6 || ((obj2 = lVar.f10842b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                    lVar = lVar.f10844d;
                }
            } else {
                j$.sun.misc.a aVar = f10857h;
                long j = f10858i;
                if (aVar.c(this, j, i7, i7 + 4)) {
                    try {
                        r rVar2 = this.f10859e;
                        if (rVar2 != null) {
                            rVar = rVar2.b(i6, obj, null);
                        }
                        if (aVar.e(this, j) == 6 && (thread = this.f10861g) != null) {
                            LockSupport.unpark(thread);
                        }
                        return rVar;
                    } finally {
                    }
                }
            }
        }
        return lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00a9 A[LOOP:0: B:2:0x0007->B:10:0x00a9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final r e(int i6, Object obj, Object obj2) {
        int i7;
        int i8;
        r b6;
        r b7;
        r rVar;
        r rVar2 = this.f10859e;
        Class<?> cls = null;
        boolean z3 = false;
        while (rVar2 != null) {
            int i9 = rVar2.f10841a;
            if (i9 > i6) {
                i8 = -1;
            } else {
                if (i9 < i6) {
                    i7 = 1;
                } else {
                    Object obj3 = rVar2.f10842b;
                    if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                        return rVar2;
                    }
                    if (cls != null || (cls = ConcurrentHashMap.c(obj)) != null) {
                        int i10 = ConcurrentHashMap.f10811g;
                        int compareTo = (obj3 == null || obj3.getClass() != cls) ? 0 : ((Comparable) obj).compareTo(obj3);
                        if (compareTo != 0) {
                            i7 = compareTo;
                        }
                    }
                    if (!z3) {
                        r rVar3 = rVar2.f10863f;
                        if (rVar3 != null && (b7 = rVar3.b(i6, obj, cls)) != null) {
                            return b7;
                        }
                        r rVar4 = rVar2.f10864g;
                        if (rVar4 != null && (b6 = rVar4.b(i6, obj, cls)) != null) {
                            return b6;
                        }
                        z3 = true;
                    }
                    i8 = i(obj, obj3);
                }
                rVar = i7 > 0 ? rVar2.f10863f : rVar2.f10864g;
                if (rVar != null) {
                    r rVar5 = this.f10860f;
                    r rVar6 = new r(i6, obj, obj2, rVar5, rVar2);
                    this.f10860f = rVar6;
                    if (rVar5 != null) {
                        rVar5.f10865h = rVar6;
                    }
                    if (i7 <= 0) {
                        rVar2.f10863f = rVar6;
                    } else {
                        rVar2.f10864g = rVar6;
                    }
                    if (!rVar2.f10866i) {
                        rVar6.f10866i = true;
                        return null;
                    }
                    d();
                    try {
                        this.f10859e = c(this.f10859e, rVar6);
                        return null;
                    } finally {
                        this.lockState = 0;
                    }
                }
                rVar2 = rVar;
            }
            i7 = i8;
            if (i7 > 0) {
            }
            if (rVar != null) {
            }
        }
        r rVar7 = new r(i6, obj, obj2, null, null);
        this.f10859e = rVar7;
        this.f10860f = rVar7;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0091 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(r rVar) {
        r rVar2;
        r rVar3;
        r rVar4 = (r) rVar.f10844d;
        r rVar5 = rVar.f10865h;
        if (rVar5 == null) {
            this.f10860f = rVar4;
        } else {
            rVar5.f10844d = rVar4;
        }
        if (rVar4 != null) {
            rVar4.f10865h = rVar5;
        }
        if (this.f10860f == null) {
            this.f10859e = null;
            return true;
        }
        r rVar6 = this.f10859e;
        if (rVar6 == null || rVar6.f10864g == null || (rVar2 = rVar6.f10863f) == null || rVar2.f10863f == null) {
            return true;
        }
        d();
        try {
            r rVar7 = rVar.f10863f;
            r rVar8 = rVar.f10864g;
            if (rVar7 != null && rVar8 != null) {
                r rVar9 = rVar8;
                while (true) {
                    r rVar10 = rVar9.f10863f;
                    if (rVar10 == null) {
                        break;
                    }
                    rVar9 = rVar10;
                }
                boolean z3 = rVar9.f10866i;
                rVar9.f10866i = rVar.f10866i;
                rVar.f10866i = z3;
                r rVar11 = rVar9.f10864g;
                r rVar12 = rVar.f10862e;
                if (rVar9 == rVar8) {
                    rVar.f10862e = rVar9;
                    rVar9.f10864g = rVar;
                } else {
                    r rVar13 = rVar9.f10862e;
                    rVar.f10862e = rVar13;
                    if (rVar13 != null) {
                        if (rVar9 == rVar13.f10863f) {
                            rVar13.f10863f = rVar;
                        } else {
                            rVar13.f10864g = rVar;
                        }
                    }
                    rVar9.f10864g = rVar8;
                    rVar8.f10862e = rVar9;
                }
                rVar.f10863f = null;
                rVar.f10864g = rVar11;
                if (rVar11 != null) {
                    rVar11.f10862e = rVar;
                }
                rVar9.f10863f = rVar7;
                rVar7.f10862e = rVar9;
                rVar9.f10862e = rVar12;
                if (rVar12 == null) {
                    rVar6 = rVar9;
                } else if (rVar == rVar12.f10863f) {
                    rVar12.f10863f = rVar9;
                } else {
                    rVar12.f10864g = rVar9;
                }
                if (rVar11 != null) {
                    rVar7 = rVar11;
                    if (rVar7 != rVar) {
                    }
                    if (!rVar.f10866i) {
                    }
                    this.f10859e = rVar6;
                    if (rVar == rVar7) {
                        if (rVar != rVar3.f10863f) {
                        }
                        rVar.f10862e = null;
                    }
                    this.lockState = 0;
                    return false;
                }
                rVar7 = rVar;
                if (rVar7 != rVar) {
                }
                if (!rVar.f10866i) {
                }
                this.f10859e = rVar6;
                if (rVar == rVar7) {
                }
                this.lockState = 0;
                return false;
            }
            if (rVar7 == null) {
                if (rVar8 != null) {
                    rVar7 = rVar8;
                }
                rVar7 = rVar;
            }
            if (rVar7 != rVar) {
                r rVar14 = rVar.f10862e;
                rVar7.f10862e = rVar14;
                if (rVar14 == null) {
                    rVar6 = rVar7;
                } else if (rVar == rVar14.f10863f) {
                    rVar14.f10863f = rVar7;
                } else {
                    rVar14.f10864g = rVar7;
                }
                rVar.f10862e = null;
                rVar.f10864g = null;
                rVar.f10863f = null;
            }
            if (!rVar.f10866i) {
                rVar6 = b(rVar6, rVar7);
            }
            this.f10859e = rVar6;
            if (rVar == rVar7 && (rVar3 = rVar.f10862e) != null) {
                if (rVar != rVar3.f10863f) {
                    rVar3.f10863f = null;
                } else if (rVar == rVar3.f10864g) {
                    rVar3.f10864g = null;
                }
                rVar.f10862e = null;
            }
            this.lockState = 0;
            return false;
        } catch (Throwable th) {
            this.lockState = 0;
            throw th;
        }
    }

    public static r g(r rVar, r rVar2) {
        r rVar3;
        if (rVar2 != null && (rVar3 = rVar2.f10864g) != null) {
            r rVar4 = rVar3.f10863f;
            rVar2.f10864g = rVar4;
            if (rVar4 != null) {
                rVar4.f10862e = rVar2;
            }
            r rVar5 = rVar2.f10862e;
            rVar3.f10862e = rVar5;
            if (rVar5 == null) {
                rVar3.f10866i = false;
                rVar = rVar3;
            } else if (rVar5.f10863f == rVar2) {
                rVar5.f10863f = rVar3;
            } else {
                rVar5.f10864g = rVar3;
            }
            rVar3.f10863f = rVar2;
            rVar2.f10862e = rVar3;
        }
        return rVar;
    }

    public static r h(r rVar, r rVar2) {
        r rVar3;
        if (rVar2 != null && (rVar3 = rVar2.f10863f) != null) {
            r rVar4 = rVar3.f10864g;
            rVar2.f10863f = rVar4;
            if (rVar4 != null) {
                rVar4.f10862e = rVar2;
            }
            r rVar5 = rVar2.f10862e;
            rVar3.f10862e = rVar5;
            if (rVar5 == null) {
                rVar3.f10866i = false;
                rVar = rVar3;
            } else if (rVar5.f10864g == rVar2) {
                rVar5.f10864g = rVar3;
            } else {
                rVar5.f10863f = rVar3;
            }
            rVar3.f10864g = rVar2;
            rVar2.f10862e = rVar3;
        }
        return rVar;
    }

    public static r c(r rVar, r rVar2) {
        r rVar3;
        rVar2.f10866i = true;
        while (true) {
            r rVar4 = rVar2.f10862e;
            if (rVar4 == null) {
                rVar2.f10866i = false;
                return rVar2;
            }
            if (!rVar4.f10866i || (rVar3 = rVar4.f10862e) == null) {
                break;
            }
            r rVar5 = rVar3.f10863f;
            if (rVar4 == rVar5) {
                r rVar6 = rVar3.f10864g;
                if (rVar6 != null && rVar6.f10866i) {
                    rVar6.f10866i = false;
                    rVar4.f10866i = false;
                    rVar3.f10866i = true;
                    rVar2 = rVar3;
                } else {
                    if (rVar2 == rVar4.f10864g) {
                        rVar = g(rVar, rVar4);
                        r rVar7 = rVar4.f10862e;
                        rVar3 = rVar7 == null ? null : rVar7.f10862e;
                        rVar4 = rVar7;
                        rVar2 = rVar4;
                    }
                    if (rVar4 != null) {
                        rVar4.f10866i = false;
                        if (rVar3 != null) {
                            rVar3.f10866i = true;
                            rVar = h(rVar, rVar3);
                        }
                    }
                }
            } else if (rVar5 != null && rVar5.f10866i) {
                rVar5.f10866i = false;
                rVar4.f10866i = false;
                rVar3.f10866i = true;
                rVar2 = rVar3;
            } else {
                if (rVar2 == rVar4.f10863f) {
                    rVar = h(rVar, rVar4);
                    r rVar8 = rVar4.f10862e;
                    rVar3 = rVar8 == null ? null : rVar8.f10862e;
                    rVar4 = rVar8;
                    rVar2 = rVar4;
                }
                if (rVar4 != null) {
                    rVar4.f10866i = false;
                    if (rVar3 != null) {
                        rVar3.f10866i = true;
                        rVar = g(rVar, rVar3);
                    }
                }
            }
        }
        return rVar;
    }

    public static r b(r rVar, r rVar2) {
        while (rVar2 != null && rVar2 != rVar) {
            r rVar3 = rVar2.f10862e;
            if (rVar3 == null) {
                rVar2.f10866i = false;
                return rVar2;
            }
            if (rVar2.f10866i) {
                rVar2.f10866i = false;
                return rVar;
            }
            r rVar4 = rVar3.f10863f;
            if (rVar4 == rVar2) {
                r rVar5 = rVar3.f10864g;
                if (rVar5 != null && rVar5.f10866i) {
                    rVar5.f10866i = false;
                    rVar3.f10866i = true;
                    rVar = g(rVar, rVar3);
                    rVar3 = rVar2.f10862e;
                    rVar5 = rVar3 == null ? null : rVar3.f10864g;
                }
                if (rVar5 != null) {
                    r rVar6 = rVar5.f10863f;
                    r rVar7 = rVar5.f10864g;
                    if ((rVar7 == null || !rVar7.f10866i) && (rVar6 == null || !rVar6.f10866i)) {
                        rVar5.f10866i = true;
                    } else {
                        if (rVar7 == null || !rVar7.f10866i) {
                            if (rVar6 != null) {
                                rVar6.f10866i = false;
                            }
                            rVar5.f10866i = true;
                            rVar = h(rVar, rVar5);
                            rVar3 = rVar2.f10862e;
                            rVar5 = rVar3 != null ? rVar3.f10864g : null;
                        }
                        if (rVar5 != null) {
                            rVar5.f10866i = rVar3 == null ? false : rVar3.f10866i;
                            r rVar8 = rVar5.f10864g;
                            if (rVar8 != null) {
                                rVar8.f10866i = false;
                            }
                        }
                        if (rVar3 != null) {
                            rVar3.f10866i = false;
                            rVar = g(rVar, rVar3);
                        }
                        rVar2 = rVar;
                    }
                }
                rVar2 = rVar3;
            } else {
                if (rVar4 != null && rVar4.f10866i) {
                    rVar4.f10866i = false;
                    rVar3.f10866i = true;
                    rVar = h(rVar, rVar3);
                    rVar3 = rVar2.f10862e;
                    rVar4 = rVar3 == null ? null : rVar3.f10863f;
                }
                if (rVar4 != null) {
                    r rVar9 = rVar4.f10863f;
                    r rVar10 = rVar4.f10864g;
                    if ((rVar9 == null || !rVar9.f10866i) && (rVar10 == null || !rVar10.f10866i)) {
                        rVar4.f10866i = true;
                    } else {
                        if (rVar9 == null || !rVar9.f10866i) {
                            if (rVar10 != null) {
                                rVar10.f10866i = false;
                            }
                            rVar4.f10866i = true;
                            rVar = g(rVar, rVar4);
                            rVar3 = rVar2.f10862e;
                            rVar4 = rVar3 != null ? rVar3.f10863f : null;
                        }
                        if (rVar4 != null) {
                            rVar4.f10866i = rVar3 == null ? false : rVar3.f10866i;
                            r rVar11 = rVar4.f10863f;
                            if (rVar11 != null) {
                                rVar11.f10866i = false;
                            }
                        }
                        if (rVar3 != null) {
                            rVar3.f10866i = false;
                            rVar = h(rVar, rVar3);
                        }
                        rVar2 = rVar;
                    }
                }
                rVar2 = rVar3;
            }
        }
        return rVar;
    }
}
