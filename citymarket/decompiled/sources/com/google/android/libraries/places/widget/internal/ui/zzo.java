package com.google.android.libraries.places.widget.internal.ui;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.internal.zzev;
import g0.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class zzo extends g {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();
    private final int zzd;

    public zzo(Resources resources) {
        this.zzd = resources.getDimensionPixelSize(R.dimen.places_autocomplete_vertical_dropdown);
    }

    private final void zzd(RecyclerView.d0 d0Var) {
        View view = d0Var.itemView;
        this.zzc.add(d0Var);
        long moveDuration = getMoveDuration();
        int layoutPosition = d0Var.getLayoutPosition();
        view.setTranslationY(-this.zzd);
        view.setAlpha(0.0f);
        ViewPropertyAnimator animate = view.animate();
        animate.cancel();
        animate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new b()).setStartDelay(moveDuration + (layoutPosition * 67));
        animate.setListener(new zzn(this, view, d0Var, animate)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzf(View view) {
        view.setAlpha(1.0f);
        view.setTranslationY(0.0f);
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.w
    public final boolean animateAdd(RecyclerView.d0 d0Var) {
        try {
            endAnimation(d0Var);
            d0Var.itemView.setAlpha(0.0f);
            (((zzs) d0Var).zzb() ? this.zza : this.zzb).add(d0Var);
            return true;
        } catch (Error e10) {
            e = e10;
            zzev.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzev.zzb(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.l
    public final void endAnimation(RecyclerView.d0 d0Var) {
        try {
            super.endAnimation(d0Var);
            if (this.zza.remove(d0Var)) {
                zzf(d0Var.itemView);
                dispatchAddFinished(d0Var);
            }
            zze();
        } catch (Error e10) {
            e = e10;
            zzev.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzev.zzb(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.l
    public final void endAnimations() {
        try {
            int size = this.zza.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                RecyclerView.d0 d0Var = (RecyclerView.d0) this.zza.get(size);
                zzf(d0Var.itemView);
                dispatchAddFinished(d0Var);
                this.zza.remove(size);
            }
            List list = this.zzc;
            int size2 = list.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    super.endAnimations();
                    return;
                }
                ((RecyclerView.d0) list.get(size2)).itemView.animate().cancel();
            }
        } catch (Error e10) {
            e = e10;
            zzev.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzev.zzb(e);
            throw e;
        }
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.l
    public final boolean isRunning() {
        try {
            if (!super.isRunning() && this.zzb.isEmpty() && this.zza.isEmpty()) {
                return !this.zzc.isEmpty();
            }
            return true;
        } catch (Error | RuntimeException e10) {
            zzev.zzb(e10);
            throw e10;
        }
    }

    @Override // androidx.recyclerview.widget.g, androidx.recyclerview.widget.RecyclerView.l
    public final void runPendingAnimations() {
        try {
            Iterator it = this.zzb.iterator();
            while (it.hasNext()) {
                super.animateAdd((RecyclerView.d0) it.next());
            }
            this.zzb.clear();
            super.runPendingAnimations();
            if (this.zza.isEmpty()) {
                return;
            }
            ArrayList<RecyclerView.d0> arrayList = new ArrayList(this.zza);
            this.zza.clear();
            for (RecyclerView.d0 d0Var : arrayList) {
                View view = d0Var.itemView;
                this.zzc.add(d0Var);
                long moveDuration = getMoveDuration() + (d0Var.getLayoutPosition() * 67);
                view.setTranslationY(-this.zzd);
                view.setAlpha(0.0f);
                ViewPropertyAnimator animate = view.animate();
                animate.cancel();
                animate.translationY(0.0f).alpha(1.0f).setDuration(133L).setInterpolator(new b()).setStartDelay(moveDuration);
                animate.setListener(new zzn(this, view, d0Var, animate)).start();
            }
        } catch (Error e10) {
            e = e10;
            zzev.zzb(e);
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            zzev.zzb(e);
            throw e;
        }
    }
}
