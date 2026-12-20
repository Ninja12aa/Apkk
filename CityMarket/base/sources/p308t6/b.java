package p308t6;

import android.view.View;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p165k6.c;
import p308t6.k;

/* JADX INFO: compiled from: CheckableGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class b<T extends k<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36057a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f36058b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c.a f36059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f36061e;

    public final boolean a(@NonNull k<T> kVar) {
        int id2 = kVar.getId();
        HashSet hashSet = this.f36058b;
        if (hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        k<T> kVar2 = (k) this.f36057a.get(Integer.valueOf(c()));
        if (kVar2 != null) {
            e(kVar2, false);
        }
        boolean zAdd = hashSet.add(Integer.valueOf(id2));
        if (!kVar.isChecked()) {
            kVar.setChecked(true);
        }
        return zAdd;
    }

    @NonNull
    public final ArrayList b(@NonNull c cVar) {
        HashSet hashSet = new HashSet(this.f36058b);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < cVar.getChildCount(); i10++) {
            View childAt = cVar.getChildAt(i10);
            if ((childAt instanceof k) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public final int c() {
        if (this.f36060d) {
            HashSet hashSet = this.f36058b;
            if (!hashSet.isEmpty()) {
                return ((Integer) hashSet.iterator().next()).intValue();
            }
        }
        return -1;
    }

    public final void d() {
        c.a aVar = this.f36059c;
        if (aVar != null) {
            new HashSet(this.f36058b);
            c cVar = c.this;
            c.e eVar = cVar.f31061g;
            if (eVar != null) {
                cVar.f31062h.b(cVar);
                c cVar2 = c.this;
                if (cVar2.f31062h.f36060d) {
                    cVar2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public final boolean e(@NonNull k<T> kVar, boolean z10) {
        int id2 = kVar.getId();
        HashSet hashSet = this.f36058b;
        if (!hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (z10 && hashSet.size() == 1 && hashSet.contains(Integer.valueOf(id2))) {
            kVar.setChecked(true);
            return false;
        }
        boolean zRemove = hashSet.remove(Integer.valueOf(id2));
        if (kVar.isChecked()) {
            kVar.setChecked(false);
        }
        return zRemove;
    }
}
