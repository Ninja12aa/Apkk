package com.huawei.hms.maps.model;

import android.os.RemoteException;
import com.google.maps.android.data.kml.KmlPolygon;
import com.huawei.hms.feature.dynamic.ObjectWrapper;
import com.huawei.hms.maps.model.internal.IPolygonDelegate;
import com.huawei.hms.maps.utils.LogM;
import java.util.List;

/* loaded from: classes5.dex */
public final class Polygon {
    private IPolygonDelegate a;

    public Polygon(IPolygonDelegate iPolygonDelegate) {
        LogM.d(KmlPolygon.GEOMETRY_TYPE, "Polygon: ");
        this.a = iPolygonDelegate;
    }

    public boolean equals(Object obj) {
        try {
            if (obj instanceof Polygon) {
                return this.a.equalsRemote(((Polygon) obj).a);
            }
            return false;
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "equals RemoteException: " + e.toString());
            return false;
        }
    }

    public int getFillColor() {
        try {
            return this.a.getFillColor();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "getFillColor RemoteException: " + e.toString());
            return 0;
        }
    }

    public List<List<LatLng>> getHoles() {
        try {
            return this.a.getHoles();
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "getHoles RemoteException: " + e.toString());
            return null;
        }
    }

    public String getId() {
        try {
            return this.a.getId();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "getId RemoteException: " + e.toString());
            return null;
        }
    }

    public List<LatLng> getPoints() {
        try {
            return this.a.getPoints();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "getPoints RemoteException: " + e.toString());
            return null;
        }
    }

    public int getStrokeColor() {
        try {
            return this.a.getStrokeColor();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "getStrokeColor RemoteException: " + e.toString());
            return 0;
        }
    }

    public int getStrokeJointType() {
        try {
            return this.a.getStrokeJointType();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "getStrokeJointType RemoteException: " + e.toString());
            return 0;
        }
    }

    public List<PatternItem> getStrokePattern() {
        try {
            return this.a.getStrokePattern();
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "getStrokePattern RemoteException: " + e.toString());
            return null;
        }
    }

    public float getStrokeWidth() {
        try {
            return this.a.getStrokeWidth();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "getStrokeWidth RemoteException: " + e.toString());
            return -1.0f;
        }
    }

    public Object getTag() {
        try {
            return ObjectWrapper.unwrap(this.a.getTag());
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "getTag RemoteException: " + e.toString());
            return null;
        }
    }

    public float getZIndex() {
        try {
            return this.a.getZIndex();
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "getZIndex RemoteException: " + e.toString());
            return -1.0f;
        }
    }

    public int hashCode() {
        try {
            return this.a.hashCodeRemote();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public boolean isClickable() {
        try {
            return this.a.isClickable();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "isClickable RemoteException: " + e.toString());
            return true;
        }
    }

    public boolean isGeodesic() {
        try {
            return this.a.isGeodesic();
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "isGeodesic RemoteException: " + e.toString());
            return true;
        }
    }

    public boolean isVisible() {
        try {
            return this.a.isVisible();
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "isVisible RemoteException: " + e.toString());
            return true;
        }
    }

    public void remove() {
        try {
            this.a.remove();
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "remove RemoteException: " + e.toString());
        }
    }

    public void setClickable(boolean z) {
        try {
            this.a.setClickable(z);
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "setClickable RemoteException: " + e.toString());
        }
    }

    public void setFillColor(int i) {
        try {
            this.a.setFillColor(i);
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "setFillColor RemoteException: " + e.toString());
        }
    }

    public void setGeodesic(boolean z) {
        try {
            this.a.setGeodesic(z);
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "setGeodesic RemoteException: " + e.toString());
        }
    }

    public void setHoles(List<? extends List<LatLng>> list) {
        try {
            this.a.setHoles(list);
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "setHoles RemoteException: " + e.toString());
        }
    }

    public void setPoints(List<LatLng> list) {
        try {
            this.a.setPoints(list);
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "setPoints RemoteException: " + e.toString());
        }
    }

    public void setStrokeColor(int i) {
        try {
            this.a.setStrokeColor(i);
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "setStrokeColor RemoteException: " + e.toString());
        }
    }

    public void setStrokeJointType(int i) {
        try {
            this.a.setStrokeJointType(i);
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "setStrokeJointType RemoteException: " + e.toString());
        }
    }

    public void setStrokePattern(List<PatternItem> list) {
        try {
            this.a.setStrokePattern(list);
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "setStrokePattern RemoteException: " + e.toString());
        }
    }

    public void setStrokeWidth(float f) {
        try {
            this.a.setStrokeWidth(f);
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "setStrokeWidth RemoteException: " + e.toString());
        }
    }

    public void setTag(Object obj) {
        try {
            this.a.setTag(ObjectWrapper.wrap(obj));
        } catch (RemoteException e) {
            LogM.d(KmlPolygon.GEOMETRY_TYPE, "setTag RemoteException: " + e.toString());
        }
    }

    public void setVisible(boolean z) {
        try {
            this.a.setVisible(z);
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "setVisible RemoteException: " + e.toString());
        }
    }

    public void setZIndex(float f) {
        try {
            this.a.setZIndex(f);
        } catch (RemoteException e) {
            LogM.e(KmlPolygon.GEOMETRY_TYPE, "setZIndex RemoteException: " + e.toString());
        }
    }
}
