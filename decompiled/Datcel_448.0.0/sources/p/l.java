package p;

import U.M;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public class l implements Menu {

    /* renamed from: L, reason: collision with root package name */
    public static final int[] f14813L = {1, 4, 5, 3, 2, 0};

    /* renamed from: A, reason: collision with root package name */
    public Drawable f14814A;

    /* renamed from: B, reason: collision with root package name */
    public View f14815B;

    /* renamed from: I, reason: collision with root package name */
    public n f14822I;

    /* renamed from: K, reason: collision with root package name */
    public boolean f14824K;

    /* renamed from: a, reason: collision with root package name */
    public final Context f14825a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f14826b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f14827c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f14828d;

    /* renamed from: e, reason: collision with root package name */
    public j f14829e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f14830f;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f14831t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f14832u;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList f14833v;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f14834w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f14835x;

    /* renamed from: z, reason: collision with root package name */
    public CharSequence f14837z;

    /* renamed from: y, reason: collision with root package name */
    public int f14836y = 0;

    /* renamed from: C, reason: collision with root package name */
    public boolean f14816C = false;

    /* renamed from: D, reason: collision with root package name */
    public boolean f14817D = false;

    /* renamed from: E, reason: collision with root package name */
    public boolean f14818E = false;

    /* renamed from: F, reason: collision with root package name */
    public boolean f14819F = false;

    /* renamed from: G, reason: collision with root package name */
    public final ArrayList f14820G = new ArrayList();

    /* renamed from: H, reason: collision with root package name */
    public final CopyOnWriteArrayList f14821H = new CopyOnWriteArrayList();

    /* renamed from: J, reason: collision with root package name */
    public boolean f14823J = false;

    public l(Context context) {
        boolean z8;
        boolean z9 = false;
        this.f14825a = context;
        Resources resources = context.getResources();
        this.f14826b = resources;
        this.f14830f = new ArrayList();
        this.f14831t = new ArrayList();
        this.f14832u = true;
        this.f14833v = new ArrayList();
        this.f14834w = new ArrayList();
        this.f14835x = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = M.f6630a;
            if (Build.VERSION.SDK_INT >= 28) {
                z8 = M.b.n(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                z8 = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (z8) {
                z9 = true;
            }
        }
        this.f14828d = z9;
    }

    public final n a(int i9, int i10, int i11, CharSequence charSequence) {
        int i12;
        int i13 = ((-65536) & i11) >> 16;
        if (i13 < 0 || i13 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i14 = (f14813L[i13] << 16) | (65535 & i11);
        n nVar = new n(this, i9, i10, i11, i14, charSequence, this.f14836y);
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i12 = 0;
                break;
            }
            if (((n) arrayList.get(size)).f14859d <= i14) {
                i12 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i12, nVar);
        p(true);
        return nVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i9, int i10, int i11, ComponentName componentName, Intent[] intentArr, Intent intent, int i12, MenuItem[] menuItemArr) {
        int i13;
        PackageManager packageManager = this.f14825a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i12 & 1) == 0) {
            removeGroup(i9);
        }
        for (int i14 = 0; i14 < size; i14++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i14);
            int i15 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i15 < 0 ? intent : intentArr[i15]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            n a2 = a(i9, i10, i11, resolveInfo.loadLabel(packageManager));
            a2.setIcon(resolveInfo.loadIcon(packageManager));
            a2.f14862t = intent2;
            if (menuItemArr != null && (i13 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i13] = a2;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(x xVar, Context context) {
        this.f14821H.add(new WeakReference(xVar));
        xVar.g(context, this);
        this.f14835x = true;
    }

    public final void c(boolean z8) {
        if (this.f14819F) {
            return;
        }
        this.f14819F = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f14821H;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            x xVar = (x) weakReference.get();
            if (xVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                xVar.a(this, z8);
            }
        }
        this.f14819F = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        n nVar = this.f14822I;
        if (nVar != null) {
            d(nVar);
        }
        this.f14830f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f14814A = null;
        this.f14837z = null;
        this.f14815B = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(n nVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f14821H;
        boolean z8 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f14822I == nVar) {
            w();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                x xVar = (x) weakReference.get();
                if (xVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z8 = xVar.k(nVar);
                    if (z8) {
                        break;
                    }
                }
            }
            v();
            if (z8) {
                this.f14822I = null;
            }
        }
        return z8;
    }

    public boolean e(l lVar, MenuItem menuItem) {
        j jVar = this.f14829e;
        return jVar != null && jVar.g(lVar, menuItem);
    }

    public boolean f(n nVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f14821H;
        boolean z8 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            x xVar = (x) weakReference.get();
            if (xVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z8 = xVar.h(nVar);
                if (z8) {
                    break;
                }
            }
        }
        v();
        if (z8) {
            this.f14822I = nVar;
        }
        return z8;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i9) {
        MenuItem findItem;
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) arrayList.get(i10);
            if (nVar.f14856a == i9) {
                return nVar;
            }
            if (nVar.hasSubMenu() && (findItem = nVar.f14842B.findItem(i9)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final n g(int i9, KeyEvent keyEvent) {
        ArrayList arrayList = this.f14820G;
        arrayList.clear();
        h(arrayList, i9, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (n) arrayList.get(0);
        }
        boolean n2 = n();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) arrayList.get(i10);
            char c3 = n2 ? nVar.f14865w : nVar.f14863u;
            char[] cArr = keyData.meta;
            if ((c3 == cArr[0] && (metaState & 2) == 0) || ((c3 == cArr[2] && (metaState & 2) != 0) || (n2 && c3 == '\b' && i9 == 67))) {
                return nVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i9) {
        return (MenuItem) this.f14830f.get(i9);
    }

    public final void h(ArrayList arrayList, int i9, KeyEvent keyEvent) {
        boolean n2 = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i9 == 67) {
            ArrayList arrayList2 = this.f14830f;
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                n nVar = (n) arrayList2.get(i10);
                if (nVar.hasSubMenu()) {
                    nVar.f14842B.h(arrayList, i9, keyEvent);
                }
                char c3 = n2 ? nVar.f14865w : nVar.f14863u;
                if ((modifiers & 69647) == ((n2 ? nVar.f14866x : nVar.f14864v) & 69647) && c3 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c3 == cArr[0] || c3 == cArr[2] || (n2 && c3 == '\b' && i9 == 67)) && nVar.isEnabled()) {
                        arrayList.add(nVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f14824K) {
            return true;
        }
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (((n) arrayList.get(i9)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList l = l();
        if (this.f14835x) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f14821H;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z8 = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                x xVar = (x) weakReference.get();
                if (xVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z8 |= xVar.i();
                }
            }
            ArrayList arrayList = this.f14833v;
            ArrayList arrayList2 = this.f14834w;
            if (z8) {
                arrayList.clear();
                arrayList2.clear();
                int size = l.size();
                for (int i9 = 0; i9 < size; i9++) {
                    n nVar = (n) l.get(i9);
                    if ((nVar.f14851K & 32) == 32) {
                        arrayList.add(nVar);
                    } else {
                        arrayList2.add(nVar);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(l());
            }
            this.f14835x = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i9, KeyEvent keyEvent) {
        return g(i9, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList l() {
        boolean z8 = this.f14832u;
        ArrayList arrayList = this.f14831t;
        if (!z8) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f14830f;
        int size = arrayList2.size();
        for (int i9 = 0; i9 < size; i9++) {
            n nVar = (n) arrayList2.get(i9);
            if (nVar.isVisible()) {
                arrayList.add(nVar);
            }
        }
        this.f14832u = false;
        this.f14835x = true;
        return arrayList;
    }

    public boolean m() {
        return this.f14823J;
    }

    public boolean n() {
        return this.f14827c;
    }

    public boolean o() {
        return this.f14828d;
    }

    public final void p(boolean z8) {
        if (this.f14816C) {
            this.f14817D = true;
            if (z8) {
                this.f14818E = true;
                return;
            }
            return;
        }
        if (z8) {
            this.f14832u = true;
            this.f14835x = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f14821H;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        w();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            x xVar = (x) weakReference.get();
            if (xVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                xVar.d();
            }
        }
        v();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i9, int i10) {
        return q(findItem(i9), null, i10);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i9, KeyEvent keyEvent, int i10) {
        n g2 = g(i9, keyEvent);
        boolean q4 = g2 != null ? q(g2, null, i10) : false;
        if ((i10 & 2) != 0) {
            c(true);
        }
        return q4;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(MenuItem menuItem, x xVar, int i9) {
        boolean z8;
        n nVar = (n) menuItem;
        if (nVar == null || !nVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = nVar.f14843C;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(nVar)) {
            l lVar = nVar.f14841A;
            if (!lVar.e(lVar, nVar)) {
                Intent intent = nVar.f14862t;
                if (intent != null) {
                    try {
                        lVar.f14825a.startActivity(intent);
                    } catch (ActivityNotFoundException e9) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e9);
                    }
                }
                o oVar = nVar.f14854N;
                if (oVar == null || !oVar.f14870b.onPerformDefaultAction()) {
                    z8 = false;
                    o oVar2 = nVar.f14854N;
                    boolean z9 = oVar2 == null && oVar2.f14870b.hasSubMenu();
                    if (!nVar.e()) {
                        z8 |= nVar.expandActionView();
                        if (z8) {
                            c(true);
                        }
                    } else if (nVar.hasSubMenu() || z9) {
                        if ((i9 & 4) == 0) {
                            c(false);
                        }
                        if (!nVar.hasSubMenu()) {
                            D d4 = new D(this.f14825a, this, nVar);
                            nVar.f14842B = d4;
                            d4.setHeaderTitle(nVar.f14860e);
                        }
                        D d7 = nVar.f14842B;
                        if (z9) {
                            s sVar = oVar2.f14871c;
                            oVar2.f14870b.onPrepareSubMenu(d7);
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList = this.f14821H;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            r0 = xVar != null ? xVar.e(d7) : false;
                            Iterator it = copyOnWriteArrayList.iterator();
                            while (it.hasNext()) {
                                WeakReference weakReference = (WeakReference) it.next();
                                x xVar2 = (x) weakReference.get();
                                if (xVar2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!r0) {
                                    r0 = xVar2.e(d7);
                                }
                            }
                        }
                        z8 |= r0;
                        if (!z8) {
                            c(true);
                        }
                    } else if ((i9 & 1) == 0) {
                        c(true);
                    }
                    return z8;
                }
            }
        }
        z8 = true;
        o oVar22 = nVar.f14854N;
        if (oVar22 == null) {
        }
        if (!nVar.e()) {
        }
        return z8;
    }

    public final void r(x xVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f14821H;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            x xVar2 = (x) weakReference.get();
            if (xVar2 == null || xVar2 == xVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i9) {
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (((n) arrayList.get(i11)).f14857b == i9) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            int size2 = arrayList.size() - i11;
            while (true) {
                int i12 = i10 + 1;
                if (i10 >= size2 || ((n) arrayList.get(i11)).f14857b != i9) {
                    break;
                }
                if (i11 >= 0) {
                    ArrayList arrayList2 = this.f14830f;
                    if (i11 < arrayList2.size()) {
                        arrayList2.remove(i11);
                    }
                }
                i10 = i12;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i9) {
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                i10 = -1;
                break;
            } else if (((n) arrayList.get(i10)).f14856a == i9) {
                break;
            } else {
                i10++;
            }
        }
        if (i10 >= 0) {
            ArrayList arrayList2 = this.f14830f;
            if (i10 >= arrayList2.size()) {
                return;
            }
            arrayList2.remove(i10);
            p(true);
        }
    }

    public final void s(Bundle bundle) {
        MenuItem findItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = this.f14830f.size();
        for (int i9 = 0; i9 < size; i9++) {
            MenuItem item = getItem(i9);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((D) item.getSubMenu()).s(bundle);
            }
        }
        int i10 = bundle.getInt("android:menu:expandedactionview");
        if (i10 <= 0 || (findItem = findItem(i10)) == null) {
            return;
        }
        findItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i9, boolean z8, boolean z9) {
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) arrayList.get(i10);
            if (nVar.f14857b == i9) {
                nVar.f14851K = (nVar.f14851K & (-5)) | (z9 ? 4 : 0);
                nVar.setCheckable(z8);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z8) {
        this.f14823J = z8;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i9, boolean z8) {
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) arrayList.get(i10);
            if (nVar.f14857b == i9) {
                nVar.setEnabled(z8);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i9, boolean z8) {
        ArrayList arrayList = this.f14830f;
        int size = arrayList.size();
        boolean z9 = false;
        for (int i10 = 0; i10 < size; i10++) {
            n nVar = (n) arrayList.get(i10);
            if (nVar.f14857b == i9) {
                int i11 = nVar.f14851K;
                int i12 = (i11 & (-9)) | (z8 ? 0 : 8);
                nVar.f14851K = i12;
                if (i11 != i12) {
                    z9 = true;
                }
            }
        }
        if (z9) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z8) {
        this.f14827c = z8;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f14830f.size();
    }

    public final void t(Bundle bundle) {
        int size = this.f14830f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i9 = 0; i9 < size; i9++) {
            MenuItem item = getItem(i9);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((D) item.getSubMenu()).t(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void u(int i9, CharSequence charSequence, int i10, Drawable drawable, View view) {
        if (view != null) {
            this.f14815B = view;
            this.f14837z = null;
            this.f14814A = null;
        } else {
            if (i9 > 0) {
                this.f14837z = this.f14826b.getText(i9);
            } else if (charSequence != null) {
                this.f14837z = charSequence;
            }
            if (i10 > 0) {
                this.f14814A = this.f14825a.getDrawable(i10);
            } else if (drawable != null) {
                this.f14814A = drawable;
            }
            this.f14815B = null;
        }
        p(false);
    }

    public final void v() {
        this.f14816C = false;
        if (this.f14817D) {
            this.f14817D = false;
            p(this.f14818E);
        }
    }

    public final void w() {
        if (this.f14816C) {
            return;
        }
        this.f14816C = true;
        this.f14817D = false;
        this.f14818E = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9) {
        return a(0, 0, 0, this.f14826b.getString(i9));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9) {
        return addSubMenu(0, 0, 0, this.f14826b.getString(i9));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, CharSequence charSequence) {
        return a(i9, i10, i11, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, CharSequence charSequence) {
        n a2 = a(i9, i10, i11, charSequence);
        D d4 = new D(this.f14825a, this, a2);
        a2.f14842B = d4;
        d4.setHeaderTitle(a2.f14860e);
        return d4;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, int i12) {
        return a(i9, i10, i11, this.f14826b.getString(i12));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, int i12) {
        return addSubMenu(i9, i10, i11, this.f14826b.getString(i12));
    }

    public l k() {
        return this;
    }
}
