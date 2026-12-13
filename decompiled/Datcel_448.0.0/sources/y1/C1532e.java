package y1;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import y0.AbstractC1506a;

/* renamed from: y1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1532e {

    /* renamed from: A, reason: collision with root package name */
    public static final boolean[] f17780A;

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f17781B;

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f17782C;

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f17783D;

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f17784E;

    /* renamed from: v, reason: collision with root package name */
    public static final int f17785v = c(2, 2, 2, 0);

    /* renamed from: w, reason: collision with root package name */
    public static final int f17786w;

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f17787x;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f17788y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f17789z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f17790a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f17791b = new SpannableStringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public boolean f17792c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17793d;

    /* renamed from: e, reason: collision with root package name */
    public int f17794e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17795f;

    /* renamed from: g, reason: collision with root package name */
    public int f17796g;

    /* renamed from: h, reason: collision with root package name */
    public int f17797h;

    /* renamed from: i, reason: collision with root package name */
    public int f17798i;

    /* renamed from: j, reason: collision with root package name */
    public int f17799j;

    /* renamed from: k, reason: collision with root package name */
    public int f17800k;
    public int l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public int f17801n;

    /* renamed from: o, reason: collision with root package name */
    public int f17802o;

    /* renamed from: p, reason: collision with root package name */
    public int f17803p;

    /* renamed from: q, reason: collision with root package name */
    public int f17804q;

    /* renamed from: r, reason: collision with root package name */
    public int f17805r;

    /* renamed from: s, reason: collision with root package name */
    public int f17806s;

    /* renamed from: t, reason: collision with root package name */
    public int f17807t;

    /* renamed from: u, reason: collision with root package name */
    public int f17808u;

    static {
        int c3 = c(0, 0, 0, 0);
        f17786w = c3;
        int c9 = c(0, 0, 0, 3);
        f17787x = new int[]{0, 0, 0, 0, 0, 2, 0};
        f17788y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f17789z = new int[]{3, 3, 3, 3, 3, 3, 1};
        f17780A = new boolean[]{false, false, false, true, true, true, false};
        f17781B = new int[]{c3, c9, c3, c3, c9, c3, c3};
        f17782C = new int[]{0, 1, 2, 3, 4, 3, 4};
        f17783D = new int[]{0, 0, 0, 0, 0, 3, 3};
        f17784E = new int[]{c3, c3, c3, c3, c3, c9, c9};
    }

    public C1532e() {
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(int i9, int i10, int i11, int i12) {
        int i13;
        AbstractC1506a.f(i9, 4);
        AbstractC1506a.f(i10, 4);
        AbstractC1506a.f(i11, 4);
        AbstractC1506a.f(i12, 4);
        if (i12 != 0 && i12 != 1) {
            if (i12 == 2) {
                i13 = 127;
            } else if (i12 == 3) {
                i13 = 0;
            }
            return Color.argb(i13, i9 <= 1 ? 255 : 0, i10 <= 1 ? 255 : 0, i11 > 1 ? 255 : 0);
        }
        i13 = 255;
        return Color.argb(i13, i9 <= 1 ? 255 : 0, i10 <= 1 ? 255 : 0, i11 > 1 ? 255 : 0);
    }

    public final void a(char c3) {
        SpannableStringBuilder spannableStringBuilder = this.f17791b;
        if (c3 != '\n') {
            spannableStringBuilder.append(c3);
            return;
        }
        ArrayList arrayList = this.f17790a;
        arrayList.add(b());
        spannableStringBuilder.clear();
        if (this.f17802o != -1) {
            this.f17802o = 0;
        }
        if (this.f17803p != -1) {
            this.f17803p = 0;
        }
        if (this.f17804q != -1) {
            this.f17804q = 0;
        }
        if (this.f17806s != -1) {
            this.f17806s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f17799j && arrayList.size() < 15) {
                this.f17808u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f17791b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f17802o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f17802o, length, 33);
            }
            if (this.f17803p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f17803p, length, 33);
            }
            if (this.f17804q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f17805r), this.f17804q, length, 33);
            }
            if (this.f17806s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17807t), this.f17806s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f17790a.clear();
        this.f17791b.clear();
        this.f17802o = -1;
        this.f17803p = -1;
        this.f17804q = -1;
        this.f17806s = -1;
        this.f17808u = 0;
        this.f17792c = false;
        this.f17793d = false;
        this.f17794e = 4;
        this.f17795f = false;
        this.f17796g = 0;
        this.f17797h = 0;
        this.f17798i = 0;
        this.f17799j = 15;
        this.f17800k = 0;
        this.l = 0;
        this.m = 0;
        int i9 = f17786w;
        this.f17801n = i9;
        this.f17805r = f17785v;
        this.f17807t = i9;
    }

    public final void e(boolean z8, boolean z9) {
        int i9 = this.f17802o;
        SpannableStringBuilder spannableStringBuilder = this.f17791b;
        if (i9 != -1) {
            if (!z8) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f17802o, spannableStringBuilder.length(), 33);
                this.f17802o = -1;
            }
        } else if (z8) {
            this.f17802o = spannableStringBuilder.length();
        }
        if (this.f17803p == -1) {
            if (z9) {
                this.f17803p = spannableStringBuilder.length();
            }
        } else {
            if (z9) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f17803p, spannableStringBuilder.length(), 33);
            this.f17803p = -1;
        }
    }

    public final void f(int i9, int i10) {
        int i11 = this.f17804q;
        SpannableStringBuilder spannableStringBuilder = this.f17791b;
        if (i11 != -1 && this.f17805r != i9) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f17805r), this.f17804q, spannableStringBuilder.length(), 33);
        }
        if (i9 != f17785v) {
            this.f17804q = spannableStringBuilder.length();
            this.f17805r = i9;
        }
        if (this.f17806s != -1 && this.f17807t != i10) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f17807t), this.f17806s, spannableStringBuilder.length(), 33);
        }
        if (i10 != f17786w) {
            this.f17806s = spannableStringBuilder.length();
            this.f17807t = i10;
        }
    }
}
