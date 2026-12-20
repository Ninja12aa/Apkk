package J6;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.odml:image@@1.0.0-beta1 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f3814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f3815b;

    public h(ByteBuffer byteBuffer, int i10) {
        this.f3814a = byteBuffer;
        d dVar = new d();
        dVar.f3808b = 2;
        dVar.f3807a = Integer.valueOf(i10);
        this.f3815b = dVar.a();
    }

    @Override // J6.i
    public final e zzb() {
        return this.f3815b;
    }

    @Override // J6.i
    public final void zzc() {
    }
}
