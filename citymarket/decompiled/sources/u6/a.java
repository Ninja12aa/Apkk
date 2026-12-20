package u6;

import h2.p0;
import h2.u0;
import h2.z0;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import l6.u;

/* loaded from: classes.dex */
public class a implements l6.o {
    @Override // l6.o
    public Date a(u0 u0Var, Date date, boolean z10) {
        if (!b2.a.f5233a.q()) {
            return date;
        }
        Calendar x02 = h2.g.x0();
        x02.setTime(date);
        if (!z10) {
            x02.set(14, 0);
        }
        if (x02.get(1) == 1 || x02.get(1) == 0) {
            return x02.getTime();
        }
        x02.setTime(new Date(x02.getTime().getTime() - TimeZone.getDefault().getOffset(x02.getTime().getTime())));
        return x02.getTime();
    }

    @Override // l6.o
    public void b(u0 u0Var, int i10, k6.a aVar) {
        String f10 = u0Var.r().f("after_connect");
        if (f10.equals("")) {
            return;
        }
        u0Var.a(i10);
        try {
            if (h2.c.b().e()) {
                String q10 = u0Var.q();
                if (!q10.equals("")) {
                    f10 = q10 + "." + f10;
                }
            } else {
                f10 = h2.g.y0(f10);
            }
            Class<?> cls = Class.forName(f10);
            cls.getMethod("execute", String.class).invoke(cls.getConstructor(Integer.TYPE, u0.class).newInstance(new Integer(i10), this), aVar.f30173a);
        } catch (ClassNotFoundException e10) {
            e = e10;
            System.out.println(e);
        } catch (IllegalAccessException e11) {
            e = e11;
            System.out.println(e);
        } catch (InstantiationException e12) {
            e = e12;
            System.out.println(e);
        } catch (NoSuchMethodException e13) {
            e = e13;
            System.out.println(e);
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
        }
    }

    @Override // l6.o
    public Date c(u0 u0Var, Date date, boolean z10) {
        if (!b2.a.f5233a.q()) {
            return date;
        }
        Calendar x02 = h2.g.x0();
        x02.setTime(date);
        if (!z10) {
            x02.set(14, 0);
        }
        if (x02.get(1) == 1 || x02.get(1) == 0) {
            return x02.getTime();
        }
        x02.setTime(new Date(x02.getTime().getTime() + TimeZone.getDefault().getOffset(x02.getTime().getTime())));
        return x02.getTime();
    }

    @Override // l6.o
    public boolean d(u0 u0Var) {
        return true;
    }

    @Override // l6.o
    public l6.a e(Class cls) {
        return h2.f.C(cls);
    }

    @Override // l6.o
    public u f(Class cls) {
        return h2.c.b().e() ? z0.B(cls) : h2.f.C(cls);
    }

    @Override // l6.o
    public TimeZone g(u0 u0Var) {
        return v6.r.a();
    }

    @Override // l6.o
    public void h(u0 u0Var, Class cls) {
        if (h2.b.t() != null) {
            cls = h2.b.t();
        }
        u0Var.f28575g = cls;
    }

    @Override // l6.o
    public k6.a i(u0 u0Var, int i10, k6.a aVar) {
        int i11;
        String f10 = u0Var.r().f("before_connect");
        if (!f10.equals("")) {
            try {
                if (h2.c.b().e()) {
                    String q10 = u0Var.q();
                    if (!q10.equals("")) {
                        f10 = q10 + "." + f10;
                    }
                    i11 = i10;
                } else {
                    f10 = h2.g.y0(f10);
                    i11 = -2;
                }
                Class<?> cls = Class.forName(f10);
                Object[] objArr = {new m6.c[]{m6.c.d(aVar.a(), i10)}};
                cls.getMethod("execute", m6.c[].class).invoke(cls.getConstructor(Integer.TYPE, u0.class).newInstance(new Integer(i11), this), objArr);
                return ((m6.c[]) objArr[0])[0].c();
            } catch (ClassNotFoundException e10) {
                e = e10;
                System.out.println(e);
                return null;
            } catch (IllegalAccessException e11) {
                e = e11;
                System.out.println(e);
                return null;
            } catch (InstantiationException e12) {
                e = e12;
                System.out.println(e);
                return null;
            } catch (NoSuchMethodException e13) {
                e = e13;
                System.out.println(e);
                return null;
            } catch (InvocationTargetException e14) {
                e14.printStackTrace();
                return null;
            }
        }
        return null;
    }

    @Override // l6.o
    public p0 j() {
        return new s6.f();
    }
}
