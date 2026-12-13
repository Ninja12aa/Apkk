package H1;

import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final String f2544a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2545b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2546c;

    /* renamed from: d, reason: collision with root package name */
    public int f2547d;

    /* renamed from: e, reason: collision with root package name */
    public String f2548e;

    public H(int i9, int i10) {
        this(Integer.MIN_VALUE, i9, i10);
    }

    public final void a() {
        int i9 = this.f2547d;
        this.f2547d = i9 == Integer.MIN_VALUE ? this.f2545b : i9 + this.f2546c;
        this.f2548e = this.f2544a + this.f2547d;
    }

    public final void b() {
        if (this.f2547d == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public H(int i9, int i10, int i11) {
        String str;
        if (i9 != Integer.MIN_VALUE) {
            str = i9 + "/";
        } else {
            str = StringUtils.EMPTY;
        }
        this.f2544a = str;
        this.f2545b = i10;
        this.f2546c = i11;
        this.f2547d = Integer.MIN_VALUE;
        this.f2548e = StringUtils.EMPTY;
    }
}
