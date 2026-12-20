package p348ve;

import org.jetbrains.annotations.NotNull;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p203md.n;
import p316te.InterfaceC3285j;
import p395ye.C;
import p395ye.C3393f;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m<Object> f36741a = new m<>(-1, null, null, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f36742b = C3393f.c("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f36743c = C3393f.c("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C f36744d = new C("BUFFERED");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final C f36745e = new C("SHOULD_BUFFER");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static final C f36746f = new C("S_RESUMING_BY_RCV");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final C f36747g = new C("RESUMING_BY_EB");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final C f36748h = new C("POISONED");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final C f36749i = new C("DONE_RCV");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public static final C f36750j = new C("INTERRUPTED_SEND");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public static final C f36751k = new C("INTERRUPTED_RCV");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final C f36752l = new C("CHANNEL_CLOSED");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public static final C f36753m = new C("SUSPEND");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public static final C f36754n = new C("SUSPEND_NO_WAITER");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final C f36755o = new C("FAILED");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public static final C f36756p = new C("NO_RECEIVE_RESULT");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final C f36757q = new C("CLOSE_HANDLER_CLOSED");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public static final C f36758r = new C("CLOSE_HANDLER_INVOKED");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public static final C f36759s = new C("NO_CLOSE_CAUSE");

    public static final <T> boolean a(InterfaceC3285j<? super T> interfaceC3285j, T t10, n<? super Throwable, ? super T, ? super CoroutineContext, Unit> nVar) {
        C cQ = interfaceC3285j.q(nVar, t10);
        if (cQ == null) {
            return false;
        }
        interfaceC3285j.v(cQ);
        return true;
    }
}
