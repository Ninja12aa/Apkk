package O0;

import java.io.Closeable;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import x4.i0;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class z implements Closeable {

    /* renamed from: t, reason: collision with root package name */
    public static final Charset f4966t = StandardCharsets.UTF_8;

    /* renamed from: a, reason: collision with root package name */
    public final A0.l f4967a;

    /* renamed from: b, reason: collision with root package name */
    public final W0.n f4968b = new W0.n("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* renamed from: c, reason: collision with root package name */
    public final Map f4969c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d, reason: collision with root package name */
    public y f4970d;

    /* renamed from: e, reason: collision with root package name */
    public Socket f4971e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f4972f;

    public z(A0.l lVar) {
        this.f4967a = lVar;
    }

    public final void a(Socket socket) {
        this.f4971e = socket;
        this.f4970d = new y(this, socket.getOutputStream());
        this.f4968b.f(new x(this, socket.getInputStream()), new F0.i(this, 2), 0);
    }

    public final void b(i0 i0Var) {
        AbstractC1506a.j(this.f4970d);
        y yVar = this.f4970d;
        yVar.getClass();
        yVar.f4964c.post(new A6.l(yVar, new p5.e(A.f4774h, 2).b(i0Var).getBytes(f4966t), i0Var, 20));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4972f) {
            return;
        }
        try {
            y yVar = this.f4970d;
            if (yVar != null) {
                yVar.close();
            }
            this.f4968b.e(null);
            Socket socket = this.f4971e;
            if (socket != null) {
                socket.close();
            }
            this.f4972f = true;
        } catch (Throwable th) {
            this.f4972f = true;
            throw th;
        }
    }
}
