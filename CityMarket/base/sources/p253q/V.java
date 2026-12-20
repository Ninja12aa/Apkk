package p253q;

/* JADX INFO: compiled from: RtlSpacingHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34694a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f34695b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34696c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34697d = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34698e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34699f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34700g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34701h = false;

    public final void a(int i10, int i11) {
        this.f34696c = i10;
        this.f34697d = i11;
        this.f34701h = true;
        if (this.f34700g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f34694a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f34695b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f34694a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f34695b = i11;
        }
    }
}
