package V5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f7093a;

    /* renamed from: b, reason: collision with root package name */
    public static final n f7094b;

    /* renamed from: c, reason: collision with root package name */
    public static final n f7095c;

    /* renamed from: d, reason: collision with root package name */
    public static final n f7096d;

    /* renamed from: e, reason: collision with root package name */
    public static final n f7097e;

    /* renamed from: f, reason: collision with root package name */
    public static final n f7098f;

    /* renamed from: t, reason: collision with root package name */
    public static final n f7099t;

    /* renamed from: u, reason: collision with root package name */
    public static final n f7100u;

    /* renamed from: v, reason: collision with root package name */
    public static final n f7101v;

    /* renamed from: w, reason: collision with root package name */
    public static final n f7102w;

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ n[] f7103x;

    /* JADX INFO: Fake field, exist only in values array */
    n EF0;

    static {
        n nVar = new n("OTHER", 0);
        n nVar2 = new n("ORIENTATION", 1);
        f7093a = nVar2;
        n nVar3 = new n("BYTE_SEGMENTS", 2);
        f7094b = nVar3;
        n nVar4 = new n("ERROR_CORRECTION_LEVEL", 3);
        f7095c = nVar4;
        n nVar5 = new n("ISSUE_NUMBER", 4);
        f7096d = nVar5;
        n nVar6 = new n("SUGGESTED_PRICE", 5);
        f7097e = nVar6;
        n nVar7 = new n("POSSIBLE_COUNTRY", 6);
        f7098f = nVar7;
        n nVar8 = new n("UPC_EAN_EXTENSION", 7);
        f7099t = nVar8;
        n nVar9 = new n("PDF417_EXTRA_METADATA", 8);
        f7100u = nVar9;
        n nVar10 = new n("STRUCTURED_APPEND_SEQUENCE", 9);
        f7101v = nVar10;
        n nVar11 = new n("STRUCTURED_APPEND_PARITY", 10);
        f7102w = nVar11;
        f7103x = new n[]{nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8, nVar9, nVar10, nVar11};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f7103x.clone();
    }
}
