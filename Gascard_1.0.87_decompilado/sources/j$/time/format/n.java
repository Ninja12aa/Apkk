package j$.time.format;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes2.dex */
public final class n implements e {

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.q f10618a;

    /* renamed from: b, reason: collision with root package name */
    public final z f10619b;

    /* renamed from: c, reason: collision with root package name */
    public final a f10620c;

    /* renamed from: d, reason: collision with root package name */
    public volatile h f10621d;

    public n(j$.time.temporal.q qVar, z zVar, a aVar) {
        this.f10618a = qVar;
        this.f10619b = zVar;
        this.f10620c = aVar;
    }

    @Override // j$.time.format.e
    public final boolean s(s sVar, StringBuilder sb) {
        String b6;
        Long a6 = sVar.a(this.f10618a);
        DateTimeFormatter dateTimeFormatter = sVar.f10637b;
        if (a6 == null) {
            return false;
        }
        j$.time.chrono.l lVar = (j$.time.chrono.l) sVar.f10636a.b(j$.time.temporal.r.f10710b);
        if (lVar == null || lVar == j$.time.chrono.s.f10562c) {
            a aVar = this.f10620c;
            long longValue = a6.longValue();
            z zVar = this.f10619b;
            Locale locale = dateTimeFormatter.f10585b;
            b6 = aVar.f10590a.b(longValue, zVar);
        } else {
            a aVar2 = this.f10620c;
            long longValue2 = a6.longValue();
            z zVar2 = this.f10619b;
            Locale locale2 = dateTimeFormatter.f10585b;
            b6 = aVar2.f10590a.b(longValue2, zVar2);
        }
        if (b6 != null) {
            sb.append(b6);
            return true;
        }
        if (this.f10621d == null) {
            this.f10621d = new h(this.f10618a, 1, 19, y.NORMAL);
        }
        return this.f10621d.s(sVar, sb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (r8 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
    
        if (r8.hasNext() == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        r9 = (java.util.Map.Entry) r8.next();
        r1 = (java.lang.String) r9.getKey();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r11.g(r1, 0, r12, r13, r1.length()) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009c, code lost:
    
        return r11.f(r10.f10618a, ((java.lang.Long) r9.getValue()).longValue(), r13, r1.length() + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009f, code lost:
    
        if (r6 != j$.time.temporal.a.ERA) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a3, code lost:
    
        if (r11.f10630c != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a5, code lost:
    
        r6 = r7.z().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b1, code lost:
    
        if (r6.hasNext() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
    
        r1 = ((j$.time.chrono.m) r6.next()).toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
    
        if (r11.g(r1, 0, r12, r13, r1.length()) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e0, code lost:
    
        return r11.f(r10.f10618a, r7.getValue(), r13, r1.length() + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e3, code lost:
    
        if (r11.f10630c == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e6, code lost:
    
        return ~r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e9, code lost:
    
        if (r10.f10621d != null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00eb, code lost:
    
        r10.f10621d = new j$.time.format.h(r10.f10618a, 1, 19, j$.time.format.y.NORMAL);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ff, code lost:
    
        return r10.f10621d.A(r11, r12, r13);
     */
    @Override // j$.time.format.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int A(p pVar, CharSequence charSequence, int i6) {
        a aVar = this.f10620c;
        j$.time.temporal.q qVar = this.f10618a;
        int length = charSequence.length();
        if (i6 >= 0 && i6 <= length) {
            boolean z3 = pVar.f10630c;
            DateTimeFormatter dateTimeFormatter = pVar.f10628a;
            Iterator it = null;
            z zVar = z3 ? this.f10619b : null;
            j$.time.chrono.l lVar = pVar.c().f10644c;
            if (lVar == null && (lVar = pVar.f10628a.f10588e) == null) {
                lVar = j$.time.chrono.s.f10562c;
            }
            if (lVar == null || lVar == j$.time.chrono.s.f10562c) {
                Locale locale = dateTimeFormatter.f10585b;
                List list = (List) ((HashMap) ((Map) aVar.f10590a.f10640b)).get(zVar);
                it = list != null ? list.iterator() : null;
            } else {
                Locale locale2 = dateTimeFormatter.f10585b;
                List list2 = (List) ((HashMap) ((Map) aVar.f10590a.f10640b)).get(zVar);
                if (list2 != null) {
                    it = list2.iterator();
                }
            }
            Iterator it2 = it;
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    public final String toString() {
        z zVar = z.FULL;
        j$.time.temporal.q qVar = this.f10618a;
        z zVar2 = this.f10619b;
        if (zVar2 == zVar) {
            return "Text(" + qVar + ")";
        }
        return "Text(" + qVar + "," + zVar2 + ")";
    }
}
