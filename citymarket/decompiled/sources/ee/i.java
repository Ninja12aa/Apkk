package ee;

/* loaded from: classes3.dex */
public class i {

    /* renamed from: a, reason: collision with root package name */
    private final f0 f27432a;

    /* renamed from: b, reason: collision with root package name */
    private final String f27433b;

    /* renamed from: c, reason: collision with root package name */
    private final e0 f27434c;

    /* renamed from: d, reason: collision with root package name */
    private final int f27435d;

    public i() {
        this(3);
    }

    public e0 a() {
        return this.f27434c;
    }

    public f0 b() {
        return this.f27432a;
    }

    public i(int i10) {
        this(i10, null, new j());
    }

    public i(int i10, String str, e0 e0Var) {
        this(i10, str, e0Var, f0.HIGH);
    }

    public i(int i10, String str, e0 e0Var, f0 f0Var) {
        this.f27432a = f0Var;
        this.f27433b = str;
        this.f27435d = i10;
        this.f27434c = e0Var;
    }
}
