package C2;

/* loaded from: classes.dex */
public final class u extends v {

    /* renamed from: e, reason: collision with root package name */
    public final q f858e;

    public /* synthetic */ u(q qVar) {
        super(false, null, null);
        this.f858e = qVar;
    }

    @Override // C2.v
    public final String a() {
        try {
            return (String) this.f858e.call();
        } catch (Exception e6) {
            throw new RuntimeException(e6);
        }
    }
}
