package androidx.datastore.preferences.protobuf;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import e0.C0672i;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public final H f8885a;

    public I(o0 o0Var, q0 q0Var, C0672i c0672i) {
        this.f8885a = new H(o0Var, q0Var, c0672i);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(H h9, Object obj, Object obj2) {
        int N8;
        int size;
        int M8;
        q0 q0Var;
        int size2;
        int M9;
        int i9 = 1;
        int i10 = C0382s.f9001c;
        int L8 = C0378n.L(1);
        p0 p0Var = s0.f9005d;
        o0 o0Var = h9.f8882a;
        if (o0Var == p0Var) {
            L8 *= 2;
        }
        switch (o0Var.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                N8 = 8;
                int i11 = N8 + L8;
                int L9 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                    L9 *= 2;
                }
                switch (q0Var.ordinal()) {
                    case 0:
                        ((Double) obj2).getClass();
                        i9 = 8;
                        return i9 + L9 + i11;
                    case 1:
                        ((Float) obj2).getClass();
                        i9 = 4;
                        return i9 + L9 + i11;
                    case 2:
                        i9 = C0378n.N(((Long) obj2).longValue());
                        return i9 + L9 + i11;
                    case 3:
                        i9 = C0378n.N(((Long) obj2).longValue());
                        return i9 + L9 + i11;
                    case 4:
                        i9 = C0378n.N(((Integer) obj2).intValue());
                        return i9 + L9 + i11;
                    case 5:
                        ((Long) obj2).getClass();
                        i9 = 8;
                        return i9 + L9 + i11;
                    case 6:
                        ((Integer) obj2).getClass();
                        i9 = 4;
                        return i9 + L9 + i11;
                    case 7:
                        ((Boolean) obj2).getClass();
                        return i9 + L9 + i11;
                    case 8:
                        if (!(obj2 instanceof AbstractC0373i)) {
                            i9 = C0378n.K((String) obj2);
                            return i9 + L9 + i11;
                        }
                        size2 = ((AbstractC0373i) obj2).size();
                        M9 = C0378n.M(size2);
                        i9 = M9 + size2;
                        return i9 + L9 + i11;
                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                        i9 = ((AbstractC0387x) ((AbstractC0365a) obj2)).a(null);
                        return i9 + L9 + i11;
                    case 10:
                        size2 = ((AbstractC0387x) ((AbstractC0365a) obj2)).a(null);
                        M9 = C0378n.M(size2);
                        i9 = M9 + size2;
                        return i9 + L9 + i11;
                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                        if (obj2 instanceof AbstractC0373i) {
                            size2 = ((AbstractC0373i) obj2).size();
                            M9 = C0378n.M(size2);
                        } else {
                            size2 = ((byte[]) obj2).length;
                            M9 = C0378n.M(size2);
                        }
                        i9 = M9 + size2;
                        return i9 + L9 + i11;
                    case 12:
                        i9 = C0378n.M(((Integer) obj2).intValue());
                        return i9 + L9 + i11;
                    case 13:
                        i9 = C0378n.N(((Integer) obj2).intValue());
                        return i9 + L9 + i11;
                    case 14:
                        ((Integer) obj2).getClass();
                        i9 = 4;
                        return i9 + L9 + i11;
                    case 15:
                        ((Long) obj2).getClass();
                        i9 = 8;
                        return i9 + L9 + i11;
                    case 16:
                        int intValue = ((Integer) obj2).intValue();
                        i9 = C0378n.M((intValue >> 31) ^ (intValue << 1));
                        return i9 + L9 + i11;
                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                        long longValue = ((Long) obj2).longValue();
                        i9 = C0378n.N((longValue >> 63) ^ (longValue << 1));
                        return i9 + L9 + i11;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 1:
                ((Float) obj).getClass();
                N8 = 4;
                int i112 = N8 + L8;
                int L92 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 2:
                N8 = C0378n.N(((Long) obj).longValue());
                int i1122 = N8 + L8;
                int L922 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 3:
                N8 = C0378n.N(((Long) obj).longValue());
                int i11222 = N8 + L8;
                int L9222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 4:
                N8 = C0378n.N(((Integer) obj).intValue());
                int i112222 = N8 + L8;
                int L92222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 5:
                ((Long) obj).getClass();
                N8 = 8;
                int i1122222 = N8 + L8;
                int L922222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 6:
                ((Integer) obj).getClass();
                N8 = 4;
                int i11222222 = N8 + L8;
                int L9222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 7:
                ((Boolean) obj).getClass();
                N8 = 1;
                int i112222222 = N8 + L8;
                int L92222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 8:
                if (obj instanceof AbstractC0373i) {
                    size = ((AbstractC0373i) obj).size();
                    M8 = C0378n.M(size);
                    N8 = size + M8;
                    int i1122222222 = N8 + L8;
                    int L922222222 = C0378n.L(2);
                    q0Var = h9.f8883b;
                    if (q0Var == p0Var) {
                    }
                    switch (q0Var.ordinal()) {
                    }
                } else {
                    N8 = C0378n.K((String) obj);
                    int i11222222222 = N8 + L8;
                    int L9222222222 = C0378n.L(2);
                    q0Var = h9.f8883b;
                    if (q0Var == p0Var) {
                    }
                    switch (q0Var.ordinal()) {
                    }
                }
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                N8 = ((AbstractC0387x) ((AbstractC0365a) obj)).a(null);
                int i112222222222 = N8 + L8;
                int L92222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 10:
                size = ((AbstractC0387x) ((AbstractC0365a) obj)).a(null);
                M8 = C0378n.M(size);
                N8 = size + M8;
                int i1122222222222 = N8 + L8;
                int L922222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (obj instanceof AbstractC0373i) {
                    size = ((AbstractC0373i) obj).size();
                    M8 = C0378n.M(size);
                } else {
                    size = ((byte[]) obj).length;
                    M8 = C0378n.M(size);
                }
                N8 = size + M8;
                int i11222222222222 = N8 + L8;
                int L9222222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 12:
                N8 = C0378n.M(((Integer) obj).intValue());
                int i112222222222222 = N8 + L8;
                int L92222222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 13:
                N8 = C0378n.N(((Integer) obj).intValue());
                int i1122222222222222 = N8 + L8;
                int L922222222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 14:
                ((Integer) obj).getClass();
                N8 = 4;
                int i11222222222222222 = N8 + L8;
                int L9222222222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 15:
                ((Long) obj).getClass();
                N8 = 8;
                int i112222222222222222 = N8 + L8;
                int L92222222222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case 16:
                int intValue2 = ((Integer) obj).intValue();
                N8 = C0378n.M((intValue2 >> 31) ^ (intValue2 << 1));
                int i1122222222222222222 = N8 + L8;
                int L922222222222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                long longValue2 = ((Long) obj).longValue();
                N8 = C0378n.N((longValue2 >> 63) ^ (longValue2 << 1));
                int i11222222222222222222 = N8 + L8;
                int L9222222222222222222 = C0378n.L(2);
                q0Var = h9.f8883b;
                if (q0Var == p0Var) {
                }
                switch (q0Var.ordinal()) {
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
