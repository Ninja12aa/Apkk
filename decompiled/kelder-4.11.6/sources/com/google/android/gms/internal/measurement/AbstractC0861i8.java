package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.i8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0861i8 {

    /* renamed from: f, reason: collision with root package name */
    public static final C0851h8 f7385f;

    /* renamed from: h, reason: collision with root package name */
    public static final C0851h8 f7387h;

    /* renamed from: a, reason: collision with root package name */
    public static final r8 f7380a = new r8("cause", Throwable.class, false, false);

    /* renamed from: b, reason: collision with root package name */
    public static final r8 f7381b = new r8("ratelimit_count", Integer.class, false, false);

    /* renamed from: c, reason: collision with root package name */
    public static final r8 f7382c = new r8("sampling_count", Integer.class, false, false);

    /* renamed from: d, reason: collision with root package name */
    public static final r8 f7383d = new r8("ratelimit_period", AbstractC0801c8.class, false, false);

    /* renamed from: e, reason: collision with root package name */
    public static final r8 f7384e = new r8("skipped", Integer.class, false, false);

    /* renamed from: g, reason: collision with root package name */
    public static final r8 f7386g = new r8("forced", Boolean.class, false, false);

    /* renamed from: i, reason: collision with root package name */
    public static final r8 f7388i = new r8("stack_size", y8.class, false, false);

    static {
        boolean z2 = true;
        f7385f = new C0851h8("group_by", Object.class, z2, z2, 0);
        f7387h = new C0851h8("tags", C0991x.class, false, z2, 1);
    }
}
