package com.medallia.digital.mobilesdk;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2526f3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f24722d = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f24723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Queue<List<ResourceContract>> f24725c;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f3$a */
    public class a implements InterfaceC2532g3<File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ResourceContract f24726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f24727b;

        public a(ResourceContract resourceContract, List list) {
            this.f24726a = resourceContract;
            this.f24727b = list;
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        public void a(R1 r10) {
            C2526f3.this.f24724b--;
            J1.b(this.f24726a.getRemoteUrl() + " download failed");
            C2526f3.this.f24723a.b(this.f24726a);
            C2526f3.this.a((List<ResourceContract>) this.f24727b);
        }

        @Override // com.medallia.digital.mobilesdk.InterfaceC2532g3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(File file) {
            C2526f3.this.f24724b--;
            if (file != null) {
                J1.b(this.f24726a.getRemoteUrl() + " download complete");
                C2526f3.this.f24723a.a(this.f24726a);
                C2541i0.a().c(this.f24726a);
            } else {
                J1.b(this.f24726a.getRemoteUrl() + " download failed");
                C2526f3.this.f24723a.b(this.f24726a);
            }
            C2526f3.this.a((List<ResourceContract>) this.f24727b);
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f3$b */
    public interface b {
        void a(ResourceContract resourceContract);

        void b(ResourceContract resourceContract);
    }

    public C2526f3(List<ResourceContract> list, b bVar) {
        this(list, false, bVar);
    }

    public C2526f3(List<ResourceContract> list, boolean z10, b bVar) {
        this.f24723a = bVar;
        if (list != null) {
            this.f24725c = b(a(list, z10));
            a();
        }
    }

    private List<ResourceContract> a(List<ResourceContract> list, boolean z10) {
        if (list == null) {
            return null;
        }
        if (z10) {
            Iterator<ResourceContract> it = list.iterator();
            while (it.hasNext()) {
                it.next().setGlobal(Boolean.TRUE);
            }
        }
        return list;
    }

    private void a() {
        Queue<List<ResourceContract>> queue = this.f24725c;
        if (queue == null) {
            return;
        }
        c(queue.poll());
    }

    private void a(ResourceContract resourceContract, List<ResourceContract> list) {
        C2555k2.f().a(resourceContract.getRemoteUrl(), resourceContract.getLocalUrl(), new a(resourceContract, list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<ResourceContract> list) {
        if (list == null || list.isEmpty() || this.f24724b != 0) {
            return;
        }
        a();
    }

    private Queue<List<ResourceContract>> b(List<ResourceContract> list) {
        LinkedList linkedList = new LinkedList();
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 5;
            linkedList.add(new ArrayList(list.subList(i10, Math.min(size, i11))));
            i10 = i11;
        }
        return linkedList;
    }

    public void a(ResourceContract resourceContract, ResourceContract resourceContract2) {
        Boolean boolB;
        if (resourceContract == null || resourceContract2 == null) {
            return;
        }
        if ((resourceContract.getRemoteUrl().equals(resourceContract2.getRemoteUrl()) && resourceContract.getChecksum().equals(resourceContract2.getChecksum())) || (boolB = L0.b(resourceContract.getLocalUrl())) == null) {
            return;
        }
        AnalyticsBridge.getInstance().reportDeleteStorageEvent(resourceContract.getLocalUrl(), boolB.booleanValue());
    }

    public void c(List<ResourceContract> list) {
        if (list == null) {
            return;
        }
        this.f24724b = list.size();
        for (ResourceContract resourceContract : list) {
            ResourceContract resourceContract2 = resourceContract.getFormId() != null ? (ResourceContract) C2541i0.a().b(A.a.Resource, resourceContract.getRemoteUrl(), resourceContract.getFormId()) : (ResourceContract) C2541i0.a().b(A.a.Resource, resourceContract.getRemoteUrl());
            if (resourceContract.equals(resourceContract2)) {
                J1.b(resourceContract2.getRemoteUrl() + " loaded from db");
                this.f24723a.a(resourceContract);
                this.f24724b = this.f24724b + (-1);
                a(list);
            } else {
                a(resourceContract2, resourceContract);
                a(resourceContract, list);
            }
        }
    }
}
