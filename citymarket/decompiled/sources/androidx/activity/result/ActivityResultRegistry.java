package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a, reason: collision with root package name */
    private Random f917a = new Random();

    /* renamed from: b, reason: collision with root package name */
    private final Map f918b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final Map f919c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map f920d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    ArrayList f921e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    final transient Map f922f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    final Map f923g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    final Bundle f924h = new Bundle();

    class a extends androidx.activity.result.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f929a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.a f930b;

        a(String str, e.a aVar) {
            this.f929a = str;
            this.f930b = aVar;
        }

        @Override // androidx.activity.result.c
        public void b(Object obj, androidx.core.app.c cVar) {
            Integer num = (Integer) ActivityResultRegistry.this.f919c.get(this.f929a);
            if (num != null) {
                ActivityResultRegistry.this.f921e.add(this.f929a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f930b, obj, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f921e.remove(this.f929a);
                    throw e10;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f930b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f929a);
        }
    }

    class b extends androidx.activity.result.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f932a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e.a f933b;

        b(String str, e.a aVar) {
            this.f932a = str;
            this.f933b = aVar;
        }

        @Override // androidx.activity.result.c
        public void b(Object obj, androidx.core.app.c cVar) {
            Integer num = (Integer) ActivityResultRegistry.this.f919c.get(this.f932a);
            if (num != null) {
                ActivityResultRegistry.this.f921e.add(this.f932a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f933b, obj, cVar);
                    return;
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f921e.remove(this.f932a);
                    throw e10;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f933b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f932a);
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final androidx.activity.result.b f935a;

        /* renamed from: b, reason: collision with root package name */
        final e.a f936b;

        c(androidx.activity.result.b bVar, e.a aVar) {
            this.f935a = bVar;
            this.f936b = aVar;
        }
    }

    private static class d {

        /* renamed from: a, reason: collision with root package name */
        final i f937a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList f938b = new ArrayList();

        d(i iVar) {
            this.f937a = iVar;
        }

        void a(m mVar) {
            this.f937a.a(mVar);
            this.f938b.add(mVar);
        }

        void b() {
            Iterator it = this.f938b.iterator();
            while (it.hasNext()) {
                this.f937a.c((m) it.next());
            }
            this.f938b.clear();
        }
    }

    private void a(int i10, String str) {
        this.f918b.put(Integer.valueOf(i10), str);
        this.f919c.put(str, Integer.valueOf(i10));
    }

    private void d(String str, int i10, Intent intent, c cVar) {
        if (cVar == null || cVar.f935a == null || !this.f921e.contains(str)) {
            this.f923g.remove(str);
            this.f924h.putParcelable(str, new androidx.activity.result.a(i10, intent));
        } else {
            cVar.f935a.a(cVar.f936b.c(i10, intent));
            this.f921e.remove(str);
        }
    }

    private int e() {
        int nextInt = this.f917a.nextInt(2147418112);
        while (true) {
            int i10 = nextInt + 65536;
            if (!this.f918b.containsKey(Integer.valueOf(i10))) {
                return i10;
            }
            nextInt = this.f917a.nextInt(2147418112);
        }
    }

    private void k(String str) {
        if (((Integer) this.f919c.get(str)) != null) {
            return;
        }
        a(e(), str);
    }

    public final boolean b(int i10, int i11, Intent intent) {
        String str = (String) this.f918b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        d(str, i11, intent, (c) this.f922f.get(str));
        return true;
    }

    public final boolean c(int i10, Object obj) {
        androidx.activity.result.b bVar;
        String str = (String) this.f918b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        c cVar = (c) this.f922f.get(str);
        if (cVar == null || (bVar = cVar.f935a) == null) {
            this.f924h.remove(str);
            this.f923g.put(str, obj);
            return true;
        }
        if (!this.f921e.remove(str)) {
            return true;
        }
        bVar.a(obj);
        return true;
    }

    public abstract void f(int i10, e.a aVar, Object obj, androidx.core.app.c cVar);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f921e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f917a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.f924h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i10 = 0; i10 < stringArrayList.size(); i10++) {
            String str = stringArrayList.get(i10);
            if (this.f919c.containsKey(str)) {
                Integer num = (Integer) this.f919c.remove(str);
                if (!this.f924h.containsKey(str)) {
                    this.f918b.remove(num);
                }
            }
            a(integerArrayList.get(i10).intValue(), stringArrayList.get(i10));
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f919c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f919c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f921e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f924h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f917a);
    }

    public final androidx.activity.result.c i(final String str, o oVar, final e.a aVar, final androidx.activity.result.b bVar) {
        i lifecycle = oVar.getLifecycle();
        if (lifecycle.b().b(i.b.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + oVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        k(str);
        d dVar = (d) this.f920d.get(str);
        if (dVar == null) {
            dVar = new d(lifecycle);
        }
        dVar.a(new m() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.lifecycle.m
            public void c(o oVar2, i.a aVar2) {
                if (!i.a.ON_START.equals(aVar2)) {
                    if (i.a.ON_STOP.equals(aVar2)) {
                        ActivityResultRegistry.this.f922f.remove(str);
                        return;
                    } else {
                        if (i.a.ON_DESTROY.equals(aVar2)) {
                            ActivityResultRegistry.this.l(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.f922f.put(str, new c(bVar, aVar));
                if (ActivityResultRegistry.this.f923g.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f923g.get(str);
                    ActivityResultRegistry.this.f923g.remove(str);
                    bVar.a(obj);
                }
                androidx.activity.result.a aVar3 = (androidx.activity.result.a) ActivityResultRegistry.this.f924h.getParcelable(str);
                if (aVar3 != null) {
                    ActivityResultRegistry.this.f924h.remove(str);
                    bVar.a(aVar.c(aVar3.b(), aVar3.a()));
                }
            }
        });
        this.f920d.put(str, dVar);
        return new a(str, aVar);
    }

    public final androidx.activity.result.c j(String str, e.a aVar, androidx.activity.result.b bVar) {
        k(str);
        this.f922f.put(str, new c(bVar, aVar));
        if (this.f923g.containsKey(str)) {
            Object obj = this.f923g.get(str);
            this.f923g.remove(str);
            bVar.a(obj);
        }
        androidx.activity.result.a aVar2 = (androidx.activity.result.a) this.f924h.getParcelable(str);
        if (aVar2 != null) {
            this.f924h.remove(str);
            bVar.a(aVar.c(aVar2.b(), aVar2.a()));
        }
        return new b(str, aVar);
    }

    final void l(String str) {
        Integer num;
        if (!this.f921e.contains(str) && (num = (Integer) this.f919c.remove(str)) != null) {
            this.f918b.remove(num);
        }
        this.f922f.remove(str);
        if (this.f923g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f923g.get(str));
            this.f923g.remove(str);
        }
        if (this.f924h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f924h.getParcelable(str));
            this.f924h.remove(str);
        }
        d dVar = (d) this.f920d.get(str);
        if (dVar != null) {
            dVar.b();
            this.f920d.remove(str);
        }
    }
}
