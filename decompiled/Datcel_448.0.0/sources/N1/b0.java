package N1;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public int f4520a;

    /* renamed from: b, reason: collision with root package name */
    public int f4521b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f4522c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4523d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4524e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f4525f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f4526g;

    public b0(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f4526g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f4520a = -1;
        this.f4521b = Integer.MIN_VALUE;
        this.f4522c = false;
        this.f4523d = false;
        this.f4524e = false;
        int[] iArr = this.f4525f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
