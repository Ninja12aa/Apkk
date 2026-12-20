package w2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.m0;
import androidx.core.view.x;
import androidx.viewpager.widget.b;
import com.medallia.digital.mobilesdk.j3;
import r2.c;
import r2.d;
import r2.f;
import r2.h;
import u3.g0;

/* loaded from: classes.dex */
public abstract class a extends View implements b.j {

    /* renamed from: a, reason: collision with root package name */
    private float f35396a;

    /* renamed from: b, reason: collision with root package name */
    private final Paint f35397b;

    /* renamed from: c, reason: collision with root package name */
    private final Paint f35398c;

    /* renamed from: d, reason: collision with root package name */
    private final Paint f35399d;

    /* renamed from: e, reason: collision with root package name */
    private androidx.viewpager.widget.b f35400e;

    /* renamed from: f, reason: collision with root package name */
    private b.j f35401f;

    /* renamed from: g, reason: collision with root package name */
    private int f35402g;

    /* renamed from: h, reason: collision with root package name */
    private int f35403h;

    /* renamed from: i, reason: collision with root package name */
    private float f35404i;

    /* renamed from: j, reason: collision with root package name */
    private int f35405j;

    /* renamed from: k, reason: collision with root package name */
    private int f35406k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f35407l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f35408m;

    /* renamed from: n, reason: collision with root package name */
    private int f35409n;

    /* renamed from: o, reason: collision with root package name */
    private float f35410o;

