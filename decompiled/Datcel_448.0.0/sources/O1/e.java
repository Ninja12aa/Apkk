package O1;

import U.L;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.lifecycle.C0399j;
import j.AbstractC0847a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.k;
import o4.C1035e;
import q.AbstractC1125m0;
import q.C1135s;
import s.C1221b;
import s.C1222c;
import s.C1225f;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public boolean f4979c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4980d;

    /* renamed from: e, reason: collision with root package name */
    public Object f4981e = null;

    /* renamed from: f, reason: collision with root package name */
    public Object f4982f = null;

    /* renamed from: a, reason: collision with root package name */
    public boolean f4977a = false;

    /* renamed from: b, reason: collision with root package name */
    public boolean f4978b = false;

    public static HashMap f(byte[] bArr) {
        HashMap hashMap = new HashMap();
        hashMap.put("enabled", Boolean.TRUE);
        hashMap.put("data", bArr);
        return hashMap;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f4980d;
        Drawable buttonDrawable = compoundButton.getButtonDrawable();
        if (buttonDrawable != null) {
            if (this.f4977a || this.f4978b) {
                Drawable mutate = buttonDrawable.mutate();
                if (this.f4977a) {
                    mutate.setTintList((ColorStateList) this.f4981e);
                }
                if (this.f4978b) {
                    mutate.setTintMode((PorterDuff.Mode) this.f4982f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(mutate);
            }
        }
    }

    public void b() {
        C1135s c1135s = (C1135s) this.f4980d;
        Drawable checkMarkDrawable = c1135s.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f4977a || this.f4978b) {
                Drawable mutate = checkMarkDrawable.mutate();
                if (this.f4977a) {
                    mutate.setTintList((ColorStateList) this.f4981e);
                }
                if (this.f4978b) {
                    mutate.setTintMode((PorterDuff.Mode) this.f4982f);
                }
                if (mutate.isStateful()) {
                    mutate.setState(c1135s.getDrawableState());
                }
                c1135s.setCheckMarkDrawable(mutate);
            }
        }
    }

    public Bundle c(String str) {
        if (!this.f4978b) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = (Bundle) this.f4981e;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = (Bundle) this.f4981e;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = (Bundle) this.f4981e;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f4981e = null;
        return bundle2;
    }

    public d d() {
        String str;
        d dVar;
        Iterator it = ((C1225f) this.f4980d).iterator();
        do {
            C1221b c1221b = (C1221b) it;
            if (!c1221b.hasNext()) {
                return null;
            }
            Map.Entry components = (Map.Entry) c1221b.next();
            k.e(components, "components");
            str = (String) components.getKey();
            dVar = (d) components.getValue();
        } while (!k.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006a A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:3:0x0022, B:5:0x0029, B:8:0x002f, B:9:0x0055, B:11:0x005c, B:12:0x0063, B:14:0x006a, B:21:0x003e, B:23:0x0044, B:25:0x004a), top: B:2:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(AttributeSet attributeSet, int i9) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f4980d;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC0847a.m;
        C1035e z8 = C1035e.z(context, attributeSet, iArr, i9);
        TypedArray typedArray = (TypedArray) z8.f14638b;
        L.l(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) z8.f14638b, i9);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(AbstractC1404c.l(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    compoundButton.setButtonTintList(z8.t(2));
                }
                if (typedArray.hasValue(3)) {
                    compoundButton.setButtonTintMode(AbstractC1125m0.c(typedArray.getInt(3, -1), null));
                }
                z8.A();
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(AbstractC1404c.l(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            z8.A();
        } catch (Throwable th) {
            z8.A();
            throw th;
        }
    }

    public void g(String str, d provider) {
        Object obj;
        k.f(provider, "provider");
        C1225f c1225f = (C1225f) this.f4980d;
        C1222c i9 = c1225f.i(str);
        if (i9 != null) {
            obj = i9.f15833b;
        } else {
            C1222c c1222c = new C1222c(str, provider);
            c1225f.f15842d++;
            C1222c c1222c2 = c1225f.f15840b;
            if (c1222c2 == null) {
                c1225f.f15839a = c1222c;
                c1225f.f15840b = c1222c;
            } else {
                c1222c2.f15834c = c1222c;
                c1222c.f15835d = c1222c2;
                c1225f.f15840b = c1222c;
            }
            obj = null;
        }
        if (((d) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public void h() {
        if (!this.f4979c) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        a aVar = (a) this.f4982f;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f4982f = aVar;
        try {
            C0399j.class.getDeclaredConstructor(new Class[0]);
            a aVar2 = (a) this.f4982f;
            if (aVar2 != null) {
                ((LinkedHashSet) aVar2.f4974b).add(C0399j.class.getName());
            }
        } catch (NoSuchMethodException e9) {
            throw new IllegalArgumentException("Class " + C0399j.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e9);
        }
    }
}
