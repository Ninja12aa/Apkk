package j4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: b, reason: collision with root package name */
    public static final m f13050b;

    /* renamed from: e, reason: collision with root package name */
    public static final m f13051e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ m[] f13052f;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    enum a extends m {
        a(String str, int i6) {
            super(str, i6, null);
        }
    }

    static {
        a aVar = new a("DEFAULT", 0);
        f13050b = aVar;
        m mVar = new m("STRING", 1) { // from class: j4.m.b
            {
                a aVar2 = null;
            }
        };
        f13051e = mVar;
        f13052f = new m[]{aVar, mVar};
    }

    private m(String str, int i6) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f13052f.clone();
    }

    /* synthetic */ m(String str, int i6, a aVar) {
        this(str, i6);
    }
}
