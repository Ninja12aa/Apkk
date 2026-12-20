package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FieldInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2427u implements Comparable<C2427u> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Field f21379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final FieldType f21380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class<?> f21381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Field f21383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f21384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f21385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f21386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z f21387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Field f21388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Class<?> f21389k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f21390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C2432z.c f21391m;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.u$a */
    /* JADX INFO: compiled from: FieldInfo.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21392a;

        static {
            int[] iArr = new int[FieldType.values().length];
            f21392a = iArr;
            try {
                iArr[FieldType.MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21392a[FieldType.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21392a[FieldType.MESSAGE_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f21392a[FieldType.GROUP_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private C2427u(Field field, int i10, FieldType fieldType, Class<?> cls, Field field2, int i11, boolean z10, boolean z11, Z z12, Class<?> cls2, Object obj, C2432z.c cVar, Field field3) {
        this.f21379a = field;
        this.f21380b = fieldType;
        this.f21381c = cls;
        this.f21382d = i10;
        this.f21383e = field2;
        this.f21384f = i11;
        this.f21385g = z10;
        this.f21386h = z11;
        this.f21387i = z12;
        this.f21389k = cls2;
        this.f21390l = obj;
        this.f21391m = cVar;
        this.f21388j = field3;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2427u c2427u) {
        return this.f21382d - c2427u.f21382d;
    }
}
