package n;

import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.analyzer.m;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i extends e implements Helper {
    public e[] L0 = new e[4];
    public int M0 = 0;

    @Override // androidx.constraintlayout.core.widgets.Helper
    public void b(e eVar) {
        if (eVar != this && eVar != null) {
            int i6 = this.M0 + 1;
            e[] eVarArr = this.L0;
            if (i6 > eVarArr.length) {
                this.L0 = (e[]) Arrays.copyOf(eVarArr, eVarArr.length * 2);
            }
            e[] eVarArr2 = this.L0;
            int i7 = this.M0;
            eVarArr2[i7] = eVar;
            this.M0 = i7 + 1;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.Helper
    public void c() {
        this.M0 = 0;
        Arrays.fill(this.L0, (Object) null);
    }

    public void r1(ArrayList arrayList, int i6, m mVar) {
        for (int i7 = 0; i7 < this.M0; i7++) {
            mVar.a(this.L0[i7]);
        }
        for (int i8 = 0; i8 < this.M0; i8++) {
            androidx.constraintlayout.core.widgets.analyzer.g.a(this.L0[i8], i6, arrayList, mVar);
        }
    }

    public int s1(int i6) {
        int i7;
        int i8;
        for (int i9 = 0; i9 < this.M0; i9++) {
            e eVar = this.L0[i9];
            if (i6 == 0 && (i8 = eVar.I0) != -1) {
                return i8;
            }
            if (i6 == 1 && (i7 = eVar.J0) != -1) {
                return i7;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.widgets.Helper
    public void a(f fVar) {
    }
}
