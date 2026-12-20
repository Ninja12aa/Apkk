package ld;

import java.io.IOException;
import ld.j;

/* loaded from: classes3.dex */
public final class y extends p implements xd.c {

    /* renamed from: c, reason: collision with root package name */
    private final x f30703c;

    /* renamed from: d, reason: collision with root package name */
    private final byte[] f30704d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[] f30705e;

    /* renamed from: f, reason: collision with root package name */
    private final byte[] f30706f;

    /* renamed from: g, reason: collision with root package name */
    private final byte[] f30707g;

    /* renamed from: h, reason: collision with root package name */
    private volatile ld.a f30708h;

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final x f30709a;

        /* renamed from: b, reason: collision with root package name */
        private int f30710b = 0;

        /* renamed from: c, reason: collision with root package name */
        private int f30711c = -1;

        /* renamed from: d, reason: collision with root package name */
        private byte[] f30712d = null;

        /* renamed from: e, reason: collision with root package name */
        private byte[] f30713e = null;

        /* renamed from: f, reason: collision with root package name */
        private byte[] f30714f = null;

        /* renamed from: g, reason: collision with root package name */
        private byte[] f30715g = null;

        /* renamed from: h, reason: collision with root package name */
        private ld.a f30716h = null;

        /* renamed from: i, reason: collision with root package name */
        private byte[] f30717i = null;

        public b(x xVar) {
            this.f30709a = xVar;
        }

        public y j() {
            return new y(this);
        }

        public b k(ld.a aVar) {
            this.f30716h = aVar;
            return this;
        }

        public b l(int i10) {
            this.f30710b = i10;
            return this;
        }

        public b m(int i10) {
            this.f30711c = i10;
            return this;
        }

        public b n(byte[] bArr) {
            this.f30714f = a0.c(bArr);
            return this;
        }

        public b o(byte[] bArr) {
            this.f30715g = a0.c(bArr);
            return this;
        }

        public b p(byte[] bArr) {
            this.f30713e = a0.c(bArr);
            return this;
        }

        public b q(byte[] bArr) {
            this.f30712d = a0.c(bArr);
            return this;
        }
    }

    private y(b bVar) {
        super(true, bVar.f30709a.f());
        x xVar = bVar.f30709a;
        this.f30703c = xVar;
        if (xVar == null) {
            throw new NullPointerException("params == null");
        }
        int h10 = xVar.h();
        byte[] bArr = bVar.f30717i;
        if (bArr != null) {
            int b10 = xVar.b();
            int a10 = xd.e.a(bArr, 0);
            if (!a0.l(b10, a10)) {
                throw new IllegalArgumentException("index out of bounds");
            }
            this.f30704d = a0.g(bArr, 4, h10);
            int i10 = 4 + h10;
            this.f30705e = a0.g(bArr, i10, h10);
            int i11 = i10 + h10;
            this.f30706f = a0.g(bArr, i11, h10);
            int i12 = i11 + h10;
            this.f30707g = a0.g(bArr, i12, h10);
            int i13 = i12 + h10;
            try {
                ld.a aVar = (ld.a) a0.f(a0.g(bArr, i13, bArr.length - i13), ld.a.class);
                if (aVar.b() != a10) {
                    throw new IllegalStateException("serialized BDS has wrong index");
                }
                this.f30708h = aVar.h(bVar.f30709a.g());
                return;
            } catch (IOException e10) {
                throw new IllegalArgumentException(e10.getMessage(), e10);
            } catch (ClassNotFoundException e11) {
                throw new IllegalArgumentException(e11.getMessage(), e11);
            }
        }
        byte[] bArr2 = bVar.f30712d;
        if (bArr2 == null) {
            this.f30704d = new byte[h10];
        } else {
            if (bArr2.length != h10) {
                throw new IllegalArgumentException("size of secretKeySeed needs to be equal size of digest");
            }
            this.f30704d = bArr2;
        }
        byte[] bArr3 = bVar.f30713e;
        if (bArr3 == null) {
            this.f30705e = new byte[h10];
        } else {
            if (bArr3.length != h10) {
                throw new IllegalArgumentException("size of secretKeyPRF needs to be equal size of digest");
            }
            this.f30705e = bArr3;
        }
        byte[] bArr4 = bVar.f30714f;
        if (bArr4 == null) {
            this.f30706f = new byte[h10];
        } else {
            if (bArr4.length != h10) {
                throw new IllegalArgumentException("size of publicSeed needs to be equal size of digest");
            }
            this.f30706f = bArr4;
        }
        byte[] bArr5 = bVar.f30715g;
        if (bArr5 == null) {
            this.f30707g = new byte[h10];
        } else {
            if (bArr5.length != h10) {
                throw new IllegalArgumentException("size of root needs to be equal size of digest");
            }
            this.f30707g = bArr5;
        }
        ld.a aVar2 = bVar.f30716h;
        this.f30708h = aVar2 == null ? (bVar.f30710b >= (1 << xVar.b()) + (-2) || bArr4 == null || bArr2 == null) ? new ld.a(xVar, (1 << xVar.b()) - 1, bVar.f30710b) : new ld.a(xVar, bArr4, bArr2, (j) new j.b().l(), bVar.f30710b) : aVar2;
        if (bVar.f30711c >= 0 && bVar.f30711c != this.f30708h.c()) {
            throw new IllegalArgumentException("maxIndex set but not reflected in state");
        }
    }

    public x b() {
        return this.f30703c;
    }

    public byte[] c() {
        byte[] f10;
        synchronized (this) {
            try {
                int h10 = this.f30703c.h();
                byte[] bArr = new byte[h10 + 4 + h10 + h10 + h10];
                xd.e.c(this.f30708h.b(), bArr, 0);
                a0.e(bArr, this.f30704d, 4);
                int i10 = 4 + h10;
                a0.e(bArr, this.f30705e, i10);
                int i11 = i10 + h10;
                a0.e(bArr, this.f30706f, i11);
                a0.e(bArr, this.f30707g, i11 + h10);
                try {
                    f10 = xd.a.f(bArr, a0.p(this.f30708h));
                } catch (IOException e10) {
                    throw new RuntimeException("error serializing bds state: " + e10.getMessage());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f10;
    }

    @Override // xd.c
    public byte[] getEncoded() {
        byte[] c10;
        synchronized (this) {
            c10 = c();
        }
        return c10;
    }
}
