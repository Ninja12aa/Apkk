package l3;

import B0.RunnableC0053p;
import O2.AbstractC0192d7;
import O2.AbstractC0291n6;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.lifecycle.G;
import com.github.dart_lang.jni.R;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import f0.AbstractC0928a;
import io.sentry.N0;
import io.sentry.SentryLevel;
import io.sentry.SentryLogEvent;
import io.sentry.SentryOptions;
import io.sentry.Y0;
import io.sentry.h1;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import n.C1430k0;
import n.C1434o;
import n.r0;
import q3.EnumC1613v0;
import q3.X0;
import r2.C1635b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class q implements io.sentry.logger.a, w3.b {

    /* renamed from: H, reason: collision with root package name */
    public Object f11524H;

    /* renamed from: L, reason: collision with root package name */
    public Object f11525L;

    /* renamed from: M, reason: collision with root package name */
    public Object f11526M;

    /* renamed from: Q, reason: collision with root package name */
    public Object f11527Q;

    /* renamed from: X, reason: collision with root package name */
    public Object f11528X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f11529Y;

    public /* synthetic */ q(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f11524H = obj;
        this.f11525L = obj2;
        this.f11526M = obj3;
        this.f11527Q = obj4;
        this.f11528X = obj5;
        this.f11529Y = obj6;
    }

    public static boolean h(int[] iArr, int i6) {
        for (int i7 : iArr) {
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, l3.q] */
    public static q i(String str, AbstractC0880h abstractC0880h, EnumC1613v0 enumC1613v0, X0 x02, Integer num) {
        if (x02 == X0.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        ?? obj = new Object();
        obj.f11524H = str;
        obj.f11525L = w.b(str);
        obj.f11526M = abstractC0880h;
        obj.f11527Q = enumC1613v0;
        obj.f11528X = x02;
        obj.f11529Y = num;
        return obj;
    }

    public static ColorStateList j(Context context, int i6) {
        int c6 = r0.c(context, R.attr.colorControlHighlight);
        int b6 = r0.b(context, R.attr.colorButtonNormal);
        int[] iArr = r0.f12000b;
        int[] iArr2 = r0.f12002d;
        int b7 = AbstractC0928a.b(c6, i6);
        return new ColorStateList(new int[][]{iArr, iArr2, r0.f12001c, r0.f12004f}, new int[]{b6, b7, AbstractC0928a.b(c6, i6), i6});
    }

    public static LayerDrawable m(C1430k0 c1430k0, Context context, int i6) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
        Drawable c6 = c1430k0.c(context, R.drawable.abc_star_black_48dp);
        Drawable c7 = c1430k0.c(context, R.drawable.abc_star_half_black_48dp);
        if ((c6 instanceof BitmapDrawable) && c6.getIntrinsicWidth() == dimensionPixelSize && c6.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) c6;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            c6.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c6.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((c7 instanceof BitmapDrawable) && c7.getIntrinsicWidth() == dimensionPixelSize && c7.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) c7;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            c7.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c7.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static void r(Drawable drawable, int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter e5;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C1434o.f11989b;
        }
        PorterDuff.Mode mode2 = C1434o.f11989b;
        synchronized (C1434o.class) {
            e5 = C1430k0.e(i6, mode);
        }
        mutate.setColorFilter(e5);
    }

    @Override // w3.b
    public Object a(Class cls) {
        if (((Set) this.f11524H).contains(w3.r.a(cls))) {
            Object a6 = ((w3.b) this.f11529Y).a(cls);
            if (!cls.equals(E3.b.class)) {
                return a6;
            }
            return new w3.s((Set) this.f11528X, (E3.b) a6);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + cls + ".");
    }

    @Override // w3.b
    public H3.a c(w3.r rVar) {
        if (((Set) this.f11527Q).contains(rVar)) {
            return ((w3.b) this.f11529Y).c(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<Set<" + rVar + ">>.");
    }

    @Override // io.sentry.logger.a
    public void close(boolean z3) {
        Y0 y02 = (Y0) this.f11527Q;
        if (z3) {
            p(true);
            y02.submit(new G(22, this));
        } else {
            y02.a(((SentryOptions) this.f11524H).getShutdownTimeoutMillis());
            while (!((ConcurrentLinkedQueue) this.f11526M).isEmpty()) {
                l();
            }
        }
    }

    @Override // w3.b
    public H3.a d(Class cls) {
        return g(w3.r.a(cls));
    }

    @Override // w3.b
    public Set e(w3.r rVar) {
        if (((Set) this.f11526M).contains(rVar)) {
            return ((w3.b) this.f11529Y).e(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Set<" + rVar + ">.");
    }

    @Override // w3.b
    public Object f(w3.r rVar) {
        if (((Set) this.f11524H).contains(rVar)) {
            return ((w3.b) this.f11529Y).f(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency " + rVar + ".");
    }

    @Override // io.sentry.logger.a
    public void flush(long j) {
        p(true);
        try {
            io.flutter.plugin.editing.a aVar = (io.flutter.plugin.editing.a) this.f11529Y;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar.getClass();
            ((io.sentry.transport.n) aVar.f7823L).tryAcquireSharedNanos(1, timeUnit.toNanos(j));
        } catch (InterruptedException e5) {
            ((SentryOptions) this.f11524H).getLogger().E(SentryLevel.ERROR, "Failed to flush log events", e5);
            Thread.currentThread().interrupt();
        }
    }

    @Override // w3.b
    public H3.a g(w3.r rVar) {
        if (((Set) this.f11525L).contains(rVar)) {
            return ((w3.b) this.f11529Y).g(rVar);
        }
        throw new RuntimeException("Attempting to request an undeclared dependency Provider<" + rVar + ">.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.concurrent.Executor, java.lang.Object] */
    public b3.o k(b3.o oVar) {
        return oVar.k(new Object(), new B1.a(14, this));
    }

    public void l() {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f11526M;
        ArrayList arrayList = new ArrayList(100);
        do {
            SentryLogEvent sentryLogEvent = (SentryLogEvent) concurrentLinkedQueue.poll();
            if (sentryLogEvent != null) {
                arrayList.add(sentryLogEvent);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 100);
        if (!arrayList.isEmpty()) {
            N0 n02 = (N0) this.f11525L;
            int i6 = 0;
            h1 h1Var = new h1(i6, arrayList);
            n02.getClass();
            try {
                n02.u(n02.l(h1Var), null);
            } catch (IOException e5) {
                n02.f8593b.getLogger().C(SentryLevel.WARNING, e5, "Capturing logs failed.", new Object[0]);
            }
            while (i6 < arrayList.size()) {
                io.sentry.transport.n nVar = (io.sentry.transport.n) ((io.flutter.plugin.editing.a) this.f11529Y).f7823L;
                int i7 = io.sentry.transport.n.f10376H;
                nVar.releaseShared(1);
                i6++;
            }
        }
    }

    public ColorStateList n(Context context, int i6) {
        if (i6 == R.drawable.abc_edit_text_material) {
            return AbstractC0192d7.a(context, R.color.abc_tint_edittext);
        }
        if (i6 == 2131165250) {
            return AbstractC0192d7.a(context, R.color.abc_tint_switch_track);
        }
        if (i6 == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList d6 = r0.d(context, R.attr.colorSwitchThumbNormal);
            if (d6 != null && d6.isStateful()) {
                int[] iArr3 = r0.f12000b;
                iArr[0] = iArr3;
                iArr2[0] = d6.getColorForState(iArr3, 0);
                iArr[1] = r0.f12003e;
                iArr2[1] = r0.c(context, R.attr.colorControlActivated);
                iArr[2] = r0.f12004f;
                iArr2[2] = d6.getDefaultColor();
            } else {
                iArr[0] = r0.f12000b;
                iArr2[0] = r0.b(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = r0.f12003e;
                iArr2[1] = r0.c(context, R.attr.colorControlActivated);
                iArr[2] = r0.f12004f;
                iArr2[2] = r0.c(context, R.attr.colorSwitchThumbNormal);
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i6 == R.drawable.abc_btn_default_mtrl_shape) {
            return j(context, r0.c(context, R.attr.colorButtonNormal));
        }
        if (i6 == R.drawable.abc_btn_borderless_material) {
            return j(context, 0);
        }
        if (i6 == R.drawable.abc_btn_colored_material) {
            return j(context, r0.c(context, R.attr.colorAccent));
        }
        if (i6 != 2131165245 && i6 != R.drawable.abc_spinner_textfield_background_material) {
            if (h((int[]) this.f11525L, i6)) {
                return r0.d(context, R.attr.colorControlNormal);
            }
            if (h((int[]) this.f11528X, i6)) {
                return AbstractC0192d7.a(context, R.color.abc_tint_default);
            }
            if (h((int[]) this.f11529Y, i6)) {
                return AbstractC0192d7.a(context, R.color.abc_tint_btn_checkable);
            }
            if (i6 == R.drawable.abc_seekbar_thumb_material) {
                return AbstractC0192d7.a(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        return AbstractC0192d7.a(context, R.color.abc_tint_spinner);
    }

    public void p(boolean z3) {
        int i6;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f11528X;
        if (z3) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        if (z3) {
            i6 = 0;
        } else {
            i6 = 5000;
        }
        try {
            ((Y0) this.f11527Q).b(new RunnableC0053p(23, this), i6);
        } catch (RejectedExecutionException e5) {
            atomicBoolean.set(false);
            ((SentryOptions) this.f11524H).getLogger().E(SentryLevel.WARNING, "Logs batch processor flush task rejected", e5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0101 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0164 A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void q(String str, String str2, Bundle bundle) {
        int i6;
        String str3;
        String str4;
        F3.i iVar;
        boolean l4;
        F3.h hVar;
        PackageInfo c6;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        t3.f fVar = (t3.f) this.f11524H;
        fVar.a();
        bundle.putString("gmp_app_id", fVar.f13053c.f13061b);
        O3.s sVar = (O3.s) this.f11525L;
        synchronized (sVar) {
            try {
                if (sVar.f3257a == 0 && (c6 = sVar.c("com.google.android.gms")) != null) {
                    sVar.f3257a = c6.versionCode;
                }
                i6 = sVar.f3257a;
            } finally {
            }
        }
        bundle.putString("gmsv", Integer.toString(i6));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((O3.s) this.f11525L).a());
        O3.s sVar2 = (O3.s) this.f11525L;
        synchronized (sVar2) {
            try {
                if (((String) sVar2.f3261e) == null) {
                    sVar2.e();
                }
                str3 = (String) sVar2.f3261e;
            } finally {
            }
        }
        bundle.putString("app_ver_name", str3);
        t3.f fVar2 = (t3.f) this.f11524H;
        fVar2.a();
        try {
            str4 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(fVar2.f13052b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str4 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str4);
        try {
            String str5 = ((I3.a) AbstractC0291n6.a(((I3.e) ((I3.f) this.f11529Y)).d())).f1475a;
            if (!TextUtils.isEmpty(str5)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str5);
            } else {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            }
        } catch (InterruptedException e5) {
            e = e5;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
            bundle.putString("appid", (String) AbstractC0291n6.a(((I3.e) ((I3.f) this.f11529Y)).c()));
            bundle.putString("cliv", "fcm-24.1.2");
            iVar = (F3.i) ((H3.a) this.f11528X).get();
            Q3.b bVar = (Q3.b) ((H3.a) this.f11527Q).get();
            if (iVar != null) {
            } else {
                return;
            }
        } catch (ExecutionException e6) {
            e = e6;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
            bundle.putString("appid", (String) AbstractC0291n6.a(((I3.e) ((I3.f) this.f11529Y)).c()));
            bundle.putString("cliv", "fcm-24.1.2");
            iVar = (F3.i) ((H3.a) this.f11528X).get();
            Q3.b bVar2 = (Q3.b) ((H3.a) this.f11527Q).get();
            if (iVar != null) {
            }
        }
        bundle.putString("appid", (String) AbstractC0291n6.a(((I3.e) ((I3.f) this.f11529Y)).c()));
        bundle.putString("cliv", "fcm-24.1.2");
        iVar = (F3.i) ((H3.a) this.f11528X).get();
        Q3.b bVar22 = (Q3.b) ((H3.a) this.f11527Q).get();
        if (iVar != null && bVar22 != null) {
            F3.e eVar = (F3.e) iVar;
            synchronized (eVar) {
                long currentTimeMillis = System.currentTimeMillis();
                F3.j jVar = (F3.j) eVar.f988a.get();
                synchronized (jVar) {
                    l4 = jVar.l(currentTimeMillis);
                }
                if (l4) {
                    synchronized (jVar) {
                        String e7 = jVar.e(System.currentTimeMillis());
                        ((SharedPreferences) jVar.f994a).edit().putString("last-used-date", e7).commit();
                        jVar.g(e7);
                    }
                    hVar = F3.h.GLOBAL;
                } else {
                    hVar = F3.h.NONE;
                }
            }
            if (hVar != F3.h.NONE) {
                bundle.putString("Firebase-Client-Log-Type", Integer.toString(hVar.a()));
                bundle.putString("Firebase-Client", bVar22.a());
            }
        }
    }

    public b3.o s(String str, String str2, Bundle bundle) {
        int i6;
        try {
            q(str, str2, bundle);
            C1635b c1635b = (C1635b) this.f11526M;
            r2.h hVar = r2.h.f12508M;
            K4.b bVar = c1635b.f12495c;
            if (bVar.n() < 12000000) {
                if (bVar.o() != 0) {
                    return c1635b.a(bundle).l(hVar, new io.sentry.util.q(c1635b, 8, bundle));
                }
                return AbstractC0291n6.d(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            r2.o b6 = r2.o.b(c1635b.f12494b);
            synchronized (b6) {
                i6 = b6.f12531a;
                b6.f12531a = i6 + 1;
            }
            return b6.c(new r2.m(i6, 1, bundle, 1)).k(hVar, r2.d.f12501L);
        } catch (InterruptedException | ExecutionException e5) {
            return AbstractC0291n6.d(e5);
        }
    }

    public q(SentryOptions sentryOptions, N0 n02) {
        Y0 y02 = new Y0(sentryOptions);
        this.f11528X = new AtomicBoolean(false);
        this.f11529Y = new io.flutter.plugin.editing.a(6);
        this.f11524H = sentryOptions;
        this.f11525L = n02;
        this.f11526M = new ConcurrentLinkedQueue();
        this.f11527Q = y02;
    }
}
