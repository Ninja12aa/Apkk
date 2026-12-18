package com.google.android.gms.dynamic;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c implements OnDelegateCreatedListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f7604a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar) {
        this.f7604a = aVar;
    }

    @Override // com.google.android.gms.dynamic.OnDelegateCreatedListener
    public final void a(LifecycleDelegate lifecycleDelegate) {
        LinkedList linkedList;
        LinkedList linkedList2;
        LifecycleDelegate lifecycleDelegate2;
        this.f7604a.f7599a = lifecycleDelegate;
        linkedList = this.f7604a.f7601c;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            zah zahVar = (zah) it.next();
            lifecycleDelegate2 = this.f7604a.f7599a;
            zahVar.c(lifecycleDelegate2);
        }
        linkedList2 = this.f7604a.f7601c;
        linkedList2.clear();
        this.f7604a.f7600b = null;
    }
}
