package j$.time.format;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class e implements f {

    /* renamed from: a, reason: collision with root package name */
    public final f[] f12212a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12213b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e(List list, boolean z6) {
        this((f[]) r2.toArray(new f[r2.size()]), z6);
        ArrayList arrayList = (ArrayList) list;
    }

    public e(f[] fVarArr, boolean z6) {
        this.f12212a = fVarArr;
        this.f12213b = z6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
    
        if (r2 != false) goto L11;
     */
    @Override // j$.time.format.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(p pVar, StringBuilder sb) {
        int length = sb.length();
        boolean z6 = this.f12213b;
        if (z6) {
            pVar.f12245c++;
        }
        try {
            for (f fVar : this.f12212a) {
                if (!fVar.h(pVar, sb)) {
                    sb.setLength(length);
                }
            }
        } finally {
            if (z6) {
                pVar.f12245c--;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        f[] fVarArr = this.f12212a;
        if (fVarArr != null) {
            boolean z6 = this.f12213b;
            sb.append(z6 ? "[" : "(");
            for (f fVar : fVarArr) {
                sb.append(fVar);
            }
            sb.append(z6 ? "]" : ")");
        }
        return sb.toString();
    }
}
