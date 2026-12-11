package x5;

import G4.j;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12621a;

    /* renamed from: b, reason: collision with root package name */
    public int f12622b;

    /* renamed from: c, reason: collision with root package name */
    public int f12623c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f12624d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12625e;

    /* renamed from: f, reason: collision with root package name */
    public c f12626f;

    /* renamed from: g, reason: collision with root package name */
    public c f12627g;

    public c() {
        this.f12621a = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
        this.f12625e = true;
        this.f12624d = false;
    }

    public final c a() {
        c cVar = this.f12626f;
        if (cVar == this) {
            cVar = null;
        }
        c cVar2 = this.f12627g;
        l.c(cVar2);
        cVar2.f12626f = this.f12626f;
        c cVar3 = this.f12626f;
        l.c(cVar3);
        cVar3.f12627g = this.f12627g;
        this.f12626f = null;
        this.f12627g = null;
        return cVar;
    }

    public final void b(c segment) {
        l.f(segment, "segment");
        segment.f12627g = this;
        segment.f12626f = this.f12626f;
        c cVar = this.f12626f;
        l.c(cVar);
        cVar.f12627g = segment;
        this.f12626f = segment;
    }

    public final c c() {
        this.f12624d = true;
        return new c(this.f12621a, this.f12622b, this.f12623c, true);
    }

    public final void d(c sink, int i5) {
        l.f(sink, "sink");
        if (!sink.f12625e) {
            throw new IllegalStateException("only owner can write");
        }
        int i6 = sink.f12623c;
        int i7 = i6 + i5;
        byte[] bArr = sink.f12621a;
        if (i7 > 8192) {
            if (sink.f12624d) {
                throw new IllegalArgumentException();
            }
            int i8 = sink.f12622b;
            if (i7 - i8 > 8192) {
                throw new IllegalArgumentException();
            }
            j.d(0, i8, i6, bArr, bArr);
            sink.f12623c -= sink.f12622b;
            sink.f12622b = 0;
        }
        int i9 = sink.f12623c;
        int i10 = this.f12622b;
        j.d(i9, i10, i10 + i5, this.f12621a, bArr);
        sink.f12623c += i5;
        this.f12622b += i5;
    }

    public c(byte[] bArr, int i5, int i6, boolean z2) {
        this.f12621a = bArr;
        this.f12622b = i5;
        this.f12623c = i6;
        this.f12624d = z2;
        this.f12625e = false;
    }
}
