package com.onesignal;

import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
class q2 {

    /* renamed from: a, reason: collision with root package name */
    private String f25517a;

    /* renamed from: b, reason: collision with root package name */
    private List f25518b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private boolean f25519c;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Method f25520a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f25521b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f25522c;

        a(Method method, Object obj, Object obj2) {
            this.f25520a = method;
            this.f25521b = obj;
            this.f25522c = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f25520a.invoke(this.f25521b, this.f25522c);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    q2(String str, boolean z10) {
        this.f25517a = str;
        this.f25519c = z10;
    }

    void a(Object obj) {
        this.f25518b.add(new WeakReference(obj));
    }

    void b(Object obj) {
        this.f25518b.add(obj);
    }

    boolean c(Object obj) {
        boolean z10 = false;
        for (Object obj2 : this.f25518b) {
            if (obj2 instanceof WeakReference) {
                obj2 = ((WeakReference) obj2).get();
            }
            if (obj2 != null) {
                try {
                    Method declaredMethod = obj2.getClass().getDeclaredMethod(this.f25517a, obj.getClass());
                    declaredMethod.setAccessible(true);
                    if (this.f25519c) {
                        OSUtils.S(new a(declaredMethod, obj2, obj));
                    } else {
                        try {
                            declaredMethod.invoke(obj2, obj);
                        } catch (IllegalAccessException | InvocationTargetException e10) {
                            e10.printStackTrace();
                        }
                    }
                    z10 = true;
                } catch (NoSuchMethodException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return z10;
    }
}
