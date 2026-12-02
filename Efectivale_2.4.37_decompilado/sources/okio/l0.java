package okio;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
