package yd;

/* loaded from: classes3.dex */
public class a extends IllegalStateException {

    /* renamed from: a, reason: collision with root package name */
    private Throwable f36679a;

    a(String str, Throwable th) {
        super(str);
        this.f36679a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f36679a;
    }
}
