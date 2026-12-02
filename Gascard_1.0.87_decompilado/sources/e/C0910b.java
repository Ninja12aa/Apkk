package e;

import android.window.BackEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: e.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0910b {

    /* renamed from: a, reason: collision with root package name */
    public final float f7188a;

    /* renamed from: b, reason: collision with root package name */
    public final float f7189b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7190c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7191d;

    public C0910b(BackEvent backEvent) {
        C0909a c0909a = C0909a.f7187a;
        float d6 = c0909a.d(backEvent);
        float e5 = c0909a.e(backEvent);
        float b6 = c0909a.b(backEvent);
        int c6 = c0909a.c(backEvent);
        this.f7188a = d6;
        this.f7189b = e5;
        this.f7190c = b6;
        this.f7191d = c6;
    }

    public final String toString() {
        return "BackEventCompat{touchX=" + this.f7188a + ", touchY=" + this.f7189b + ", progress=" + this.f7190c + ", swipeEdge=" + this.f7191d + '}';
    }
}
