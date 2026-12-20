package j5;

/* loaded from: classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    private g f29704a;

    /* renamed from: b, reason: collision with root package name */
    public String f29705b;

    /* renamed from: c, reason: collision with root package name */
    public String f29706c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f29707d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f29708e;

    public w(String str, Class cls) {
        this(str, cls.getName(), false);
    }

    public g a() {
        if (this.f29704a == null) {
            this.f29704a = new b(this);
        }
        return this.f29704a;
    }

    public w(String str, Class cls, boolean z10) {
        this(str, cls.getName(), z10);
    }

    private w(String str, String str2, boolean z10) {
        this.f29705b = str;
        this.f29706c = str2;
        this.f29707d = z10;
    }
}
