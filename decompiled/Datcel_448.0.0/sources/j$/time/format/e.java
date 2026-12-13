package j$.time.format;

import java.util.ArrayList;

/* loaded from: classes2.dex */
final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    private final f[] f13103a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13104b;

    e(ArrayList arrayList, boolean z8) {
        this((f[]) arrayList.toArray(new f[arrayList.size()]), z8);
    }

    e(f[] fVarArr, boolean z8) {
        this.f13103a = fVarArr;
        this.f13104b = z8;
    }

    public final e a() {
        return !this.f13104b ? this : new e(this.f13103a, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001a, code lost:
    
        r9.setLength(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0022, code lost:
    
        return true;
     */
    @Override // j$.time.format.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(t tVar, StringBuilder sb) {
        int length = sb.length();
        boolean z8 = this.f13104b;
        if (z8) {
            tVar.g();
        }
        try {
            f[] fVarArr = this.f13103a;
            int length2 = fVarArr.length;
            int i9 = 0;
            while (true) {
                if (i9 < length2) {
                    if (!fVarArr[i9].q(tVar, sb)) {
                        break;
                    }
                    i9++;
                } else if (z8) {
                    tVar.a();
                }
            }
            return true;
        } finally {
            if (z8) {
                tVar.a();
            }
        }
    }

    @Override // j$.time.format.f
    public final int s(q qVar, CharSequence charSequence, int i9) {
        boolean z8 = this.f13104b;
        f[] fVarArr = this.f13103a;
        if (z8) {
            qVar.q();
            int i10 = i9;
            for (f fVar : fVarArr) {
                i10 = fVar.s(qVar, charSequence, i10);
                if (i10 < 0) {
                    qVar.e(false);
                    return i9;
                }
            }
            qVar.e(true);
            return i10;
        }
        for (f fVar2 : fVarArr) {
            i9 = fVar2.s(qVar, charSequence, i9);
            if (i9 < 0) {
                return i9;
            }
        }
        return i9;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        f[] fVarArr = this.f13103a;
        if (fVarArr != null) {
            boolean z8 = this.f13104b;
            sb.append(z8 ? "[" : "(");
            for (f fVar : fVarArr) {
                sb.append(fVar);
            }
            sb.append(z8 ? "]" : ")");
        }
        return sb.toString();
    }
}
