package t;

import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class i extends e implements h {

    /* renamed from: w0, reason: collision with root package name */
    public e[] f34203w0 = new e[4];

    /* renamed from: x0, reason: collision with root package name */
    public int f34204x0 = 0;

    @Override // t.h
    public void a(f fVar) {
    }

    @Override // t.h
    public void b() {
        this.f34204x0 = 0;
        Arrays.fill(this.f34203w0, (Object) null);
    }

    @Override // t.h
    public void c(e eVar) {
        if (eVar == this || eVar == null) {
            return;
        }
        int i10 = this.f34204x0 + 1;
        e[] eVarArr = this.f34203w0;
        if (i10 > eVarArr.length) {
            this.f34203w0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
        }
        e[] eVarArr2 = this.f34203w0;
        int i11 = this.f34204x0;
        eVarArr2[i11] = eVar;
        this.f34204x0 = i11 + 1;
    }
}
