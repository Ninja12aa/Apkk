package i4;

import android.location.Location;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    private final h4.b f29280a;

    protected x(h4.b bVar) {
        this.f29280a = bVar;
    }

    private double b(m mVar, m mVar2) {
        Location.distanceBetween(mVar.b(), mVar.a(), mVar2.b(), mVar2.a(), new float[1]);
        return r0[0];
    }

    private n c(n nVar, m mVar) {
        d d10 = d(nVar.b().b(), nVar.a().b(), mVar.b());
        d d11 = d(nVar.b().a(), nVar.a().a(), mVar.a());
        return l(n(d10.b(), d11.b()), n(d10.a(), d11.a()));
    }

    private static d d(double d10, double d11, double d12) {
        if (d12 < d10) {
            d10 = d12 - (d11 - d12);
        } else if (d12 > d11) {
            d11 = (d12 - d10) + d12;
        } else {
            double d13 = d11 - d12;
            double d14 = d12 - d10;
            if (d13 < d14) {
                d11 = d12 + d14;
            } else {
                d10 = d12 - d13;
            }
        }
        return new d(d10, d11);
    }

    private n e(m mVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mVar);
        return m(arrayList);
    }

    private n g(m mVar, List list) {
        return c(m(list), mVar);
    }

    private m h(n nVar) {
        return n((nVar.b().b() + nVar.a().b()) / 2.0d, (nVar.b().a() + nVar.a().a()) / 2.0d);
    }

    private m j(m mVar, List list) {
        Iterator it = list.iterator();
        m mVar2 = null;
        double d10 = Double.MAX_VALUE;
        while (it.hasNext()) {
            m mVar3 = (m) it.next();
            double b10 = b(mVar, mVar3);
            if (b10 < d10) {
                mVar2 = mVar3;
                d10 = b10;
            }
        }
        return mVar2;
    }

    private m k(m mVar, double d10, double d11) {
        double d12 = d10 / 6371.01d;
        double sin = Math.sin(d12);
        double cos = Math.cos(d12);
        double radians = Math.toRadians(mVar.b());
        double radians2 = Math.toRadians(mVar.a());
        double cos2 = Math.cos(radians);
        double sin2 = Math.sin(radians);
        double asin = Math.asin((sin2 * cos) + (cos2 * sin * Math.cos(d11)));
        return n(Math.toDegrees(asin), Math.toDegrees(radians2 + Math.atan2(Math.sin(d11) * sin * cos2, cos - (sin2 * Math.sin(asin)))));
    }

    private m o(Location location) {
        if (location != null) {
            return n(location.getLatitude(), location.getLongitude());
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0060, code lost:
    
        if (r8 != null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n a(m mVar, List list, m mVar2, Double d10) {
        m o10;
        int t10;
        int i10;
        n nVar = null;
        if (this.f29280a.N() || this.f29280a.J()) {
            u3.p pVar = g0.f34464i;
            if (pVar != null) {
                o10 = o(pVar.b());
                ArrayList arrayList = new ArrayList();
                t10 = this.f29280a.t();
                if (t10 == 1 && o10 == null) {
                    t10 = 0;
                }
                int u10 = this.f29280a.u();
                i10 = (u10 == 1 || o10 != null) ? u10 : 0;
                if (t10 != 1) {
                    mVar2 = o10;
                } else if (t10 != 2 || mVar2 == null) {
                    mVar2 = null;
                }
                if (i10 != 0) {
                    if (i10 == 2 && mVar2 == null) {
                        if (list.size() <= 0) {
                        }
                    } else if (i10 == 1 && j(o10, list) != null) {
                        mVar = j(o10, list);
                        arrayList.add(mVar);
                    }
                    if (o10 != null) {
                        arrayList.add(o10);
                    }
                    Double valueOf = (this.f29280a.u() == 2 || d10 == null) ? null : Double.valueOf(d10.doubleValue() / 1000.0d);
                    int size = arrayList.size();
                    if (mVar2 != null) {
                        nVar = size != 0 ? g(mVar2, arrayList) : e(mVar2);
                    } else if (size != 0) {
                        nVar = m(arrayList);
                    }
                    if (nVar != null && valueOf != null) {
                        nVar = f(h(nVar), d10.doubleValue() / 1000.0d);
                    }
                    return (nVar == null && nVar.b().equals(nVar.a())) ? f(nVar.b(), 0.3d) : nVar;
                }
                arrayList.addAll(list);
                if (o10 != null) {
                }
                if (this.f29280a.u() == 2) {
                }
                int size2 = arrayList.size();
                if (mVar2 != null) {
                }
                if (nVar != null) {
                    nVar = f(h(nVar), d10.doubleValue() / 1000.0d);
                }
                if (nVar == null) {
                    return nVar;
                }
            }
            g0.f34465j.c("Location Service isn't initialized for retrieving last known location");
        }
        o10 = null;
        ArrayList arrayList2 = new ArrayList();
        t10 = this.f29280a.t();
        if (t10 == 1) {
            t10 = 0;
        }
        int u102 = this.f29280a.u();
        if (u102 == 1) {
        }
        if (t10 != 1) {
        }
        if (i10 != 0) {
        }
        arrayList2.addAll(list);
        if (o10 != null) {
        }
        if (this.f29280a.u() == 2) {
        }
        int size22 = arrayList2.size();
        if (mVar2 != null) {
        }
        if (nVar != null) {
        }
        if (nVar == null) {
        }
    }

    public n f(m mVar, double d10) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(mVar);
        arrayList.add(k(mVar, d10, 0.0d));
        arrayList.add(k(mVar, d10, 1.5707963267948966d));
        arrayList.add(k(mVar, d10, 3.141592653589793d));
        arrayList.add(k(mVar, d10, 4.71238898038469d));
        return m(arrayList);
    }

    public h4.b i() {
        return this.f29280a;
    }

    protected abstract n l(m mVar, m mVar2);

    public abstract n m(List list);

    protected abstract m n(double d10, double d11);

    protected abstract List p(List list);
}
