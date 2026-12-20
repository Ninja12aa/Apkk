package com.google.android.gms.internal.mlkit_vision_barcode;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class zzpa extends zzne<String> implements RandomAccess, zzpb {
    public static final zzpb zza;
    private static final zzpa zzb;
    private final List<Object> zzc;

    static {
        zzpa zzpaVar = new zzpa(10);
        zzb = zzpaVar;
        zzpaVar.zzb();
        zza = zzpaVar;
    }

    public zzpa() {
        this(10);
    }

    private static String zzi(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zzns ? ((zzns) obj).zzk(zzou.zza) : zzou.zzd((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzne, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        zzc();
        this.zzc.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzne, java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        zzc();
        if (collection instanceof zzpb) {
            collection = ((zzpb) collection).zzg();
        }
        boolean addAll = this.zzc.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return addAll;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzne, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zzc();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzne, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        zzc();
        Object remove = this.zzc.remove(i10);
        ((AbstractList) this).modCount++;
        return zzi(remove);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzne, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        zzc();
        return zzi(this.zzc.set(i10, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // java.util.AbstractList, java.util.List
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final String get(int i10) {
        Object obj = this.zzc.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzns) {
            zzns zznsVar = (zzns) obj;
            String zzk = zznsVar.zzk(zzou.zza);
            if (zznsVar.zzh()) {
                this.zzc.set(i10, zzk);
            }
            return zzk;
        }
        byte[] bArr = (byte[]) obj;
        String zzd = zzou.zzd(bArr);
        if (zzou.zzc(bArr)) {
            this.zzc.set(i10, zzd);
        }
        return zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzot
    public final /* bridge */ /* synthetic */ zzot zze(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.zzc);
        return new zzpa((ArrayList<Object>) arrayList);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpb
    public final Object zzf(int i10) {
        return this.zzc.get(i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpb
    public final List<?> zzg() {
        return Collections.unmodifiableList(this.zzc);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzpb
    public final zzpb zzh() {
        return zza() ? new zzqu(this) : this;
    }

    public zzpa(int i10) {
        this.zzc = new ArrayList(i10);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzne, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    private zzpa(ArrayList<Object> arrayList) {
        this.zzc = arrayList;
    }
}
