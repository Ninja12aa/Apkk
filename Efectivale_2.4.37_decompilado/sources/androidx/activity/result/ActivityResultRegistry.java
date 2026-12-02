package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a, reason: collision with root package name */
    private Random f547a = new Random();

    /* renamed from: b, reason: collision with root package name */
    private final Map f548b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final Map f549c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map f550d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    ArrayList f551e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    final transient Map f552f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    final Map f553g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    final Bundle f554h = new Bundle();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends androidx.activity.result.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f559a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b.a f560b;

        a(String str, b.a aVar) {
            this.f559a = str;
            this.f560b = aVar;
        }

        @Override // androidx.activity.result.a
        public void b(Object obj, androidx.core.app.b bVar) {
            Integer num = (Integer) ActivityResultRegistry.this.f549c.get(this.f559a);
            if (num != null) {
                ActivityResultRegistry.this.f551e.add(this.f559a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f560b, obj, bVar);
                    return;
                } catch (Exception e6) {
                    ActivityResultRegistry.this.f551e.remove(this.f559a);
                    throw e6;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f560b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.a
        public void c() {
            ActivityResultRegistry.this.l(this.f559a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends androidx.activity.result.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f562a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b.a f563b;

        b(String str, b.a aVar) {
            this.f562a = str;
            this.f563b = aVar;
        }

        @Override // androidx.activity.result.a
        public void b(Object obj, androidx.core.app.b bVar) {
            Integer num = (Integer) ActivityResultRegistry.this.f549c.get(this.f562a);
            if (num != null) {
                ActivityResultRegistry.this.f551e.add(this.f562a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f563b, obj, bVar);
                    return;
                } catch (Exception e6) {
                    ActivityResultRegistry.this.f551e.remove(this.f562a);
                    throw e6;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f563b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.a
        public void c() {
            ActivityResultRegistry.this.l(this.f562a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final ActivityResultCallback f565a;

        /* renamed from: b, reason: collision with root package name */
        final b.a f566b;

        c(ActivityResultCallback activityResultCallback, b.a aVar) {
            this.f565a = activityResultCallback;
            this.f566b = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        final e f567a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList f568b = new ArrayList();

        d(e eVar) {
            this.f567a = eVar;
        }

        void a(LifecycleEventObserver lifecycleEventObserver) {
            this.f567a.a(lifecycleEventObserver);
            this.f568b.add(lifecycleEventObserver);
        }

        void b() {
            ArrayList arrayList = this.f568b;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                this.f567a.c((LifecycleEventObserver) obj);
            }
            this.f568b.clear();
        }
    }

    private void a(int i6, String str) {
        this.f548b.put(Integer.valueOf(i6), str);
        this.f549c.put(str, Integer.valueOf(i6));
    }

    private void d(String str, int i6, Intent intent, c cVar) {
        if (cVar != null && cVar.f565a != null && this.f551e.contains(str)) {
            cVar.f565a.a(cVar.f566b.c(i6, intent));
            this.f551e.remove(str);
        } else {
            this.f553g.remove(str);
            this.f554h.putParcelable(str, new ActivityResult(i6, intent));
        }
    }

    private int e() {
        int nextInt = this.f547a.nextInt(2147418112);
        while (true) {
            int i6 = nextInt + 65536;
            if (this.f548b.containsKey(Integer.valueOf(i6))) {
                nextInt = this.f547a.nextInt(2147418112);
            } else {
                return i6;
            }
        }
    }

    private void k(String str) {
        if (((Integer) this.f549c.get(str)) != null) {
            return;
        }
        a(e(), str);
    }

    public final boolean b(int i6, int i7, Intent intent) {
        String str = (String) this.f548b.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        d(str, i7, intent, (c) this.f552f.get(str));
        return true;
    }

    public final boolean c(int i6, Object obj) {
        ActivityResultCallback activityResultCallback;
        String str = (String) this.f548b.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        c cVar = (c) this.f552f.get(str);
        if (cVar != null && (activityResultCallback = cVar.f565a) != null) {
            if (this.f551e.remove(str)) {
                activityResultCallback.a(obj);
                return true;
            }
            return true;
        }
        this.f554h.remove(str);
        this.f553g.put(str, obj);
        return true;
    }

    public abstract void f(int i6, b.a aVar, Object obj, androidx.core.app.b bVar);

    public final void g(Bundle bundle) {
        if (bundle != null) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList != null && integerArrayList != null) {
                this.f551e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                this.f547a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
                this.f554h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
                for (int i6 = 0; i6 < stringArrayList.size(); i6++) {
                    String str = stringArrayList.get(i6);
                    if (this.f549c.containsKey(str)) {
                        Integer num = (Integer) this.f549c.remove(str);
                        if (!this.f554h.containsKey(str)) {
                            this.f548b.remove(num);
                        }
                    }
                    a(integerArrayList.get(i6).intValue(), stringArrayList.get(i6));
                }
            }
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f549c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f549c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f551e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f554h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f547a);
    }

    public final androidx.activity.result.a i(final String str, LifecycleOwner lifecycleOwner, final b.a aVar, final ActivityResultCallback activityResultCallback) {
        e lifecycle = lifecycleOwner.getLifecycle();
        if (!lifecycle.b().b(e.b.STARTED)) {
            k(str);
            d dVar = (d) this.f550d.get(str);
            if (dVar == null) {
                dVar = new d(lifecycle);
            }
            dVar.a(new LifecycleEventObserver() { // from class: androidx.activity.result.ActivityResultRegistry.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void c(LifecycleOwner lifecycleOwner2, e.a aVar2) {
                    if (e.a.ON_START.equals(aVar2)) {
                        ActivityResultRegistry.this.f552f.put(str, new c(activityResultCallback, aVar));
                        if (ActivityResultRegistry.this.f553g.containsKey(str)) {
                            Object obj = ActivityResultRegistry.this.f553g.get(str);
                            ActivityResultRegistry.this.f553g.remove(str);
                            activityResultCallback.a(obj);
                        }
                        ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.f554h.getParcelable(str);
                        if (activityResult != null) {
                            ActivityResultRegistry.this.f554h.remove(str);
                            activityResultCallback.a(aVar.c(activityResult.d(), activityResult.a()));
                            return;
                        }
                        return;
                    }
                    if (e.a.ON_STOP.equals(aVar2)) {
                        ActivityResultRegistry.this.f552f.remove(str);
                    } else if (e.a.ON_DESTROY.equals(aVar2)) {
                        ActivityResultRegistry.this.l(str);
                    }
                }
            });
            this.f550d.put(str, dVar);
            return new a(str, aVar);
        }
        throw new IllegalStateException("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    public final androidx.activity.result.a j(String str, b.a aVar, ActivityResultCallback activityResultCallback) {
        k(str);
        this.f552f.put(str, new c(activityResultCallback, aVar));
        if (this.f553g.containsKey(str)) {
            Object obj = this.f553g.get(str);
            this.f553g.remove(str);
            activityResultCallback.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f554h.getParcelable(str);
        if (activityResult != null) {
            this.f554h.remove(str);
            activityResultCallback.a(aVar.c(activityResult.d(), activityResult.a()));
        }
        return new b(str, aVar);
    }

    final void l(String str) {
        Integer num;
        if (!this.f551e.contains(str) && (num = (Integer) this.f549c.remove(str)) != null) {
            this.f548b.remove(num);
        }
        this.f552f.remove(str);
        if (this.f553g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f553g.get(str));
            this.f553g.remove(str);
        }
        if (this.f554h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f554h.getParcelable(str));
            this.f554h.remove(str);
        }
        d dVar = (d) this.f550d.get(str);
        if (dVar != null) {
            dVar.b();
            this.f550d.remove(str);
        }
    }
}
