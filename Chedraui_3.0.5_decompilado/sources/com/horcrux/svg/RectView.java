package com.horcrux.svg;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.annotations.ReactProp;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class RectView extends RenderableView {
    private SVGLength mH;
    private SVGLength mRx;
    private SVGLength mRy;
    private SVGLength mW;
    private SVGLength mX;
    private SVGLength mY;

    public RectView(ReactContext reactContext) {
        super(reactContext);
    }

    @ReactProp(name = "x")
    public void setX(Dynamic x) {
        this.mX = SVGLength.from(x);
        invalidate();
    }

    @ReactProp(name = "y")
    public void setY(Dynamic y) {
        this.mY = SVGLength.from(y);
        invalidate();
    }

    @ReactProp(name = "width")
    public void setWidth(Dynamic width) {
        this.mW = SVGLength.from(width);
        invalidate();
    }

    @ReactProp(name = "height")
    public void setHeight(Dynamic height) {
        this.mH = SVGLength.from(height);
        invalidate();
    }

    @ReactProp(name = "rx")
    public void setRx(Dynamic rx) {
        this.mRx = SVGLength.from(rx);
        invalidate();
    }

    @ReactProp(name = "ry")
    public void setRy(Dynamic ry) {
        this.mRy = SVGLength.from(ry);
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    @Override // com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Path getPath(Canvas canvas, Paint paint) {
        double relativeOnWidth;
        double relativeOnHeight;
        double d;
        double d2;
        Path path = new Path();
        double relativeOnWidth2 = relativeOnWidth(this.mX);
        double relativeOnHeight2 = relativeOnHeight(this.mY);
        double relativeOnWidth3 = relativeOnWidth(this.mW);
        double relativeOnHeight3 = relativeOnHeight(this.mH);
        SVGLength sVGLength = this.mRx;
        if (sVGLength != null || this.mRy != null) {
            if (sVGLength == null) {
                relativeOnWidth = relativeOnHeight(this.mRy);
            } else if (this.mRy == null) {
                relativeOnWidth = relativeOnWidth(sVGLength);
            } else {
                relativeOnWidth = relativeOnWidth(sVGLength);
                relativeOnHeight = relativeOnHeight(this.mRy);
                d = relativeOnWidth3 / 2.0d;
                if (relativeOnWidth > d) {
                    relativeOnWidth = d;
                }
                d2 = relativeOnHeight3 / 2.0d;
                if (relativeOnHeight > d2) {
                    relativeOnHeight = d2;
                }
                if (Build.VERSION.SDK_INT < 21) {
                    path.addRoundRect((float) relativeOnWidth2, (float) relativeOnHeight2, (float) (relativeOnWidth2 + relativeOnWidth3), (float) (relativeOnHeight2 + relativeOnHeight3), (float) relativeOnWidth, (float) relativeOnHeight, Path.Direction.CW);
                } else {
                    path.addRoundRect(new RectF((float) relativeOnWidth2, (float) relativeOnHeight2, (float) (relativeOnWidth2 + relativeOnWidth3), (float) (relativeOnHeight2 + relativeOnHeight3)), (float) relativeOnWidth, (float) relativeOnHeight, Path.Direction.CW);
                }
            }
            relativeOnHeight = relativeOnWidth;
            d = relativeOnWidth3 / 2.0d;
            if (relativeOnWidth > d) {
            }
            d2 = relativeOnHeight3 / 2.0d;
            if (relativeOnHeight > d2) {
            }
            if (Build.VERSION.SDK_INT < 21) {
            }
        } else {
            path.addRect((float) relativeOnWidth2, (float) relativeOnHeight2, (float) (relativeOnWidth2 + relativeOnWidth3), (float) (relativeOnHeight2 + relativeOnHeight3), Path.Direction.CW);
            path.close();
        }
        return path;
    }
}
