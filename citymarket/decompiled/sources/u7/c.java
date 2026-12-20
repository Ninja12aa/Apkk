package u7;

import java.io.PrintWriter;

/* loaded from: classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f34513a;

    /* renamed from: b, reason: collision with root package name */
    public final int f34514b;

    /* renamed from: c, reason: collision with root package name */
    public final long f34515c;

    /* renamed from: d, reason: collision with root package name */
    public final long f34516d;

    /* renamed from: e, reason: collision with root package name */
    public final long f34517e;

    /* renamed from: f, reason: collision with root package name */
    public final long f34518f;

    /* renamed from: g, reason: collision with root package name */
    public final long f34519g;

    /* renamed from: h, reason: collision with root package name */
    public final long f34520h;

    /* renamed from: i, reason: collision with root package name */
    public final long f34521i;

    /* renamed from: j, reason: collision with root package name */
    public final long f34522j;

    /* renamed from: k, reason: collision with root package name */
    public final int f34523k;

    /* renamed from: l, reason: collision with root package name */
    public final int f34524l;

    /* renamed from: m, reason: collision with root package name */
    public final int f34525m;

    /* renamed from: n, reason: collision with root package name */
    public final long f34526n;

    public c(int i10, int i11, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, int i12, int i13, int i14, long j18) {
        this.f34513a = i10;
        this.f34514b = i11;
        this.f34515c = j10;
        this.f34516d = j11;
        this.f34517e = j12;
        this.f34518f = j13;
        this.f34519g = j14;
        this.f34520h = j15;
        this.f34521i = j16;
        this.f34522j = j17;
        this.f34523k = i12;
        this.f34524l = i13;
        this.f34525m = i14;
        this.f34526n = j18;
    }

    public void a(PrintWriter printWriter) {
        printWriter.println("===============BEGIN PICASSO STATS ===============");
        printWriter.println("Memory Cache Stats");
        printWriter.print("  Max Cache Size: ");
        printWriter.println(this.f34513a);
        printWriter.print("  Cache Size: ");
        printWriter.println(this.f34514b);
        printWriter.print("  Cache % Full: ");
        printWriter.println((int) Math.ceil((this.f34514b / this.f34513a) * 100.0f));
        printWriter.print("  Cache Hits: ");
        printWriter.println(this.f34515c);
        printWriter.print("  Cache Misses: ");
        printWriter.println(this.f34516d);
        printWriter.println("Network Stats");
        printWriter.print("  Download Count: ");
        printWriter.println(this.f34523k);
        printWriter.print("  Total Download Size: ");
        printWriter.println(this.f34517e);
        printWriter.print("  Average Download Size: ");
        printWriter.println(this.f34520h);
        printWriter.println("Bitmap Stats");
        printWriter.print("  Total Bitmaps Decoded: ");
        printWriter.println(this.f34524l);
        printWriter.print("  Total Bitmap Size: ");
        printWriter.println(this.f34518f);
        printWriter.print("  Total Transformed Bitmaps: ");
        printWriter.println(this.f34525m);
        printWriter.print("  Total Transformed Bitmap Size: ");
        printWriter.println(this.f34519g);
        printWriter.print("  Average Bitmap Size: ");
        printWriter.println(this.f34521i);
        printWriter.print("  Average Transformed Bitmap Size: ");
        printWriter.println(this.f34522j);
        printWriter.println("===============END PICASSO STATS ===============");
        printWriter.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.f34513a + ", size=" + this.f34514b + ", cacheHits=" + this.f34515c + ", cacheMisses=" + this.f34516d + ", downloadCount=" + this.f34523k + ", totalDownloadSize=" + this.f34517e + ", averageDownloadSize=" + this.f34520h + ", totalOriginalBitmapSize=" + this.f34518f + ", totalTransformedBitmapSize=" + this.f34519g + ", averageOriginalBitmapSize=" + this.f34521i + ", averageTransformedBitmapSize=" + this.f34522j + ", originalBitmapCount=" + this.f34524l + ", transformedBitmapCount=" + this.f34525m + ", timeStamp=" + this.f34526n + '}';
    }
}