    /* renamed from: p, reason: collision with root package name */
    private int f35411p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f35412q;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, r2.a.f33315a);
    }

    private int a(int i10) {
        androidx.viewpager.widget.b bVar;
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824 || (bVar = this.f35400e) == null) {
            return size;
        }
        int f10 = bVar.getAdapter().f();
        float paddingLeft = getPaddingLeft() + getPaddingRight();
        float f11 = this.f35396a;
        int i11 = (int) (paddingLeft + (f10 * 2 * f11) + ((f10 - 1) * f11) + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(i11, size) : i11;
    }

    private int b(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = (int) ((this.f35396a * 2.0f) + getPaddingTop() + getPaddingBottom() + 1.0f);
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    public void c() {
        invalidate();
    }

    public int getFillColor() {
        return this.f35399d.getColor();
    }

    public int getOrientation() {
        return this.f35406k;
    }

    public int getPageColor() {
        return this.f35397b.getColor();
    }

    public float getRadius() {
        return this.f35396a;
    }

    public int getStrokeColor() {
        return this.f35398c.getColor();
    }

    public float getStrokeWidth() {
        return this.f35398c.getStrokeWidth();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int f10;
        int height;
        int paddingTop;
        int paddingBottom;
        int paddingLeft;
        float f11;
        super.onDraw(canvas);
        androidx.viewpager.widget.b bVar = this.f35400e;
        if (bVar == null || bVar.getAdapter() == null || (f10 = this.f35400e.getAdapter().f()) == 0) {
            return;
        }
        if (this.f35402g >= f10) {
            setCurrentItem(f10 - 1);
            return;
        }
        if (this.f35406k == 0) {
            height = getWidth();
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
            paddingLeft = getPaddingTop();
        } else {
            height = getHeight();
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
            paddingLeft = getPaddingLeft();
        }
        float f12 = this.f35396a;
        float f13 = 3.0f * f12;
        float f14 = paddingLeft + f12;
        float f15 = paddingTop + f12;
        if (this.f35407l) {
            f15 += (((height - paddingTop) - paddingBottom) / 2.0f) - ((f10 * f13) / 2.0f);
        }
        if (this.f35398c.getStrokeWidth() > 0.0f) {
            f12 -= this.f35398c.getStrokeWidth() / 2.0f;
        }
        for (int i10 = 0; i10 < f10; i10++) {
            float f16 = (i10 * f13) + f15;
            if (this.f35406k == 0) {
                f11 = f14;
            } else {
                f11 = f16;
                f16 = f14;
            }
            if (this.f35397b.getAlpha() > 0) {
                canvas.drawCircle(f16, f11, f12, this.f35397b);
            }
            float f17 = this.f35396a;
            if (f12 != f17) {
                canvas.drawCircle(f16, f11, f17, this.f35398c);
            }
        }
        boolean z10 = this.f35408m;
        float f18 = (z10 ? this.f35403h : this.f35402g) * f13;
        if (!z10) {
            f18 += this.f35404i * f13;
        }
        float f19 = f15 + f18;
        if (this.f35406k == 0) {
            f19 = f14;
            f14 = f19;
        }
        canvas.drawCircle(f14, f19, this.f35396a, this.f35399d);
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int b10;
        int a10;
        if (this.f35406k == 0) {
            b10 = a(i10);
            a10 = b(i11);
        } else {
            b10 = b(i10);
            a10 = a(i11);
        }
        setMeasuredDimension(b10, a10);
    }

    @Override // androidx.viewpager.widget.b.j
    public void onPageScrollStateChanged(int i10) {
        this.f35405j = i10;
        b.j jVar = this.f35401f;
        if (jVar != null) {
            jVar.onPageScrollStateChanged(i10);
        }
    }

    @Override // androidx.viewpager.widget.b.j
    public void onPageScrolled(int i10, float f10, int i11) {
        this.f35402g = i10;
        this.f35404i = f10;
        invalidate();
        b.j jVar = this.f35401f;
        if (jVar != null) {
            jVar.onPageScrolled(i10, f10, i11);
        }
    }

    @Override // androidx.viewpager.widget.b.j
    public void onPageSelected(int i10) {
        if (this.f35408m || this.f35405j == 0) {
            this.f35402g = i10;
            this.f35403h = i10;
            invalidate();
        }
        b.j jVar = this.f35401f;
        if (jVar != null) {
            jVar.onPageSelected(i10);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.getSuperState());
        int i10 = bVar.f35413a;
        this.f35402g = i10;
        this.f35403h = i10;
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        b bVar = new b(super.onSaveInstanceState());
        bVar.f35413a = this.f35402g;
        return bVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:11|(3:13|(1:(2:16|(2:18|(3:20|(2:(1:23)|24)|25))(1:28)))(4:29|(1:33)|34|(2:36|(2:40|41)))|27)|45|(2:47|(2:54|(2:(1:59)|60))(2:(1:52)|53))|61|62|63|(1:65)|27) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x010b, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010c, code lost:
    
        u3.g0.f34465j.w(r10);
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x10;
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        androidx.viewpager.widget.b bVar = this.f35400e;
        if (bVar == null || bVar.getAdapter().f() == 0) {
            return false;
        }
        int action = motionEvent.getAction() & j3.f23711c;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float d10 = x.d(motionEvent, x.a(motionEvent, this.f35411p));
                    float f10 = d10 - this.f35410o;
                    if (!this.f35412q && Math.abs(f10) > this.f35409n) {
                        this.f35412q = true;
                    }
                    if (this.f35412q) {
                        this.f35410o = d10;
                        if (this.f35400e.z() || this.f35400e.e()) {
                            try {
                                this.f35400e.r(f10);
                            } catch (NullPointerException e10) {
                                g0.f34465j.w(e10);
                                this.f35412q = false;
                            }
                        }
                    }
                } else if (action != 3) {
                    if (action == 5) {
                        int b10 = x.b(motionEvent);
                        this.f35410o = x.d(motionEvent, b10);
                        this.f35411p = x.c(motionEvent, b10);
                    } else if (action == 6) {
                        int b11 = x.b(motionEvent);
                        if (x.c(motionEvent, b11) == this.f35411p) {
                            this.f35411p = x.c(motionEvent, b11 == 0 ? 1 : 0);
                        }
                        x10 = x.d(motionEvent, x.a(motionEvent, this.f35411p));
                    }
                }
                return true;
            }
            if (!this.f35412q) {
                int f11 = this.f35400e.getAdapter().f();
                float width = getWidth();
                float f12 = width / 2.0f;
                float f13 = width / 6.0f;
                if (this.f35402g > 0 && motionEvent.getX() < f12 - f13) {
                    if (action != 3) {
                        this.f35400e.setCurrentItem(this.f35402g - 1);
                    }
                    return true;
                }
                if (this.f35402g < f11 - 1 && motionEvent.getX() > f12 + f13) {
                    if (action != 3) {
                        this.f35400e.setCurrentItem(this.f35402g + 1);
                    }
                    return true;
                }
            }
            this.f35412q = false;
            this.f35411p = -1;
            if (this.f35400e.z()) {
                this.f35400e.p();
            }
            return true;
        }
        this.f35411p = x.c(motionEvent, 0);
        x10 = motionEvent.getX();
        this.f35410o = x10;
        return true;
    }

    public void setCentered(boolean z10) {
        this.f35407l = z10;
        invalidate();
    }

    public void setCurrentItem(int i10) {
        androidx.viewpager.widget.b bVar = this.f35400e;
        if (bVar == null) {
            throw new IllegalStateException("ViewPager has not been bound.");
        }
        bVar.setCurrentItem(i10);
        this.f35402g = i10;
        invalidate();
    }

    public void setFillColor(int i10) {
        this.f35399d.setColor(i10);
        invalidate();
    }

    public void setOnPageChangeListener(b.j jVar) {
        this.f35401f = jVar;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("Orientation must be either HORIZONTAL or VERTICAL.");
        }
        this.f35406k = i10;
        requestLayout();
    }

    public void setPageColor(int i10) {
        this.f35397b.setColor(i10);
        invalidate();
    }

    public void setRadius(float f10) {
        this.f35396a = f10;
        invalidate();
    }

    public void setSnap(boolean z10) {
        this.f35408m = z10;
        invalidate();
    }

    public void setStrokeColor(int i10) {
        this.f35398c.setColor(i10);
        invalidate();
    }

    public void setStrokeWidth(float f10) {
        this.f35398c.setStrokeWidth(f10);
        invalidate();
    }

    public void setViewPager(androidx.viewpager.widget.b bVar) {
        androidx.viewpager.widget.b bVar2 = this.f35400e;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 != null) {
            bVar2.setOnPageChangeListener(null);
        }
        if (bVar.getAdapter() == null) {
            throw new IllegalStateException("ViewPager does not have adapter instance.");
        }
        this.f35400e = bVar;
        bVar.setOnPageChangeListener(this);
        invalidate();
    }

    static class b extends View.BaseSavedState {
        public static final Parcelable.Creator<b> CREATOR = new C0311a();

        /* renamed from: a, reason: collision with root package name */
        int f35413a;

        /* renamed from: w2.a$b$a, reason: collision with other inner class name */
        class C0311a implements Parcelable.Creator {
            C0311a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public b[] newArray(int i10) {
                return new b[i10];
            }
        }

        private b(Parcel parcel) {
            super(parcel);
            this.f35413a = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f35413a);
        }

        public b(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Paint paint = new Paint(1);
        this.f35397b = paint;
        Paint paint2 = new Paint(1);
        this.f35398c = paint2;
        Paint paint3 = new Paint(1);
        this.f35399d = paint3;
        this.f35410o = -1.0f;
        this.f35411p = -1;
        if (isInEditMode()) {
            return;
        }
        Resources resources = getResources();
        int color = resources.getColor(c.f33319b);
        int color2 = resources.getColor(c.f33318a);
        int integer = resources.getInteger(f.f33325a);
        int color3 = resources.getColor(c.f33320c);
        float dimension = resources.getDimension(d.f33322b);
        float dimension2 = resources.getDimension(d.f33321a);
        boolean z10 = resources.getBoolean(r2.b.f33316a);
        boolean z11 = resources.getBoolean(r2.b.f33317b);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.C, i10, 0);
        this.f35407l = obtainStyledAttributes.getBoolean(h.F, z10);
        this.f35406k = obtainStyledAttributes.getInt(h.D, integer);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setColor(obtainStyledAttributes.getColor(h.H, color));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(obtainStyledAttributes.getColor(h.K, color3));
        paint2.setStrokeWidth(obtainStyledAttributes.getDimension(h.L, dimension));
        paint3.setStyle(style);
        paint3.setColor(obtainStyledAttributes.getColor(h.G, color2));
        this.f35396a = obtainStyledAttributes.getDimension(h.I, dimension2);
        this.f35408m = obtainStyledAttributes.getBoolean(h.J, z11);
        Drawable drawable = obtainStyledAttributes.getDrawable(h.E);
        if (drawable != null) {
            setBackgroundDrawable(drawable);
        }
        obtainStyledAttributes.recycle();
        this.f35409n = m0.d(ViewConfiguration.get(context));
    }
}
