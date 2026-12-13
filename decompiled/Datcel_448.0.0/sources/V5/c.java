package V5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f7057a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f7058b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f7059c;

    /* renamed from: d, reason: collision with root package name */
    public static final c f7060d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f7061e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f7062f;

    /* renamed from: t, reason: collision with root package name */
    public static final c f7063t;

    /* renamed from: u, reason: collision with root package name */
    public static final c f7064u;

    /* renamed from: v, reason: collision with root package name */
    public static final c f7065v;

    /* renamed from: w, reason: collision with root package name */
    public static final c f7066w;

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ c[] f7067x;

    /* JADX INFO: Fake field, exist only in values array */
    c EF0;

    static {
        c cVar = new c("OTHER", 0);
        c cVar2 = new c("PURE_BARCODE", 1);
        f7057a = cVar2;
        c cVar3 = new c("POSSIBLE_FORMATS", 2);
        f7058b = cVar3;
        c cVar4 = new c("TRY_HARDER", 3);
        f7059c = cVar4;
        c cVar5 = new c("CHARACTER_SET", 4);
        f7060d = cVar5;
        c cVar6 = new c("ALLOWED_LENGTHS", 5);
        f7061e = cVar6;
        c cVar7 = new c("ASSUME_CODE_39_CHECK_DIGIT", 6);
        f7062f = cVar7;
        c cVar8 = new c("ASSUME_GS1", 7);
        f7063t = cVar8;
        c cVar9 = new c("RETURN_CODABAR_START_END", 8);
        f7064u = cVar9;
        c cVar10 = new c("NEED_RESULT_POINT_CALLBACK", 9);
        f7065v = cVar10;
        c cVar11 = new c("ALLOWED_EAN_EXTENSIONS", 10);
        f7066w = cVar11;
        f7067x = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f7067x.clone();
    }
}
