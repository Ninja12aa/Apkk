package n3;

import e3.c0;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import u3.g0;
import x3.f;

/* loaded from: classes.dex */
public class e implements Serializable {

    /* renamed from: c, reason: collision with root package name */
    private static HashMap f31534c;

    /* renamed from: a, reason: collision with root package name */
    private final c0 f31535a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f31536b = new ArrayList();

    static {
        HashMap hashMap = new HashMap();
        f31534c = hashMap;
        hashMap.put("prompt", c.class);
        f31534c.put("filterPrompt", b.class);
    }

    public e(c0 c0Var) {
        this.f31535a = c0Var;
    }

    public void a(t3.b bVar) {
        if (bVar == null) {
            return;
        }
        for (String str : bVar.m()) {
            Class cls = (Class) f31534c.get(str);
            if (cls != null) {
                for (t3.b bVar2 : bVar.e(str)) {
                    try {
                        this.f31536b.add((d) cls.getConstructor(c0.class, t3.b.class).newInstance(this.f31535a, bVar2));
                    } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e10) {
                        g0.f34465j.a(String.format("Error deserializing rule '%s'.", bVar2), e10);
                    }
                }
            } else {
                g0.f34465j.d(String.format("Unknown rule type: '%s'.", str));
            }
        }
    }

    public List b(Class cls) {
        return f.c(this.f31536b, cls);
    }
}
