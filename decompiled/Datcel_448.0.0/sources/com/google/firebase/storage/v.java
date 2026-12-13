package com.google.firebase.storage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Binder;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import g5.C0759b;
import g5.C0764g;
import g5.E;
import g5.M;
import h5.C0783a;
import j5.C0869g;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import org.apache.tika.utils.StringUtils;
import r0.RunnableC1183a;

/* loaded from: classes.dex */
public final class v implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11074a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11075b;

    public /* synthetic */ v(Object obj, int i9) {
        this.f11074a = i9;
        this.f11075b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String str;
        switch (this.f11074a) {
            case 0:
                y yVar = (y) this.f11075b;
                yVar.m.f4401e = false;
                N5.a aVar = yVar.f11089t;
                if (aVar != null) {
                    aVar.o();
                }
                N5.a aVar2 = new N5.a(yVar.l.b(), yVar.l.f11047b.f11009a, yVar.f11086q);
                yVar.f11089t = aVar2;
                yVar.m.a(aVar2, false);
                yVar.f11084o = yVar.f11089t.f4756e;
                Exception exc = yVar.f11089t.f4752a;
                if (exc == null) {
                    exc = yVar.f11083n;
                }
                yVar.f11083n = exc;
                int i9 = yVar.f11084o;
                if ((i9 != 308 && (i9 < 200 || i9 >= 300)) || yVar.f11083n != null || yVar.f11069h != 4) {
                    throw new IOException("Could not open resulting stream.");
                }
                String j9 = yVar.f11089t.j("ETag");
                if (!TextUtils.isEmpty(j9) && (str = yVar.f11090u) != null && !str.equals(j9)) {
                    yVar.f11084o = 409;
                    throw new IOException("The ETag on the server changed.");
                }
                yVar.f11090u = j9;
                N5.a aVar3 = yVar.f11089t;
                int i10 = aVar3.f4758g;
                return aVar3.f4759h;
            case 1:
                E e9 = (E) this.f11075b;
                e9.f12143g.g();
                M m = e9.f12138b;
                m.getClass();
                ArrayList arrayList = new ArrayList((ArrayList) m.f12162b);
                m.f12161a = C0759b.f12169b;
                m.f12162b = new ArrayList();
                return arrayList.isEmpty() ? Collections.EMPTY_LIST : E.a(e9, new C0783a(C0764g.f12192d, new C0869g(Boolean.TRUE), true));
            case 2:
                RunnableC1183a runnableC1183a = (RunnableC1183a) this.f11075b;
                runnableC1183a.f15660d.set(true);
                try {
                    Process.setThreadPriority(10);
                    runnableC1183a.f15661e.d();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        runnableC1183a.f15659c.set(true);
                        throw th;
                    } finally {
                        runnableC1183a.a(null);
                    }
                }
            default:
                View view = (View) ((WeakReference) this.f11075b).get();
                if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                    return StringUtils.EMPTY;
                }
                Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                kotlin.jvm.internal.k.e(createBitmap, "createBitmap(view.width,…t, Bitmap.Config.RGB_565)");
                view.draw(new Canvas(createBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                createBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
                String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                kotlin.jvm.internal.k.e(encodeToString, "encodeToString(outputStr…eArray(), Base64.NO_WRAP)");
                return encodeToString;
        }
    }

    public v(View view) {
        this.f11074a = 3;
        this.f11075b = new WeakReference(view);
    }
}
