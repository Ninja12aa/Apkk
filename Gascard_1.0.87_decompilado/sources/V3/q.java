package V3;

import B.AbstractC0025m0;
import a4.C0675d;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final String f4627a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f4628b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4629c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4630d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f4632f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Method f4633g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4634h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ S3.D f4635i;
    public final /* synthetic */ S3.l j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Z3.a f4636k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f4637l;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f4638m;

    public q(String str, Field field, boolean z3, boolean z4, boolean z6, Method method, boolean z7, S3.D d6, S3.l lVar, Z3.a aVar, boolean z8, boolean z9) {
        this.f4632f = z6;
        this.f4633g = method;
        this.f4634h = z7;
        this.f4635i = d6;
        this.j = lVar;
        this.f4636k = aVar;
        this.f4637l = z8;
        this.f4638m = z9;
        this.f4627a = str;
        this.f4628b = field;
        this.f4629c = field.getName();
        this.f4630d = z3;
        this.f4631e = z4;
    }

    public final void a(C0675d c0675d, Object obj) {
        Object obj2;
        if (this.f4630d) {
            boolean z3 = this.f4632f;
            Field field = this.f4628b;
            Method method = this.f4633g;
            if (z3) {
                if (method == null) {
                    u.a(obj, field);
                } else {
                    u.a(obj, method);
                }
            }
            if (method != null) {
                try {
                    obj2 = method.invoke(obj, null);
                } catch (InvocationTargetException e5) {
                    throw new RuntimeException(AbstractC0025m0.D("Accessor ", X3.c.d(method, false), " threw exception"), e5.getCause());
                }
            } else {
                obj2 = field.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            c0675d.c(this.f4627a);
            boolean z4 = this.f4634h;
            S3.D d6 = this.f4635i;
            if (!z4) {
                d6 = new k(this.j, d6, this.f4636k.f5348b);
            }
            d6.b(c0675d, obj2);
        }
    }
}
