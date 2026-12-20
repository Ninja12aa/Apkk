package pb;

/* loaded from: classes3.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    public short f32828a;

    /* renamed from: b, reason: collision with root package name */
    public String f32829b;

    /* renamed from: c, reason: collision with root package name */
    public String[] f32830c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f32831d;

    /* renamed from: e, reason: collision with root package name */
    public short f32832e;

    /* renamed from: f, reason: collision with root package name */
    public String f32833f;

    /* renamed from: g, reason: collision with root package name */
    public String f32834g;

    /* renamed from: h, reason: collision with root package name */
    public org.apache.xerces.impl.dv.d f32835h;

    public void a() {
        this.f32828a = (short) -1;
        this.f32829b = null;
        this.f32830c = null;
        this.f32831d = false;
        this.f32832e = (short) -1;
        this.f32833f = null;
        this.f32834g = null;
        this.f32835h = null;
    }

    public void b(r rVar) {
        this.f32828a = rVar.f32828a;
        this.f32829b = rVar.f32829b;
        String[] strArr = rVar.f32830c;
        if (strArr == null || strArr.length <= 0) {
            this.f32830c = null;
        } else {
            String[] strArr2 = new String[strArr.length];
            this.f32830c = strArr2;
            System.arraycopy(rVar.f32830c, 0, strArr2, 0, strArr2.length);
        }
        this.f32831d = rVar.f32831d;
        this.f32832e = rVar.f32832e;
        this.f32833f = rVar.f32833f;
        this.f32834g = rVar.f32834g;
        this.f32835h = rVar.f32835h;
    }

    public void c(short s10, String str, String[] strArr, boolean z10, short s11, String str2, String str3, org.apache.xerces.impl.dv.d dVar) {
        this.f32828a = s10;
        this.f32829b = str;
        if (strArr == null || strArr.length <= 0) {
            this.f32830c = null;
        } else {
            String[] strArr2 = new String[strArr.length];
            this.f32830c = strArr2;
            System.arraycopy(strArr, 0, strArr2, 0, strArr2.length);
        }
        this.f32831d = z10;
        this.f32832e = s11;
        this.f32833f = str2;
        this.f32834g = str3;
        this.f32835h = dVar;
    }
}
