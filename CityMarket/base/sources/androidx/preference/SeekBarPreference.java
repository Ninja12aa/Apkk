package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f15391m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f15392n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f15393o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f15394p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f15395q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f15396r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f15397s;

    public class a implements SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (!z10 || (!seekBarPreference.f15397s && seekBarPreference.f15395q)) {
                int i11 = seekBarPreference.f15392n;
                return;
            }
            int progress = seekBar.getProgress();
            int i12 = seekBarPreference.f15392n;
            int i13 = progress + i12;
            int i14 = seekBarPreference.f15391m;
            if (i13 != i14) {
                if (i13 >= i12) {
                    i12 = i13;
                }
                int i15 = seekBarPreference.f15393o;
                if (i12 > i15) {
                    i12 = i15;
                }
                if (i12 != i14) {
                    seekBarPreference.f15391m = i12;
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f15395q = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            seekBarPreference.f15395q = false;
            if (seekBar.getProgress() + seekBarPreference.f15392n != seekBarPreference.f15391m) {
                int progress = seekBar.getProgress();
                int i10 = seekBarPreference.f15392n;
                int i11 = progress + i10;
                int i12 = seekBarPreference.f15391m;
                if (i11 != i12) {
                    if (i11 >= i10) {
                        i10 = i11;
                    }
                    int i13 = seekBarPreference.f15393o;
                    if (i10 > i13) {
                        i10 = i13;
                    }
                    if (i10 != i12) {
                        seekBarPreference.f15391m = i10;
                    }
                }
            }
        }
    }

    public class b implements View.OnKeyListener {
        public b() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((seekBarPreference.f15396r || (i10 != 21 && i10 != 22)) && i10 != 23 && i10 != 66) {
                seekBarPreference.getClass();
                Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            }
            return false;
        }
    }

    public SeekBarPreference(@NonNull Context context) {
        this(context, null);
    }

    public SeekBarPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarPreferenceStyle);
    }

    public SeekBarPreference(@NonNull Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SeekBarPreference(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        new a();
        new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p160k1.a.f31011i, i10, i11);
        int i12 = typedArrayObtainStyledAttributes.getInt(3, 0);
        this.f15392n = i12;
        int i13 = typedArrayObtainStyledAttributes.getInt(1, 100);
        i13 = i13 < i12 ? i12 : i13;
        if (i13 != this.f15393o) {
            this.f15393o = i13;
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i14 != this.f15394p) {
            this.f15394p = Math.min(this.f15393o - i12, Math.abs(i14));
        }
        this.f15396r = typedArrayObtainStyledAttributes.getBoolean(2, true);
        typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f15397s = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Object j(@NonNull TypedArray typedArray, int i10) {
        return Integer.valueOf(typedArray.getInt(i10, 0));
    }
}
