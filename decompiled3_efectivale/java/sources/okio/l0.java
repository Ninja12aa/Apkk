package okio;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract /* synthetic */ class l0 {
    public static final Sink a() {
        return new d();
    }

    public static final BufferedSink b(Sink sink) {
        s5.h.f(sink, "<this>");
        return new r0(sink);
    }

    public static final BufferedSource c(Source source) {
        s5.h.f(source, "<this>");
        return new s0(source);
    }
}
