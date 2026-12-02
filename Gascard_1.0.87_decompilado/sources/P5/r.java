package P5;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class r extends v5.a implements v5.g {

    /* renamed from: L, reason: collision with root package name */
    public static final C0597q f3814L = new C0597q(v5.f.f13849H, new N5.h(2));

    public r() {
        super(v5.f.f13849H);
    }

    public abstract void N(v5.j jVar, Runnable runnable);

    public boolean P(v5.j jVar) {
        return !(this instanceof l0);
    }

    public r Q(int i6) {
        U5.b.a(i6);
        return new U5.h(this, i6);
    }

    @Override // v5.a, v5.j
    public final v5.h c(v5.i iVar) {
        v5.h hVar;
        G5.i.f("key", iVar);
        if (iVar instanceof C0597q) {
            C0597q c0597q = (C0597q) iVar;
            v5.i iVar2 = this.f13843H;
            if ((iVar2 == c0597q || c0597q.f3813L == iVar2) && (hVar = (v5.h) c0597q.f3812H.invoke(this)) != null) {
                return hVar;
            }
        } else if (v5.f.f13849H == iVar) {
            return this;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        if (((v5.h) r3.f3812H.invoke(r2)) != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        return v5.k.f13850H;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        if (v5.f.f13849H == r3) goto L15;
     */
    @Override // v5.a, v5.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final v5.j t(v5.i iVar) {
        G5.i.f("key", iVar);
        if (iVar instanceof C0597q) {
            C0597q c0597q = (C0597q) iVar;
            v5.i iVar2 = this.f13843H;
            if (iVar2 != c0597q && c0597q.f3813L != iVar2) {
                return this;
            }
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0603x.d(this);
    }
}
