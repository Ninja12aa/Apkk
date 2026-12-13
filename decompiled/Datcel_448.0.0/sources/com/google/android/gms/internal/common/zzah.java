package com.google.android.gms.internal.common;

/* loaded from: classes.dex */
final class zzah extends zzaj {
    private final transient zzaj zza;

    public zzah(zzaj zzajVar) {
        this.zza = zzajVar;
    }

    private final int zzs(int i9) {
        return (this.zza.size() - 1) - i9;
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.zza.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i9) {
        zzaj zzajVar = this.zza;
        zzt.zzb(i9, zzajVar.size(), "index");
        return zzajVar.get(zzs(i9));
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.List
    public final int indexOf(Object obj) {
        int lastIndexOf = this.zza.lastIndexOf(obj);
        if (lastIndexOf >= 0) {
            return zzs(lastIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.List
    public final int lastIndexOf(Object obj) {
        int indexOf = this.zza.indexOf(obj);
        if (indexOf >= 0) {
            return zzs(indexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.common.zzae
    public final boolean zzf() {
        return this.zza.zzf();
    }

    @Override // com.google.android.gms.internal.common.zzaj
    public final zzaj zzh() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.common.zzaj, java.util.List
    /* renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final zzaj subList(int i9, int i10) {
        zzaj zzajVar = this.zza;
        zzt.zzd(i9, i10, zzajVar.size());
        return zzajVar.subList(zzajVar.size() - i10, zzajVar.size() - i9).zzh();
    }
}
