package h4;

import android.graphics.Paint;
import android.graphics.Path;

/* renamed from: h4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0782a {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f12331i = new int[3];

    /* renamed from: j, reason: collision with root package name */
    public static final float[] f12332j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f12333k = new int[4];
    public static final float[] l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f12334a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f12335b;

    /* renamed from: c, reason: collision with root package name */
    public final Paint f12336c;

    /* renamed from: d, reason: collision with root package name */
    public final int f12337d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12338e;

    /* renamed from: f, reason: collision with root package name */
    public final int f12339f;

    /* renamed from: g, reason: collision with root package name */
    public final Path f12340g = new Path();

    /* renamed from: h, reason: collision with root package name */
    public final Paint f12341h;

    public C0782a() {
        Paint paint = new Paint();
        this.f12341h = paint;
        Paint paint2 = new Paint();
        this.f12334a = paint2;
        this.f12337d = L.a.d(-16777216, 68);
        this.f12338e = L.a.d(-16777216, 20);
        this.f12339f = L.a.d(-16777216, 0);
        paint2.setColor(this.f12337d);
        paint.setColor(0);
        Paint paint3 = new Paint(4);
        this.f12335b = paint3;
        paint3.setStyle(Paint.Style.FILL);
        this.f12336c = new Paint(paint3);
    }
}
