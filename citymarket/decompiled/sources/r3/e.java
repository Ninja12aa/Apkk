package r3;

import ha.q;
import ha.r;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import u3.g0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f33384a = new e();

    private e() {
    }

    public static final b a(b bVar) {
        aa.k.f(bVar, "entity");
        Iterable n02 = bVar.n0();
        if (!(n02 instanceof Collection) || !((Collection) n02).isEmpty()) {
            Iterator it = n02.iterator();
            while (it.hasNext()) {
                if (((g) it.next()).e()) {
                    Iterable n03 = bVar.n0();
                    ArrayList<g> arrayList = new ArrayList();
                    for (Object obj : n03) {
                        f d10 = ((g) obj).d();
                        if (d10 != null && d10.contains(bVar)) {
                            arrayList.add(obj);
                        }
                    }
                    b bVar2 = null;
                    for (g gVar : arrayList) {
                        gVar.d().y(bVar);
                        if (gVar.c() != null) {
                            for (Object obj2 : gVar.c().b0()) {
                                if (obj2 instanceof f) {
                                    f fVar = (f) obj2;
                                    if (fVar.D() != null && aa.k.a(fVar.D(), bVar.getDefinition())) {
                                        fVar.y(bVar);
                                    }
                                    if (fVar.D() == null && fVar.size() > 0 && aa.k.a(((b) fVar.get(0)).getDefinition(), bVar.getDefinition())) {
                                        fVar.y(bVar);
                                    }
                                }
                            }
                            b c10 = gVar.c();
                            aa.k.e(c10, "parentInfo.parent");
                            b a10 = a(c10);
                            if (bVar2 == null) {
                                bVar2 = a10;
                            }
                        }
                    }
                    return bVar2;
                }
            }
        }
        if (bVar.D().c() != null) {
            g0.f34465j.c("ParentInfo not root");
        }
        return bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003d, code lost:
    
        r1 = r10.n0().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0045, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x004d, code lost:
    
        if (r1.hasNext() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x004f, code lost:
    
        r2 = r1.next();
        r7 = (r3.g) r2;
        r8 = r7.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005a, code lost:
    
        if (r8 == null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0060, code lost:
    
        if (r8.contains(r10) == false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0062, code lost:
    
        r7 = r7.b();
        aa.k.e(r7, "it.memberName");
        r7 = ha.r.G(r0, c(r7), false, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0071, code lost:
    
        if (r7 == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
    
        r2 = (r3.g) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0077, code lost:
    
        if (r2 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0079, code lost:
    
        r11.add(0, java.lang.Integer.valueOf(r2.d().indexOf(r10)));
        r1 = r2.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ca, code lost:
    
        if (r1 != null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008d, code lost:
    
        r1 = r10.n0().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0099, code lost:
    
        if (r1.hasNext() == false) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x009b, code lost:
    
        r2 = r1.next();
        r7 = (r3.g) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a6, code lost:
    
        if (r7.e() == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ac, code lost:
    
        if (r7.d() != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ae, code lost:
    
        r7 = r7.b();
        aa.k.e(r7, "it.memberName");
        r7 = ha.r.G(r0, c(r7), false, 2, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00bd, code lost:
    
        if (r7 == false) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c1, code lost:
    
        r2 = (r3.g) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c3, code lost:
    
        if (r2 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c5, code lost:
    
        r6 = r2.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00c9, code lost:
    
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c0, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0074, code lost:
    
        r2 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final b b(b bVar, ArrayList arrayList, String str) {
        b bVar2;
        String substring;
        aa.k.f(bVar, "paramEntity");
        aa.k.f(arrayList, "childIndexes");
        aa.k.f(str, "childPath");
        String c10 = c(str);
        loop0: while (true) {
            Iterable n02 = bVar.n0();
            if ((n02 instanceof Collection) && ((Collection) n02).isEmpty()) {
                break;
            }
            Iterator it = n02.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                if (((g) it.next()).e()) {
                    break;
                }
            }
            bVar = bVar2;
        }
        int R = r.R(str, ".", 0, false, 6, null);
        if (R < 0) {
            substring = str;
        } else {
            substring = str.substring(0, R);
            aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        Locale locale = Locale.ROOT;
        aa.k.e(locale, "ROOT");
        String lowerCase = substring.toLowerCase(locale);
        aa.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Iterable<String> P = bVar.P();
        if (!(P instanceof Collection) || !((Collection) P).isEmpty()) {
            for (String str2 : P) {
                Locale locale2 = Locale.ROOT;
                aa.k.e(locale2, "ROOT");
                String lowerCase2 = str2.toLowerCase(locale2);
                aa.k.e(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                if (aa.k.a(lowerCase, lowerCase2)) {
                    break;
                }
            }
        }
        g0.f34465j.c("ParentInfo not root for " + str);
        return bVar;
    }

    private static final String c(String str) {
        String x10;
        StringBuilder sb2 = new StringBuilder();
        sb2.append('.');
        x10 = q.x(str, "&", "", false, 4, null);
        sb2.append(x10);
        sb2.append('.');
        String sb3 = sb2.toString();
        Locale locale = Locale.ROOT;
        aa.k.e(locale, "ROOT");
        String lowerCase = sb3.toLowerCase(locale);
        aa.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
