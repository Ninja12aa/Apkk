package p292s6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.i;
import java.util.ArrayList;
import p022b6.c;

/* JADX INFO: compiled from: BaseMotionStrategy.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ExtendedFloatingActionButton f35792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<Animator.AnimatorListener> f35793c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p292s6.a f35794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p022b6.i f35795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p022b6.i f35796f;

    /* JADX INFO: compiled from: BaseMotionStrategy.java */
    public class a extends Property<ExtendedFloatingActionButton, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public final Float get(ExtendedFloatingActionButton extendedFloatingActionButton) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            return Float.valueOf(p022b6.b.a(0.0f, 1.0f, (Color.alpha(extendedFloatingActionButton2.getCurrentTextColor()) / 255.0f) / Color.alpha(extendedFloatingActionButton2.f20012C.getColorForState(extendedFloatingActionButton2.getDrawableState(), b.this.f35792b.f20012C.getDefaultColor()))));
        }

        @Override // android.util.Property
        public final void set(ExtendedFloatingActionButton extendedFloatingActionButton, Float f10) {
            ExtendedFloatingActionButton extendedFloatingActionButton2 = extendedFloatingActionButton;
            Float f11 = f10;
            int colorForState = extendedFloatingActionButton2.f20012C.getColorForState(extendedFloatingActionButton2.getDrawableState(), b.this.f35792b.f20012C.getDefaultColor());
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(Color.argb((int) (p022b6.b.a(0.0f, Color.alpha(colorForState) / 255.0f, f11.floatValue()) * 255.0f), Color.red(colorForState), Color.green(colorForState), Color.blue(colorForState)));
            if (f11.floatValue() == 1.0f) {
                extendedFloatingActionButton2.g(extendedFloatingActionButton2.f20012C);
            } else {
                extendedFloatingActionButton2.g(colorStateListValueOf);
            }
        }
    }

    public b(@NonNull ExtendedFloatingActionButton extendedFloatingActionButton, p292s6.a aVar) {
        this.f35792b = extendedFloatingActionButton;
        this.f35791a = extendedFloatingActionButton.getContext();
        this.f35794d = aVar;
    }

    @Override // com.google.android.material.floatingactionbutton.i
    public void a() {
        this.f35794d.f35790a = null;
    }

    @Override // com.google.android.material.floatingactionbutton.i
    public void b() {
        this.f35794d.f35790a = null;
    }

    @Override // com.google.android.material.floatingactionbutton.i
    public AnimatorSet f() {
        p022b6.i iVar = this.f35796f;
        if (iVar == null) {
            if (this.f35795e == null) {
                this.f35795e = p022b6.i.b(this.f35791a, c());
            }
            iVar = this.f35795e;
            iVar.getClass();
        }
        return g(iVar);
    }

    @NonNull
    public final AnimatorSet g(@NonNull p022b6.i iVar) {
        ArrayList arrayList = new ArrayList();
        boolean zG = iVar.g("opacity");
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f35792b;
        if (zG) {
            arrayList.add(iVar.d("opacity", extendedFloatingActionButton, View.ALPHA));
        }
        if (iVar.g("scale")) {
            arrayList.add(iVar.d("scale", extendedFloatingActionButton, View.SCALE_Y));
            arrayList.add(iVar.d("scale", extendedFloatingActionButton, View.SCALE_X));
        }
        if (iVar.g("width")) {
            arrayList.add(iVar.d("width", extendedFloatingActionButton, ExtendedFloatingActionButton.f20006F));
        }
        if (iVar.g("height")) {
            arrayList.add(iVar.d("height", extendedFloatingActionButton, ExtendedFloatingActionButton.f20007G));
        }
        if (iVar.g("paddingStart")) {
            arrayList.add(iVar.d("paddingStart", extendedFloatingActionButton, ExtendedFloatingActionButton.f20008H));
        }
        if (iVar.g("paddingEnd")) {
            arrayList.add(iVar.d("paddingEnd", extendedFloatingActionButton, ExtendedFloatingActionButton.f20009I));
        }
        if (iVar.g("labelOpacity")) {
            arrayList.add(iVar.d("labelOpacity", extendedFloatingActionButton, new a(Float.class, "LABEL_OPACITY_PROPERTY")));
        }
        AnimatorSet animatorSet = new AnimatorSet();
        c.a(animatorSet, arrayList);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.i
    public void onAnimationStart(Animator animator) {
        p292s6.a aVar = this.f35794d;
        Animator animator2 = aVar.f35790a;
        if (animator2 != null) {
            animator2.cancel();
        }
        aVar.f35790a = animator;
    }
}
