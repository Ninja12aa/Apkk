package k4;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import l4.m;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k {
    public static j4.f a(q4.a aVar) {
        boolean z6;
        try {
            try {
                aVar.B0();
                z6 = false;
            } catch (EOFException e6) {
                e = e6;
                z6 = true;
            }
            try {
                return (j4.f) m.U.b(aVar);
            } catch (EOFException e7) {
                e = e7;
                if (z6) {
                    return j4.h.f13050b;
                }
                throw new j4.l(e);
            }
        } catch (q4.d e8) {
            throw new j4.l(e8);
        } catch (IOException e9) {
            throw new j4.g(e9);
        } catch (NumberFormatException e10) {
            throw new j4.l(e10);
        }
    }

    public static void b(j4.f fVar, q4.c cVar) {
        m.U.d(cVar, fVar);
    }

    public static Writer c(Appendable appendable) {
        if (appendable instanceof Writer) {
            return (Writer) appendable;
        }
        return new a(appendable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a extends Writer {

        /* renamed from: b, reason: collision with root package name */
        private final Appendable f13293b;

        /* renamed from: e, reason: collision with root package name */
        private final C0145a f13294e = new C0145a();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: k4.k$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static class C0145a implements CharSequence {

            /* renamed from: b, reason: collision with root package name */
            char[] f13295b;

            C0145a() {
            }

            @Override // java.lang.CharSequence
            public char charAt(int i6) {
                return this.f13295b[i6];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f13295b.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i6, int i7) {
                return new String(this.f13295b, i6, i7 - i6);
            }
        }

        a(Appendable appendable) {
            this.f13293b = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) {
            C0145a c0145a = this.f13294e;
            c0145a.f13295b = cArr;
            this.f13293b.append(c0145a, i6, i7 + i6);
        }

        @Override // java.io.Writer
        public void write(int i6) {
            this.f13293b.append((char) i6);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
