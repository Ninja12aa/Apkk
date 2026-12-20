package p076ec;

/* JADX INFO: compiled from: DatabaseTask.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f26938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f26939b;

    public h(g gVar, Runnable runnable) {
        this.f26938a = gVar;
        this.f26939b = runnable;
    }

    public final Integer a() {
        g gVar = this.f26938a;
        if (gVar != null) {
            return Integer.valueOf(((j.a) gVar).f26946a.f26927c);
        }
        return null;
    }
}
