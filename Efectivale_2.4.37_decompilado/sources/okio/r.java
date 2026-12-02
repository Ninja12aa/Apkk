package okio;

import java.security.MessageDigest;
import javax.crypto.Mac;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class r extends m implements Sink {

    /* renamed from: f, reason: collision with root package name */
    public static final a f14229f = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final MessageDigest f14230b;

    /* renamed from: e, reason: collision with root package name */
    private final Mac f14231e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {
        public /* synthetic */ a(s5.f fVar) {
            this();
        }

        public final r a(Sink sink) {
            s5.h.f(sink, "sink");
            return new r(sink, "SHA-256");
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Sink sink, MessageDigest messageDigest) {
        super(sink);
        s5.h.f(sink, "sink");
        s5.h.f(messageDigest, "digest");
        this.f14230b = messageDigest;
        this.f14231e = null;
    }

    public final f b() {
        byte[] doFinal;
        MessageDigest messageDigest = this.f14230b;
        if (messageDigest != null) {
            doFinal = messageDigest.digest();
        } else {
            Mac mac = this.f14231e;
            s5.h.c(mac);
            doFinal = mac.doFinal();
        }
        s5.h.c(doFinal);
        return new f(doFinal);
    }

    @Override // okio.m, okio.Sink
    public void write(e eVar, long j6) {
        s5.h.f(eVar, "source");
        b.b(eVar.size(), 0L, j6);
        t0 t0Var = eVar.f14166b;
        s5.h.c(t0Var);
        long j7 = 0;
        while (j7 < j6) {
            int min = (int) Math.min(j6 - j7, t0Var.f14248c - t0Var.f14247b);
            MessageDigest messageDigest = this.f14230b;
            if (messageDigest != null) {
                messageDigest.update(t0Var.f14246a, t0Var.f14247b, min);
            } else {
                Mac mac = this.f14231e;
                s5.h.c(mac);
                mac.update(t0Var.f14246a, t0Var.f14247b, min);
            }
            j7 += min;
            t0Var = t0Var.f14251f;
            s5.h.c(t0Var);
        }
        super.write(eVar, j6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public r(Sink sink, String str) {
        this(sink, r3);
        s5.h.f(sink, "sink");
        s5.h.f(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        s5.h.e(messageDigest, "getInstance(...)");
    }
}
