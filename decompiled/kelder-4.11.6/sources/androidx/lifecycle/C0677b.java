package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0677b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6168a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6169b;

    public C0677b(HashMap hashMap) {
        this.f6169b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC0689n enumC0689n = (EnumC0689n) entry.getValue();
            List list = (List) this.f6168a.get(enumC0689n);
            if (list == null) {
                list = new ArrayList();
                this.f6168a.put(enumC0689n, list);
            }
            list.add((C0678c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0695u interfaceC0695u, EnumC0689n enumC0689n, InterfaceC0694t interfaceC0694t) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0678c c0678c = (C0678c) list.get(size);
                c0678c.getClass();
                try {
                    int i5 = c0678c.f6170a;
                    Method method = c0678c.f6171b;
                    if (i5 == 0) {
                        method.invoke(interfaceC0694t, new Object[0]);
                    } else if (i5 == 1) {
                        method.invoke(interfaceC0694t, interfaceC0695u);
                    } else if (i5 == 2) {
                        method.invoke(interfaceC0694t, interfaceC0695u, enumC0689n);
                    }
                } catch (IllegalAccessException e6) {
                    throw new RuntimeException(e6);
                } catch (InvocationTargetException e7) {
                    throw new RuntimeException("Failed to call observer method", e7.getCause());
                }
            }
        }
    }
}
