package j$.time.format;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public final class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final e[] f10593a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f10594b;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d(List list, boolean z3) {
        this((e[]) r2.toArray(new e[r2.size()]), z3);
        ArrayList arrayList = (ArrayList) list;
    }

    public d(e[] eVarArr, boolean z3) {
        this.f10593a = eVarArr;
        this.f10594b = z3;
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
    @Override // j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(s sVar, StringBuilder sb) {
        int length = sb.length();
        boolean z3 = this.f10594b;
        if (z3) {
            sVar.f10638c++;
        }
        try {
            for (e eVar : this.f10593a) {
                if (!eVar.s(sVar, sb)) {
                    sb.setLength(length);
                }
            }
        } finally {
            if (z3) {
                sVar.f10638c--;
            }
        }
    }

    @Override // j$.time.format.e
    public final int A(p pVar, CharSequence charSequence, int i6) {
        boolean z3 = this.f10594b;
        e[] eVarArr = this.f10593a;
        int i7 = 0;
        if (z3) {
            ArrayList arrayList = pVar.f10631d;
            w c6 = pVar.c();
            c6.getClass();
            w wVar = new w();
            ((HashMap) wVar.f10642a).putAll(c6.f10642a);
            wVar.f10643b = c6.f10643b;
            wVar.f10644c = c6.f10644c;
            wVar.f10645d = c6.f10645d;
            arrayList.add(wVar);
            int length = eVarArr.length;
            int i8 = i6;
            while (i7 < length) {
                i8 = eVarArr[i7].A(pVar, charSequence, i8);
                if (i8 < 0) {
                    pVar.f10631d.remove(r8.size() - 1);
                    return i6;
                }
                i7++;
            }
            pVar.f10631d.remove(r8.size() - 2);
            return i8;
        }
        int length2 = eVarArr.length;
        while (i7 < length2) {
            i6 = eVarArr[i7].A(pVar, charSequence, i6);
            if (i6 < 0) {
                return i6;
            }
            i7++;
        }
        return i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        e[] eVarArr = this.f10593a;
        if (eVarArr != null) {
            boolean z3 = this.f10594b;
            sb.append(z3 ? "[" : "(");
            for (e eVar : eVarArr) {
                sb.append(eVar);
            }
            sb.append(z3 ? "]" : ")");
        }
        return sb.toString();
    }
}
