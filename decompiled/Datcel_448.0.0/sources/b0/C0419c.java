package b0;

import V.g;
import android.graphics.Rect;
import java.util.Comparator;

/* renamed from: b0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0419c implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final Rect f9315a = new Rect();

    /* renamed from: b, reason: collision with root package name */
    public final Rect f9316b = new Rect();

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9317c;

    /* renamed from: d, reason: collision with root package name */
    public final Y7.b f9318d;

    public C0419c(boolean z8, Y7.b bVar) {
        this.f9317c = z8;
        this.f9318d = bVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f9318d.getClass();
        Rect rect = this.f9315a;
        ((g) obj).f(rect);
        Rect rect2 = this.f9316b;
        ((g) obj2).f(rect2);
        int i9 = rect.top;
        int i10 = rect2.top;
        if (i9 < i10) {
            return -1;
        }
        if (i9 > i10) {
            return 1;
        }
        int i11 = rect.left;
        int i12 = rect2.left;
        boolean z8 = this.f9317c;
        if (i11 < i12) {
            return z8 ? 1 : -1;
        }
        if (i11 > i12) {
            return z8 ? -1 : 1;
        }
        int i13 = rect.bottom;
        int i14 = rect2.bottom;
        if (i13 < i14) {
            return -1;
        }
        if (i13 > i14) {
            return 1;
        }
        int i15 = rect.right;
        int i16 = rect2.right;
        if (i15 < i16) {
            return z8 ? 1 : -1;
        }
        if (i15 > i16) {
            return z8 ? -1 : 1;
        }
        return 0;
    }
}
