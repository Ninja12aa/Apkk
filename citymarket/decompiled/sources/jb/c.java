package jb;

import aa.k;
import java.io.Closeable;
import java.util.zip.Inflater;
import kb.d0;
import kb.o;

/* loaded from: classes3.dex */
public final class c implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    private final kb.f f29780a;

    /* renamed from: b, reason: collision with root package name */
    private final Inflater f29781b;

    /* renamed from: c, reason: collision with root package name */
    private final o f29782c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f29783d;

    public c(boolean z10) {
        this.f29783d = z10;
        kb.f fVar = new kb.f();
        this.f29780a = fVar;
        Inflater inflater = new Inflater(true);
        this.f29781b = inflater;
        this.f29782c = new o((d0) fVar, inflater);
    }

    public final void a(kb.f fVar) {
        k.f(fVar, "buffer");
        if (!(this.f29780a.N() == 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.f29783d) {
            this.f29781b.reset();
        }
        this.f29780a.S0(fVar);
        this.f29780a.writeInt(65535);
        long bytesRead = this.f29781b.getBytesRead() + this.f29780a.N();
        do {
            this.f29782c.a(fVar, Long.MAX_VALUE);
        } while (this.f29781b.getBytesRead() < bytesRead);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f29782c.close();
    }
}
