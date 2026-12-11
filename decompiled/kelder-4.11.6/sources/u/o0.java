package u;

import B.AbstractC0020i;
import D.M0;
import D.N0;
import D.Q0;
import D.W0;
import X2.AbstractC0322s4;
import X2.AbstractC0329u;
import android.accounts.Account;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.util.Size;
import android.view.Surface;
import c0.C0713b;
import com.facebook.appevents.codeless.internal.Constants;
import com.google.android.gms.internal.measurement.A7;
import com.google.android.gms.internal.measurement.AbstractC0800c7;
import com.google.android.gms.internal.measurement.AbstractC0842h;
import com.google.android.gms.internal.measurement.AbstractC0880k7;
import com.google.android.gms.internal.measurement.B6;
import com.google.android.gms.internal.measurement.B7;
import com.google.android.gms.internal.measurement.G2;
import com.google.android.gms.internal.measurement.I7;
import com.google.android.gms.internal.measurement.RunnableC0980v6;
import com.google.android.gms.internal.measurement.X7;
import com.google.android.gms.internal.measurement.Z6;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import h3.C1446a;
import io.flutter.embedding.android.KeyboardMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import mx.kelder.R;
import n.C1611o;
import n3.C1652c;
import n3.C1653d;
import o0.AbstractC1659a;
import r3.InterfaceC1720y;
import r3.InterfaceC1721z;

