package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final c0.b f3428a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f3429b;

    /* renamed from: c, reason: collision with root package name */
    private final a f3430c = new a(1024);

    /* renamed from: d, reason: collision with root package name */
    private final Typeface f3431d;

    static class a {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f3432a;

        /* renamed from: b, reason: collision with root package name */
        private h f3433b;

        private a() {
            this(1);
        }

        a a(int i10) {
            SparseArray sparseArray = this.f3432a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i10);
        }

        final h b() {
            return this.f3433b;
        }

        void c(h hVar, int i10, int i11) {
            a a10 = a(hVar.b(i10));
            if (a10 == null) {
                a10 = new a();
                this.f3432a.put(hVar.b(i10), a10);
            }
            if (i11 > i10) {
                a10.c(hVar, i10 + 1, i11);
            } else {
                a10.f3433b = hVar;
            }
        }

        a(int i10) {
            this.f3432a = new SparseArray(i10);
        }
    }

    private n(Typeface typeface, c0.b bVar) {
        this.f3431d = typeface;
        this.f3428a = bVar;
        this.f3429b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(c0.b bVar) {
        int k10 = bVar.k();
        for (int i10 = 0; i10 < k10; i10++) {
            h hVar = new h(this, i10);
            Character.toChars(hVar.f(), this.f3429b, i10 * 2);
            h(hVar);
        }
    }

    public static n b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            androidx.core.os.s.a("EmojiCompat.MetadataRepo.create");
            return new n(typeface, m.b(byteBuffer));
        } finally {
            androidx.core.os.s.b();
        }
    }

    public char[] c() {
        return this.f3429b;
    }

    public c0.b d() {
        return this.f3428a;
    }

    int e() {
        return this.f3428a.l();
    }

    a f() {
        return this.f3430c;
    }

    Typeface g() {
        return this.f3431d;
    }

    void h(h hVar) {
        androidx.core.util.h.h(hVar, "emoji metadata cannot be null");
        androidx.core.util.h.b(hVar.c() > 0, "invalid metadata codepoint length");
        this.f3430c.c(hVar, 0, hVar.c() - 1);
    }
}
