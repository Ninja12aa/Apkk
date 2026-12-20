package com.google.android.gms.internal.measurement;

import androidx.datastore.preferences.protobuf.C1443e;
import com.google.common.collect.AbstractC2396u;
import com.google.common.collect.AbstractC2397v;
import com.google.common.collect.AbstractC2398w;
import com.google.common.collect.C2385i;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.bd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1580bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17912a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC1754m1 f17914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.common.collect.W f17915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1563ad f17916e;

    private C1580bd(C1631ed c1631ed, C1563ad c1563ad) {
        C1631ed.G().equals(c1631ed);
        this.f17913b = c1631ed.y();
        this.f17914c = c1631ed.z();
        int i10 = AbstractC2397v.f20891c;
        Object[] objArr = com.google.common.collect.X.f20820i;
        int iD = c1631ed.D() + 3;
        C2385i.b(iD, "expectedSize");
        AbstractC2396u.a aVar = new AbstractC2396u.a(iD);
        for (C1665gd c1665gd : c1631ed.C()) {
            int iM = c1665gd.M();
            int i11 = iM - 1;
            if (iM == 0) {
                throw null;
            }
            if (i11 == 0) {
                aVar.b(c1665gd.y(), Long.valueOf(c1665gd.z()));
            } else if (i11 == 1) {
                aVar.b(c1665gd.y(), Boolean.valueOf(c1665gd.A()));
            } else if (i11 == 2) {
                aVar.b(c1665gd.y(), Double.valueOf(c1665gd.B()));
            } else if (i11 == 3) {
                aVar.b(c1665gd.y(), c1665gd.C());
            } else if (i11 == 4) {
                aVar.b(c1665gd.y(), c1665gd.D().q());
            }
        }
        aVar.b("__phenotype_server_token", c1631ed.A());
        aVar.b("__phenotype_snapshot_token", c1631ed.y());
        aVar.b("__phenotype_configuration_version", Long.valueOf(c1631ed.B()));
        this.f17915d = aVar.a(false);
        this.f17916e = c1563ad;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x027e  */
    /* JADX WARN: Code duplicated, block: B:117:0x0281  */
    /* JADX WARN: Code duplicated, block: B:120:0x0287  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:124:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:127:0x02be  */
    /* JADX WARN: Code duplicated, block: B:128:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:130:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:185:0x030c A[SYNTHETIC] */
    private C1580bd(C1764mb c1764mb, C1563ad c1563ad) {
        com.google.common.collect.W wA;
        HashMap map;
        long j10;
        String str;
        C1646fb c1646fb = c1764mb.f18162a;
        c1646fb.getClass();
        boolean zIsEmpty = c1646fb.f18014a.isEmpty();
        C1561ab c1561ab = c1764mb.f18163b;
        if (zIsEmpty) {
            C1561ab.F().equals(c1561ab);
        }
        this.f17913b = c1561ab.y();
        this.f17914c = c1561ab.z();
        c1561ab.getClass();
        c1561ab.getClass();
        Map mapD = c1561ab.C() == 0 ? null : c1561ab.D();
        if (mapD != null) {
            Set setKeySet = mapD.keySet();
            if (!(setKeySet instanceof AbstractC2397v) || (setKeySet instanceof SortedSet) || ((AbstractC2397v) setKeySet).g()) {
                Object[] array = setKeySet.toArray();
                AbstractC2397v.p(array.length, array);
            }
        } else {
            Object[] objArr = com.google.common.collect.X.f20820i;
        }
        C1646fb c1646fb2 = c1764mb.f18162a;
        if (c1646fb2 == null) {
            try {
                C1612db c1612dbA = C1612db.a();
                try {
                    throw null;
                } catch (Throwable th) {
                    try {
                        c1612dbA.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException e10) {
                throw new IllegalStateException("Failed to inflate raw flags", e10);
            }
        }
        int i10 = 0;
        if (c1561ab.C() > 0) {
            Collection<Ta> collectionValues = c1561ab.D().values();
            if (collectionValues == null) {
                wA = com.google.common.collect.W.f20806g;
            } else {
                AbstractC2396u.a aVar = new AbstractC2396u.a();
                for (Ta ta2 : collectionValues) {
                    int iN = ta2.N();
                    int i11 = iN - 1;
                    if (iN == 0) {
                        throw null;
                    }
                    if (i11 == 0) {
                        aVar.b(ta2.y(), Long.valueOf(ta2.z()));
                    } else if (i11 == 1) {
                        aVar.b(ta2.y(), Boolean.valueOf(ta2.A()));
                    } else if (i11 == 2) {
                        aVar.b(ta2.y(), Double.valueOf(ta2.B()));
                    } else if (i11 == 3) {
                        aVar.b(ta2.y(), ta2.C());
                    } else {
                        if (i11 != 4) {
                            throw new IllegalStateException("Could not serialize Flag for override: ".concat(String.valueOf(ta2.y())));
                        }
                        aVar.b(ta2.y(), ta2.D().q());
                    }
                }
                wA = aVar.a(false);
            }
            if (!wA.isEmpty()) {
                HashMap map2 = new HashMap(wA);
                AbstractC2398w.a aVar2 = new AbstractC2398w.a(com.google.common.collect.Q.f20773a);
                com.google.common.collect.l0<E> it = c1646fb2.f18014a.iterator();
                while (it.hasNext()) {
                    C1629eb c1629eb = (C1629eb) it.next();
                    String str2 = c1629eb.f17987b;
                    long j11 = c1629eb.f17986a;
                    Object objRemove = map2.remove(str2 == null ? Long.toString(j11) : str2);
                    if (objRemove == null) {
                        aVar2.f(c1629eb);
                    } else if (objRemove instanceof String) {
                        aVar2.f(new C1629eb(c1629eb.f17986a, c1629eb.f17987b, 4, 0L, objRemove));
                    } else if (objRemove instanceof byte[]) {
                        aVar2.f(new C1629eb(c1629eb.f17986a, c1629eb.f17987b, 5, 0L, objRemove));
                    } else if (objRemove instanceof Boolean) {
                        aVar2.f(new C1629eb(c1629eb.f17986a, c1629eb.f17987b, ((Boolean) objRemove).booleanValue() ? 1 : 0, 0L, null));
                    } else if (objRemove instanceof Long) {
                        aVar2.f(new C1629eb(c1629eb.f17986a, c1629eb.f17987b, 2, ((Long) objRemove).longValue(), null));
                    } else {
                        if (!(objRemove instanceof Double)) {
                            String string = c1629eb.f17987b;
                            string = string == null ? Long.toString(j11) : string;
                            String string2 = objRemove.toString();
                            throw new IllegalStateException(C1443e.o(new StringBuilder(p183l7.i.e(46, string) + string2.length()), "Cannot serialize override for existing flag ", string, ": ", string2));
                        }
                        aVar2.f(new C1629eb(c1629eb.f17986a, c1629eb.f17987b, 3, Double.doubleToRawLongBits(((Double) objRemove).doubleValue()), null));
                    }
                }
                for (String str3 : map2.keySet()) {
                    Object obj = map2.get(str3);
                    int length = str3.length();
                    if (length > 19 || length == 0) {
                        map = map2;
                    } else {
                        map = map2;
                        long jCharAt = str3.charAt(i10) - '0';
                        if (jCharAt >= 1 && jCharAt <= 9) {
                            int i12 = 1;
                            while (true) {
                                if (i12 >= length) {
                                    if (jCharAt >= 0 && jCharAt <= 2305843009213693951L) {
                                        j10 = jCharAt;
                                        break;
                                    }
                                    break;
                                }
                                int iCharAt = str3.charAt(i12) - '0';
                                if (!((iCharAt < 0) | (iCharAt > 9))) {
                                    jCharAt = (jCharAt * 10) + ((long) iCharAt);
                                    i12++;
                                }
                            }
                        }
                        if (j10 == 0) {
                            str = str3;
                        } else {
                            str = null;
                        }
                        if (obj instanceof String) {
                            aVar2.f(new C1629eb(j10, str, 4, 0L, obj));
                        } else if (obj instanceof byte[]) {
                            aVar2.f(new C1629eb(j10, str, 5, 0L, obj));
                        } else if (obj instanceof Boolean) {
                            aVar2.f(new C1629eb(j10, str, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                        } else if (obj instanceof Long) {
                            aVar2.f(new C1629eb(j10, str, 2, ((Long) obj).longValue(), null));
                        } else {
                            if (obj instanceof Double) {
                                String strValueOf = String.valueOf(obj);
                                throw new IllegalStateException(C1443e.o(new StringBuilder(str3.length() + 28 + strValueOf.length()), "Cannot serialize override ", str3, ": ", strValueOf));
                            }
                            aVar2.f(new C1629eb(j10, str, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                        }
                        map2 = map;
                        i10 = 0;
                    }
                    j10 = 0;
                    if (j10 == 0) {
                        str = str3;
                    } else {
                        str = null;
                    }
                    if (obj instanceof String) {
                        aVar2.f(new C1629eb(j10, str, 4, 0L, obj));
                    } else if (obj instanceof byte[]) {
                        aVar2.f(new C1629eb(j10, str, 5, 0L, obj));
                    } else if (obj instanceof Boolean) {
                        aVar2.f(new C1629eb(j10, str, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
                    } else if (obj instanceof Long) {
                        aVar2.f(new C1629eb(j10, str, 2, ((Long) obj).longValue(), null));
                    } else {
                        if (obj instanceof Double) {
                            String strValueOf2 = String.valueOf(obj);
                            throw new IllegalStateException(C1443e.o(new StringBuilder(str3.length() + 28 + strValueOf2.length()), "Cannot serialize override ", str3, ": ", strValueOf2));
                        }
                        aVar2.f(new C1629eb(j10, str, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
                    }
                    map2 = map;
                    i10 = 0;
                }
                c1646fb2 = new C1646fb(aVar2.g());
            }
        }
        AbstractC2398w abstractC2398w = c1646fb2.f18014a;
        int size = abstractC2398w.size() + 3;
        C2385i.b(size, "expectedSize");
        AbstractC2396u.a aVar3 = new AbstractC2396u.a(size);
        com.google.common.collect.l0<E> it2 = abstractC2398w.iterator();
        while (it2.hasNext()) {
            C1629eb c1629eb2 = (C1629eb) it2.next();
            String string3 = c1629eb2.f17987b;
            if (string3 == null) {
                string3 = Long.toString(c1629eb2.f17986a);
            }
            aVar3.b(string3, c1629eb2.a());
        }
        aVar3.b("__phenotype_server_token", c1561ab.A());
        aVar3.b("__phenotype_snapshot_token", c1561ab.y());
        aVar3.b("__phenotype_configuration_version", Long.valueOf(c1561ab.B()));
        this.f17915d = aVar3.a(false);
        this.f17916e = c1563ad;
    }

    public static C1580bd a(C1631ed c1631ed, C1563ad c1563ad) {
        return new C1580bd(c1631ed, c1563ad);
    }

    public static C1580bd b(C1631ed c1631ed, C1580bd c1580bd) {
        return new C1580bd(c1631ed, c1580bd.f17916e);
    }

    public static C1580bd c(C1764mb c1764mb, C1563ad c1563ad) {
        return new C1580bd(c1764mb, c1563ad);
    }
}
