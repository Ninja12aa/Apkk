package J6;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: com.google.android.odml:image@@1.0.0-beta1 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f3812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f3813b;

    public g(Bitmap bitmap) {
        this.f3812a = bitmap;
        d dVar = new d();
        int i10 = f.f3811a[bitmap.getConfig().ordinal()];
        dVar.f3807a = Integer.valueOf(i10 != 1 ? i10 != 2 ? 0 : 1 : 8);
        dVar.f3808b = 1;
        this.f3813b = dVar.a();
    }

    @Override // J6.i
    public final e zzb() {
        return this.f3813b;
    }

    @Override // J6.i
    public final void zzc() {
        this.f3812a.recycle();
    }
}
