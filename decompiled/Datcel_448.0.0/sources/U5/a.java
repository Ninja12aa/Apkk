package U5;

import U4.e;
import com.google.gson.j;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static a f6810a;

    public static void a(b bVar) {
        if (bVar instanceof com.google.gson.internal.bind.c) {
            com.google.gson.internal.bind.c cVar = (com.google.gson.internal.bind.c) bVar;
            cVar.F(5);
            Map.Entry entry = (Map.Entry) ((Iterator) cVar.J()).next();
            cVar.L(entry.getValue());
            cVar.L(new j((String) entry.getKey()));
            return;
        }
        int i9 = bVar.f6820u;
        if (i9 == 0) {
            i9 = bVar.d();
        }
        if (i9 == 13) {
            bVar.f6820u = 9;
            return;
        }
        if (i9 == 12) {
            bVar.f6820u = 8;
        } else {
            if (i9 == 14) {
                bVar.f6820u = 10;
                return;
            }
            throw new IllegalStateException("Expected a name but was " + e.r(bVar.x()) + bVar.m());
        }
    }
}
