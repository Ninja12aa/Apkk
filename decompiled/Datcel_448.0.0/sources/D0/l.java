package D0;

import S0.J;
import android.content.Context;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.util.Pair;
import java.util.HashMap;
import java.util.concurrent.Executor;
import v0.AbstractC1343F;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import v0.C1372o;
import v0.C1378u;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: A, reason: collision with root package name */
    public int f1287A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f1288B;

    /* renamed from: a, reason: collision with root package name */
    public final Context f1289a;

    /* renamed from: c, reason: collision with root package name */
    public final h f1291c;

    /* renamed from: d, reason: collision with root package name */
    public final PlaybackSession f1292d;

    /* renamed from: j, reason: collision with root package name */
    public String f1298j;

    /* renamed from: k, reason: collision with root package name */
    public PlaybackMetrics.Builder f1299k;
    public int l;

    /* renamed from: o, reason: collision with root package name */
    public AbstractC1343F f1301o;

    /* renamed from: p, reason: collision with root package name */
    public k f1302p;

    /* renamed from: q, reason: collision with root package name */
    public k f1303q;

    /* renamed from: r, reason: collision with root package name */
    public k f1304r;

    /* renamed from: s, reason: collision with root package name */
    public C1372o f1305s;

    /* renamed from: t, reason: collision with root package name */
    public C1372o f1306t;

    /* renamed from: u, reason: collision with root package name */
    public C1372o f1307u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f1308v;

    /* renamed from: w, reason: collision with root package name */
    public int f1309w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f1310x;

    /* renamed from: y, reason: collision with root package name */
    public int f1311y;

    /* renamed from: z, reason: collision with root package name */
    public int f1312z;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f1290b = AbstractC1506a.o();

    /* renamed from: f, reason: collision with root package name */
    public final C1351N f1294f = new C1351N();

    /* renamed from: g, reason: collision with root package name */
    public final C1350M f1295g = new C1350M();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f1297i = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f1296h = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final long f1293e = SystemClock.elapsedRealtime();
    public int m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f1300n = 0;

    public l(Context context, PlaybackSession playbackSession) {
        this.f1289a = context.getApplicationContext();
        this.f1292d = playbackSession;
        h hVar = new h();
        this.f1291c = hVar;
        hVar.f1277d = this;
    }

    public final boolean a(k kVar) {
        String str;
        if (kVar == null) {
            return false;
        }
        String str2 = (String) kVar.f1286c;
        h hVar = this.f1291c;
        synchronized (hVar) {
            str = hVar.f1279f;
        }
        return str2.equals(str);
    }

    public final void b() {
        PlaybackMetrics build;
        PlaybackMetrics.Builder builder = this.f1299k;
        if (builder != null && this.f1288B) {
            builder.setAudioUnderrunCount(this.f1287A);
            this.f1299k.setVideoFramesDropped(this.f1311y);
            this.f1299k.setVideoFramesPlayed(this.f1312z);
            Long l = (Long) this.f1296h.get(this.f1298j);
            this.f1299k.setNetworkTransferDurationMillis(l == null ? 0L : l.longValue());
            Long l8 = (Long) this.f1297i.get(this.f1298j);
            this.f1299k.setNetworkBytesRead(l8 == null ? 0L : l8.longValue());
            this.f1299k.setStreamSource((l8 == null || l8.longValue() <= 0) ? 0 : 1);
            build = this.f1299k.build();
            this.f1290b.execute(new A6.l(6, this, build));
        }
        this.f1299k = null;
        this.f1298j = null;
        this.f1287A = 0;
        this.f1311y = 0;
        this.f1312z = 0;
        this.f1305s = null;
        this.f1306t = null;
        this.f1307u = null;
        this.f1288B = false;
    }

    public final void c(AbstractC1352O abstractC1352O, J j9) {
        int b9;
        PlaybackMetrics.Builder builder = this.f1299k;
        if (j9 == null || (b9 = abstractC1352O.b(j9.f5898a)) == -1) {
            return;
        }
        C1350M c1350m = this.f1295g;
        int i9 = 0;
        abstractC1352O.f(b9, c1350m, false);
        int i10 = c1350m.f16782c;
        C1351N c1351n = this.f1294f;
        abstractC1352O.n(i10, c1351n);
        C1378u c1378u = c1351n.f16791c.f17010b;
        if (c1378u != null) {
            int E8 = AbstractC1527v.E(c1378u.f17002a, c1378u.f17003b);
            i9 = E8 != 0 ? E8 != 1 ? E8 != 2 ? 1 : 4 : 5 : 3;
        }
        builder.setStreamType(i9);
        if (c1351n.m != -9223372036854775807L && !c1351n.f16799k && !c1351n.f16797i && !c1351n.a()) {
            builder.setMediaDurationMillis(AbstractC1527v.Y(c1351n.m));
        }
        builder.setPlaybackType(c1351n.a() ? 2 : 1);
        this.f1288B = true;
    }

    public final void d(a aVar, String str) {
        J j9 = aVar.f1241d;
        if ((j9 == null || !j9.b()) && str.equals(this.f1298j)) {
            b();
        }
        this.f1296h.remove(str);
        this.f1297i.remove(str);
    }

    public final void e(int i9, long j9, C1372o c1372o, int i10) {
        TrackChangeEvent.Builder timeSinceCreatedMillis;
        TrackChangeEvent build;
        int i11 = 3;
        timeSinceCreatedMillis = B3.g.k(i9).setTimeSinceCreatedMillis(j9 - this.f1293e);
        if (c1372o != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(i10 != 1 ? i10 != 2 ? i10 != 3 ? 1 : 4 : 3 : 2);
            String str = c1372o.m;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c1372o.f16970n;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c1372o.f16969k;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i12 = c1372o.f16968j;
            if (i12 != -1) {
                timeSinceCreatedMillis.setBitrate(i12);
            }
            int i13 = c1372o.f16977u;
            if (i13 != -1) {
                timeSinceCreatedMillis.setWidth(i13);
            }
            int i14 = c1372o.f16978v;
            if (i14 != -1) {
                timeSinceCreatedMillis.setHeight(i14);
            }
            int i15 = c1372o.f16949F;
            if (i15 != -1) {
                timeSinceCreatedMillis.setChannelCount(i15);
            }
            int i16 = c1372o.f16950G;
            if (i16 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i16);
            }
            String str4 = c1372o.f16962d;
            if (str4 != null) {
                String str5 = AbstractC1527v.f17731a;
                String[] split = str4.split("-", -1);
                Pair create = Pair.create(split[0], split.length >= 2 ? split[1] : null);
                timeSinceCreatedMillis.setLanguage((String) create.first);
                Object obj = create.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f9 = c1372o.f16981y;
            if (f9 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f9);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f1288B = true;
        build = timeSinceCreatedMillis.build();
        this.f1290b.execute(new A6.l(i11, this, build));
    }
}
