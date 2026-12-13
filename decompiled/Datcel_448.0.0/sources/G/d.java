package G;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class d extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public a f2275a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2276b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2277c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2278d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2279e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2280f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2281g;

    /* renamed from: h, reason: collision with root package name */
    public int f2282h;

    /* renamed from: i, reason: collision with root package name */
    public int f2283i;

    /* renamed from: j, reason: collision with root package name */
    public int f2284j;

    /* renamed from: k, reason: collision with root package name */
    public View f2285k;
    public View l;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2286n;

    /* renamed from: o, reason: collision with root package name */
    public final Rect f2287o;

    public d() {
        super(-2, -2);
        this.f2276b = false;
        this.f2277c = 0;
        this.f2278d = 0;
        this.f2279e = -1;
        this.f2280f = -1;
        this.f2281g = 0;
        this.f2282h = 0;
        this.f2287o = new Rect();
    }

    public final boolean a(int i9) {
        if (i9 == 0) {
            return this.m;
        }
        if (i9 != 1) {
            return false;
        }
        return this.f2286n;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar;
        this.f2276b = false;
        this.f2277c = 0;
        this.f2278d = 0;
        this.f2279e = -1;
        this.f2280f = -1;
        this.f2281g = 0;
        this.f2282h = 0;
        this.f2287o = new Rect();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F.a.f2091b);
        this.f2277c = obtainStyledAttributes.getInteger(0, 0);
        this.f2280f = obtainStyledAttributes.getResourceId(1, -1);
        this.f2278d = obtainStyledAttributes.getInteger(2, 0);
        this.f2279e = obtainStyledAttributes.getInteger(6, -1);
        this.f2281g = obtainStyledAttributes.getInt(5, 0);
        this.f2282h = obtainStyledAttributes.getInt(4, 0);
        boolean hasValue = obtainStyledAttributes.hasValue(3);
        this.f2276b = hasValue;
        if (hasValue) {
            String string = obtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f8783G;
            if (TextUtils.isEmpty(string)) {
                aVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f8783G;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f8785I;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f8784H);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    aVar = (a) constructor.newInstance(context, attributeSet);
                } catch (Exception e9) {
                    throw new RuntimeException(U4.e.h("Could not inflate Behavior subclass ", string), e9);
                }
            }
            this.f2275a = aVar;
        }
        obtainStyledAttributes.recycle();
        a aVar2 = this.f2275a;
        if (aVar2 != null) {
            aVar2.c(this);
        }
    }

    public d(d dVar) {
        super((ViewGroup.MarginLayoutParams) dVar);
        this.f2276b = false;
        this.f2277c = 0;
        this.f2278d = 0;
        this.f2279e = -1;
        this.f2280f = -1;
        this.f2281g = 0;
        this.f2282h = 0;
        this.f2287o = new Rect();
    }

    public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f2276b = false;
        this.f2277c = 0;
        this.f2278d = 0;
        this.f2279e = -1;
        this.f2280f = -1;
        this.f2281g = 0;
        this.f2282h = 0;
        this.f2287o = new Rect();
    }

    public d(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f2276b = false;
        this.f2277c = 0;
        this.f2278d = 0;
        this.f2279e = -1;
        this.f2280f = -1;
        this.f2281g = 0;
        this.f2282h = 0;
        this.f2287o = new Rect();
    }
}