/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f12061a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12062b;

    /* renamed from: c, reason: collision with root package name */
    public Object f12063c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12064d;

    /* renamed from: e, reason: collision with root package name */
    public Object f12065e;

    /* renamed from: f, reason: collision with root package name */
    public Object f12066f;

    public o0(Context context) {
        this.f12062b = "files";
        this.f12063c = "common";
        this.f12064d = AbstractC0800c7.f7280b;
        this.f12065e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        C1653d c1653d = n3.h.f11355T;
        this.f12066f = new C1652c(4);
        AbstractC0842h.e(context != null, "Context cannot be null", new Object[0]);
        this.f12061a = context.getPackageName();
    }

    public static boolean a(int[] iArr, int i5) {
        for (int i6 : iArr) {
            if (i6 == i5) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList c(Context context, int i5) {
        int c6 = n.p0.c(context, R.attr.colorControlHighlight);
        int b2 = n.p0.b(context, R.attr.colorButtonNormal);
        int[] iArr = n.p0.f11201b;
        int[] iArr2 = n.p0.f11203d;
        int b4 = AbstractC1659a.b(c6, i5);
        return new ColorStateList(new int[][]{iArr, iArr2, n.p0.f11202c, n.p0.f11205f}, new int[]{b2, b4, AbstractC1659a.b(c6, i5), i5});
    }

    public static LayerDrawable f(n.k0 k0Var, Context context, int i5) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i5);
        Drawable c6 = k0Var.c(context, R.drawable.abc_star_black_48dp);
        Drawable c7 = k0Var.c(context, R.drawable.abc_star_half_black_48dp);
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

    public static void i(Drawable drawable, int i5, PorterDuff.Mode mode) {
        PorterDuffColorFilter e6;
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = C1611o.f11195b;
        }
        PorterDuff.Mode mode2 = C1611o.f11195b;
        synchronized (C1611o.class) {
            e6 = n.k0.e(i5, mode);
        }
        mutate.setColorFilter(e6);
    }

    public C0713b b() {
        String str = ((String) this.f12061a) == null ? " mimeType" : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (((W0) this.f12063c) == null) {
            str = AbstractC0020i.i(str, " inputTimebase");
        }
        if (((Integer) this.f12064d) == null) {
            str = AbstractC0020i.i(str, " bitrate");
        }
        if (((Integer) this.f12065e) == null) {
            str = AbstractC0020i.i(str, " sampleRate");
        }
        if (((Integer) this.f12066f) == null) {
            str = AbstractC0020i.i(str, " channelCount");
        }
        if (!str.isEmpty()) {
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
        String str2 = (String) this.f12061a;
        int intValue = ((Integer) this.f12062b).intValue();
        C0713b c0713b = new C0713b(str2, intValue, (W0) this.f12063c, ((Integer) this.f12064d).intValue(), ((Integer) this.f12065e).intValue(), ((Integer) this.f12066f).intValue());
        if (Objects.equals(str2, "audio/mp4a-latm") && intValue == -1) {
            throw new IllegalArgumentException("Encoder mime set to AAC, but no AAC profile was provided.");
        }
        return c0713b;
    }

    public Q0 d() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.f12064d;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        M0 e6 = M0.e((n0) this.f12063c, size);
        e6.f932b.f942c = 1;
        B.A0 a02 = new B.A0(surface);
        this.f12061a = a02;
        H.l.a(H.l.f(a02.f1019e), new n2.g(11, surface, surfaceTexture), AbstractC0329u.a());
        e6.c((B.A0) this.f12061a, B.E.f71d, -1);
        N0 n02 = (N0) this.f12066f;
        if (n02 != null) {
            n02.b();
        }
        N0 n03 = new N0(new B.K(5, this));
        this.f12066f = n03;
        e6.f936f = n03;
        return e6.d();
    }

    public ArrayList e() {
        ArrayList arrayList;
        synchronized (this.f12062b) {
            arrayList = new ArrayList((LinkedHashSet) this.f12063c);
        }
        return arrayList;
    }

    public ArrayList g() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.f12062b) {
            arrayList = new ArrayList();
            arrayList.addAll(e());
            synchronized (this.f12062b) {
                arrayList2 = new ArrayList((LinkedHashSet) this.f12065e);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public ColorStateList h(Context context, int i5) {
        if (i5 == R.drawable.abc_edit_text_material) {
            return AbstractC0322s4.a(context, R.color.abc_tint_edittext);
        }
        if (i5 == 2131165250) {
            return AbstractC0322s4.a(context, R.color.abc_tint_switch_track);
        }
        if (i5 != R.drawable.abc_switch_thumb_material) {
            if (i5 == R.drawable.abc_btn_default_mtrl_shape) {
                return c(context, n.p0.c(context, R.attr.colorButtonNormal));
            }
            if (i5 == R.drawable.abc_btn_borderless_material) {
                return c(context, 0);
            }
            if (i5 == R.drawable.abc_btn_colored_material) {
                return c(context, n.p0.c(context, R.attr.colorAccent));
            }
            if (i5 == 2131165245 || i5 == R.drawable.abc_spinner_textfield_background_material) {
                return AbstractC0322s4.a(context, R.color.abc_tint_spinner);
            }
            if (a((int[]) this.f12062b, i5)) {
                return n.p0.d(context, R.attr.colorControlNormal);
            }
            if (a((int[]) this.f12065e, i5)) {
                return AbstractC0322s4.a(context, R.color.abc_tint_default);
            }
            if (a((int[]) this.f12066f, i5)) {
                return AbstractC0322s4.a(context, R.color.abc_tint_btn_checkable);
            }
            if (i5 == R.drawable.abc_seekbar_thumb_material) {
                return AbstractC0322s4.a(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList d4 = n.p0.d(context, R.attr.colorSwitchThumbNormal);
        if (d4 == null || !d4.isStateful()) {
            iArr[0] = n.p0.f11201b;
            iArr2[0] = n.p0.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = n.p0.f11204e;
            iArr2[1] = n.p0.c(context, R.attr.colorControlActivated);
            iArr[2] = n.p0.f11205f;
            iArr2[2] = n.p0.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = n.p0.f11201b;
            iArr[0] = iArr3;
            iArr2[0] = d4.getColorForState(iArr3, 0);
            iArr[1] = n.p0.f11204e;
            iArr2[1] = n.p0.c(context, R.attr.colorControlActivated);
            iArr[2] = n.p0.f11205f;
            iArr2[2] = d4.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public r3.r j() {
        AtomicLong atomicLong;
        long j;
        final int i5;
        ListenableFuture listenableFuture;
        r3.Y y6 = (r3.Y) this.f12066f;
        if (y6.isDone()) {
            return y6;
        }
        do {
            atomicLong = (AtomicLong) this.f12062b;
            j = atomicLong.get();
            i5 = (int) (j >>> 32);
        } while (!atomicLong.compareAndSet(j, ((((int) j) + 1) & KeyboardMap.kValueMask) | (i5 << 32)));
        AtomicReference atomicReference = (AtomicReference) this.f12064d;
        r3.Y y7 = new r3.Y();
        ListenableFuture listenableFuture2 = (ListenableFuture) atomicReference.getAndSet(y7);
        r3.C c6 = r3.C.f11609S;
        if (listenableFuture2 == null) {
            G2 a3 = X7.a(new c4.a(this, i5, 1));
            r3.a0 a0Var = new r3.a0();
            a0Var.f11652a0 = new r3.Z(a0Var, a3);
            c6.execute(a0Var);
            listenableFuture = a0Var;
        } else {
            InterfaceC1721z interfaceC1721z = new InterfaceC1721z() { // from class: com.google.android.gms.internal.measurement.z7
                @Override // r3.InterfaceC1721z
                public final /* synthetic */ ListenableFuture apply(Object obj) {
                    return u.o0.this.n(i5);
                }
            };
            int i6 = X7.f7196a;
            listenableFuture = r3.K.a(listenableFuture2, Throwable.class, new B6(4, I7.a(), interfaceC1721z), (r3.X) this.f12065e);
        }
        y7.o(listenableFuture);
        A7 a7 = new A7(this, i5);
        y7.addListener(new B2.k(this, y7, a7, 2), c6);
        return a7;
    }

    public void k(String str) {
        AbstractC0842h.e(AbstractC0800c7.f7279a.matcher(str).matches(), "Module must match [a-z]+(_[a-z]+)*: %s", str);
        AbstractC0842h.e(!AbstractC0800c7.f7281c.contains(str), "Module name is reserved and cannot be used: %s", str);
        this.f12063c = str;
    }

    public void l(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        Pattern pattern = AbstractC0800c7.f7279a;
        this.f12065e = str;
    }

    public Uri m() {
        String f6;
        String str = (String) this.f12062b;
        String str2 = (String) this.f12063c;
        Account account = Z6.f7229a;
        Account account2 = (Account) this.f12064d;
        AbstractC0842h.e(account2.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
        AbstractC0842h.e(account2.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
        AbstractC0842h.e(account2.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
        if (Z6.f7229a.equals(account2)) {
            f6 = "shared";
        } else {
            String str3 = account2.type;
            String str4 = account2.name;
            f6 = AbstractC1781v.f(new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length()), str3, ":", str4);
        }
        String str5 = (String) this.f12065e;
        StringBuilder sb = new StringBuilder(f6.length() + str2.length() + str.length() + 2 + 1 + 1 + String.valueOf(str5).length());
        sb.append("/");
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        sb.append("/");
        sb.append(f6);
        sb.append("/");
        sb.append(str5);
        return new Uri.Builder().scheme(Constants.PLATFORM).authority((String) this.f12061a).path(sb.toString()).encodedFragment(AbstractC0880k7.a(((C1652c) this.f12066f).e())).build();
    }

    public r3.r n(int i5) {
        r3.C c6;
        AtomicLong atomicLong = (AtomicLong) this.f12062b;
        if (((int) (atomicLong.get() >>> 32)) > i5) {
            r3.L l6 = r3.L.f11626Z;
            return l6 != null ? l6 : new r3.L();
        }
        B7 b7 = new B7(i5);
        while (true) {
            AtomicReference atomicReference = (AtomicReference) this.f12063c;
            B7 b72 = (B7) atomicReference.get();
            if (b72 != null && b72.f6755Z > i5) {
                r3.L l7 = r3.L.f11626Z;
                return l7 != null ? l7 : new r3.L();
            }
            while (!atomicReference.compareAndSet(b72, b7)) {
                if (atomicReference.get() != b72) {
                    break;
                }
            }
            if (((int) (atomicLong.get() >>> 32)) > i5) {
                b7.cancel(true);
                while (!atomicReference.compareAndSet(b7, null) && atomicReference.get() == b7) {
                }
                return b7;
            }
            RunnableC0980v6 runnableC0980v6 = (RunnableC0980v6) this.f12061a;
            InterfaceC1720y interfaceC1720y = (InterfaceC1720y) runnableC0980v6.f7613T;
            if (interfaceC1720y == null || (c6 = (r3.C) runnableC0980v6.f7614U) == null) {
                b7.o((r3.Y) this.f12066f);
                return b7;
            }
            G2 a3 = X7.a(interfaceC1720y);
            r3.a0 a0Var = new r3.a0();
            a0Var.f11652a0 = new r3.Z(a0Var, a3);
            c6.execute(a0Var);
            b7.o(a0Var);
            return b7;
        }
    }

    public o0(InterfaceC1720y interfaceC1720y) {
        r3.C c6 = r3.C.f11609S;
        long j = Integer.MIN_VALUE;
        this.f12062b = new AtomicLong((j & KeyboardMap.kValueMask) | (j << 32));
        this.f12063c = new AtomicReference(null);
        this.f12064d = new AtomicReference(null);
        this.f12065e = new r3.X(c6);
        r3.Y y6 = new r3.Y();
        this.f12066f = y6;
        RunnableC0980v6 runnableC0980v6 = new RunnableC0980v6();
        runnableC0980v6.f7613T = interfaceC1720y;
        runnableC0980v6.f7614U = c6;
        this.f12061a = runnableC0980v6;
        y6.addListener(runnableC0980v6, c6);
    }

    public o0(String str, String str2, Set set) {
        C1446a c1446a = C1446a.f9905b;
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f12061a = unmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.f12063c = str;
        this.f12064d = str2;
        this.f12065e = c1446a;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (!it.hasNext()) {
            this.f12062b = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw AbstractC0020i.h(it);
    }
}
