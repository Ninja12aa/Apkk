package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import com.squareup.picasso.p;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: u, reason: collision with root package name */
    private static final long f25955u = TimeUnit.SECONDS.toNanos(5);

    /* renamed from: a, reason: collision with root package name */
    int f25956a;

    /* renamed from: b, reason: collision with root package name */
    long f25957b;

    /* renamed from: c, reason: collision with root package name */
    int f25958c;

    /* renamed from: d, reason: collision with root package name */
    public final Uri f25959d;

    /* renamed from: e, reason: collision with root package name */
    public final int f25960e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25961f;

    /* renamed from: g, reason: collision with root package name */
    public final List f25962g;

    /* renamed from: h, reason: collision with root package name */
    public final int f25963h;

    /* renamed from: i, reason: collision with root package name */
    public final int f25964i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f25965j;

    /* renamed from: k, reason: collision with root package name */
    public final int f25966k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f25967l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f25968m;

    /* renamed from: n, reason: collision with root package name */
    public final float f25969n;

    /* renamed from: o, reason: collision with root package name */
    public final float f25970o;

    /* renamed from: p, reason: collision with root package name */
    public final float f25971p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f25972q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f25973r;

    /* renamed from: s, reason: collision with root package name */
    public final Bitmap.Config f25974s;

    /* renamed from: t, reason: collision with root package name */
    public final p.f f25975t;

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private Uri f25976a;

        /* renamed from: b, reason: collision with root package name */
        private int f25977b;

        /* renamed from: c, reason: collision with root package name */
        private String f25978c;

        /* renamed from: d, reason: collision with root package name */
        private int f25979d;

        /* renamed from: e, reason: collision with root package name */
        private int f25980e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f25981f;

        /* renamed from: g, reason: collision with root package name */
        private int f25982g;

        /* renamed from: h, reason: collision with root package name */
        private boolean f25983h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f25984i;

        /* renamed from: j, reason: collision with root package name */
        private float f25985j;

        /* renamed from: k, reason: collision with root package name */
        private float f25986k;

        /* renamed from: l, reason: collision with root package name */
        private float f25987l;

        /* renamed from: m, reason: collision with root package name */
        private boolean f25988m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f25989n;

        /* renamed from: o, reason: collision with root package name */
        private List f25990o;

        /* renamed from: p, reason: collision with root package name */
        private Bitmap.Config f25991p;

        /* renamed from: q, reason: collision with root package name */
        private p.f f25992q;

        b(Uri uri, int i10, Bitmap.Config config) {
            this.f25976a = uri;
            this.f25977b = i10;
            this.f25991p = config;
        }

        public r a() {
            boolean z10 = this.f25983h;
            if (z10 && this.f25981f) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            }
            if (this.f25981f && this.f25979d == 0 && this.f25980e == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            }
            if (z10 && this.f25979d == 0 && this.f25980e == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            }
            if (this.f25992q == null) {
                this.f25992q = p.f.NORMAL;
            }
            return new r(this.f25976a, this.f25977b, this.f25978c, this.f25990o, this.f25979d, this.f25980e, this.f25981f, this.f25983h, this.f25982g, this.f25984i, this.f25985j, this.f25986k, this.f25987l, this.f25988m, this.f25989n, this.f25991p, this.f25992q);
        }

        boolean b() {
            return (this.f25976a == null && this.f25977b == 0) ? false : true;
        }

        public b c(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            }
            if (i11 == 0 && i10 == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            }
            this.f25979d = i10;
            this.f25980e = i11;
            return this;
        }
    }

    private r(Uri uri, int i10, String str, List list, int i11, int i12, boolean z10, boolean z11, int i13, boolean z12, float f10, float f11, float f12, boolean z13, boolean z14, Bitmap.Config config, p.f fVar) {
        this.f25959d = uri;
        this.f25960e = i10;
        this.f25961f = str;
        this.f25962g = list == null ? null : Collections.unmodifiableList(list);
        this.f25963h = i11;
        this.f25964i = i12;
        this.f25965j = z10;
        this.f25967l = z11;
        this.f25966k = i13;
        this.f25968m = z12;
        this.f25969n = f10;
        this.f25970o = f11;
        this.f25971p = f12;
        this.f25972q = z13;
        this.f25973r = z14;
        this.f25974s = config;
        this.f25975t = fVar;
    }

    String a() {
        Uri uri = this.f25959d;
        return uri != null ? String.valueOf(uri.getPath()) : Integer.toHexString(this.f25960e);
    }

    boolean b() {
        return this.f25962g != null;
    }

    public boolean c() {
        return (this.f25963h == 0 && this.f25964i == 0) ? false : true;
    }

    String d() {
        StringBuilder sb2;
        long nanoTime = System.nanoTime() - this.f25957b;
        if (nanoTime > f25955u) {
            sb2 = new StringBuilder();
            sb2.append(g());
            sb2.append('+');
            sb2.append(TimeUnit.NANOSECONDS.toSeconds(nanoTime));
            sb2.append('s');
        } else {
            sb2 = new StringBuilder();
            sb2.append(g());
            sb2.append('+');
            sb2.append(TimeUnit.NANOSECONDS.toMillis(nanoTime));
            sb2.append("ms");
        }
        return sb2.toString();
    }

    boolean e() {
        return c() || this.f25969n != 0.0f;
    }

    boolean f() {
        return e() || b();
    }

    String g() {
        return "[R" + this.f25956a + ']';
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Request{");
        int i10 = this.f25960e;
        if (i10 > 0) {
            sb2.append(i10);
        } else {
            sb2.append(this.f25959d);
        }
        List list = this.f25962g;
        if (list != null && !list.isEmpty()) {
            Iterator it = this.f25962g.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                sb2.append(PolyshapeWriter.KEY_SEPERATOR);
                throw null;
            }
        }
        if (this.f25961f != null) {
            sb2.append(" stableKey(");
            sb2.append(this.f25961f);
            sb2.append(PolyshapeWriter.KEY_ARG_END);
        }
        if (this.f25963h > 0) {
            sb2.append(" resize(");
            sb2.append(this.f25963h);
            sb2.append(',');
            sb2.append(this.f25964i);
            sb2.append(PolyshapeWriter.KEY_ARG_END);
        }
        if (this.f25965j) {
            sb2.append(" centerCrop");
        }
        if (this.f25967l) {
            sb2.append(" centerInside");
        }
        if (this.f25969n != 0.0f) {
            sb2.append(" rotation(");
            sb2.append(this.f25969n);
            if (this.f25972q) {
                sb2.append(" @ ");
                sb2.append(this.f25970o);
                sb2.append(',');
                sb2.append(this.f25971p);
            }
            sb2.append(PolyshapeWriter.KEY_ARG_END);
        }
        if (this.f25973r) {
            sb2.append(" purgeable");
        }
        if (this.f25974s != null) {
            sb2.append(PolyshapeWriter.KEY_SEPERATOR);
            sb2.append(this.f25974s);
        }
        sb2.append('}');
        return sb2.toString();
    }
}
