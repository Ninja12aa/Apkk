package E0;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.math.RoundingMode;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1523r;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: A, reason: collision with root package name */
    public boolean f1953A;

    /* renamed from: B, reason: collision with root package name */
    public long f1954B;

    /* renamed from: C, reason: collision with root package name */
    public long f1955C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f1956D;

    /* renamed from: E, reason: collision with root package name */
    public long f1957E;

    /* renamed from: F, reason: collision with root package name */
    public C1523r f1958F;

    /* renamed from: a, reason: collision with root package name */
    public final x f1959a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f1960b;

    /* renamed from: c, reason: collision with root package name */
    public AudioTrack f1961c;

    /* renamed from: d, reason: collision with root package name */
    public int f1962d;

    /* renamed from: e, reason: collision with root package name */
    public o f1963e;

    /* renamed from: f, reason: collision with root package name */
    public int f1964f;

    /* renamed from: g, reason: collision with root package name */
    public long f1965g;

    /* renamed from: h, reason: collision with root package name */
    public float f1966h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f1967i;

    /* renamed from: j, reason: collision with root package name */
    public long f1968j;

    /* renamed from: k, reason: collision with root package name */
    public int f1969k;
    public long l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public Method f1970n;

    /* renamed from: o, reason: collision with root package name */
    public long f1971o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f1972p;

    /* renamed from: q, reason: collision with root package name */
    public long f1973q;

    /* renamed from: r, reason: collision with root package name */
    public long f1974r;

    /* renamed from: s, reason: collision with root package name */
    public long f1975s;

    /* renamed from: t, reason: collision with root package name */
    public long f1976t;

    /* renamed from: u, reason: collision with root package name */
    public int f1977u;

    /* renamed from: v, reason: collision with root package name */
    public int f1978v;

    /* renamed from: w, reason: collision with root package name */
    public long f1979w;

    /* renamed from: x, reason: collision with root package name */
    public long f1980x;

    /* renamed from: y, reason: collision with root package name */
    public long f1981y;

    /* renamed from: z, reason: collision with root package name */
    public long f1982z;

    public p(x xVar) {
        this.f1959a = xVar;
        try {
            this.f1970n = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.f1960b = new long[10];
        this.f1955C = -9223372036854775807L;
        this.f1954B = -9223372036854775807L;
        this.f1958F = C1523r.f17723a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long a() {
        AudioTrack audioTrack;
        x xVar;
        long j9;
        long j10;
        boolean z8;
        boolean z9;
        long c3;
        int playState;
        h hVar;
        Handler handler;
        int i9;
        long j11;
        String str;
        float f9;
        AudioTimestamp audioTimestamp;
        float f10;
        boolean z10;
        Method method;
        int i10 = 1;
        AudioTrack audioTrack2 = this.f1961c;
        audioTrack2.getClass();
        int playState2 = audioTrack2.getPlayState();
        x xVar2 = this.f1959a;
        if (playState2 == 3) {
            this.f1958F.getClass();
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.m >= 30000) {
                long S8 = AbstractC1527v.S(this.f1964f, b());
                if (S8 != 0) {
                    int i11 = this.f1977u;
                    j9 = 1000;
                    long B8 = AbstractC1527v.B(S8, this.f1966h) - nanoTime;
                    long[] jArr = this.f1960b;
                    jArr[i11] = B8;
                    this.f1977u = (this.f1977u + 1) % 10;
                    int i12 = this.f1978v;
                    if (i12 < 10) {
                        this.f1978v = i12 + 1;
                    }
                    this.m = nanoTime;
                    this.l = 0L;
                    int i13 = 0;
                    while (true) {
                        int i14 = this.f1978v;
                        if (i13 >= i14) {
                            break;
                        }
                        this.l = (jArr[i13] / i14) + this.l;
                        i13++;
                        audioTrack2 = audioTrack2;
                        i10 = i10;
                    }
                }
            } else {
                j9 = 1000;
            }
            int i15 = i10;
            AudioTrack audioTrack3 = audioTrack2;
            if (!this.f1972p || (method = this.f1970n) == null) {
                j11 = 5000000;
            } else {
                j11 = 5000000;
                if (nanoTime - this.f1973q >= 500000) {
                    try {
                        AudioTrack audioTrack4 = this.f1961c;
                        audioTrack4.getClass();
                        Integer num = (Integer) method.invoke(audioTrack4, new Object[0]);
                        String str2 = AbstractC1527v.f17731a;
                        long intValue = (num.intValue() * j9) - this.f1965g;
                        this.f1971o = intValue;
                        long max = Math.max(intValue, 0L);
                        this.f1971o = max;
                        if (max > 5000000) {
                            AbstractC1506a.A("DefaultAudioSink", "Ignoring impossibly large audio latency: " + max);
                            this.f1971o = 0L;
                        }
                    } catch (Exception unused) {
                        this.f1970n = null;
                    }
                    this.f1973q = nanoTime;
                }
            }
            o oVar = this.f1963e;
            oVar.getClass();
            float f11 = this.f1966h;
            long c9 = c(nanoTime);
            j10 = 0;
            if (nanoTime - oVar.f1950g >= oVar.f1949f) {
                oVar.f1950g = nanoTime;
                n nVar = oVar.f1944a;
                AudioTrack audioTrack5 = nVar.f1937a;
                AudioTimestamp audioTimestamp2 = nVar.f1938b;
                boolean timestamp = audioTrack5.getTimestamp(audioTimestamp2);
                if (timestamp) {
                    long j12 = audioTimestamp2.framePosition;
                    f9 = f11;
                    long j13 = nVar.f1940d;
                    if (j13 > j12) {
                        str = "DefaultAudioSink";
                        if (nVar.f1942f) {
                            nVar.f1943g += j13;
                            nVar.f1942f = false;
                        } else {
                            nVar.f1939c++;
                        }
                    } else {
                        str = "DefaultAudioSink";
                    }
                    nVar.f1940d = j12;
                    nVar.f1941e = j12 + nVar.f1943g + (nVar.f1939c << 32);
                } else {
                    str = "DefaultAudioSink";
                    f9 = f11;
                }
                int i16 = oVar.f1945b;
                if (timestamp) {
                    xVar = xVar2;
                    audioTrack = audioTrack3;
                    long j14 = audioTimestamp2.nanoTime / j9;
                    audioTimestamp = audioTimestamp2;
                    float f12 = f9;
                    long y8 = AbstractC1527v.y(nanoTime - (nVar.f1938b.nanoTime / j9), f12) + AbstractC1527v.S(i16, nVar.f1941e);
                    long abs = Math.abs(j14 - nanoTime);
                    x xVar3 = oVar.f1946c;
                    if (abs > j11) {
                        long j15 = nVar.f1941e;
                        xVar3.getClass();
                        z10 = timestamp;
                        StringBuilder sb = new StringBuilder("Spurious audio timestamp (system clock mismatch): ");
                        sb.append(j15);
                        sb.append(", ");
                        sb.append(j14);
                        sb.append(", ");
                        sb.append(nanoTime);
                        sb.append(", ");
                        sb.append(c9);
                        sb.append(", ");
                        A a2 = (A) xVar3.f2012b;
                        sb.append(a2.j());
                        sb.append(", ");
                        sb.append(a2.k());
                        AbstractC1506a.A(str, sb.toString());
                        oVar.a(4);
                        f10 = f12;
                    } else {
                        z10 = timestamp;
                        String str3 = str;
                        if (Math.abs(y8 - c9) > j11) {
                            long j16 = nVar.f1941e;
                            xVar3.getClass();
                            f10 = f12;
                            StringBuilder sb2 = new StringBuilder("Spurious audio timestamp (frame position mismatch): ");
                            sb2.append(j16);
                            sb2.append(", ");
                            sb2.append(j14);
                            sb2.append(", ");
                            sb2.append(nanoTime);
                            sb2.append(", ");
                            sb2.append(c9);
                            sb2.append(", ");
                            A a4 = (A) xVar3.f2012b;
                            sb2.append(a4.j());
                            sb2.append(", ");
                            sb2.append(a4.k());
                            AbstractC1506a.A(str3, sb2.toString());
                            oVar.a(4);
                        } else {
                            f10 = f12;
                            if (oVar.f1947d == 4) {
                                oVar.a(0);
                            }
                        }
                    }
                } else {
                    audioTimestamp = audioTimestamp2;
                    xVar = xVar2;
                    audioTrack = audioTrack3;
                    f10 = f9;
                    z10 = timestamp;
                }
                int i17 = oVar.f1947d;
                if (i17 == 0) {
                    AudioTimestamp audioTimestamp3 = audioTimestamp;
                    z8 = false;
                    if (z10) {
                        long j17 = audioTimestamp3.nanoTime;
                        if (j17 / j9 >= oVar.f1948e) {
                            oVar.f1951h = nVar.f1941e;
                            oVar.f1952i = j17 / j9;
                            oVar.a(1);
                        }
                    } else if (nanoTime - oVar.f1948e > 500000) {
                        oVar.a(3);
                    }
                } else if (i17 != i15) {
                    if (i17 != 2) {
                        if (i17 != 3) {
                            if (i17 != 4) {
                                throw new IllegalStateException();
                            }
                        } else if (z10) {
                            z8 = false;
                            oVar.a(0);
                        }
                    } else if (!z10) {
                        oVar.a(0);
                    }
                } else if (z10) {
                    long j18 = nVar.f1941e;
                    long j19 = oVar.f1951h;
                    if (j18 > j19) {
                        float f13 = f10;
                        if (Math.abs((AbstractC1527v.y(nanoTime - (nVar.f1938b.nanoTime / j9), f13) + AbstractC1527v.S(i16, nVar.f1941e)) - (AbstractC1527v.y(nanoTime - oVar.f1952i, f13) + AbstractC1527v.S(i16, j19))) < j9) {
                            oVar.a(2);
                        }
                    }
                    if (nanoTime - oVar.f1948e > 2000000) {
                        oVar.a(3);
                    } else {
                        oVar.f1951h = nVar.f1941e;
                        oVar.f1952i = audioTimestamp.nanoTime / j9;
                    }
                } else {
                    z8 = false;
                    oVar.a(0);
                }
                this.f1958F.getClass();
                long nanoTime2 = System.nanoTime() / j9;
                o oVar2 = this.f1963e;
                oVar2.getClass();
                z9 = oVar2.f1947d == 2 ? true : z8;
                if (z9) {
                    float f14 = this.f1966h;
                    n nVar2 = oVar2.f1944a;
                    c3 = AbstractC1527v.y(nanoTime2 - (nVar2.f1938b.nanoTime / j9), f14) + AbstractC1527v.S(oVar2.f1945b, nVar2.f1941e);
                } else {
                    c3 = c(nanoTime2);
                }
                long j20 = c3;
                playState = audioTrack.getPlayState();
                if (playState == 3) {
                    if (z9 || ((i9 = oVar2.f1947d) != 0 && i9 != 1)) {
                        e(j20);
                    }
                    long j21 = this.f1955C;
                    if (j21 != -9223372036854775807L) {
                        long j22 = j20 - this.f1954B;
                        long y9 = AbstractC1527v.y(nanoTime2 - j21, this.f1966h);
                        long j23 = this.f1954B + y9;
                        long abs2 = Math.abs(j23 - j20);
                        if (j22 != j10 && abs2 < 1000000) {
                            long j24 = (y9 * 10) / 100;
                            j20 = AbstractC1527v.j(j20, j23 - j24, j23 + j24);
                        }
                    }
                    if (!this.f1953A && !this.f1967i) {
                        long j25 = this.f1954B;
                        if (j25 != -9223372036854775807L && j20 > j25) {
                            this.f1967i = true;
                            long B9 = AbstractC1527v.B(AbstractC1527v.Y(j20 - j25), this.f1966h);
                            this.f1958F.getClass();
                            long currentTimeMillis = System.currentTimeMillis() - AbstractC1527v.Y(B9);
                            L5.c cVar = ((A) xVar.f2012b).f1846s;
                            if (cVar != null && (handler = (hVar = ((C) cVar.f4340a).f1856S0).f1923a) != null) {
                                handler.post(new RunnableC0042g(hVar, currentTimeMillis));
                            }
                        }
                    }
                    this.f1955C = nanoTime2;
                    this.f1954B = j20;
                } else if (playState == 1) {
                    e(j20);
                }
                return j20;
            }
            xVar = xVar2;
            audioTrack = audioTrack3;
            z8 = false;
            this.f1958F.getClass();
            long nanoTime22 = System.nanoTime() / j9;
            o oVar22 = this.f1963e;
            oVar22.getClass();
            if (oVar22.f1947d == 2) {
            }
            if (z9) {
            }
            long j202 = c3;
            playState = audioTrack.getPlayState();
            if (playState == 3) {
            }
            return j202;
        }
        audioTrack = audioTrack2;
        xVar = xVar2;
        j9 = 1000;
        j10 = 0;
        z8 = false;
        this.f1958F.getClass();
        long nanoTime222 = System.nanoTime() / j9;
        o oVar222 = this.f1963e;
        oVar222.getClass();
        if (oVar222.f1947d == 2) {
        }
        if (z9) {
        }
        long j2022 = c3;
        playState = audioTrack.getPlayState();
        if (playState == 3) {
        }
        return j2022;
    }

    public final long b() {
        if (this.f1979w != -9223372036854775807L) {
            return Math.min(this.f1982z, d());
        }
        this.f1958F.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.f1974r >= 5) {
            AudioTrack audioTrack = this.f1961c;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = audioTrack.getPlaybackHeadPosition() & 4294967295L;
                if (Build.VERSION.SDK_INT <= 29) {
                    if (playbackHeadPosition != 0 || this.f1975s <= 0 || playState != 3) {
                        this.f1980x = -9223372036854775807L;
                    } else if (this.f1980x == -9223372036854775807L) {
                        this.f1980x = elapsedRealtime;
                    }
                }
                long j9 = this.f1975s;
                if (j9 > playbackHeadPosition) {
                    if (this.f1956D) {
                        this.f1957E += j9;
                        this.f1956D = false;
                    } else {
                        this.f1976t++;
                    }
                }
                this.f1975s = playbackHeadPosition;
            }
            this.f1974r = elapsedRealtime;
        }
        return this.f1975s + this.f1957E + (this.f1976t << 32);
    }

    public final long c(long j9) {
        long y8;
        if (this.f1978v != 0) {
            y8 = AbstractC1527v.y(j9 + this.l, this.f1966h);
        } else if (this.f1979w != -9223372036854775807L) {
            y8 = AbstractC1527v.S(this.f1964f, d());
        } else {
            y8 = AbstractC1527v.S(this.f1964f, b());
        }
        long max = Math.max(0L, y8 - this.f1971o);
        if (this.f1979w == -9223372036854775807L) {
            return max;
        }
        return Math.min(AbstractC1527v.S(this.f1964f, this.f1982z), max);
    }

    public final long d() {
        AudioTrack audioTrack = this.f1961c;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.f1981y;
        }
        this.f1958F.getClass();
        return this.f1981y + AbstractC1527v.U(AbstractC1527v.y(AbstractC1527v.M(SystemClock.elapsedRealtime()) - this.f1979w, this.f1966h), this.f1964f, 1000000L, RoundingMode.UP);
    }

    public final void e(long j9) {
        h hVar;
        Handler handler;
        if (this.f1953A) {
            long j10 = this.f1968j;
            if (j10 == -9223372036854775807L || j9 < j10) {
                return;
            }
            long B8 = AbstractC1527v.B(j9 - j10, this.f1966h);
            this.f1958F.getClass();
            long currentTimeMillis = System.currentTimeMillis() - AbstractC1527v.Y(B8);
            this.f1968j = -9223372036854775807L;
            L5.c cVar = ((A) this.f1959a.f2012b).f1846s;
            if (cVar == null || (handler = (hVar = ((C) cVar.f4340a).f1856S0).f1923a) == null) {
                return;
            }
            handler.post(new RunnableC0042g(hVar, currentTimeMillis));
        }
    }

    public final void f() {
        this.l = 0L;
        this.f1978v = 0;
        this.f1977u = 0;
        this.m = 0L;
        this.f1954B = -9223372036854775807L;
        this.f1955C = -9223372036854775807L;
        this.f1967i = false;
    }
}
