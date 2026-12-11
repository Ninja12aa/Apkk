package C;

import B.B;
import B.C0009c0;
import D.P;
import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final int f450a;

    /* renamed from: b, reason: collision with root package name */
    public final C0009c0 f451b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f452c;

    /* renamed from: d, reason: collision with root package name */
    public final int f453d;

    /* renamed from: e, reason: collision with root package name */
    public final int f454e;

    /* renamed from: f, reason: collision with root package name */
    public final Matrix f455f;

    /* renamed from: g, reason: collision with root package name */
    public final r f456g;

    /* renamed from: h, reason: collision with root package name */
    public final String f457h;
    public final androidx.concurrent.futures.n j;

    /* renamed from: k, reason: collision with root package name */
    public int f459k = -1;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f458i = new ArrayList();

    public p(B b2, C0009c0 c0009c0, Rect rect, int i5, int i6, Matrix matrix, r rVar, androidx.concurrent.futures.n nVar, int i7) {
        this.f450a = i7;
        this.f451b = c0009c0;
        this.f454e = i6;
        this.f453d = i5;
        this.f452c = rect;
        this.f455f = matrix;
        this.f456g = rVar;
        this.f457h = String.valueOf(b2.hashCode());
        List<P> list = b2.f59a;
        Objects.requireNonNull(list);
        for (P p6 : list) {
            ArrayList arrayList = this.f458i;
            p6.getClass();
            arrayList.add(0);
        }
        this.j = nVar;
    }
}
