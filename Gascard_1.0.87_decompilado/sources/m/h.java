package m;

import B0.P;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import c0.AbstractC0747F;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import n.InterfaceC1432m;
import n0.AbstractC1445A;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class h implements Menu {

    /* renamed from: u, reason: collision with root package name */
    public static final int[] f11623u = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    public final Context f11624a;

    /* renamed from: b, reason: collision with root package name */
    public final Resources f11625b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11626c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11627d;

    /* renamed from: e, reason: collision with root package name */
    public io.flutter.plugin.editing.a f11628e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f11629f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f11630g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11631h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f11632i;
    public final ArrayList j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11633k;

    /* renamed from: l, reason: collision with root package name */
    public CharSequence f11634l;

    /* renamed from: s, reason: collision with root package name */
    public i f11641s;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11635m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11636n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11637o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11638p = false;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f11639q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArrayList f11640r = new CopyOnWriteArrayList();

    /* renamed from: t, reason: collision with root package name */
    public boolean f11642t = false;

    public h(Context context) {
        boolean z3;
        boolean z4 = false;
        this.f11624a = context;
        Resources resources = context.getResources();
        this.f11625b = resources;
        this.f11629f = new ArrayList();
        this.f11630g = new ArrayList();
        this.f11631h = true;
        this.f11632i = new ArrayList();
        this.j = new ArrayList();
        this.f11633k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = AbstractC1445A.f12034a;
            if (Build.VERSION.SDK_INT >= 28) {
                z3 = AbstractC0747F.t(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                if (identifier != 0 && resources2.getBoolean(identifier)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
            if (z3) {
                z4 = true;
            }
        }
        this.f11627d = z4;
    }

    public final i a(int i6, int i7, int i8, CharSequence charSequence) {
        int i9;
        int i10 = ((-65536) & i8) >> 16;
        if (i10 >= 0 && i10 < 6) {
            int i11 = (f11623u[i10] << 16) | (65535 & i8);
            i iVar = new i(this, i6, i7, i8, i11, charSequence);
            ArrayList arrayList = this.f11629f;
            int size = arrayList.size() - 1;
            while (true) {
                if (size >= 0) {
                    if (((i) arrayList.get(size)).f11648d <= i11) {
                        i9 = size + 1;
                        break;
                    }
                    size--;
                } else {
                    i9 = 0;
                    break;
                }
            }
            arrayList.add(i9, iVar);
            o(true);
            return iVar;
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        int i10;
        Intent intent2;
        int i11;
        PackageManager packageManager = this.f11624a.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        if (queryIntentActivityOptions != null) {
            i10 = queryIntentActivityOptions.size();
        } else {
            i10 = 0;
        }
        if ((i9 & 1) == 0) {
            removeGroup(i6);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i12);
            int i13 = resolveInfo.specificIndex;
            if (i13 < 0) {
                intent2 = intent;
            } else {
                intent2 = intentArr[i13];
            }
            Intent intent3 = new Intent(intent2);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent3.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            i a6 = a(i6, i7, i8, resolveInfo.loadLabel(packageManager));
            a6.setIcon(resolveInfo.loadIcon(packageManager));
            a6.f11651g = intent3;
            if (menuItemArr != null && (i11 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i11] = a6;
            }
        }
        return i10;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(n nVar, Context context) {
        this.f11640r.add(new WeakReference(nVar));
        nVar.f(context, this);
        this.f11633k = true;
    }

    public final void c(boolean z3) {
        if (this.f11638p) {
            return;
        }
        this.f11638p = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f11640r;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            n nVar = (n) weakReference.get();
            if (nVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                nVar.b(this, z3);
            }
        }
        this.f11638p = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        i iVar = this.f11641s;
        if (iVar != null) {
            d(iVar);
        }
        this.f11629f.clear();
        o(true);
    }

    public final void clearHeader() {
        this.f11634l = null;
        o(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(i iVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f11640r;
        boolean z3 = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f11641s == iVar) {
            s();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                n nVar = (n) weakReference.get();
                if (nVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    z3 = nVar.k(iVar);
                    if (z3) {
                        break;
                    }
                }
            }
            r();
            if (z3) {
                this.f11641s = null;
            }
        }
        return z3;
    }

    public boolean e(h hVar, MenuItem menuItem) {
        InterfaceC1432m interfaceC1432m;
        io.flutter.plugin.editing.a aVar = this.f11628e;
        if (aVar != null && (interfaceC1432m = ((ActionMenuView) aVar.f7823L).f5638u0) != null) {
            Iterator it = ((CopyOnWriteArrayList) ((Toolbar) ((io.flutter.plugin.editing.a) interfaceC1432m).f7823L).f5701C0.f7338Q).iterator();
            while (it.hasNext()) {
                if (((P) it.next()).f430a.p()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean f(i iVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f11640r;
        boolean z3 = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        s();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            n nVar = (n) weakReference.get();
            if (nVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z3 = nVar.e(iVar);
                if (z3) {
                    break;
                }
            }
        }
        r();
        if (z3) {
            this.f11641s = iVar;
        }
        return z3;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i6) {
        MenuItem findItem;
        ArrayList arrayList = this.f11629f;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            i iVar = (i) arrayList.get(i7);
            if (iVar.f11645a == i6) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (findItem = iVar.f11658o.findItem(i6)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public final i g(int i6, KeyEvent keyEvent) {
        char c6;
        ArrayList arrayList = this.f11639q;
        arrayList.clear();
        h(arrayList, i6, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (i) arrayList.get(0);
        }
        boolean m6 = m();
        for (int i7 = 0; i7 < size; i7++) {
            i iVar = (i) arrayList.get(i7);
            if (m6) {
                c6 = iVar.j;
            } else {
                c6 = iVar.f11652h;
            }
            char[] cArr = keyData.meta;
            if ((c6 == cArr[0] && (metaState & 2) == 0) || ((c6 == cArr[2] && (metaState & 2) != 0) || (m6 && c6 == '\b' && i6 == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i6) {
        return (MenuItem) this.f11629f.get(i6);
    }

    public final void h(List list, int i6, KeyEvent keyEvent) {
        char c6;
        int i7;
        boolean m6 = m();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i6 == 67) {
            ArrayList arrayList = this.f11629f;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                i iVar = (i) arrayList.get(i8);
                if (iVar.hasSubMenu()) {
                    iVar.f11658o.h(list, i6, keyEvent);
                }
                if (m6) {
                    c6 = iVar.j;
                } else {
                    c6 = iVar.f11652h;
                }
                if (m6) {
                    i7 = iVar.f11654k;
                } else {
                    i7 = iVar.f11653i;
                }
                if ((modifiers & 69647) == (i7 & 69647) && c6 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c6 == cArr[0] || c6 == cArr[2] || (m6 && c6 == '\b' && i6 == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        ArrayList arrayList = this.f11629f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((i) arrayList.get(i6)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList k6 = k();
        if (!this.f11633k) {
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f11640r;
        Iterator it = copyOnWriteArrayList.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            n nVar = (n) weakReference.get();
            if (nVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                z3 |= nVar.g();
            }
        }
        ArrayList arrayList = this.f11632i;
        ArrayList arrayList2 = this.j;
        if (z3) {
            arrayList.clear();
            arrayList2.clear();
            int size = k6.size();
            for (int i6 = 0; i6 < size; i6++) {
                i iVar = (i) k6.get(i6);
                if ((iVar.f11667x & 32) == 32) {
                    arrayList.add(iVar);
                } else {
                    arrayList2.add(iVar);
                }
            }
        } else {
            arrayList.clear();
            arrayList2.clear();
            arrayList2.addAll(k());
        }
        this.f11633k = false;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        if (g(i6, keyEvent) != null) {
            return true;
        }
        return false;
    }

    public final ArrayList k() {
        boolean z3 = this.f11631h;
        ArrayList arrayList = this.f11630g;
        if (!z3) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f11629f;
        int size = arrayList2.size();
        for (int i6 = 0; i6 < size; i6++) {
            i iVar = (i) arrayList2.get(i6);
            if (iVar.isVisible()) {
                arrayList.add(iVar);
            }
        }
        this.f11631h = false;
        this.f11633k = true;
        return arrayList;
    }

    public boolean l() {
        return this.f11642t;
    }

    public boolean m() {
        return this.f11626c;
    }

    public boolean n() {
        return this.f11627d;
    }

    public final void o(boolean z3) {
        if (!this.f11635m) {
            if (z3) {
                this.f11631h = true;
                this.f11633k = true;
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f11640r;
            if (!copyOnWriteArrayList.isEmpty()) {
                s();
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    n nVar = (n) weakReference.get();
                    if (nVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else {
                        nVar.c();
                    }
                }
                r();
                return;
            }
            return;
        }
        this.f11636n = true;
        if (z3) {
            this.f11637o = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(MenuItem menuItem, j jVar, int i6) {
        boolean z3;
        i iVar = (i) menuItem;
        boolean z4 = false;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        h hVar = iVar.f11657n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = iVar.f11659p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(iVar)) && !hVar.e(hVar, iVar)) {
            Intent intent = iVar.f11651g;
            if (intent != null) {
                try {
                    hVar.f11624a.startActivity(intent);
                } catch (ActivityNotFoundException e5) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e5);
                }
            }
            z3 = false;
            if ((iVar.f11668y & 8) == 0 && iVar.f11669z != null) {
                z3 |= iVar.expandActionView();
                if (z3) {
                    c(true);
                }
            } else if (iVar.hasSubMenu()) {
                if ((i6 & 1) == 0) {
                    c(true);
                }
            } else {
                if ((i6 & 4) == 0) {
                    c(false);
                }
                if (!iVar.hasSubMenu()) {
                    r rVar = new r(this.f11624a, this, iVar);
                    iVar.f11658o = rVar;
                    rVar.setHeaderTitle(iVar.f11649e);
                }
                r rVar2 = iVar.f11658o;
                CopyOnWriteArrayList copyOnWriteArrayList = this.f11640r;
                if (!copyOnWriteArrayList.isEmpty()) {
                    if (jVar != null) {
                        z4 = jVar.h(rVar2);
                    }
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        WeakReference weakReference = (WeakReference) it.next();
                        n nVar = (n) weakReference.get();
                        if (nVar == null) {
                            copyOnWriteArrayList.remove(weakReference);
                        } else if (!z4) {
                            z4 = nVar.h(rVar2);
                        }
                    }
                }
                z3 |= z4;
                if (!z3) {
                    c(true);
                }
            }
            return z3;
        }
        z3 = true;
        if ((iVar.f11668y & 8) == 0) {
        }
        if (iVar.hasSubMenu()) {
        }
        return z3;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i6, int i7) {
        return p(findItem(i6), null, i7);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        boolean z3;
        i g6 = g(i6, keyEvent);
        if (g6 != null) {
            z3 = p(g6, null, i7);
        } else {
            z3 = false;
        }
        if ((i7 & 2) != 0) {
            c(true);
        }
        return z3;
    }

    public final void q(int i6, CharSequence charSequence, int i7, View view) {
        if (view != null) {
            this.f11634l = null;
        } else {
            if (i6 > 0) {
                this.f11634l = this.f11625b.getText(i6);
            } else if (charSequence != null) {
                this.f11634l = charSequence;
            }
            if (i7 > 0) {
                this.f11624a.getDrawable(i7);
            }
        }
        o(false);
    }

    public final void r() {
        this.f11635m = false;
        if (this.f11636n) {
            this.f11636n = false;
            o(this.f11637o);
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i6) {
        ArrayList arrayList = this.f11629f;
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i8 < size) {
                if (((i) arrayList.get(i8)).f11646b == i6) {
                    break;
                } else {
                    i8++;
                }
            } else {
                i8 = -1;
                break;
            }
        }
        if (i8 >= 0) {
            int size2 = arrayList.size() - i8;
            while (true) {
                int i9 = i7 + 1;
                if (i7 >= size2 || ((i) arrayList.get(i8)).f11646b != i6) {
                    break;
                }
                if (i8 >= 0 && i8 < arrayList.size()) {
                    arrayList.remove(i8);
                }
                i7 = i9;
            }
            o(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i6) {
        ArrayList arrayList = this.f11629f;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 < size) {
                if (((i) arrayList.get(i7)).f11645a == i6) {
                    break;
                } else {
                    i7++;
                }
            } else {
                i7 = -1;
                break;
            }
        }
        if (i7 >= 0 && i7 < arrayList.size()) {
            arrayList.remove(i7);
            o(true);
        }
    }

    public final void s() {
        if (!this.f11635m) {
            this.f11635m = true;
            this.f11636n = false;
            this.f11637o = false;
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i6, boolean z3, boolean z4) {
        int i7;
        ArrayList arrayList = this.f11629f;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            i iVar = (i) arrayList.get(i8);
            if (iVar.f11646b == i6) {
                int i9 = iVar.f11667x & (-5);
                if (z4) {
                    i7 = 4;
                } else {
                    i7 = 0;
                }
                iVar.f11667x = i9 | i7;
                iVar.setCheckable(z3);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z3) {
        this.f11642t = z3;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i6, boolean z3) {
        ArrayList arrayList = this.f11629f;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            i iVar = (i) arrayList.get(i7);
            if (iVar.f11646b == i6) {
                iVar.setEnabled(z3);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i6, boolean z3) {
        int i7;
        ArrayList arrayList = this.f11629f;
        int size = arrayList.size();
        boolean z4 = false;
        for (int i8 = 0; i8 < size; i8++) {
            i iVar = (i) arrayList.get(i8);
            if (iVar.f11646b == i6) {
                int i9 = iVar.f11667x;
                int i10 = i9 & (-9);
                if (z3) {
                    i7 = 0;
                } else {
                    i7 = 8;
                }
                int i11 = i10 | i7;
                iVar.f11667x = i11;
                if (i9 != i11) {
                    z4 = true;
                }
            }
        }
        if (z4) {
            o(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z3) {
        this.f11626c = z3;
        o(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f11629f.size();
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6) {
        return a(0, 0, 0, this.f11625b.getString(i6));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6) {
        return addSubMenu(0, 0, 0, this.f11625b.getString(i6));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return a(i6, i7, i8, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        i a6 = a(i6, i7, i8, charSequence);
        r rVar = new r(this.f11624a, this, a6);
        a6.f11658o = rVar;
        rVar.setHeaderTitle(a6.f11649e);
        return rVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i6, int i7, int i8, int i9) {
        return a(i6, i7, i8, this.f11625b.getString(i9));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return addSubMenu(i6, i7, i8, this.f11625b.getString(i9));
    }

    public h j() {
        return this;
    }
}
