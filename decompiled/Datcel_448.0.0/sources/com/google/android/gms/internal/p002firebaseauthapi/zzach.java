package com.google.android.gms.internal.p002firebaseauthapi;

import Q4.i;
import X4.AbstractC0304d;
import X4.AbstractC0315o;
import X4.B;
import X4.C0302b;
import X4.C0305e;
import X4.C0316p;
import X4.F;
import X4.u;
import X4.x;
import X4.y;
import X4.z;
import Y4.C0326d;
import Y4.C0329g;
import Y4.C0330h;
import Y4.C0333k;
import Y4.C0335m;
import Y4.H;
import Y4.InterfaceC0337o;
import Y4.InterfaceC0338p;
import Y4.M;
import Y4.U;
import Y4.W;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class zzach extends zzafg {
    public zzach(i iVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = new zzaef(iVar, scheduledExecutorService);
        this.zzb = executor;
    }

    public final Task<Void> zza(i iVar, String str, String str2) {
        return zza((zzack) new zzack(str, str2).zza(iVar));
    }

    public final Task<U> zzb(i iVar, String str, String str2) {
        return zza((zzacj) new zzacj(str, str2).zza(iVar));
    }

    public final Task<C0335m> zzc(i iVar, String str, String str2) {
        return zza((zzacn) new zzacn(str, str2).zza(iVar));
    }

    public final Task<Void> zzd(i iVar, AbstractC0315o abstractC0315o, String str, H h9) {
        return zza((zzadx) new zzadx(str).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, String str, String str2, String str3) {
        return zza((zzacm) new zzacm(str, str2, str3).zza(iVar));
    }

    public final Task<Void> zzb(i iVar, String str, C0302b c0302b, String str2, String str3) {
        c0302b.f7542v = 6;
        return zza((zzadk) new zzadk(str, c0302b, str2, str3, "sendSignInLinkToEmail").zza(iVar));
    }

    public final Task<W> zzc(i iVar, AbstractC0315o abstractC0315o, AbstractC0304d abstractC0304d, String str, H h9) {
        return zza((zzada) new zzada(abstractC0304d, str).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<W> zza(i iVar, String str, String str2, String str3, String str4, M m) {
        return zza((zzacl) new zzacl(str, str2, str3, str4).zza(iVar).zza((zzaex<W, M>) m));
    }

    public final Task<String> zzd(i iVar, String str, String str2) {
        return zza((zzaeb) new zzaeb(str, str2).zza(iVar));
    }

    public final Task<Void> zzb(i iVar, AbstractC0315o abstractC0315o, AbstractC0304d abstractC0304d, String str, H h9) {
        return zza((zzacx) new zzacx(abstractC0304d, str).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zzc(i iVar, AbstractC0315o abstractC0315o, String str, H h9) {
        return zza((zzady) new zzady(str).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(AbstractC0315o abstractC0315o, InterfaceC0338p interfaceC0338p) {
        return zza((zzaco) new zzaco().zza(abstractC0315o).zza((zzaex<Void, InterfaceC0338p>) interfaceC0338p).zza((InterfaceC0337o) interfaceC0338p));
    }

    public final Task<W> zzb(i iVar, AbstractC0315o abstractC0315o, C0305e c0305e, String str, H h9) {
        return zza((zzadc) new zzadc(c0305e, str).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, y yVar, AbstractC0315o abstractC0315o, String str, M m) {
        zzaft.zza();
        zzacq zzacqVar = new zzacq(yVar, ((C0329g) abstractC0315o).f7965a.zzf(), str, null);
        zzacqVar.zza(iVar).zza((zzaex<Void, M>) m);
        return zza(zzacqVar);
    }

    public final Task<W> zzb(i iVar, AbstractC0315o abstractC0315o, String str, String str2, String str3, String str4, H h9) {
        return zza((zzade) new zzade(str, str2, str3, str4).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, B b9, AbstractC0315o abstractC0315o, String str, String str2, M m) {
        zzacq zzacqVar = new zzacq(b9, ((C0329g) abstractC0315o).f7965a.zzf(), str, str2);
        zzacqVar.zza(iVar).zza((zzaex<Void, M>) m);
        return zza(zzacqVar);
    }

    public final Task<W> zzb(i iVar, AbstractC0315o abstractC0315o, u uVar, String str, H h9) {
        zzaft.zza();
        return zza((zzadg) new zzadg(uVar, str).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<W> zza(i iVar, AbstractC0315o abstractC0315o, y yVar, String str, M m) {
        zzaft.zza();
        zzacp zzacpVar = new zzacp(yVar, str, null);
        zzacpVar.zza(iVar).zza((zzaex<W, M>) m);
        if (abstractC0315o != null) {
            zzacpVar.zza(abstractC0315o);
        }
        return zza(zzacpVar);
    }

    public final Task<W> zzb(i iVar, String str, String str2, String str3, String str4, M m) {
        return zza((zzadn) new zzadn(str, str2, str3, str4).zza(iVar).zza((zzaex<W, M>) m));
    }

    public final Task<W> zza(i iVar, AbstractC0315o abstractC0315o, B b9, String str, String str2, M m) {
        zzacp zzacpVar = new zzacp(b9, str, str2);
        zzacpVar.zza(iVar).zza((zzaex<W, M>) m);
        if (abstractC0315o != null) {
            zzacpVar.zza(abstractC0315o);
        }
        return zza(zzacpVar);
    }

    public final Task<W> zzb(i iVar, AbstractC0315o abstractC0315o, String str, H h9) {
        D.g(iVar);
        D.d(str);
        D.g(abstractC0315o);
        D.g(h9);
        ArrayList arrayList = ((C0329g) abstractC0315o).f7970f;
        if ((arrayList != null && !arrayList.contains(str)) || abstractC0315o.i()) {
            return Tasks.forException(zzaei.zza(new Status(17016, str, null, null)));
        }
        str.getClass();
        if (!str.equals("password")) {
            return zza((zzadv) new zzadv(str).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
        }
        return zza((zzadw) new zzadw().zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, String str, C0302b c0302b, String str2, String str3) {
        c0302b.f7542v = 1;
        return zza((zzadk) new zzadk(str, c0302b, str2, str3, "sendPasswordResetEmail").zza(iVar));
    }

    public final Task<Void> zza(String str, String str2, C0302b c0302b) {
        c0302b.f7542v = 7;
        return zza(new zzaec(str, str2, c0302b));
    }

    public final Task<C0316p> zza(i iVar, AbstractC0315o abstractC0315o, String str, H h9) {
        return zza((zzacs) new zzacs(str).zza(iVar).zza(abstractC0315o).zza((zzaex<C0316p, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<zzahj> zza() {
        return zza(new zzacr());
    }

    public final Task<zzahk> zza(String str, String str2) {
        return zza(new zzacu(str, str2));
    }

    public final Task<W> zza(i iVar, AbstractC0315o abstractC0315o, AbstractC0304d abstractC0304d, String str, H h9) {
        D.g(iVar);
        D.g(abstractC0304d);
        D.g(abstractC0315o);
        D.g(h9);
        ArrayList arrayList = ((C0329g) abstractC0315o).f7970f;
        if (arrayList != null && arrayList.contains(abstractC0304d.h())) {
            return Tasks.forException(zzaei.zza(new Status(17015, null, null, null)));
        }
        if (abstractC0304d instanceof C0305e) {
            C0305e c0305e = (C0305e) abstractC0304d;
            if (TextUtils.isEmpty(c0305e.f7551c)) {
                return zza((zzact) new zzact(c0305e, str).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
            }
            return zza((zzacy) new zzacy(c0305e).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
        }
        if (abstractC0304d instanceof u) {
            zzaft.zza();
            return zza((zzacv) new zzacv((u) abstractC0304d).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
        }
        return zza((zzacw) new zzacw(abstractC0304d).zza(iVar).zza(abstractC0315o).zza((zzaex<W, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, AbstractC0315o abstractC0315o, C0305e c0305e, String str, H h9) {
        return zza((zzacz) new zzacz(c0305e, str).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, AbstractC0315o abstractC0315o, String str, String str2, String str3, String str4, H h9) {
        return zza((zzadb) new zzadb(str, str2, str3, str4).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, AbstractC0315o abstractC0315o, u uVar, String str, H h9) {
        zzaft.zza();
        return zza((zzadd) new zzadd(uVar, str).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, AbstractC0315o abstractC0315o, H h9) {
        return zza((zzadf) new zzadf().zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(String str, String str2, String str3, String str4) {
        return zza(new zzadi(str, str2, str3, str4));
    }

    public final Task<Void> zza(i iVar, C0302b c0302b, String str) {
        return zza((zzadh) new zzadh(str, c0302b).zza(iVar));
    }

    public final Task<Void> zza(String str) {
        return zza(new zzadj(str));
    }

    public final Task<W> zza(i iVar, M m, String str) {
        return zza((zzadm) new zzadm(str).zza(iVar).zza((zzaex<W, M>) m));
    }

    public final Task<W> zza(i iVar, AbstractC0304d abstractC0304d, String str, M m) {
        return zza((zzadl) new zzadl(abstractC0304d, str).zza(iVar).zza((zzaex<W, M>) m));
    }

    public final Task<W> zza(i iVar, String str, String str2, M m) {
        return zza((zzado) new zzado(str, str2).zza(iVar).zza((zzaex<W, M>) m));
    }

    public final Task<W> zza(i iVar, C0305e c0305e, String str, M m) {
        return zza((zzadq) new zzadq(c0305e, str).zza(iVar).zza((zzaex<W, M>) m));
    }

    public final Task<W> zza(i iVar, u uVar, String str, M m) {
        zzaft.zza();
        return zza((zzadp) new zzadp(uVar, str).zza(iVar).zza((zzaex<W, M>) m));
    }

    public final Task<Void> zza(C0333k c0333k, String str, String str2, long j9, boolean z8, boolean z9, String str3, String str4, String str5, boolean z10, x xVar, Executor executor, Activity activity) {
        zzads zzadsVar = new zzads(c0333k, str, str2, j9, z8, z9, str3, str4, str5, z10);
        zzadsVar.zza(xVar, activity, executor, str);
        return zza(zzadsVar);
    }

    public final Task<zzaij> zza(C0333k c0333k, String str) {
        return zza(new zzadr(c0333k, str));
    }

    public final Task<Void> zza(C0333k c0333k, z zVar, String str, long j9, boolean z8, boolean z9, String str2, String str3, String str4, boolean z10, x xVar, Executor executor, Activity activity) {
        String str5 = c0333k.f7988b;
        D.d(str5);
        zzadu zzaduVar = new zzadu(zVar, str5, str, j9, z8, z9, str2, str3, str4, z10);
        zzaduVar.zza(xVar, activity, executor, zVar.f7585a);
        return zza(zzaduVar);
    }

    public final Task<Void> zza(i iVar, AbstractC0315o abstractC0315o, String str, String str2, H h9) {
        return zza((zzadt) new zzadt(((C0329g) abstractC0315o).f7965a.zzf(), str, str2).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, AbstractC0315o abstractC0315o, u uVar, H h9) {
        zzaft.zza();
        return zza((zzaea) new zzaea(uVar).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public final Task<Void> zza(i iVar, AbstractC0315o abstractC0315o, F f9, H h9) {
        return zza((zzadz) new zzadz(f9).zza(iVar).zza(abstractC0315o).zza((zzaex<Void, M>) h9).zza((InterfaceC0337o) h9));
    }

    public static C0329g zza(i iVar, zzahc zzahcVar) {
        D.g(iVar);
        D.g(zzahcVar);
        ArrayList arrayList = new ArrayList();
        C0326d c0326d = new C0326d();
        D.d("firebase");
        String zzi = zzahcVar.zzi();
        D.d(zzi);
        c0326d.f7952a = zzi;
        c0326d.f7953b = "firebase";
        c0326d.f7957f = zzahcVar.zzh();
        c0326d.f7954c = zzahcVar.zzg();
        Uri zzc = zzahcVar.zzc();
        if (zzc != null) {
            c0326d.f7955d = zzc.toString();
            c0326d.f7956e = zzc;
        }
        c0326d.f7959u = zzahcVar.zzm();
        c0326d.f7960v = null;
        c0326d.f7958t = zzahcVar.zzj();
        arrayList.add(c0326d);
        List<zzaht> zzl = zzahcVar.zzl();
        if (zzl != null && !zzl.isEmpty()) {
            for (int i9 = 0; i9 < zzl.size(); i9++) {
                zzaht zzahtVar = zzl.get(i9);
                C0326d c0326d2 = new C0326d();
                D.g(zzahtVar);
                c0326d2.f7952a = zzahtVar.zzd();
                String zzf = zzahtVar.zzf();
                D.d(zzf);
                c0326d2.f7953b = zzf;
                c0326d2.f7954c = zzahtVar.zzb();
                Uri zza = zzahtVar.zza();
                if (zza != null) {
                    c0326d2.f7955d = zza.toString();
                    c0326d2.f7956e = zza;
                }
                c0326d2.f7957f = zzahtVar.zzc();
                c0326d2.f7958t = zzahtVar.zze();
                c0326d2.f7959u = false;
                c0326d2.f7960v = zzahtVar.zzg();
                arrayList.add(c0326d2);
            }
        }
        C0329g c0329g = new C0329g(iVar, arrayList);
        c0329g.f7973v = new C0330h(zzahcVar.zzb(), zzahcVar.zza());
        c0329g.f7974w = zzahcVar.zzn();
        c0329g.f7975x = zzahcVar.zze();
        c0329g.l(AbstractC1198l.G(zzahcVar.zzk()));
        List zzd = zzahcVar.zzd();
        if (zzd == null) {
            zzd = new ArrayList();
        }
        c0329g.f7977z = zzd;
        return c0329g;
    }

    public final void zza(i iVar, zzaib zzaibVar, x xVar, Activity activity, Executor executor) {
        zza((zzaee) new zzaee(zzaibVar).zza(iVar).zza(xVar, activity, executor, zzaibVar.zzd()));
    }
}
