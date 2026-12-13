package E0;

import android.media.AudioTrack;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final n f1944a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1945b;

    /* renamed from: c, reason: collision with root package name */
    public final x f1946c;

    /* renamed from: d, reason: collision with root package name */
    public int f1947d;

    /* renamed from: e, reason: collision with root package name */
    public long f1948e;

    /* renamed from: f, reason: collision with root package name */
    public long f1949f;

    /* renamed from: g, reason: collision with root package name */
    public long f1950g;

    /* renamed from: h, reason: collision with root package name */
    public long f1951h;

    /* renamed from: i, reason: collision with root package name */
    public long f1952i;

    public o(AudioTrack audioTrack, x xVar) {
        this.f1944a = new n(audioTrack);
        this.f1945b = audioTrack.getSampleRate();
        this.f1946c = xVar;
        a(0);
    }

    public final void a(int i9) {
        this.f1947d = i9;
        if (i9 == 0) {
            this.f1950g = 0L;
            this.f1951h = -1L;
            this.f1952i = -9223372036854775807L;
            this.f1948e = System.nanoTime() / 1000;
            this.f1949f = 10000L;
            return;
        }
        if (i9 == 1) {
            this.f1949f = 10000L;
            return;
        }
        if (i9 == 2 || i9 == 3) {
            this.f1949f = 10000000L;
        } else {
            if (i9 != 4) {
                throw new IllegalStateException();
            }
            this.f1949f = 500000L;
        }
    }
}
