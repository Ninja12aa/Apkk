package V5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f7068a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f7069b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f7070c;

    /* renamed from: d, reason: collision with root package name */
    public static final d f7071d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f7072e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f7073f;

    static {
        d dVar = new d("ERROR_CORRECTION", 0);
        f7068a = dVar;
        d dVar2 = new d("CHARACTER_SET", 1);
        f7069b = dVar2;
        d dVar3 = new d("DATA_MATRIX_SHAPE", 2);
        d dVar4 = new d("MIN_SIZE", 3);
        d dVar5 = new d("MAX_SIZE", 4);
        d dVar6 = new d("MARGIN", 5);
        f7070c = dVar6;
        d dVar7 = new d("PDF417_COMPACT", 6);
        d dVar8 = new d("PDF417_COMPACTION", 7);
        d dVar9 = new d("PDF417_DIMENSIONS", 8);
        d dVar10 = new d("AZTEC_LAYERS", 9);
        d dVar11 = new d("QR_VERSION", 10);
        f7071d = dVar11;
        d dVar12 = new d("GS1_FORMAT", 11);
        f7072e = dVar12;
        f7073f = new d[]{dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f7073f.clone();
    }
}
