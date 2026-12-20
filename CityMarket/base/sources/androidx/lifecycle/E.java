package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: ReflectiveGenericLifecycleObserver.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class E implements InterfaceC1492o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1480c.a f15240b;

    public E(Object obj) {
        this.f15239a = obj;
        this.f15240b = C1480c.f15293c.b(obj.getClass());
    }

    @Override // androidx.lifecycle.InterfaceC1492o
    public final void b(InterfaceC1494q interfaceC1494q, Lifecycle.Event event) {
        HashMap map = this.f15240b.f15296a;
        List list = (List) map.get(event);
        Object obj = this.f15239a;
        C1480c.a.a(list, interfaceC1494q, event, obj);
        C1480c.a.a((List) map.get(Lifecycle.Event.ON_ANY), interfaceC1494q, event, obj);
    }
}
