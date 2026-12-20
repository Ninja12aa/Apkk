package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.squareup.picasso.p;
import kb.d0;

/* loaded from: classes3.dex */
public abstract class t {

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final p.e f26001a;

        /* renamed from: b, reason: collision with root package name */
        private final Bitmap f26002b;

        /* renamed from: c, reason: collision with root package name */
        private final d0 f26003c;

        /* renamed from: d, reason: collision with root package name */
        private final int f26004d;

        public a(Bitmap bitmap, p.e eVar) {
            this((Bitmap) w.e(bitmap, "bitmap == null"), null, eVar, 0);
        }

        public Bitmap a() {
            return this.f26002b;
        }

        int b() {
            return this.f26004d;
        }

        public p.e c() {
            return this.f26001a;
        }

        public d0 d() {
            return this.f26003c;
        }

        a(Bitmap bitmap, d0 d0Var, p.e eVar, int i10) {
            if ((bitmap != null) == (d0Var != null)) {
                throw new AssertionError();
            }
            this.f26002b = bitmap;
            this.f26003c = d0Var;
            this.f26001a = (p.e) w.e(eVar, "loadedFrom == null");
            this.f26004d = i10;
        }

        public a(d0 d0Var, p.e eVar) {
            this(null, (d0) w.e(d0Var, "source == null"), eVar, 0);
        }
    }

    static void a(int i10, int i11, int i12, int i13, BitmapFactory.Options options, r rVar) {
        int max;
        double d10;
        if (i13 > i11 || i12 > i10) {
            if (i11 == 0) {
                d10 = i12 / i10;
            } else if (i10 == 0) {
                d10 = i13 / i11;
            } else {
                int floor = (int) Math.floor(i13 / i11);
                int floor2 = (int) Math.floor(i12 / i10);
                max = rVar.f25967l ? Math.max(floor, floor2) : Math.min(floor, floor2);
            }
            max = (int) Math.floor(d10);
        } else {
            max = 1;
        }
        options.inSampleSize = max;
        options.inJustDecodeBounds = false;
    }

    static void b(int i10, int i11, BitmapFactory.Options options, r rVar) {
        a(i10, i11, options.outWidth, options.outHeight, options, rVar);
    }

    static BitmapFactory.Options d(r rVar) {
        boolean c10 = rVar.c();
        boolean z10 = rVar.f25974s != null;
        if (!c10 && !z10 && !rVar.f25973r) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = c10;
        boolean z11 = rVar.f25973r;
        options.inInputShareable = z11;
        options.inPurgeable = z11;
        if (z10) {
            options.inPreferredConfig = rVar.f25974s;
        }
        return options;
    }

    static boolean g(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    public abstract boolean c(r rVar);

    int e() {
        return 0;
    }

    public abstract a f(r rVar, int i10);

    boolean h(boolean z10, NetworkInfo networkInfo) {
        return false;
    }

    boolean i() {
        return false;
    }
}
