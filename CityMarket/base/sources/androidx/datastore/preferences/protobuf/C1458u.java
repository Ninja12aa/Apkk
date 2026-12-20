package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1458u implements Comparable<C1458u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f14812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FieldType f14813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f14814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Field f14816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14819h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z f14820i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Field f14821j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Class<?> f14822k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f14823l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1463z.c f14824m;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.u$a */
    /* JADX INFO: compiled from: FieldInfo.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14825a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f14825a = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14825a[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14825a[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14825a[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private C1458u(Field field, int i10, FieldType fieldType, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, Z z12, Class<?> cls2, Object obj, C1463z.c cVar, Field field3) {
        this.f14812a = field;
        this.f14813b = fieldType;
        this.f14814c = cls;
        this.f14815d = i10;
        this.f14816e = field2;
        this.f14817f = i11;
        this.f14818g = z10;
        this.f14819h = z11;
        this.f14820i = z12;
        this.f14822k = cls2;
        this.f14823l = obj;
        this.f14824m = cVar;
        this.f14821j = field3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1458u c1458u) {
        return this.f14815d - c1458u.f14815d;
    }
}
