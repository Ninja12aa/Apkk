package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzlm extends AbstractMap {
    private List zza;
    private Map zzb;
    private boolean zzc;
    private volatile zzlx zzd;
    private Map zze;
    private volatile zzlq zzf;

    private final int zza(Comparable comparable) {
        int i;
        int size = this.zza.size();
        int i2 = size - 1;
        if (i2 >= 0) {
            int compareTo = comparable.compareTo((Comparable) ((zzls) this.zza.get(i2)).getKey());
            if (compareTo > 0) {
                i = size + 1;
                return -i;
            }
            if (compareTo == 0) {
                return i2;
            }
        }
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int compareTo2 = comparable.compareTo((Comparable) ((zzls) this.zza.get(i4)).getKey());
            if (compareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (compareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        i = i3 + 1;
        return -i;
    }

    public final int zza() {
        return this.zza.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int zza = zza();
        int i = 0;
        for (int i2 = 0; i2 < zza; i2++) {
            i += ((zzls) this.zza.get(i2)).hashCode();
        }
        return this.zzb.size() > 0 ? i + this.zzb.hashCode() : i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.zza.size() + this.zzb.size();
    }

    public final Iterable zzb() {
        if (this.zzb.isEmpty()) {
            return Collections.emptySet();
        }
        return this.zzb.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int zza = zza(comparable);
        if (zza >= 0) {
            return ((zzls) this.zza.get(zza)).getValue();
        }
        return this.zzb.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        zzg();
        int zza = zza(comparable);
        if (zza >= 0) {
            return ((zzls) this.zza.get(zza)).setValue(obj);
        }
        zzg();
        if (this.zza.isEmpty() && !(this.zza instanceof ArrayList)) {
            this.zza = new ArrayList(16);
        }
        int i = -(zza + 1);
        if (i >= 16) {
            return zzf().put(comparable, obj);
        }
        if (this.zza.size() == 16) {
            zzls zzlsVar = (zzls) this.zza.remove(15);
            zzf().put((Comparable) zzlsVar.getKey(), zzlsVar.getValue());
        }
        this.zza.add(i, new zzls(this, comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        zzg();
        Comparable comparable = (Comparable) obj;
        int zza = zza(comparable);
        if (zza >= 0) {
            return zzb(zza);
        }
        if (this.zzb.isEmpty()) {
            return null;
        }
        return this.zzb.remove(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzb(int i) {
        zzg();
        Object value = ((zzls) this.zza.remove(i)).getValue();
        if (!this.zzb.isEmpty()) {
            Iterator it = zzf().entrySet().iterator();
            this.zza.add(new zzls(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    public final Map.Entry zza(int i) {
        return (Map.Entry) this.zza.get(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Set zzc() {
        if (this.zzf == null) {
            this.zzf = new zzlq(this);
        }
        return this.zzf;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.zzd == null) {
            this.zzd = new zzlx(this);
        }
        return this.zzd;
    }

    private final SortedMap zzf() {
        zzg();
        if (this.zzb.isEmpty() && !(this.zzb instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.zzb = treeMap;
            this.zze = treeMap.descendingMap();
        }
        return (SortedMap) this.zzb;
    }

    private zzlm() {
        this.zza = Collections.emptyList();
        this.zzb = Collections.emptyMap();
        this.zze = Collections.emptyMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzg() {
        if (this.zzc) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        zzg();
        if (!this.zza.isEmpty()) {
            this.zza.clear();
        }
        if (this.zzb.isEmpty()) {
            return;
        }
        this.zzb.clear();
    }

    public void zzd() {
        Map unmodifiableMap;
        Map unmodifiableMap2;
        if (this.zzc) {
            return;
        }
        if (this.zzb.isEmpty()) {
            unmodifiableMap = Collections.emptyMap();
        } else {
            unmodifiableMap = Collections.unmodifiableMap(this.zzb);
        }
        this.zzb = unmodifiableMap;
        if (this.zze.isEmpty()) {
            unmodifiableMap2 = Collections.emptyMap();
        } else {
            unmodifiableMap2 = Collections.unmodifiableMap(this.zze);
        }
        this.zze = unmodifiableMap2;
        this.zzc = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return zza(comparable) >= 0 || this.zzb.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzlm)) {
            return super.equals(obj);
        }
        zzlm zzlmVar = (zzlm) obj;
        int size = size();
        if (size != zzlmVar.size()) {
            return false;
        }
        int zza = zza();
        if (zza != zzlmVar.zza()) {
            return entrySet().equals(zzlmVar.entrySet());
        }
        for (int i = 0; i < zza; i++) {
            if (!zza(i).equals(zzlmVar.zza(i))) {
                return false;
            }
        }
        if (zza != size) {
            return this.zzb.equals(zzlmVar.zzb);
        }
        return true;
    }

    public final boolean zze() {
        return this.zzc;
    }
}
