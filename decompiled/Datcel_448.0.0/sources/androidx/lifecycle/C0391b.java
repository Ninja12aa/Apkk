package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0391b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9092a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f9093b;

    public C0391b(HashMap hashMap) {
        this.f9093b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC0402m enumC0402m = (EnumC0402m) entry.getValue();
            List list = (List) this.f9092a.get(enumC0402m);
            if (list == null) {
                list = new ArrayList();
                this.f9092a.put(enumC0402m, list);
            }
            list.add((C0392c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0408t interfaceC0408t, EnumC0402m enumC0402m, InterfaceC0407s interfaceC0407s) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0392c c0392c = (C0392c) list.get(size);
                c0392c.getClass();
                try {
                    int i9 = c0392c.f9094a;
                    Method method = c0392c.f9095b;
                    if (i9 == 0) {
                        method.invoke(interfaceC0407s, new Object[0]);
                    } else if (i9 == 1) {
                        method.invoke(interfaceC0407s, interfaceC0408t);
                    } else if (i9 == 2) {
                        method.invoke(interfaceC0407s, interfaceC0408t, enumC0402m);
                    }
                } catch (IllegalAccessException e9) {
                    throw new RuntimeException(e9);
                } catch (InvocationTargetException e10) {
                    throw new RuntimeException("Failed to call observer method", e10.getCause());
                }
            }
        }
    }
}
