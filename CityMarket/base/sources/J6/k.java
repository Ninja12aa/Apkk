package J6;

import android.media.Image;

/* JADX INFO: compiled from: com.google.android.odml:image@@1.0.0-beta1 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Image f3816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f3817b;

    public k(Image image) {
        this.f3816a = image;
        d dVar = new d();
        dVar.f3808b = 3;
        int format = image.getFormat();
        dVar.f3807a = Integer.valueOf(format == 42 ? 1 : format == 41 ? 2 : format != 35 ? format != 256 ? 0 : 9 : 7);
        this.f3817b = dVar.a();
    }

    @Override // J6.i
    public final e zzb() {
        return this.f3817b;
    }

    @Override // J6.i
    public final void zzc() {
        this.f3816a.close();
    }
}
