package com.genexus.android.core.usercontrols.image;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.z0;
import com.genexus.android.core.controls.c1;
import com.genexus.android.core.controls.j1;
import com.genexus.android.core.usercontrols.image.e;
import com.genexus.android.core.usercontrols.image.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import k3.n;
import u3.g0;
import y3.w;

/* loaded from: classes.dex */
public class e extends j implements c1, d3.g {
    private String H;
    private String I;
    private final f J;
    private f3.f K;

    /* JADX INFO: Access modifiers changed from: private */
    class a implements j.b {

        /* renamed from: a, reason: collision with root package name */
        d5.c f7406a;

        public a(d5.c cVar) {
            this.f7406a = cVar;
        }

        private void e() {
            try {
                Bitmap g10 = g(e.this);
                File file = new File(e.this.getContext().getCacheDir() + "/clip.png");
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    g10.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                    fileOutputStream.close();
                    ClipboardManager clipboardManager = (ClipboardManager) e.this.getContext().getSystemService("clipboard");
                    if (clipboardManager != null) {
                        Uri d10 = o2.a.d(e.this.getContext(), file);
                        Iterator it = new w(e.this.getContext()).b(0L).iterator();
                        while (it.hasNext()) {
                            e.this.getContext().grantUriPermission(((PackageInfo) it.next()).packageName, d10, 1);
                        }
                        clipboardManager.setPrimaryClip(ClipData.newUri(e.this.getContext().getContentResolver(), "Image", d10));
                    }
                } finally {
                }
            } catch (IOException e10) {
                g0.f34465j.a("Error copying to clipboard", e10);
            }
        }

        private void f() {
            ClipData primaryClip;
            Intent intent;
            try {
                ClipboardManager clipboardManager = (ClipboardManager) e.this.getContext().getSystemService("clipboard");
                if (clipboardManager == null || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() <= 0) {
                    return;
                }
                Uri uri = primaryClip.getItemAt(0).getUri();
                if (uri == null && (intent = primaryClip.getItemAt(0).getIntent()) != null && intent.getClipData() != null && intent.getClipData().getItemCount() > 0) {
                    uri = intent.getClipData().getItemAt(0).getUri();
                }
                if (uri != null) {
                    e.this.setImageBitmap(BitmapFactory.decodeStream(e.this.getContext().getContentResolver().openInputStream(uri)));
                }
            } catch (FileNotFoundException e10) {
                g0.f34465j.a("Error pasting from clipboard", e10);
            }
        }

        private Bitmap g(View view) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) n5.d.a(BitmapDrawable.class, e.this.getDrawable());
            if (bitmapDrawable != null) {
                return bitmapDrawable.getBitmap();
            }
            i iVar = (i) n5.d.a(i.class, e.this.getDrawable());
            if (iVar != null) {
                return iVar.a();
            }
            Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(createBitmap));
            return createBitmap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean h(MenuItem menuItem) {
            if (menuItem.getItemId() == 1) {
                e();
            } else {
                f();
            }
            return true;
        }

        private void i(String str) {
            n nVar;
            k3.g0 g0Var;
            View c10;
            d5.c cVar = this.f7406a;
            if (cVar != null) {
                boolean y10 = cVar.y(e.this, str);
                if (!y10 && (g0Var = (k3.g0) e.this.J.c().O0(k3.g0.class)) != null && (c10 = this.f7406a.c(g0Var.getName())) != null) {
                    y10 = this.f7406a.y(c10, str);
                }
                if (y10 || (nVar = (n) e.this.J.c().O0(n.class)) == null) {
                    return;
                }
                View c11 = this.f7406a.c(nVar.getName());
                if (c11 != null) {
                    y10 = this.f7406a.y(c11, str);
                }
                if (y10 || nVar.Q1() == null) {
                    return;
                }
                this.f7406a.a(nVar.Q1(), new d5.b(e.this));
            }
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void a(MotionEvent motionEvent) {
            if (!e.this.J.e()) {
                i("LongTap");
            } else if (e.this.getDrawable() != null) {
                z0 z0Var = new z0(e.this.getContext(), e.this);
                z0Var.a().add(0, 1, 0, e.this.getContext().getString(j5.n.f29615c));
                z0Var.b(new z0.c() { // from class: com.genexus.android.core.usercontrols.image.d
                    @Override // androidx.appcompat.widget.z0.c
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        boolean h10;
                        h10 = e.a.this.h(menuItem);
                        return h10;
                    }
                });
                z0Var.c();
            }
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void b(String str) {
            if (e.this.J.g()) {
                i(str);
            }
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void c(MotionEvent motionEvent) {
            i("Tap");
        }

        @Override // com.genexus.android.core.usercontrols.image.j.b
        public void onDoubleTap() {
            if (e.this.J.g()) {
                i("DoubleTap");
            }
        }
    }

    public e(Context context, d5.c cVar, k3.w wVar) {
        super(context, null);
        this.K = null;
        f fVar = new f(wVar);
        this.J = fVar;
        setImageScaleType(f3.f.FIT);
        setMaxZoom(fVar.f());
        setZoomOutsideControl(fVar.g());
        setLongClickable(fVar.e());
        setTapListener(new a(cVar));
    }

    private void i0(Drawable drawable, f3.f fVar, Matrix matrix) {
        float width = getWidth();
        float height = getHeight();
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        n5.c.a(intrinsicWidth, intrinsicHeight, width, height, fVar, 17, matrix);
    }

    private void setImageScaleType(f3.f fVar) {
        if (this.K != fVar) {
            this.K = fVar;
            if (fVar == f3.f.NO_SCALE || fVar == f3.f.TILE) {
                setFitToScreen(false);
            } else {
                setFitToScreen(true);
                requestLayout();
            }
        }
    }

    @Override // d3.g
    public void C(p3.j jVar) {
        setImageScaleType(jVar.u1());
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getEditControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxTag() {
        return this.H;
    }

    @Override // com.genexus.android.core.controls.c1
    public String getGxValue() {
        return this.I;
    }

    @Override // com.genexus.android.core.controls.c1
    public c1 getViewControl() {
        return this;
    }

    @Override // com.genexus.android.core.controls.c1
    public boolean o() {
        return false;
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxTag(String str) {
        this.H = str;
        setTag(str);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setGxValue(String str) {
        this.I = str;
        g0.f34462g.a(getContext(), j1.a(this), this.I, false, true);
    }

    @Override // com.genexus.android.core.controls.c1
    public void setValueFromIntent(Intent intent) {
    }

    @Override // com.genexus.android.core.usercontrols.image.k
    protected void u(Drawable drawable, Matrix matrix) {
        f3.f fVar = this.K;
        if (fVar != null && fVar != f3.f.NO_SCALE && fVar != f3.f.TILE) {
            i0(drawable, fVar, matrix);
            return;
        }
        throw new IllegalStateException("Incorrect mScaleType value: " + this.K);
    }
}
