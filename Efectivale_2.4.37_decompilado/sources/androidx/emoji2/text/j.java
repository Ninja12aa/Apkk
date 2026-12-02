package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.emoji2.text.flatbuffer.b f3285a;

    /* renamed from: b, reason: collision with root package name */
    private final char[] f3286b;

    /* renamed from: c, reason: collision with root package name */
    private final a f3287c = new a(1024);

    /* renamed from: d, reason: collision with root package name */
    private final Typeface f3288d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final SparseArray f3289a;

        /* renamed from: b, reason: collision with root package name */
        private EmojiMetadata f3290b;

        private a() {
            this(1);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a a(int i6) {
            SparseArray sparseArray = this.f3289a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i6);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final EmojiMetadata b() {
            return this.f3290b;
        }

        void c(EmojiMetadata emojiMetadata, int i6, int i7) {
            a a7 = a(emojiMetadata.b(i6));
            if (a7 == null) {
                a7 = new a();
                this.f3289a.put(emojiMetadata.b(i6), a7);
            }
            if (i7 > i6) {
                a7.c(emojiMetadata, i6 + 1, i7);
            } else {
                a7.f3290b = emojiMetadata;
            }
        }

        a(int i6) {
            this.f3289a = new SparseArray(i6);
        }
    }

    private j(Typeface typeface, androidx.emoji2.text.flatbuffer.b bVar) {
        this.f3288d = typeface;
        this.f3285a = bVar;
        this.f3286b = new char[bVar.k() * 2];
        a(bVar);
    }

    private void a(androidx.emoji2.text.flatbuffer.b bVar) {
        int k6 = bVar.k();
        for (int i6 = 0; i6 < k6; i6++) {
            EmojiMetadata emojiMetadata = new EmojiMetadata(this, i6);
            Character.toChars(emojiMetadata.f(), this.f3286b, i6 * 2);
            h(emojiMetadata);
        }
    }

    public static j b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            androidx.core.os.k.a("EmojiCompat.MetadataRepo.create");
            return new j(typeface, MetadataListReader.b(byteBuffer));
        } finally {
            androidx.core.os.k.b();
        }
    }

    public char[] c() {
        return this.f3286b;
    }

    public androidx.emoji2.text.flatbuffer.b d() {
        return this.f3285a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f3285a.l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a f() {
        return this.f3287c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Typeface g() {
        return this.f3288d;
    }

    void h(EmojiMetadata emojiMetadata) {
        boolean z6;
        androidx.core.util.f.g(emojiMetadata, "emoji metadata cannot be null");
        if (emojiMetadata.c() > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        androidx.core.util.f.a(z6, "invalid metadata codepoint length");
        this.f3287c.c(emojiMetadata, 0, emojiMetadata.c() - 1);
    }
}
