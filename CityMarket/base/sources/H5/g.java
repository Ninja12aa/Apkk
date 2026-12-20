package H5;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient i f2814c;

    public g(i iVar) {
        this.f2814c = iVar;
    }

    @Override // H5.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f2814c.contains(obj);
    }

    @Override // H5.i
    public final i g() {
        return this.f2814c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        i iVar = this.f2814c;
        q.a(i10, iVar.size());
        return iVar.get((iVar.size() - 1) - i10);
    }

    @Override // H5.i, java.util.List
    /* JADX INFO: renamed from: h */
    public final i subList(int i10, int i11) {
        i iVar = this.f2814c;
        q.b(i10, i11, iVar.size());
        return iVar.subList(iVar.size() - i11, iVar.size() - i10).g();
    }

    @Override // H5.i, java.util.List
    public final int indexOf(Object obj) {
        i iVar = this.f2814c;
        int iLastIndexOf = iVar.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (iVar.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // H5.i, java.util.List
    public final int lastIndexOf(Object obj) {
        i iVar = this.f2814c;
        int iIndexOf = iVar.indexOf(obj);
        if (iIndexOf >= 0) {
            return (iVar.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2814c.size();
    }
}
