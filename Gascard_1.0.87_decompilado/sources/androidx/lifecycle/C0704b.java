package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0704b {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6038a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6039b;

    public C0704b(HashMap hashMap) {
        this.f6039b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC0716n enumC0716n = (EnumC0716n) entry.getValue();
            List list = (List) this.f6038a.get(enumC0716n);
            if (list == null) {
                list = new ArrayList();
                this.f6038a.put(enumC0716n, list);
            }
            list.add((C0705c) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC0722u interfaceC0722u, EnumC0716n enumC0716n, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0705c c0705c = (C0705c) list.get(size);
                Method method = c0705c.f6041b;
                try {
                    int i6 = c0705c.f6040a;
                    if (i6 != 0) {
                        if (i6 != 1) {
                            if (i6 == 2) {
                                method.invoke(obj, interfaceC0722u, enumC0716n);
                            }
                        } else {
                            method.invoke(obj, interfaceC0722u);
                        }
                    } else {
                        method.invoke(obj, null);
                    }
                } catch (IllegalAccessException e5) {
                    throw new RuntimeException(e5);
                } catch (InvocationTargetException e6) {
                    throw new RuntimeException("Failed to call observer method", e6.getCause());
                }
            }
        }
    }
}
