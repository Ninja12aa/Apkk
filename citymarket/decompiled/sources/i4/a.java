package i4;

import android.location.Address;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import org.json.JSONArray;
import org.json.JSONException;
import u3.g0;

/* loaded from: classes.dex */
public final class a extends ArrayList {

    /* renamed from: a, reason: collision with root package name */
    public static final C0229a f29245a = new C0229a(null);

    /* renamed from: i4.a$a, reason: collision with other inner class name */
    public static final class C0229a {
        private C0229a() {
        }

        public /* synthetic */ C0229a(aa.g gVar) {
            this();
        }

        public final a a(List list) {
            a aVar = new a(null);
            if (list != null) {
                aVar.addAll(list);
            }
            return aVar;
        }
    }

    private a() {
    }

    public /* synthetic */ a(aa.g gVar) {
        this();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Address) {
            return o((Address) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Address) {
            return x((Address) obj);
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONArray l() {
        JSONArray jSONArray = new JSONArray();
        if (!isEmpty()) {
            int size = size();
            for (int i10 = 0; i10 < size; i10++) {
                E e10 = get(i10);
                aa.k.e(e10, "this[j]");
                Address address = (Address) e10;
                StringBuilder sb2 = new StringBuilder();
                int maxAddressLineIndex = address.getMaxAddressLineIndex();
                if (maxAddressLineIndex >= 0) {
                    int i11 = 0;
                    while (true) {
                        if (address.getAddressLine(i11) != null) {
                            sb2.append(address.getAddressLine(i11));
                            sb2.append(x3.v.f36072a);
                        }
                        if (i11 == maxAddressLineIndex) {
                            break;
                        }
                        i11++;
                    }
                }
                if (address.getLocality() != null) {
                    sb2.append(address.getLocality());
                    sb2.append(x3.v.f36072a);
                }
                if (address.getPostalCode() != null) {
                    sb2.append(address.getPostalCode());
                    sb2.append(x3.v.f36072a);
                }
                if (address.getCountryName() != null) {
                    sb2.append(address.getCountryName());
                    sb2.append(x3.v.f36072a);
                }
                jSONArray.put(sb2.toString());
            }
        }
        return jSONArray;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Address) {
            return y((Address) obj);
        }
        return -1;
    }

    public final Vector m() {
        JSONArray l10 = l();
        h2.b0 b0Var = new h2.b0();
        int length = l10.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                b0Var.add(l10.getString(i10));
            } catch (JSONException e10) {
                g0.f34465j.c(e10.getMessage());
            }
        }
        return b0Var;
    }

    public /* bridge */ boolean o(Address address) {
        return super.contains(address);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JSONArray q(h4.d dVar) {
        String sb2;
        aa.k.f(dVar, "apiType");
        JSONArray jSONArray = new JSONArray();
        if (!isEmpty()) {
            int size = size();
            for (int i10 = 0; i10 < size; i10++) {
                E e10 = get(i10);
                aa.k.e(e10, "this[j]");
                Address address = (Address) e10;
                if (dVar == h4.d.MAPS) {
                    sb2 = x3.c.e(address.getLatitude(), address.getLongitude());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(address.getLatitude());
                    sb3.append(',');
                    sb3.append(address.getLongitude());
                    sb2 = sb3.toString();
                }
                jSONArray.put(sb2);
            }
        }
        return jSONArray;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof Address) {
            return z((Address) obj);
        }
        return false;
    }

    public final Vector s(h4.d dVar) {
        aa.k.f(dVar, "apiType");
        JSONArray q10 = q(dVar);
        h2.b0 b0Var = new h2.b0();
        int length = q10.length();
        for (int i10 = 0; i10 < length; i10++) {
            try {
                b0Var.add(new h2.s(q10.getString(i10)));
            } catch (JSONException e10) {
                g0.f34465j.c(e10.getMessage());
            }
        }
        return b0Var;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return t();
    }

    public /* bridge */ int t() {
        return super.size();
    }

    public /* bridge */ int x(Address address) {
        return super.indexOf(address);
    }

    public /* bridge */ int y(Address address) {
        return super.lastIndexOf(address);
    }

    public /* bridge */ boolean z(Address address) {
        return super.remove(address);
    }
}
