package H5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f2813c;

    public f(i iVar, int i10) {
        super(iVar.size(), i10);
        this.f2813c = iVar;
    }

    @Override // H5.t
    public final Object a(int i10) {
        return this.f2813c.get(i10);
    }
}
