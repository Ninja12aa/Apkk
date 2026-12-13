package com.google.gson.internal;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes.dex */
public final class j extends AbstractMap implements Serializable {

    /* renamed from: v, reason: collision with root package name */
    public static final B.g f11246v = new B.g(4);

    /* renamed from: a, reason: collision with root package name */
    public final Comparator f11247a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11248b;

    /* renamed from: c, reason: collision with root package name */
    public i f11249c;

    /* renamed from: d, reason: collision with root package name */
    public int f11250d;

    /* renamed from: e, reason: collision with root package name */
    public int f11251e;

    /* renamed from: f, reason: collision with root package name */
    public final i f11252f;

    /* renamed from: t, reason: collision with root package name */
    public h f11253t;

    /* renamed from: u, reason: collision with root package name */
    public h f11254u;

    public j(boolean z8) {
        B.g gVar = f11246v;
        this.f11250d = 0;
        this.f11251e = 0;
        this.f11247a = gVar;
        this.f11248b = z8;
        this.f11252f = new i(z8);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() {
        return new LinkedHashMap(this);
    }

    public final i a(Object obj, boolean z8) {
        int i9;
        i iVar;
        i iVar2 = this.f11249c;
        B.g gVar = f11246v;
        Comparator comparator = this.f11247a;
        if (iVar2 != null) {
            Comparable comparable = comparator == gVar ? (Comparable) obj : null;
            while (true) {
                Object obj2 = iVar2.f11242f;
                i9 = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (i9 == 0) {
                    return iVar2;
                }
                i iVar3 = i9 < 0 ? iVar2.f11238b : iVar2.f11239c;
                if (iVar3 == null) {
                    break;
                }
                iVar2 = iVar3;
            }
        } else {
            i9 = 0;
        }
        i iVar4 = iVar2;
        if (!z8) {
            return null;
        }
        i iVar5 = this.f11252f;
        if (iVar4 != null) {
            iVar = new i(this.f11248b, iVar4, obj, iVar5, iVar5.f11241e);
            if (i9 < 0) {
                iVar4.f11238b = iVar;
            } else {
                iVar4.f11239c = iVar;
            }
            b(iVar4, true);
        } else {
            if (comparator == gVar && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            iVar = new i(this.f11248b, iVar4, obj, iVar5, iVar5.f11241e);
            this.f11249c = iVar;
        }
        this.f11250d++;
        this.f11251e++;
        return iVar;
    }

    public final void b(i iVar, boolean z8) {
        while (iVar != null) {
            i iVar2 = iVar.f11238b;
            i iVar3 = iVar.f11239c;
            int i9 = iVar2 != null ? iVar2.f11245v : 0;
            int i10 = iVar3 != null ? iVar3.f11245v : 0;
            int i11 = i9 - i10;
            if (i11 == -2) {
                i iVar4 = iVar3.f11238b;
                i iVar5 = iVar3.f11239c;
                int i12 = (iVar4 != null ? iVar4.f11245v : 0) - (iVar5 != null ? iVar5.f11245v : 0);
                if (i12 == -1 || (i12 == 0 && !z8)) {
                    e(iVar);
                } else {
                    f(iVar3);
                    e(iVar);
                }
                if (z8) {
                    return;
                }
            } else if (i11 == 2) {
                i iVar6 = iVar2.f11238b;
                i iVar7 = iVar2.f11239c;
                int i13 = (iVar6 != null ? iVar6.f11245v : 0) - (iVar7 != null ? iVar7.f11245v : 0);
                if (i13 == 1 || (i13 == 0 && !z8)) {
                    f(iVar);
                } else {
                    e(iVar2);
                    f(iVar);
                }
                if (z8) {
                    return;
                }
            } else if (i11 == 0) {
                iVar.f11245v = i9 + 1;
                if (z8) {
                    return;
                }
            } else {
                iVar.f11245v = Math.max(i9, i10) + 1;
                if (!z8) {
                    return;
                }
            }
            iVar = iVar.f11237a;
        }
    }

    public final void c(i iVar, boolean z8) {
        i iVar2;
        i iVar3;
        int i9;
        if (z8) {
            i iVar4 = iVar.f11241e;
            iVar4.f11240d = iVar.f11240d;
            iVar.f11240d.f11241e = iVar4;
        }
        i iVar5 = iVar.f11238b;
        i iVar6 = iVar.f11239c;
        i iVar7 = iVar.f11237a;
        int i10 = 0;
        if (iVar5 == null || iVar6 == null) {
            if (iVar5 != null) {
                d(iVar, iVar5);
                iVar.f11238b = null;
            } else if (iVar6 != null) {
                d(iVar, iVar6);
                iVar.f11239c = null;
            } else {
                d(iVar, null);
            }
            b(iVar7, false);
            this.f11250d--;
            this.f11251e++;
            return;
        }
        if (iVar5.f11245v > iVar6.f11245v) {
            i iVar8 = iVar5.f11239c;
            while (true) {
                i iVar9 = iVar8;
                iVar3 = iVar5;
                iVar5 = iVar9;
                if (iVar5 == null) {
                    break;
                } else {
                    iVar8 = iVar5.f11239c;
                }
            }
        } else {
            i iVar10 = iVar6.f11238b;
            while (true) {
                iVar2 = iVar6;
                iVar6 = iVar10;
                if (iVar6 == null) {
                    break;
                } else {
                    iVar10 = iVar6.f11238b;
                }
            }
            iVar3 = iVar2;
        }
        c(iVar3, false);
        i iVar11 = iVar.f11238b;
        if (iVar11 != null) {
            i9 = iVar11.f11245v;
            iVar3.f11238b = iVar11;
            iVar11.f11237a = iVar3;
            iVar.f11238b = null;
        } else {
            i9 = 0;
        }
        i iVar12 = iVar.f11239c;
        if (iVar12 != null) {
            i10 = iVar12.f11245v;
            iVar3.f11239c = iVar12;
            iVar12.f11237a = iVar3;
            iVar.f11239c = null;
        }
        iVar3.f11245v = Math.max(i9, i10) + 1;
        d(iVar, iVar3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f11249c = null;
        this.f11250d = 0;
        this.f11251e++;
        i iVar = this.f11252f;
        iVar.f11241e = iVar;
        iVar.f11240d = iVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        i iVar = null;
        if (obj != null) {
            try {
                iVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return iVar != null;
    }

    public final void d(i iVar, i iVar2) {
        i iVar3 = iVar.f11237a;
        iVar.f11237a = null;
        if (iVar2 != null) {
            iVar2.f11237a = iVar3;
        }
        if (iVar3 == null) {
            this.f11249c = iVar2;
        } else if (iVar3.f11238b == iVar) {
            iVar3.f11238b = iVar2;
        } else {
            iVar3.f11239c = iVar2;
        }
    }

    public final void e(i iVar) {
        i iVar2 = iVar.f11238b;
        i iVar3 = iVar.f11239c;
        i iVar4 = iVar3.f11238b;
        i iVar5 = iVar3.f11239c;
        iVar.f11239c = iVar4;
        if (iVar4 != null) {
            iVar4.f11237a = iVar;
        }
        d(iVar, iVar3);
        iVar3.f11238b = iVar;
        iVar.f11237a = iVar3;
        int max = Math.max(iVar2 != null ? iVar2.f11245v : 0, iVar4 != null ? iVar4.f11245v : 0) + 1;
        iVar.f11245v = max;
        iVar3.f11245v = Math.max(max, iVar5 != null ? iVar5.f11245v : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        h hVar = this.f11253t;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 0);
        this.f11253t = hVar2;
        return hVar2;
    }

    public final void f(i iVar) {
        i iVar2 = iVar.f11238b;
        i iVar3 = iVar.f11239c;
        i iVar4 = iVar2.f11238b;
        i iVar5 = iVar2.f11239c;
        iVar.f11238b = iVar5;
        if (iVar5 != null) {
            iVar5.f11237a = iVar;
        }
        d(iVar, iVar2);
        iVar2.f11239c = iVar;
        iVar.f11237a = iVar2;
        int max = Math.max(iVar3 != null ? iVar3.f11245v : 0, iVar5 != null ? iVar5.f11245v : 0) + 1;
        iVar.f11245v = max;
        iVar2.f11245v = Math.max(max, iVar4 != null ? iVar4.f11245v : 0) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get(Object obj) {
        i iVar;
        if (obj != null) {
            try {
                iVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (iVar == null) {
                return iVar.f11244u;
            }
            return null;
        }
        iVar = null;
        if (iVar == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        h hVar = this.f11254u;
        if (hVar != null) {
            return hVar;
        }
        h hVar2 = new h(this, 1);
        this.f11254u = hVar2;
        return hVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        if (obj2 == null && !this.f11248b) {
            throw new NullPointerException("value == null");
        }
        i a2 = a(obj, true);
        Object obj3 = a2.f11244u;
        a2.f11244u = obj2;
        return obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object remove(Object obj) {
        i iVar;
        if (obj != null) {
            try {
                iVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
            if (iVar != null) {
                c(iVar, true);
            }
            if (iVar == null) {
                return iVar.f11244u;
            }
            return null;
        }
        iVar = null;
        if (iVar != null) {
        }
        if (iVar == null) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f11250d;
    }
}
