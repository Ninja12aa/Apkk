package c6;

import android.content.Intent;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: d, reason: collision with root package name */
    public static final a f5767d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f5768e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f5769f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f5770g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f5771h;

    /* renamed from: i, reason: collision with root package name */
    public static final a f5772i;

    /* renamed from: j, reason: collision with root package name */
    public static final a f5773j;

    /* renamed from: k, reason: collision with root package name */
    public static final a f5774k;

    /* renamed from: l, reason: collision with root package name */
    public static final a f5775l;

    /* renamed from: a, reason: collision with root package name */
    private final int f5776a;

    /* renamed from: b, reason: collision with root package name */
    protected final String f5777b;

    /* renamed from: c, reason: collision with root package name */
    protected final b f5778c;

    static {
        b bVar = b.Image;
        f5767d = new f(701, "android.media.action.IMAGE_CAPTURE", bVar);
        b bVar2 = b.Video;
        f5768e = new f(702, "android.media.action.VIDEO_CAPTURE", bVar2);
        b bVar3 = b.Audio;
        f5769f = new f(703, "android.provider.MediaStore.RECORD_SOUND", bVar3);
        f5770g = new c(801, bVar);
        f5771h = new c(802, bVar2);
        f5772i = new c(803, bVar3);
        f5773j = new e(801, bVar);
        f5774k = new e(802, bVar2);
        f5775l = new e(803, bVar3);
    }

    protected a(int i10, b bVar) {
        this.f5776a = i10;
        this.f5777b = bVar.c();
        this.f5778c = bVar;
    }

    public static a c(int i10) {
        return new g(i10);
    }

    public static boolean g(int i10) {
        return i10 == 701 || i10 == 702 || i10 == 703 || i10 == 801 || i10 == 802 || i10 == 803;
    }

    public Intent a() {
        Intent intent = new Intent(d());
        intent.addFlags(524288);
        return intent;
    }

    protected Boolean b() {
        if (!e.c.d()) {
            return Boolean.FALSE;
        }
        b bVar = this.f5778c;
        return Boolean.valueOf(bVar == b.Image || bVar == b.Video);
    }

    public abstract String d();

    protected int e() {
        return 2;
    }

    public final int f() {
        return this.f5776a;
    }
}
