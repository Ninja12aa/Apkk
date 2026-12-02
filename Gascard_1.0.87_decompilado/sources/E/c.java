package E;

import android.util.Range;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c extends C.c {

    /* renamed from: d, reason: collision with root package name */
    public static final Range f770d = new Range(30, 30);

    /* renamed from: a, reason: collision with root package name */
    public final int f771a = 60;

    /* renamed from: b, reason: collision with root package name */
    public final int f772b = 60;

    /* renamed from: c, reason: collision with root package name */
    public final b f773c = b.FPS_RANGE;

    @Override // C.c
    public final b a() {
        return this.f773c;
    }

    public final String toString() {
        return "FpsRangeFeature(minFps=" + this.f771a + ", maxFps=" + this.f772b + ')';
    }
}
