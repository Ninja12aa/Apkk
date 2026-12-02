package j4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: b, reason: collision with root package name */
    public static final m f13053b;

    /* renamed from: e, reason: collision with root package name */
    public static final m f13054e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ m[] f13055f;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    enum a extends m {
        a(String str, int i6) {
            super(str, i6, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f13053b = aVar;
        m mVar = new m("STRING", 1) { // from class: j4.m.b
            {
                a aVar2 = null;
            }
        };
        f13054e = mVar;
        f13055f = new m[]{aVar, mVar};
    }

    private m(String str, int i6) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f13055f.clone();
    }

    /* synthetic */ m(String str, int i6, a aVar) {
        this(str, i6);
    }
}
