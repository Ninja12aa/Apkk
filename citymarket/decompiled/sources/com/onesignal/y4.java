package com.onesignal;

import android.content.Context;
import com.amazon.device.iap.PurchasingListener;
import com.amazon.device.iap.PurchasingService;
import com.onesignal.w3;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
class y4 {

    /* renamed from: a, reason: collision with root package name */
    private Context f25722a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f25723b;

    /* renamed from: c, reason: collision with root package name */
    private b f25724c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f25725d;

    /* renamed from: e, reason: collision with root package name */
    private Object f25726e;

    /* renamed from: f, reason: collision with root package name */
    private Field f25727f;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PurchasingService.registerListener(y4.this.f25722a, y4.this.f25724c);
        }
    }

    private class b implements PurchasingListener {

        /* renamed from: a, reason: collision with root package name */
        PurchasingListener f25729a;

        private b() {
        }

        /* synthetic */ b(y4 y4Var, a aVar) {
            this();
        }
    }

    y4(Context context) {
        this.f25723b = false;
        this.f25725d = false;
        this.f25722a = context;
        try {
            Class<?> cls = Class.forName("com.amazon.device.iap.internal.d");
            a aVar = null;
            try {
                this.f25726e = cls.getMethod("d", new Class[0]).invoke(null, new Object[0]);
            } catch (NullPointerException unused) {
                this.f25726e = cls.getMethod("e", new Class[0]).invoke(null, new Object[0]);
                this.f25725d = true;
            }
            Field declaredField = cls.getDeclaredField("f");
            this.f25727f = declaredField;
            declaredField.setAccessible(true);
            b bVar = new b(this, aVar);
            this.f25724c = bVar;
            bVar.f25729a = (PurchasingListener) this.f25727f.get(this.f25726e);
            this.f25723b = true;
            e();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | InvocationTargetException e10) {
            d(e10);
        }
    }

    private static void d(Exception exc) {
        w3.b(w3.w.ERROR, "Error adding Amazon IAP listener.", exc);
        exc.printStackTrace();
    }

    private void e() {
        if (this.f25725d) {
            OSUtils.S(new a());
        } else {
            PurchasingService.registerListener(this.f25722a, this.f25724c);
        }
    }

    void c() {
        if (this.f25723b) {
            try {
                PurchasingListener purchasingListener = (PurchasingListener) this.f25727f.get(this.f25726e);
                b bVar = this.f25724c;
                if (purchasingListener != bVar) {
                    bVar.f25729a = purchasingListener;
                    e();
                }
            } catch (IllegalAccessException e10) {
                e10.printStackTrace();
            }
        }
    }
}
