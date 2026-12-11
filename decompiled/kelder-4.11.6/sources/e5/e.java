package e5;

import c5.InterfaceC0752f;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final k f8765a = new k(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f8766b = h5.b.l(32, "kotlinx.coroutines.bufferedChannel.segmentSize", 12);

    /* renamed from: c, reason: collision with root package name */
    public static final int f8767c = h5.b.l(10000, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 12);

    /* renamed from: d, reason: collision with root package name */
    public static final H0.o f8768d = new H0.o("BUFFERED", 1);

    /* renamed from: e, reason: collision with root package name */
    public static final H0.o f8769e = new H0.o("SHOULD_BUFFER", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final H0.o f8770f = new H0.o("S_RESUMING_BY_RCV", 1);

    /* renamed from: g, reason: collision with root package name */
    public static final H0.o f8771g = new H0.o("RESUMING_BY_EB", 1);

    /* renamed from: h, reason: collision with root package name */
    public static final H0.o f8772h = new H0.o("POISONED", 1);

    /* renamed from: i, reason: collision with root package name */
    public static final H0.o f8773i = new H0.o("DONE_RCV", 1);
    public static final H0.o j = new H0.o("INTERRUPTED_SEND", 1);

    /* renamed from: k, reason: collision with root package name */
    public static final H0.o f8774k = new H0.o("INTERRUPTED_RCV", 1);

    /* renamed from: l, reason: collision with root package name */
    public static final H0.o f8775l = new H0.o("CHANNEL_CLOSED", 1);

    /* renamed from: m, reason: collision with root package name */
    public static final H0.o f8776m = new H0.o("SUSPEND", 1);

    /* renamed from: n, reason: collision with root package name */
    public static final H0.o f8777n = new H0.o("SUSPEND_NO_WAITER", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final H0.o f8778o = new H0.o("FAILED", 1);

    /* renamed from: p, reason: collision with root package name */
    public static final H0.o f8779p = new H0.o("NO_RECEIVE_RESULT", 1);

    /* renamed from: q, reason: collision with root package name */
    public static final H0.o f8780q = new H0.o("CLOSE_HANDLER_CLOSED", 1);

    /* renamed from: r, reason: collision with root package name */
    public static final H0.o f8781r = new H0.o("CLOSE_HANDLER_INVOKED", 1);

    /* renamed from: s, reason: collision with root package name */
    public static final H0.o f8782s = new H0.o("NO_CLOSE_CAUSE", 1);

    public static final boolean a(InterfaceC0752f interfaceC0752f, Object obj, R4.q qVar) {
        H0.o b2 = interfaceC0752f.b(obj, qVar);
        if (b2 == null) {
            return false;
        }
        interfaceC0752f.h(b2);
        return true;
    }
}
