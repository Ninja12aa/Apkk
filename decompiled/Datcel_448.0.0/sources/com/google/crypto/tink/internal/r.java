package com.google.crypto.tink.internal;

import C0.C0030x;
import C0.L;
import C0.n0;
import N4.X;
import N4.r0;
import R2.C;
import S0.J;
import Y4.C0340s;
import Y4.O;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.internal.p002firebaseauthapi.zzahk;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.firebase.auth.FirebaseAuth;
import com.linn.datcel.R;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import org.apache.tika.utils.StringUtils;
import q.C1137t;
import q.M0;
import q.R0;
import t3.C1269b;
import u7.AbstractC1330t;
import v0.AbstractC1352O;
import v0.C1350M;
import x4.AbstractC1451L;
import y0.AbstractC1527v;
import z5.C1562c;
import z5.InterfaceC1565f;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public Object f10776a;

    /* renamed from: b, reason: collision with root package name */
    public Object f10777b;

    /* renamed from: c, reason: collision with root package name */
    public Object f10778c;

    /* renamed from: d, reason: collision with root package name */
    public Object f10779d;

    /* renamed from: e, reason: collision with root package name */
    public Object f10780e;

    /* renamed from: f, reason: collision with root package name */
    public Object f10781f;

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f10776a = obj;
        this.f10777b = obj2;
        this.f10778c = obj3;
        this.f10779d = obj4;
        this.f10780e = obj5;
        this.f10781f = obj6;
    }

    public static boolean c(int[] iArr, int i9) {
        for (int i10 : iArr) {
            if (i10 == i9) {
                return true;
            }
        }
        return false;
    }

    public static r e(String str, AbstractC0593i abstractC0593i, X x8, r0 r0Var, Integer num) {
        if (r0Var == r0.RAW) {
            if (num != null) {
                throw new GeneralSecurityException("Keys with output prefix type raw should not have an id requirement.");
            }
        } else if (num == null) {
            throw new GeneralSecurityException("Keys with output prefix type different from raw should have an id requirement.");
        }
        r rVar = new r();
        rVar.f10776a = str;
        rVar.f10777b = w.b(str);
        rVar.f10778c = abstractC0593i;
        rVar.f10779d = x8;
        rVar.f10780e = r0Var;
        rVar.f10781f = num;
        return rVar;
    }

    public static ColorStateList f(Context context, int i9) {
        int c3 = R0.c(context, R.attr.colorControlHighlight);
        int b9 = R0.b(context, R.attr.colorButtonNormal);
        int[] iArr = R0.f15203b;
        int[] iArr2 = R0.f15205d;
        int b10 = L.a.b(c3, i9);
        return new ColorStateList(new int[][]{iArr, iArr2, R0.f15204c, R0.f15207f}, new int[]{b9, b10, L.a.b(c3, i9), i9});
    }

    public static J h(L l, AbstractC1451L abstractC1451L, J j9, C1350M c1350m) {
        int b9;
        AbstractC1352O v9 = l.v();
        l.Y();
        if (l.f673e0.f961a.p()) {
            b9 = 0;
        } else {
            n0 n0Var = l.f673e0;
            b9 = n0Var.f961a.b(n0Var.f962b.f5898a);
        }
        Object l8 = v9.p() ? null : v9.l(b9);
        int b10 = (l.B() || v9.p()) ? -1 : v9.f(b9, c1350m, false).b(AbstractC1527v.M(l.t()) - c1350m.f16784e);
        for (int i9 = 0; i9 < abstractC1451L.size(); i9++) {
            J j10 = (J) abstractC1451L.get(i9);
            if (k(j10, l8, l.B(), l.q(), l.r(), b10)) {
                return j10;
            }
        }
        if (abstractC1451L.isEmpty() && j9 != null && k(j9, l8, l.B(), l.q(), l.r(), b10)) {
            return j9;
        }
        return null;
    }

    public static LayerDrawable i(M0 m02, Context context, int i9) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i9);
        Drawable c3 = m02.c(context, R.drawable.abc_star_black_48dp);
        Drawable c9 = m02.c(context, R.drawable.abc_star_half_black_48dp);
        if ((c3 instanceof BitmapDrawable) && c3.getIntrinsicWidth() == dimensionPixelSize && c3.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) c3;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            c3.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c3.draw(canvas);
            bitmapDrawable = new BitmapDrawable(createBitmap);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((c9 instanceof BitmapDrawable) && c9.getIntrinsicWidth() == dimensionPixelSize && c9.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) c9;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            c9.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            c9.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static boolean k(J j9, Object obj, boolean z8, int i9, int i10, int i11) {
        if (!j9.f5898a.equals(obj)) {
            return false;
        }
        int i12 = j9.f5899b;
        if (z8 && i12 == i9 && j9.f5900c == i10) {
            return true;
        }
        return !z8 && i12 == -1 && j9.f5902e == i11;
    }

    public static void m(Drawable drawable, int i9, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C1137t.f15375b;
        }
        mutate.setColorFilter(C1137t.c(i9, mode));
    }

    public void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.f10780e;
        if (hashMap == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap.put(str, str2);
    }

    public void b(D0.k kVar, J j9, AbstractC1352O abstractC1352O) {
        if (j9 == null) {
            return;
        }
        if (abstractC1352O.b(j9.f5898a) != -1) {
            kVar.o(j9, abstractC1352O);
            return;
        }
        AbstractC1352O abstractC1352O2 = (AbstractC1352O) ((x4.n0) this.f10778c).get(j9);
        if (abstractC1352O2 != null) {
            kVar.o(j9, abstractC1352O2);
        }
    }

    public Y2.h d() {
        String str = ((String) this.f10776a) == null ? " transportName" : StringUtils.EMPTY;
        if (((Y2.k) this.f10777b) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f10778c) == null) {
            str = AbstractC1330t.c(str, " eventMillis");
        }
        if (((Long) this.f10779d) == null) {
            str = AbstractC1330t.c(str, " uptimeMillis");
        }
        if (((HashMap) this.f10780e) == null) {
            str = AbstractC1330t.c(str, " autoMetadata");
        }
        if (str.isEmpty()) {
            return new Y2.h((String) this.f10776a, (Integer) this.f10781f, (Y2.k) this.f10777b, ((Long) this.f10778c).longValue(), ((Long) this.f10779d).longValue(), (HashMap) this.f10780e);
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }

    public Task g(Task task) {
        return task.continueWith(new L1.b(0), new C0030x(this, 14));
    }

    public ColorStateList j(Context context, int i9) {
        if (i9 == R.drawable.abc_edit_text_material) {
            return J.d.c(context, R.color.abc_tint_edittext);
        }
        if (i9 == 2131230826) {
            return J.d.c(context, R.color.abc_tint_switch_track);
        }
        if (i9 != R.drawable.abc_switch_thumb_material) {
            if (i9 == R.drawable.abc_btn_default_mtrl_shape) {
                return f(context, R0.c(context, R.attr.colorButtonNormal));
            }
            if (i9 == R.drawable.abc_btn_borderless_material) {
                return f(context, 0);
            }
            if (i9 == R.drawable.abc_btn_colored_material) {
                return f(context, R0.c(context, R.attr.colorAccent));
            }
            if (i9 == 2131230821 || i9 == R.drawable.abc_spinner_textfield_background_material) {
                return J.d.c(context, R.color.abc_tint_spinner);
            }
            if (c((int[]) this.f10777b, i9)) {
                return R0.d(context, R.attr.colorControlNormal);
            }
            if (c((int[]) this.f10780e, i9)) {
                return J.d.c(context, R.color.abc_tint_default);
            }
            if (c((int[]) this.f10781f, i9)) {
                return J.d.c(context, R.color.abc_tint_btn_checkable);
            }
            if (i9 == R.drawable.abc_seekbar_thumb_material) {
                return J.d.c(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d4 = R0.d(context, R.attr.colorSwitchThumbNormal);
        if (d4 == null || !d4.isStateful()) {
            iArr[0] = R0.f15203b;
            iArr2[0] = R0.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = R0.f15206e;
            iArr2[1] = R0.c(context, R.attr.colorControlActivated);
            iArr[2] = R0.f15207f;
            iArr2[2] = R0.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = R0.f15203b;
            iArr[0] = iArr3;
            iArr2[0] = d4.getColorForState(iArr3, 0);
            iArr[1] = R0.f15206e;
            iArr2[1] = R0.c(context, R.attr.colorControlActivated);
            iArr[2] = R0.f15207f;
            iArr2[2] = d4.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0102 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015f A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void l(String str, String str2, Bundle bundle) {
        int i9;
        String str3;
        String str4;
        InterfaceC1565f interfaceC1565f;
        boolean g2;
        int i10;
        PackageInfo c3;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        Q4.i iVar = (Q4.i) this.f10776a;
        iVar.b();
        bundle.putString("gmp_app_id", iVar.f5450c.f5459b);
        J5.v vVar = (J5.v) this.f10777b;
        synchronized (vVar) {
            try {
                if (vVar.f3954a == 0 && (c3 = vVar.c("com.google.android.gms")) != null) {
                    vVar.f3954a = c3.versionCode;
                }
                i9 = vVar.f3954a;
            } finally {
            }
        }
        bundle.putString("gmsv", Integer.toString(i9));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((J5.v) this.f10777b).a());
        J5.v vVar2 = (J5.v) this.f10777b;
        synchronized (vVar2) {
            try {
                if (((String) vVar2.f3958e) == null) {
                    vVar2.f();
                }
                str3 = (String) vVar2.f3958e;
            } finally {
            }
        }
        bundle.putString("app_ver_name", str3);
        Q4.i iVar2 = (Q4.i) this.f10776a;
        iVar2.b();
        try {
            str4 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(iVar2.f5449b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str4 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str4);
        try {
            String str5 = ((C5.a) Tasks.await(((C5.e) ((C5.f) this.f10781f)).e(false))).f1115a;
            if (TextUtils.isEmpty(str5)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", str5);
            }
        } catch (InterruptedException e9) {
            e = e9;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
            bundle.putString("appid", (String) Tasks.await(((C5.e) ((C5.f) this.f10781f)).c()));
            bundle.putString("cliv", "fcm-24.1.2");
            interfaceC1565f = (InterfaceC1565f) ((B5.b) this.f10780e).get();
            L5.b bVar = (L5.b) ((B5.b) this.f10779d).get();
            if (interfaceC1565f == null) {
                return;
            } else {
                return;
            }
        } catch (ExecutionException e10) {
            e = e10;
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e);
            bundle.putString("appid", (String) Tasks.await(((C5.e) ((C5.f) this.f10781f)).c()));
            bundle.putString("cliv", "fcm-24.1.2");
            interfaceC1565f = (InterfaceC1565f) ((B5.b) this.f10780e).get();
            L5.b bVar2 = (L5.b) ((B5.b) this.f10779d).get();
            if (interfaceC1565f == null) {
            }
        }
        bundle.putString("appid", (String) Tasks.await(((C5.e) ((C5.f) this.f10781f)).c()));
        bundle.putString("cliv", "fcm-24.1.2");
        interfaceC1565f = (InterfaceC1565f) ((B5.b) this.f10780e).get();
        L5.b bVar22 = (L5.b) ((B5.b) this.f10779d).get();
        if (interfaceC1565f == null || bVar22 == null) {
            return;
        }
        C1562c c1562c = (C1562c) interfaceC1565f;
        synchronized (c1562c) {
            long currentTimeMillis = System.currentTimeMillis();
            z5.g gVar = (z5.g) c1562c.f18054a.get();
            synchronized (gVar) {
                g2 = gVar.g(currentTimeMillis);
            }
            if (g2) {
                synchronized (gVar) {
                    String d4 = gVar.d(System.currentTimeMillis());
                    gVar.f18061a.edit().putString("last-used-date", d4).commit();
                    gVar.f(d4);
                }
                i10 = 3;
            } else {
                i10 = 1;
            }
        }
        if (i10 != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(B.j.d(i10)));
            bundle.putString("Firebase-Client", bVar22.a());
        }
    }

    public Task n(String str, String str2, Bundle bundle) {
        int i9;
        try {
            l(str, str2, bundle);
            C1269b c1269b = (C1269b) this.f10778c;
            E.g gVar = c1269b.f16261c;
            int i10 = gVar.i();
            t3.i iVar = t3.i.f16276c;
            if (i10 < 12000000) {
                return gVar.j() != 0 ? c1269b.a(bundle).continueWithTask(iVar, new l5.g(15, c1269b, bundle)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
            t3.o e9 = t3.o.e(c1269b.f16260b);
            synchronized (e9) {
                i9 = e9.f16298b;
                e9.f16298b = i9 + 1;
            }
            return e9.f(new t3.n(i9, 1, bundle, 1)).continueWith(iVar, t3.d.f16267b);
        } catch (InterruptedException | ExecutionException e10) {
            return Tasks.forException(e10);
        }
    }

    public void o(AbstractC1352O abstractC1352O) {
        D0.k kVar = new D0.k(4, 14);
        if (((AbstractC1451L) this.f10777b).isEmpty()) {
            b(kVar, (J) this.f10780e, abstractC1352O);
            if (!Objects.equals((J) this.f10781f, (J) this.f10780e)) {
                b(kVar, (J) this.f10781f, abstractC1352O);
            }
            if (!Objects.equals((J) this.f10779d, (J) this.f10780e) && !Objects.equals((J) this.f10779d, (J) this.f10781f)) {
                b(kVar, (J) this.f10779d, abstractC1352O);
            }
        } else {
            for (int i9 = 0; i9 < ((AbstractC1451L) this.f10777b).size(); i9++) {
                b(kVar, (J) ((AbstractC1451L) this.f10777b).get(i9), abstractC1352O);
            }
            if (!((AbstractC1451L) this.f10777b).contains((J) this.f10779d)) {
                b(kVar, (J) this.f10779d, abstractC1352O);
            }
        }
        this.f10778c = kVar.f();
    }

    public Task p(String str, Boolean bool) {
        Task s5;
        if (zzae.zzc(str)) {
            str = "*";
        }
        if (!bool.booleanValue() && (s5 = s(str)) != null) {
            return s5;
        }
        FirebaseAuth firebaseAuth = (FirebaseAuth) this.f10780e;
        return firebaseAuth.f10926e.zza(firebaseAuth.f10932k, "RECAPTCHA_ENTERPRISE").continueWithTask(new C(12, this, str, false));
    }

    public Task q(String str, Boolean bool, RecaptchaAction recaptchaAction) {
        if (zzae.zzc(str)) {
            str = "*";
        }
        Task s5 = s(str);
        if (bool.booleanValue() || s5 == null) {
            s5 = p(str, bool);
        }
        return s5.continueWithTask(new C0340s(recaptchaAction, 4));
    }

    public boolean r() {
        String zzb;
        zzahk zzahkVar = (zzahk) this.f10778c;
        if (zzahkVar == null || (zzb = zzahkVar.zzb("PHONE_PROVIDER")) == null) {
            return false;
        }
        return zzb.equals("AUDIT");
    }

    public Task s(String str) {
        Task task;
        synchronized (this.f10776a) {
            task = (Task) ((HashMap) this.f10777b).get(str);
        }
        return task;
    }

    public r(Q4.i iVar, FirebaseAuth firebaseAuth) {
        O o8 = new O();
        this.f10776a = new Object();
        this.f10777b = new HashMap();
        this.f10779d = iVar;
        this.f10780e = firebaseAuth;
        this.f10781f = o8;
    }
}
