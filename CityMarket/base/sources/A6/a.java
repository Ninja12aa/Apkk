package A6;

import android.graphics.Paint;
import android.graphics.Path;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ShadowRenderer.java */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int[] f135i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final float[] f136j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f137k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float[] f138l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Paint f139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final Paint f140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Paint f141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f146h;

    public a() {
        this(-16777216);
    }

    public a(int i10) {
        this.f145g = new Path();
        Paint paint = new Paint();
        this.f146h = paint;
        this.f139a = new Paint();
        a(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f140b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f141c = new Paint(paint2);
    }

    public final void a(int i10) {
        this.f142d = p318u0.a.d(i10, 68);
        this.f143e = p318u0.a.d(i10, 20);
        this.f144f = p318u0.a.d(i10, 0);
        this.f139a.setColor(this.f142d);
    }
}
