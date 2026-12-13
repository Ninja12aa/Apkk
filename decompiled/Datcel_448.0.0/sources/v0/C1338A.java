package v0;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.Arrays;
import java.util.Objects;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.XMLReaderUtils;
import u7.AbstractC1330t;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;

/* renamed from: v0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1338A {

    /* renamed from: B, reason: collision with root package name */
    public static final C1338A f16729B;

    /* renamed from: A, reason: collision with root package name */
    public final AbstractC1451L f16730A;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f16731a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f16732b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f16733c;

    /* renamed from: d, reason: collision with root package name */
    public final CharSequence f16734d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f16735e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f16736f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f16737g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f16738h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f16739i;

    /* renamed from: j, reason: collision with root package name */
    public final Integer f16740j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f16741k;
    public final Integer l;
    public final Integer m;

    /* renamed from: n, reason: collision with root package name */
    public final Integer f16742n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f16743o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f16744p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f16745q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f16746r;

    /* renamed from: s, reason: collision with root package name */
    public final CharSequence f16747s;

    /* renamed from: t, reason: collision with root package name */
    public final CharSequence f16748t;

    /* renamed from: u, reason: collision with root package name */
    public final CharSequence f16749u;

    /* renamed from: v, reason: collision with root package name */
    public final Integer f16750v;

    /* renamed from: w, reason: collision with root package name */
    public final Integer f16751w;

    /* renamed from: x, reason: collision with root package name */
    public final CharSequence f16752x;

    /* renamed from: y, reason: collision with root package name */
    public final CharSequence f16753y;

    /* renamed from: z, reason: collision with root package name */
    public final Integer f16754z;

    static {
        C1383z c1383z = new C1383z();
        C1448I c1448i = AbstractC1451L.f17499b;
        c1383z.f17040z = i0.f17552e;
        f16729B = new C1338A(c1383z);
        AbstractC1330t.g(0, 1, 2, 3, 4);
        AbstractC1330t.g(5, 6, 8, 9, 10);
        AbstractC1330t.g(11, 12, 13, 14, 15);
        AbstractC1330t.g(16, 17, 18, 19, 20);
        AbstractC1330t.g(21, 22, 23, 24, 25);
        AbstractC1330t.g(26, 27, 28, 29, 30);
        AbstractC1330t.g(31, 32, 33, 34, PipesIterator.DEFAULT_QUEUE_SIZE);
    }

    public C1338A(C1383z c1383z) {
        Boolean bool = c1383z.f17027k;
        Integer num = c1383z.f17026j;
        Integer num2 = c1383z.f17039y;
        int i9 = 1;
        int i10 = 0;
        if (bool != null) {
            if (!bool.booleanValue()) {
                num = -1;
            } else if (num == null || num.intValue() == -1) {
                if (num2 != null) {
                    switch (num2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        case 10:
                        case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i9 = 0;
                            break;
                        case 21:
                            i9 = 2;
                            break;
                        case 22:
                            i9 = 3;
                            break;
                        case 23:
                            i9 = 4;
                            break;
                        case 24:
                            i9 = 5;
                            break;
                        case 25:
                            i9 = 6;
                            break;
                    }
                    i10 = i9;
                }
                num = Integer.valueOf(i10);
            }
        } else if (num != null) {
            boolean z8 = num.intValue() != -1;
            bool = Boolean.valueOf(z8);
            if (z8 && num2 == null) {
                switch (num.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i10 = 21;
                        break;
                    case 3:
                        i10 = 22;
                        break;
                    case 4:
                        i10 = 23;
                        break;
                    case 5:
                        i10 = 24;
                        break;
                    case 6:
                        i10 = 25;
                        break;
                    default:
                        i10 = 20;
                        break;
                }
                num2 = Integer.valueOf(i10);
            }
        }
        this.f16731a = c1383z.f17017a;
        this.f16732b = c1383z.f17018b;
        this.f16733c = c1383z.f17019c;
        this.f16734d = c1383z.f17020d;
        this.f16735e = c1383z.f17021e;
        this.f16736f = c1383z.f17022f;
        this.f16737g = c1383z.f17023g;
        this.f16738h = c1383z.f17024h;
        this.f16739i = c1383z.f17025i;
        this.f16740j = num;
        this.f16741k = bool;
        Integer num3 = c1383z.l;
        this.l = num3;
        this.m = num3;
        this.f16742n = c1383z.m;
        this.f16743o = c1383z.f17028n;
        this.f16744p = c1383z.f17029o;
        this.f16745q = c1383z.f17030p;
        this.f16746r = c1383z.f17031q;
        this.f16747s = c1383z.f17032r;
        this.f16748t = c1383z.f17033s;
        this.f16749u = c1383z.f17034t;
        this.f16750v = c1383z.f17035u;
        this.f16751w = c1383z.f17036v;
        this.f16752x = c1383z.f17037w;
        this.f16753y = c1383z.f17038x;
        this.f16754z = num2;
        this.f16730A = c1383z.f17040z;
    }

    public final C1383z a() {
        C1383z c1383z = new C1383z();
        c1383z.f17017a = this.f16731a;
        c1383z.f17018b = this.f16732b;
        c1383z.f17019c = this.f16733c;
        c1383z.f17020d = this.f16734d;
        c1383z.f17021e = this.f16735e;
        c1383z.f17022f = this.f16736f;
        c1383z.f17023g = this.f16737g;
        c1383z.f17024h = this.f16738h;
        c1383z.f17025i = this.f16739i;
        c1383z.f17026j = this.f16740j;
        c1383z.f17027k = this.f16741k;
        c1383z.l = this.m;
        c1383z.m = this.f16742n;
        c1383z.f17028n = this.f16743o;
        c1383z.f17029o = this.f16744p;
        c1383z.f17030p = this.f16745q;
        c1383z.f17031q = this.f16746r;
        c1383z.f17032r = this.f16747s;
        c1383z.f17033s = this.f16748t;
        c1383z.f17034t = this.f16749u;
        c1383z.f17035u = this.f16750v;
        c1383z.f17036v = this.f16751w;
        c1383z.f17037w = this.f16752x;
        c1383z.f17038x = this.f16753y;
        c1383z.f17039y = this.f16754z;
        c1383z.f17040z = this.f16730A;
        return c1383z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1338A.class != obj.getClass()) {
            return false;
        }
        C1338A c1338a = (C1338A) obj;
        return Objects.equals(this.f16731a, c1338a.f16731a) && Objects.equals(this.f16732b, c1338a.f16732b) && Objects.equals(this.f16733c, c1338a.f16733c) && Objects.equals(this.f16734d, c1338a.f16734d) && Objects.equals(this.f16735e, c1338a.f16735e) && Arrays.equals(this.f16736f, c1338a.f16736f) && Objects.equals(this.f16737g, c1338a.f16737g) && Objects.equals(this.f16738h, c1338a.f16738h) && Objects.equals(this.f16739i, c1338a.f16739i) && Objects.equals(this.f16740j, c1338a.f16740j) && Objects.equals(this.f16741k, c1338a.f16741k) && Objects.equals(this.m, c1338a.m) && Objects.equals(this.f16742n, c1338a.f16742n) && Objects.equals(this.f16743o, c1338a.f16743o) && Objects.equals(this.f16744p, c1338a.f16744p) && Objects.equals(this.f16745q, c1338a.f16745q) && Objects.equals(this.f16746r, c1338a.f16746r) && Objects.equals(this.f16747s, c1338a.f16747s) && Objects.equals(this.f16748t, c1338a.f16748t) && Objects.equals(this.f16749u, c1338a.f16749u) && Objects.equals(this.f16750v, c1338a.f16750v) && Objects.equals(this.f16751w, c1338a.f16751w) && Objects.equals(this.f16752x, c1338a.f16752x) && Objects.equals(this.f16753y, c1338a.f16753y) && Objects.equals(this.f16754z, c1338a.f16754z) && Objects.equals(this.f16730A, c1338a.f16730A);
    }

    public final int hashCode() {
        return Objects.hash(this.f16731a, this.f16732b, this.f16733c, this.f16734d, null, null, this.f16735e, null, null, null, Integer.valueOf(Arrays.hashCode(this.f16736f)), this.f16737g, null, this.f16738h, this.f16739i, this.f16740j, this.f16741k, null, this.m, this.f16742n, this.f16743o, this.f16744p, this.f16745q, this.f16746r, this.f16747s, this.f16748t, this.f16749u, this.f16750v, this.f16751w, this.f16752x, null, this.f16753y, this.f16754z, true, this.f16730A);
    }
}
