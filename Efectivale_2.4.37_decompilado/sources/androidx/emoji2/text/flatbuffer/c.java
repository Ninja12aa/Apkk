package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f3262a;

    /* renamed from: b, reason: collision with root package name */
    protected ByteBuffer f3263b;

    /* renamed from: c, reason: collision with root package name */
    private int f3264c;

    /* renamed from: d, reason: collision with root package name */
    private int f3265d;

    /* renamed from: e, reason: collision with root package name */
    d f3266e = d.a();

    /* JADX INFO: Access modifiers changed from: protected */
    public int a(int i6) {
        return i6 + this.f3263b.getInt(i6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int b(int i6) {
        if (i6 < this.f3265d) {
            return this.f3263b.getShort(this.f3264c + i6);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(int i6, ByteBuffer byteBuffer) {
        this.f3263b = byteBuffer;
        if (byteBuffer != null) {
            this.f3262a = i6;
            int i7 = i6 - byteBuffer.getInt(i6);
            this.f3264c = i7;
            this.f3265d = this.f3263b.getShort(i7);
            return;
        }
        this.f3262a = 0;
        this.f3264c = 0;
        this.f3265d = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int d(int i6) {
        int i7 = i6 + this.f3262a;
        return i7 + this.f3263b.getInt(i7) + 4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(int i6) {
        int i7 = i6 + this.f3262a;
        return this.f3263b.getInt(i7 + this.f3263b.getInt(i7));
    }
}
