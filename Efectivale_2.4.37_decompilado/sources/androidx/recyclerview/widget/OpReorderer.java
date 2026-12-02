package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AdapterHelper;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class OpReorderer {

    /* renamed from: a, reason: collision with root package name */
    final Callback f3985a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Callback {
        void a(AdapterHelper.a aVar);

        AdapterHelper.a b(int i6, int i7, int i8, Object obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public OpReorderer(Callback callback) {
        this.f3985a = callback;
    }

    private int a(List list) {
        boolean z6 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((AdapterHelper.a) list.get(size)).f3937a == 8) {
                if (z6) {
                    return size;
                }
            } else {
                z6 = true;
            }
        }
        return -1;
    }

    private void c(List list, int i6, AdapterHelper.a aVar, int i7, AdapterHelper.a aVar2) {
        int i8;
        int i9 = aVar.f3940d;
        int i10 = aVar2.f3938b;
        if (i9 < i10) {
            i8 = -1;
        } else {
            i8 = 0;
        }
        int i11 = aVar.f3938b;
        if (i11 < i10) {
            i8++;
        }
        if (i10 <= i11) {
            aVar.f3938b = i11 + aVar2.f3940d;
        }
        int i12 = aVar2.f3938b;
        if (i12 <= i9) {
            aVar.f3940d = i9 + aVar2.f3940d;
        }
        aVar2.f3938b = i12 + i8;
        list.set(i6, aVar2);
        list.set(i7, aVar);
    }

    private void d(List list, int i6, int i7) {
        AdapterHelper.a aVar = (AdapterHelper.a) list.get(i6);
        AdapterHelper.a aVar2 = (AdapterHelper.a) list.get(i7);
        int i8 = aVar2.f3937a;
        if (i8 != 1) {
            if (i8 != 2) {
                if (i8 != 4) {
                    return;
                }
                f(list, i6, aVar, i7, aVar2);
                return;
            }
            e(list, i6, aVar, i7, aVar2);
            return;
        }
        c(list, i6, aVar, i7, aVar2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(List list) {
        while (true) {
            int a7 = a(list);
            if (a7 != -1) {
                d(list, a7, a7 + 1);
            } else {
                return;
            }
        }
    }

    void e(List list, int i6, AdapterHelper.a aVar, int i7, AdapterHelper.a aVar2) {
        boolean z6;
        int i8 = aVar.f3938b;
        int i9 = aVar.f3940d;
        boolean z7 = false;
        if (i8 < i9) {
            if (aVar2.f3938b == i8 && aVar2.f3940d == i9 - i8) {
                z6 = false;
                z7 = true;
            } else {
                z6 = false;
            }
        } else if (aVar2.f3938b == i9 + 1 && aVar2.f3940d == i8 - i9) {
            z6 = true;
            z7 = true;
        } else {
            z6 = true;
        }
        int i10 = aVar2.f3938b;
        if (i9 < i10) {
            aVar2.f3938b = i10 - 1;
        } else {
            int i11 = aVar2.f3940d;
            if (i9 < i10 + i11) {
                aVar2.f3940d = i11 - 1;
                aVar.f3937a = 2;
                aVar.f3940d = 1;
                if (aVar2.f3940d == 0) {
                    list.remove(i7);
                    this.f3985a.a(aVar2);
                    return;
                }
                return;
            }
        }
        int i12 = aVar.f3938b;
        int i13 = aVar2.f3938b;
        AdapterHelper.a aVar3 = null;
        if (i12 <= i13) {
            aVar2.f3938b = i13 + 1;
        } else {
            int i14 = aVar2.f3940d;
            if (i12 < i13 + i14) {
                aVar3 = this.f3985a.b(2, i12 + 1, (i13 + i14) - i12, null);
                aVar2.f3940d = aVar.f3938b - aVar2.f3938b;
            }
        }
        if (z7) {
            list.set(i6, aVar2);
            list.remove(i7);
            this.f3985a.a(aVar);
            return;
        }
        if (z6) {
            if (aVar3 != null) {
                int i15 = aVar.f3938b;
                if (i15 > aVar3.f3938b) {
                    aVar.f3938b = i15 - aVar3.f3940d;
                }
                int i16 = aVar.f3940d;
                if (i16 > aVar3.f3938b) {
                    aVar.f3940d = i16 - aVar3.f3940d;
                }
            }
            int i17 = aVar.f3938b;
            if (i17 > aVar2.f3938b) {
                aVar.f3938b = i17 - aVar2.f3940d;
            }
            int i18 = aVar.f3940d;
            if (i18 > aVar2.f3938b) {
                aVar.f3940d = i18 - aVar2.f3940d;
            }
        } else {
            if (aVar3 != null) {
                int i19 = aVar.f3938b;
                if (i19 >= aVar3.f3938b) {
                    aVar.f3938b = i19 - aVar3.f3940d;
                }
                int i20 = aVar.f3940d;
                if (i20 >= aVar3.f3938b) {
                    aVar.f3940d = i20 - aVar3.f3940d;
                }
            }
            int i21 = aVar.f3938b;
            if (i21 >= aVar2.f3938b) {
                aVar.f3938b = i21 - aVar2.f3940d;
            }
            int i22 = aVar.f3940d;
            if (i22 >= aVar2.f3938b) {
                aVar.f3940d = i22 - aVar2.f3940d;
            }
        }
        list.set(i6, aVar2);
        if (aVar.f3938b != aVar.f3940d) {
            list.set(i7, aVar);
        } else {
            list.remove(i7);
        }
        if (aVar3 != null) {
            list.add(i6, aVar3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void f(List list, int i6, AdapterHelper.a aVar, int i7, AdapterHelper.a aVar2) {
        AdapterHelper.a b7;
        int i8;
        int i9;
        int i10 = aVar.f3940d;
        int i11 = aVar2.f3938b;
        AdapterHelper.a aVar3 = null;
        if (i10 < i11) {
            aVar2.f3938b = i11 - 1;
        } else {
            int i12 = aVar2.f3940d;
            if (i10 < i11 + i12) {
                aVar2.f3940d = i12 - 1;
                b7 = this.f3985a.b(4, aVar.f3938b, 1, aVar2.f3939c);
                i8 = aVar.f3938b;
                i9 = aVar2.f3938b;
                if (i8 > i9) {
                    aVar2.f3938b = i9 + 1;
                } else {
                    int i13 = aVar2.f3940d;
                    if (i8 < i9 + i13) {
                        int i14 = (i9 + i13) - i8;
                        aVar3 = this.f3985a.b(4, i8 + 1, i14, aVar2.f3939c);
                        aVar2.f3940d -= i14;
                    }
                }
                list.set(i7, aVar);
                if (aVar2.f3940d <= 0) {
                    list.set(i6, aVar2);
                } else {
                    list.remove(i6);
                    this.f3985a.a(aVar2);
                }
                if (b7 != null) {
                    list.add(i6, b7);
                }
                if (aVar3 == null) {
                    list.add(i6, aVar3);
                    return;
                }
                return;
            }
        }
        b7 = null;
        i8 = aVar.f3938b;
        i9 = aVar2.f3938b;
        if (i8 > i9) {
        }
        list.set(i7, aVar);
        if (aVar2.f3940d <= 0) {
        }
        if (b7 != null) {
        }
        if (aVar3 == null) {
        }
    }
}
