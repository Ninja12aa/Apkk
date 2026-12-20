package com.huawei.hms.common.internal;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public class BindResolveClients {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f22774b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<ResolveClientBean> f22775a;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final BindResolveClients f22776a = new BindResolveClients();
    }

    private BindResolveClients() {
        this.f22775a = new ArrayList<>();
    }

    public static BindResolveClients getInstance() {
        return b.f22776a;
    }

    public boolean isClientRegistered(ResolveClientBean resolveClientBean) {
        boolean zContains;
        synchronized (f22774b) {
            zContains = this.f22775a.contains(resolveClientBean);
        }
        return zContains;
    }

    public void notifyClientReconnect() {
        synchronized (f22774b) {
            try {
                ListIterator<ResolveClientBean> listIterator = this.f22775a.listIterator();
                while (listIterator.hasNext()) {
                    listIterator.next().clientReconnect();
                }
                this.f22775a.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void register(ResolveClientBean resolveClientBean) {
        if (resolveClientBean == null) {
            return;
        }
        synchronized (f22774b) {
            try {
                if (!this.f22775a.contains(resolveClientBean)) {
                    this.f22775a.add(resolveClientBean);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unRegister(ResolveClientBean resolveClientBean) {
        if (resolveClientBean == null) {
            return;
        }
        synchronized (f22774b) {
            try {
                if (this.f22775a.contains(resolveClientBean)) {
                    ListIterator<ResolveClientBean> listIterator = this.f22775a.listIterator();
                    while (listIterator.hasNext()) {
                        if (resolveClientBean.equals(listIterator.next())) {
                            listIterator.remove();
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void unRegisterAll() {
        synchronized (f22774b) {
            this.f22775a.clear();
        }
    }
}
